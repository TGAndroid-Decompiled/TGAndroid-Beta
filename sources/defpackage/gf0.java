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
public final class gf0 extends GradientDrawable {
    public final int[] a;
    public final ot b;
    public final ot c;
    public final ot d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public gf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new hua(0);
        this.c = new hua(0);
        this.d = new hua(0);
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
        switch (ef0.a[orientation.ordinal()]) {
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
                dr3 dr3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                dr3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    dr3Var.a(runnable);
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

    public final ff0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        ot otVar = this.b;
        int i = otVar.c;
        int i2 = 0;
        while (true) {
            ot otVar2 = this.d;
            if (i2 < i) {
                yw5 yw5Var = (yw5) otVar.f(i2);
                if (yw5Var.a == width && yw5Var.b == height) {
                    Bitmap bitmap = (Bitmap) otVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (ff0) otVar2.get(viewGroup);
                }
                i2++;
            } else {
                ff0 ff0Var = (ff0) otVar2.remove(viewGroup);
                if (ff0Var != null) {
                    ff0Var.dispose();
                }
                yw5 yw5Var2 = new yw5(width, height);
                otVar.put(yw5Var2, null);
                this.c.put(yw5Var2, Boolean.TRUE);
                final cf0 g = g(new yw5[]{yw5Var2}, new df0(this, viewGroup), 0L);
                ff0 ff0Var2 = (ff0) otVar2.put(viewGroup, new ff0() {
                    @Override
                    public final void dispose() {
                        gf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return ff0Var2;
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
        ot otVar = this.b;
        int i = otVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            yw5 yw5Var = (yw5) otVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - yw5Var.b, 2.0d) + Math.pow(width - yw5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) otVar.i(i2)) != null && ((bool = (Boolean) this.c.get(yw5Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, yw5 yw5Var, int i, w1e[] w1eVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        ot otVar = this.b;
        if (bitmap != null) {
            otVar.put(yw5Var, bitmap);
        } else {
            otVar.remove(yw5Var);
            this.c.remove(yw5Var);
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
        w1e w1eVar = w1eVarArr[0];
        if (w1eVar != null) {
            w1eVar.b(yw5Var.a, yw5Var.b);
            if (!z) {
                w1eVarArr[0].a();
                w1eVarArr[0] = null;
            }
        }
    }

    public final cf0 f(oo6 oo6Var, w1e w1eVar, long j) {
        yw5[] yw5VarArr = (yw5[]) oo6Var.a;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(yw5VarArr.length);
            for (yw5 yw5Var : yw5VarArr) {
                ot otVar = this.b;
                if (!otVar.containsKey(yw5Var)) {
                    otVar.put(yw5Var, null);
                    arrayList.add(yw5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((yw5[]) arrayList.toArray(new yw5[0]), w1eVar, j);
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

    public final cf0 g(yw5[] yw5VarArr, w1e w1eVar, long j) {
        gf0 gf0Var;
        if (yw5VarArr.length == 0) {
            return null;
        }
        w1e[] w1eVarArr = {w1eVar};
        Runnable[] runnableArr = new Runnable[yw5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < yw5VarArr.length) {
            yw5 yw5Var = yw5VarArr[i];
            if (yw5Var.a != 0 && yw5Var.b != 0) {
                dr3 dr3Var = Utilities.e;
                gf0Var = this;
                bf0 bf0Var = new bf0(gf0Var, yw5Var, runnableArr, i, w1eVarArr);
                runnableArr[i] = bf0Var;
                dr3Var.c(bf0Var, j);
            } else {
                gf0Var = this;
            }
            i++;
            this = gf0Var;
        }
        return new cf0(this, w1eVarArr, runnableArr, yw5VarArr);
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
