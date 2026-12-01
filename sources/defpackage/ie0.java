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
public final class ie0 extends GradientDrawable {
    public final int[] a;
    public final os b;
    public final os c;
    public final os d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public ie0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new uqa(0);
        this.c = new uqa(0);
        this.d = new uqa(0);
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
        switch (ge0.a[orientation.ordinal()]) {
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
                aq3 aq3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                aq3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    aq3Var.a(runnable);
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

    public final he0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        os osVar = this.b;
        int i = osVar.c;
        int i2 = 0;
        while (true) {
            os osVar2 = this.d;
            if (i2 < i) {
                mu5 mu5Var = (mu5) osVar.f(i2);
                if (mu5Var.a == width && mu5Var.b == height) {
                    Bitmap bitmap = (Bitmap) osVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (he0) osVar2.get(viewGroup);
                }
                i2++;
            } else {
                he0 he0Var = (he0) osVar2.remove(viewGroup);
                if (he0Var != null) {
                    he0Var.dispose();
                }
                mu5 mu5Var2 = new mu5(width, height);
                osVar.put(mu5Var2, null);
                this.c.put(mu5Var2, Boolean.TRUE);
                final ee0 g = g(new mu5[]{mu5Var2}, new fe0(this, viewGroup), 0L);
                he0 he0Var2 = (he0) osVar2.put(viewGroup, new he0() {
                    @Override
                    public final void dispose() {
                        ie0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return he0Var2;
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
        os osVar = this.b;
        int i = osVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            mu5 mu5Var = (mu5) osVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - mu5Var.b, 2.0d) + Math.pow(width - mu5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) osVar.i(i2)) != null && ((bool = (Boolean) this.c.get(mu5Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, mu5 mu5Var, int i, jyd[] jydVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        os osVar = this.b;
        if (bitmap != null) {
            osVar.put(mu5Var, bitmap);
        } else {
            osVar.remove(mu5Var);
            this.c.remove(mu5Var);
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
        jyd jydVar = jydVarArr[0];
        if (jydVar != null) {
            jydVar.b(mu5Var.a, mu5Var.b);
            if (!z) {
                jydVarArr[0].a();
                jydVarArr[0] = null;
            }
        }
    }

    public final ee0 f(yl6 yl6Var, jyd jydVar, long j) {
        mu5[] mu5VarArr = (mu5[]) yl6Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(mu5VarArr.length);
            for (mu5 mu5Var : mu5VarArr) {
                os osVar = this.b;
                if (!osVar.containsKey(mu5Var)) {
                    osVar.put(mu5Var, null);
                    arrayList.add(mu5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((mu5[]) arrayList.toArray(new mu5[0]), jydVar, j);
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

    public final ee0 g(mu5[] mu5VarArr, jyd jydVar, long j) {
        ie0 ie0Var;
        if (mu5VarArr.length == 0) {
            return null;
        }
        jyd[] jydVarArr = {jydVar};
        Runnable[] runnableArr = new Runnable[mu5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < mu5VarArr.length) {
            mu5 mu5Var = mu5VarArr[i];
            if (mu5Var.a != 0 && mu5Var.b != 0) {
                aq3 aq3Var = Utilities.e;
                ie0Var = this;
                de0 de0Var = new de0(ie0Var, mu5Var, runnableArr, i, jydVarArr);
                runnableArr[i] = de0Var;
                aq3Var.d(de0Var, j);
            } else {
                ie0Var = this;
            }
            i++;
            this = ie0Var;
        }
        return new ee0(this, jydVarArr, runnableArr, mu5VarArr);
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
