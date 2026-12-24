package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class hf0 extends GradientDrawable {
    public final int[] a;
    public final pt b;
    public final pt c;
    public final pt d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public hf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new nxa(0);
        this.c = new nxa(0);
        this.d = new nxa(0);
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = false;
        setDither(true);
        this.a = iArr;
        paint.setDither(true);
    }

    public static GradientDrawable.Orientation c(int i) {
        if (i != 0) {
            if (i != 90) {
                if (i != 135) {
                    if (i != 180) {
                        if (i != 225) {
                            if (i != 270) {
                                if (i != 315) {
                                    return GradientDrawable.Orientation.BL_TR;
                                }
                                return GradientDrawable.Orientation.BR_TL;
                            }
                            return GradientDrawable.Orientation.RIGHT_LEFT;
                        }
                        return GradientDrawable.Orientation.TR_BL;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                }
                return GradientDrawable.Orientation.TL_BR;
            }
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        return GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public static Rect d(GradientDrawable.Orientation orientation, int i, int i2) {
        Rect rect = new Rect();
        switch (ff0.a[orientation.ordinal()]) {
            case 1:
                int i3 = i / 2;
                rect.left = i3;
                rect.top = 0;
                rect.right = i3;
                rect.bottom = i2;
                return rect;
            case 2:
                rect.left = i;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = i2;
                return rect;
            case 3:
                rect.left = i;
                int i4 = i2 / 2;
                rect.top = i4;
                rect.right = 0;
                rect.bottom = i4;
                return rect;
            case 4:
                rect.left = i;
                rect.top = i2;
                rect.right = 0;
                rect.bottom = 0;
                return rect;
            case 5:
                int i5 = i / 2;
                rect.left = i5;
                rect.top = i2;
                rect.right = i5;
                rect.bottom = 0;
                return rect;
            case 6:
                rect.left = 0;
                rect.top = i2;
                rect.right = i;
                rect.bottom = 0;
                return rect;
            case 7:
                rect.left = 0;
                int i6 = i2 / 2;
                rect.top = i6;
                rect.right = i;
                rect.bottom = i6;
                return rect;
            default:
                rect.left = 0;
                rect.top = 0;
                rect.right = i;
                rect.bottom = i2;
                return rect;
        }
    }

    public final void a() {
        if (!this.g) {
            for (int size = this.e.size() - 1; size >= 0; size--) {
                wr3 wr3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                wr3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    wr3Var.a(runnable);
                }
            }
            for (int i = this.b.c - 1; i >= 0; i--) {
                Bitmap bitmap = (Bitmap) this.b.g(i);
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
            this.c.clear();
            this.d.clear();
            this.g = true;
        }
    }

    public final gf0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        pt ptVar = this.b;
        int i = ptVar.c;
        int i2 = 0;
        while (true) {
            pt ptVar2 = this.d;
            if (i2 < i) {
                iy5 iy5Var = (iy5) ptVar.f(i2);
                if (iy5Var.a == width && iy5Var.b == height) {
                    Bitmap bitmap = (Bitmap) ptVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (gf0) ptVar2.get(viewGroup);
                }
                i2++;
            } else {
                gf0 gf0Var = (gf0) ptVar2.remove(viewGroup);
                if (gf0Var != null) {
                    gf0Var.dispose();
                }
                iy5 iy5Var2 = new iy5(width, height);
                ptVar.put(iy5Var2, null);
                this.c.put(iy5Var2, Boolean.TRUE);
                final df0 g = g(new iy5[]{iy5Var2}, new ef0(this, viewGroup), 0L);
                gf0 gf0Var2 = (gf0) ptVar2.put(viewGroup, new gf0() {
                    @Override
                    public final void dispose() {
                        hf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return gf0Var2;
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Boolean bool;
        if (this.g) {
            super.draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        pt ptVar = this.b;
        int i = ptVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            iy5 iy5Var = (iy5) ptVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - iy5Var.b, 2.0d) + Math.pow(width - iy5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) ptVar.i(i2)) != null && ((bool = (Boolean) this.c.get(iy5Var)) == null || !bool.booleanValue())) {
                bitmap2 = bitmap;
                f = sqrt;
            } else {
                f = f2;
            }
        }
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, bounds, this.f);
        } else {
            super.draw(canvas);
        }
    }

    public final void e(Runnable[] runnableArr, Bitmap bitmap, iy5 iy5Var, int i, z6e[] z6eVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        pt ptVar = this.b;
        if (bitmap != null) {
            ptVar.put(iy5Var, bitmap);
        } else {
            ptVar.remove(iy5Var);
            this.c.remove(iy5Var);
        }
        runnableArr[i] = null;
        boolean z = true;
        if (runnableArr.length > 1) {
            for (Runnable runnable : runnableArr) {
                if (runnable != null) {
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            arrayList.remove(runnableArr);
        }
        z6e z6eVar = z6eVarArr[0];
        if (z6eVar != null) {
            z6eVar.b(iy5Var.a, iy5Var.b);
            if (!z) {
                z6eVarArr[0].a();
                z6eVarArr[0] = null;
            }
        }
    }

    public final df0 f(mnd mndVar, z6e z6eVar, long j) {
        iy5[] iy5VarArr = (iy5[]) mndVar.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(iy5VarArr.length);
            for (iy5 iy5Var : iy5VarArr) {
                pt ptVar = this.b;
                if (!ptVar.containsKey(iy5Var)) {
                    ptVar.put(iy5Var, null);
                    arrayList.add(iy5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((iy5[]) arrayList.toArray(new iy5[0]), z6eVar, j);
            }
        }
        return null;
    }

    public final void finalize() {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    public final df0 g(iy5[] iy5VarArr, z6e z6eVar, long j) {
        hf0 hf0Var;
        if (iy5VarArr.length == 0) {
            return null;
        }
        z6e[] z6eVarArr = {z6eVar};
        Runnable[] runnableArr = new Runnable[iy5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < iy5VarArr.length) {
            iy5 iy5Var = iy5VarArr[i];
            if (iy5Var.a != 0 && iy5Var.b != 0) {
                wr3 wr3Var = Utilities.e;
                hf0Var = this;
                cf0 cf0Var = new cf0(hf0Var, iy5Var, runnableArr, i, z6eVarArr);
                runnableArr[i] = cf0Var;
                wr3Var.c(cf0Var, j);
            } else {
                hf0Var = this;
            }
            i++;
            this = hf0Var;
        }
        return new df0(this, z6eVarArr, runnableArr, iy5VarArr);
    }

    @Override
    public final void setAlpha(int i) {
        super.setAlpha(i);
        this.f.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f.setColorFilter(colorFilter);
    }
}
