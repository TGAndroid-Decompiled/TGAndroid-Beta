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
        this.b = new ova(0);
        this.c = new ova(0);
        this.d = new ova(0);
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
                tr3 tr3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                tr3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    tr3Var.a(runnable);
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
                xx5 xx5Var = (xx5) ptVar.f(i2);
                if (xx5Var.a == width && xx5Var.b == height) {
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
                xx5 xx5Var2 = new xx5(width, height);
                ptVar.put(xx5Var2, null);
                this.c.put(xx5Var2, Boolean.TRUE);
                final df0 g = g(new xx5[]{xx5Var2}, new ef0(this, viewGroup), 0L);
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
            xx5 xx5Var = (xx5) ptVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - xx5Var.b, 2.0d) + Math.pow(width - xx5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) ptVar.i(i2)) != null && ((bool = (Boolean) this.c.get(xx5Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, xx5 xx5Var, int i, v3e[] v3eVarArr) {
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
            ptVar.put(xx5Var, bitmap);
        } else {
            ptVar.remove(xx5Var);
            this.c.remove(xx5Var);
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
        v3e v3eVar = v3eVarArr[0];
        if (v3eVar != null) {
            v3eVar.b(xx5Var.a, xx5Var.b);
            if (!z) {
                v3eVarArr[0].a();
                v3eVarArr[0] = null;
            }
        }
    }

    public final df0 f(ekd ekdVar, v3e v3eVar, long j) {
        xx5[] xx5VarArr = (xx5[]) ekdVar.a;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(xx5VarArr.length);
            for (xx5 xx5Var : xx5VarArr) {
                pt ptVar = this.b;
                if (!ptVar.containsKey(xx5Var)) {
                    ptVar.put(xx5Var, null);
                    arrayList.add(xx5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((xx5[]) arrayList.toArray(new xx5[0]), v3eVar, j);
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

    public final df0 g(xx5[] xx5VarArr, v3e v3eVar, long j) {
        hf0 hf0Var;
        if (xx5VarArr.length == 0) {
            return null;
        }
        v3e[] v3eVarArr = {v3eVar};
        Runnable[] runnableArr = new Runnable[xx5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < xx5VarArr.length) {
            xx5 xx5Var = xx5VarArr[i];
            if (xx5Var.a != 0 && xx5Var.b != 0) {
                tr3 tr3Var = Utilities.e;
                hf0Var = this;
                cf0 cf0Var = new cf0(hf0Var, xx5Var, runnableArr, i, v3eVarArr);
                runnableArr[i] = cf0Var;
                tr3Var.c(cf0Var, j);
            } else {
                hf0Var = this;
            }
            i++;
            this = hf0Var;
        }
        return new df0(this, v3eVarArr, runnableArr, xx5VarArr);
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
