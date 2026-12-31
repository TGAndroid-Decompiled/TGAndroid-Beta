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
public final class qf0 extends GradientDrawable {
    public final int[] a;
    public final cu b;
    public final cu c;
    public final cu d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public qf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new zoa(0);
        this.c = new zoa(0);
        this.d = new zoa(0);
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
        switch (of0.a[orientation.ordinal()]) {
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
                tq3 tq3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                tq3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    tq3Var.a(runnable);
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

    public final pf0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        cu cuVar = this.b;
        int i = cuVar.c;
        int i2 = 0;
        while (true) {
            cu cuVar2 = this.d;
            if (i2 < i) {
                cv5 cv5Var = (cv5) cuVar.f(i2);
                if (cv5Var.a == width && cv5Var.b == height) {
                    Bitmap bitmap = (Bitmap) cuVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (pf0) cuVar2.get(viewGroup);
                }
                i2++;
            } else {
                pf0 pf0Var = (pf0) cuVar2.remove(viewGroup);
                if (pf0Var != null) {
                    pf0Var.dispose();
                }
                cv5 cv5Var2 = new cv5(width, height);
                cuVar.put(cv5Var2, null);
                this.c.put(cv5Var2, Boolean.TRUE);
                final mf0 g = g(new cv5[]{cv5Var2}, new nf0(this, viewGroup), 0L);
                pf0 pf0Var2 = (pf0) cuVar2.put(viewGroup, new pf0() {
                    @Override
                    public final void dispose() {
                        qf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return pf0Var2;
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
        cu cuVar = this.b;
        int i = cuVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            cv5 cv5Var = (cv5) cuVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - cv5Var.b, 2.0d) + Math.pow(width - cv5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) cuVar.i(i2)) != null && ((bool = (Boolean) this.c.get(cv5Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, cv5 cv5Var, int i, p2h[] p2hVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        cu cuVar = this.b;
        if (bitmap != null) {
            cuVar.put(cv5Var, bitmap);
        } else {
            cuVar.remove(cv5Var);
            this.c.remove(cv5Var);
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
        p2h p2hVar = p2hVarArr[0];
        if (p2hVar != null) {
            p2hVar.b(cv5Var.a, cv5Var.b);
            if (!z) {
                p2hVarArr[0].a();
                p2hVarArr[0] = null;
            }
        }
    }

    public final mf0 f(tq9 tq9Var, p2h p2hVar, long j) {
        cv5[] cv5VarArr = (cv5[]) tq9Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(cv5VarArr.length);
            for (cv5 cv5Var : cv5VarArr) {
                cu cuVar = this.b;
                if (!cuVar.containsKey(cv5Var)) {
                    cuVar.put(cv5Var, null);
                    arrayList.add(cv5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((cv5[]) arrayList.toArray(new cv5[0]), p2hVar, j);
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

    public final mf0 g(cv5[] cv5VarArr, p2h p2hVar, long j) {
        qf0 qf0Var;
        if (cv5VarArr.length == 0) {
            return null;
        }
        p2h[] p2hVarArr = {p2hVar};
        Runnable[] runnableArr = new Runnable[cv5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < cv5VarArr.length) {
            cv5 cv5Var = cv5VarArr[i];
            if (cv5Var.a != 0 && cv5Var.b != 0) {
                tq3 tq3Var = Utilities.e;
                qf0Var = this;
                lf0 lf0Var = new lf0(qf0Var, cv5Var, runnableArr, i, p2hVarArr);
                runnableArr[i] = lf0Var;
                tq3Var.c(lf0Var, j);
            } else {
                qf0Var = this;
            }
            i++;
            this = qf0Var;
        }
        return new mf0(this, p2hVarArr, runnableArr, cv5VarArr);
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
