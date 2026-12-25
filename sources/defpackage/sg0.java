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
public final class sg0 extends GradientDrawable {
    public final int[] a;
    public final ru b;
    public final ru c;
    public final ru d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public sg0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new f4b(0);
        this.c = new f4b(0);
        this.d = new f4b(0);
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
        switch (qg0.a[orientation.ordinal()]) {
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
                nv3 nv3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                nv3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    nv3Var.a(runnable);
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

    public final rg0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        ru ruVar = this.b;
        int i = ruVar.c;
        int i2 = 0;
        while (true) {
            ru ruVar2 = this.d;
            if (i2 < i) {
                e46 e46Var = (e46) ruVar.f(i2);
                if (e46Var.a == width && e46Var.b == height) {
                    Bitmap bitmap = (Bitmap) ruVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (rg0) ruVar2.get(viewGroup);
                }
                i2++;
            } else {
                rg0 rg0Var = (rg0) ruVar2.remove(viewGroup);
                if (rg0Var != null) {
                    rg0Var.dispose();
                }
                e46 e46Var2 = new e46(width, height);
                ruVar.put(e46Var2, null);
                this.c.put(e46Var2, Boolean.TRUE);
                final og0 g = g(new e46[]{e46Var2}, new pg0(this, viewGroup), 0L);
                rg0 rg0Var2 = (rg0) ruVar2.put(viewGroup, new rg0() {
                    @Override
                    public final void dispose() {
                        sg0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return rg0Var2;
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
        ru ruVar = this.b;
        int i = ruVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            e46 e46Var = (e46) ruVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - e46Var.b, 2.0d) + Math.pow(width - e46Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) ruVar.i(i2)) != null && ((bool = (Boolean) this.c.get(e46Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, e46 e46Var, int i, vfe[] vfeVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        ru ruVar = this.b;
        if (bitmap != null) {
            ruVar.put(e46Var, bitmap);
        } else {
            ruVar.remove(e46Var);
            this.c.remove(e46Var);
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
        vfe vfeVar = vfeVarArr[0];
        if (vfeVar != null) {
            vfeVar.b(e46Var.a, e46Var.b);
            if (!z) {
                vfeVarArr[0].a();
                vfeVarArr[0] = null;
            }
        }
    }

    public final og0 f(wvd wvdVar, vfe vfeVar, long j) {
        e46[] e46VarArr = (e46[]) wvdVar.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(e46VarArr.length);
            for (e46 e46Var : e46VarArr) {
                ru ruVar = this.b;
                if (!ruVar.containsKey(e46Var)) {
                    ruVar.put(e46Var, null);
                    arrayList.add(e46Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((e46[]) arrayList.toArray(new e46[0]), vfeVar, j);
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

    public final og0 g(e46[] e46VarArr, vfe vfeVar, long j) {
        sg0 sg0Var;
        if (e46VarArr.length == 0) {
            return null;
        }
        vfe[] vfeVarArr = {vfeVar};
        Runnable[] runnableArr = new Runnable[e46VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < e46VarArr.length) {
            e46 e46Var = e46VarArr[i];
            if (e46Var.a != 0 && e46Var.b != 0) {
                nv3 nv3Var = Utilities.e;
                sg0Var = this;
                ng0 ng0Var = new ng0(sg0Var, e46Var, runnableArr, i, vfeVarArr);
                runnableArr[i] = ng0Var;
                nv3Var.c(ng0Var, j);
            } else {
                sg0Var = this;
            }
            i++;
            this = sg0Var;
        }
        return new og0(this, vfeVarArr, runnableArr, e46VarArr);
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
