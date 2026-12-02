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
public final class ve0 extends GradientDrawable {
    public final int[] a;
    public final bt b;
    public final bt c;
    public final bt d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public ve0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new lra(0);
        this.c = new lra(0);
        this.d = new lra(0);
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
        switch (te0.a[orientation.ordinal()]) {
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
                uq3 uq3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                uq3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    uq3Var.a(runnable);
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

    public final ue0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        bt btVar = this.b;
        int i = btVar.c;
        int i2 = 0;
        while (true) {
            bt btVar2 = this.d;
            if (i2 < i) {
                gv5 gv5Var = (gv5) btVar.f(i2);
                if (gv5Var.a == width && gv5Var.b == height) {
                    Bitmap bitmap = (Bitmap) btVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (ue0) btVar2.get(viewGroup);
                }
                i2++;
            } else {
                ue0 ue0Var = (ue0) btVar2.remove(viewGroup);
                if (ue0Var != null) {
                    ue0Var.dispose();
                }
                gv5 gv5Var2 = new gv5(width, height);
                btVar.put(gv5Var2, null);
                this.c.put(gv5Var2, Boolean.TRUE);
                final re0 g = g(new gv5[]{gv5Var2}, new se0(this, viewGroup), 0L);
                ue0 ue0Var2 = (ue0) btVar2.put(viewGroup, new ue0() {
                    @Override
                    public final void dispose() {
                        ve0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return ue0Var2;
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
        bt btVar = this.b;
        int i = btVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            gv5 gv5Var = (gv5) btVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - gv5Var.b, 2.0d) + Math.pow(width - gv5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) btVar.i(i2)) != null && ((bool = (Boolean) this.c.get(gv5Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, gv5 gv5Var, int i, kzd[] kzdVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        bt btVar = this.b;
        if (bitmap != null) {
            btVar.put(gv5Var, bitmap);
        } else {
            btVar.remove(gv5Var);
            this.c.remove(gv5Var);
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
        kzd kzdVar = kzdVarArr[0];
        if (kzdVar != null) {
            kzdVar.b(gv5Var.a, gv5Var.b);
            if (!z) {
                kzdVarArr[0].a();
                kzdVarArr[0] = null;
            }
        }
    }

    public final re0 f(if9 if9Var, kzd kzdVar, long j) {
        gv5[] gv5VarArr = (gv5[]) if9Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(gv5VarArr.length);
            for (gv5 gv5Var : gv5VarArr) {
                bt btVar = this.b;
                if (!btVar.containsKey(gv5Var)) {
                    btVar.put(gv5Var, null);
                    arrayList.add(gv5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((gv5[]) arrayList.toArray(new gv5[0]), kzdVar, j);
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

    public final re0 g(gv5[] gv5VarArr, kzd kzdVar, long j) {
        ve0 ve0Var;
        if (gv5VarArr.length == 0) {
            return null;
        }
        kzd[] kzdVarArr = {kzdVar};
        Runnable[] runnableArr = new Runnable[gv5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < gv5VarArr.length) {
            gv5 gv5Var = gv5VarArr[i];
            if (gv5Var.a != 0 && gv5Var.b != 0) {
                uq3 uq3Var = Utilities.e;
                ve0Var = this;
                qe0 qe0Var = new qe0(ve0Var, gv5Var, runnableArr, i, kzdVarArr);
                runnableArr[i] = qe0Var;
                uq3Var.d(qe0Var, j);
            } else {
                ve0Var = this;
            }
            i++;
            this = ve0Var;
        }
        return new re0(this, kzdVarArr, runnableArr, gv5VarArr);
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
