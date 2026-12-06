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
public final class bf0 extends GradientDrawable {
    public final int[] a;
    public final ht b;
    public final ht c;
    public final ht d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public bf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new kta(0);
        this.c = new kta(0);
        this.d = new kta(0);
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
        switch (ze0.a[orientation.ordinal()]) {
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
                ar3 ar3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                ar3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    ar3Var.a(runnable);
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

    public final af0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        ht htVar = this.b;
        int i = htVar.c;
        int i2 = 0;
        while (true) {
            ht htVar2 = this.d;
            if (i2 < i) {
                uv5 uv5Var = (uv5) htVar.f(i2);
                if (uv5Var.a == width && uv5Var.b == height) {
                    Bitmap bitmap = (Bitmap) htVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (af0) htVar2.get(viewGroup);
                }
                i2++;
            } else {
                af0 af0Var = (af0) htVar2.remove(viewGroup);
                if (af0Var != null) {
                    af0Var.dispose();
                }
                uv5 uv5Var2 = new uv5(width, height);
                htVar.put(uv5Var2, null);
                this.c.put(uv5Var2, Boolean.TRUE);
                final xe0 g = g(new uv5[]{uv5Var2}, new ye0(this, viewGroup), 0L);
                af0 af0Var2 = (af0) htVar2.put(viewGroup, new af0() {
                    @Override
                    public final void dispose() {
                        bf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return af0Var2;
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
        ht htVar = this.b;
        int i = htVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            uv5 uv5Var = (uv5) htVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - uv5Var.b, 2.0d) + Math.pow(width - uv5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) htVar.i(i2)) != null && ((bool = (Boolean) this.c.get(uv5Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, uv5 uv5Var, int i, d1e[] d1eVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        ht htVar = this.b;
        if (bitmap != null) {
            htVar.put(uv5Var, bitmap);
        } else {
            htVar.remove(uv5Var);
            this.c.remove(uv5Var);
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
        d1e d1eVar = d1eVarArr[0];
        if (d1eVar != null) {
            d1eVar.b(uv5Var.a, uv5Var.b);
            if (!z) {
                d1eVarArr[0].a();
                d1eVarArr[0] = null;
            }
        }
    }

    public final xe0 f(in6 in6Var, d1e d1eVar, long j) {
        uv5[] uv5VarArr = (uv5[]) in6Var.a;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(uv5VarArr.length);
            for (uv5 uv5Var : uv5VarArr) {
                ht htVar = this.b;
                if (!htVar.containsKey(uv5Var)) {
                    htVar.put(uv5Var, null);
                    arrayList.add(uv5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((uv5[]) arrayList.toArray(new uv5[0]), d1eVar, j);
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

    public final xe0 g(uv5[] uv5VarArr, d1e d1eVar, long j) {
        bf0 bf0Var;
        if (uv5VarArr.length == 0) {
            return null;
        }
        d1e[] d1eVarArr = {d1eVar};
        Runnable[] runnableArr = new Runnable[uv5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < uv5VarArr.length) {
            uv5 uv5Var = uv5VarArr[i];
            if (uv5Var.a != 0 && uv5Var.b != 0) {
                ar3 ar3Var = Utilities.e;
                bf0Var = this;
                we0 we0Var = new we0(bf0Var, uv5Var, runnableArr, i, d1eVarArr);
                runnableArr[i] = we0Var;
                ar3Var.c(we0Var, j);
            } else {
                bf0Var = this;
            }
            i++;
            this = bf0Var;
        }
        return new xe0(this, d1eVarArr, runnableArr, uv5VarArr);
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
