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
public final class pg0 extends GradientDrawable {
    public final int[] a;
    public final pu b;
    public final pu c;
    public final pu d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public pg0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new x4b(0);
        this.c = new x4b(0);
        this.d = new x4b(0);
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
        switch (ng0.a[orientation.ordinal()]) {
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
                jv3 jv3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                jv3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    jv3Var.a(runnable);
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

    public final og0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        pu puVar = this.b;
        int i = puVar.c;
        int i2 = 0;
        while (true) {
            pu puVar2 = this.d;
            if (i2 < i) {
                z36 z36Var = (z36) puVar.f(i2);
                if (z36Var.a == width && z36Var.b == height) {
                    Bitmap bitmap = (Bitmap) puVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (og0) puVar2.get(viewGroup);
                }
                i2++;
            } else {
                og0 og0Var = (og0) puVar2.remove(viewGroup);
                if (og0Var != null) {
                    og0Var.dispose();
                }
                z36 z36Var2 = new z36(width, height);
                puVar.put(z36Var2, null);
                this.c.put(z36Var2, Boolean.TRUE);
                final lg0 g = g(new z36[]{z36Var2}, new mg0(this, viewGroup), 0L);
                og0 og0Var2 = (og0) puVar2.put(viewGroup, new og0() {
                    @Override
                    public final void dispose() {
                        pg0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return og0Var2;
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
        pu puVar = this.b;
        int i = puVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            z36 z36Var = (z36) puVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - z36Var.b, 2.0d) + Math.pow(width - z36Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) puVar.i(i2)) != null && ((bool = (Boolean) this.c.get(z36Var)) == null || !bool.booleanValue())) {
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

    public final void e(Runnable[] runnableArr, Bitmap bitmap, z36 z36Var, int i, k0g[] k0gVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        pu puVar = this.b;
        if (bitmap != null) {
            puVar.put(z36Var, bitmap);
        } else {
            puVar.remove(z36Var);
            this.c.remove(z36Var);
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
        k0g k0gVar = k0gVarArr[0];
        if (k0gVar != null) {
            k0gVar.b(z36Var.a, z36Var.b);
            if (!z) {
                k0gVarArr[0].a();
                k0gVarArr[0] = null;
            }
        }
    }

    public final lg0 f(mgf mgfVar, k0g k0gVar, long j) {
        z36[] z36VarArr = (z36[]) mgfVar.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(z36VarArr.length);
            for (z36 z36Var : z36VarArr) {
                pu puVar = this.b;
                if (!puVar.containsKey(z36Var)) {
                    puVar.put(z36Var, null);
                    arrayList.add(z36Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((z36[]) arrayList.toArray(new z36[0]), k0gVar, j);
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

    public final lg0 g(z36[] z36VarArr, k0g k0gVar, long j) {
        pg0 pg0Var;
        if (z36VarArr.length == 0) {
            return null;
        }
        k0g[] k0gVarArr = {k0gVar};
        Runnable[] runnableArr = new Runnable[z36VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < z36VarArr.length) {
            z36 z36Var = z36VarArr[i];
            if (z36Var.a != 0 && z36Var.b != 0) {
                jv3 jv3Var = Utilities.e;
                pg0Var = this;
                kg0 kg0Var = new kg0(pg0Var, z36Var, runnableArr, i, k0gVarArr);
                runnableArr[i] = kg0Var;
                jv3Var.c(kg0Var, j);
            } else {
                pg0Var = this;
            }
            i++;
            this = pg0Var;
        }
        return new lg0(this, k0gVarArr, runnableArr, z36VarArr);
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
