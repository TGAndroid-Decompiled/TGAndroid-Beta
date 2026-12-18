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
public final class sf0 extends GradientDrawable {
    public final int[] a;
    public final rt b;
    public final rt c;
    public final rt d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public sf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new j3b(0);
        this.c = new j3b(0);
        this.d = new j3b(0);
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
        switch (qf0.a[orientation.ordinal()]) {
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
                iu3 iu3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                iu3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    iu3Var.a(runnable);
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

    public final rf0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        rt rtVar = this.b;
        int i = rtVar.c;
        int i2 = 0;
        while (true) {
            rt rtVar2 = this.d;
            if (i2 < i) {
                a36 a36Var = (a36) rtVar.f(i2);
                if (a36Var.a == width && a36Var.b == height) {
                    Bitmap bitmap = (Bitmap) rtVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (rf0) rtVar2.get(viewGroup);
                }
                i2++;
            } else {
                rf0 rf0Var = (rf0) rtVar2.remove(viewGroup);
                if (rf0Var != null) {
                    rf0Var.dispose();
                }
                a36 a36Var2 = new a36(width, height);
                rtVar.put(a36Var2, null);
                this.c.put(a36Var2, Boolean.TRUE);
                final of0 g = g(new a36[]{a36Var2}, new pf0(this, viewGroup), 0L);
                rf0 rf0Var2 = (rf0) rtVar2.put(viewGroup, new rf0() {
                    @Override
                    public final void dispose() {
                        sf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return rf0Var2;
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
        rt rtVar = this.b;
        int i = rtVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            a36 a36Var = (a36) rtVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - a36Var.b, 2.0d) + Math.pow(width - a36Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) rtVar.i(i2)) != null && ((bool = (Boolean) this.c.get(a36Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, a36 a36Var, int i, nee[] neeVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        rt rtVar = this.b;
        if (bitmap != null) {
            rtVar.put(a36Var, bitmap);
        } else {
            rtVar.remove(a36Var);
            this.c.remove(a36Var);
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
        nee neeVar = neeVarArr[0];
        if (neeVar != null) {
            neeVar.b(a36Var.a, a36Var.b);
            if (!z) {
                neeVarArr[0].a();
                neeVarArr[0] = null;
            }
        }
    }

    public final of0 f(sud sudVar, nee neeVar, long j) {
        a36[] a36VarArr = (a36[]) sudVar.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(a36VarArr.length);
            for (a36 a36Var : a36VarArr) {
                rt rtVar = this.b;
                if (!rtVar.containsKey(a36Var)) {
                    rtVar.put(a36Var, null);
                    arrayList.add(a36Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((a36[]) arrayList.toArray(new a36[0]), neeVar, j);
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

    public final of0 g(a36[] a36VarArr, nee neeVar, long j) {
        sf0 sf0Var;
        if (a36VarArr.length == 0) {
            return null;
        }
        nee[] neeVarArr = {neeVar};
        Runnable[] runnableArr = new Runnable[a36VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < a36VarArr.length) {
            a36 a36Var = a36VarArr[i];
            if (a36Var.a != 0 && a36Var.b != 0) {
                iu3 iu3Var = Utilities.e;
                sf0Var = this;
                nf0 nf0Var = new nf0(sf0Var, a36Var, runnableArr, i, neeVarArr);
                runnableArr[i] = nf0Var;
                iu3Var.c(nf0Var, j);
            } else {
                sf0Var = this;
            }
            i++;
            this = sf0Var;
        }
        return new of0(this, neeVarArr, runnableArr, a36VarArr);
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
