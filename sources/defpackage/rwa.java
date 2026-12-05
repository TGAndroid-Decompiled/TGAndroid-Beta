package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
public final class rwa {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final yx8 d;
    public final yu5 e;
    public qwa f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final pwa m = new pwa(this, (byte) 0);

    public rwa(int i, yx8 yx8Var, int i2, int i3) {
        double d = 1.0d / ((int) pl.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = yx8Var;
        yu5 yu5Var = new yu5((byte) 2, yx8Var.getContext(), this);
        this.e = yu5Var;
        yu5Var.setSurfaceTextureListener(new aw5(this, (byte) 3));
        yu5Var.setOpaque(false);
        yx8Var.addView(yu5Var);
    }

    public static rwa d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            rwa rwaVar = (rwa) hashMap.get(Integer.valueOf(i));
            if (rwaVar == null) {
                int o = tla.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = pl.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = pl.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = pl.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    yx8 yx8Var = new yx8(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(yx8Var);
                    rwa rwaVar2 = new rwa(i, yx8Var, min, min);
                    hashMap2.put(valueOf, rwaVar2);
                    rwaVar = rwaVar2;
                } else {
                    return null;
                }
            }
            rwaVar.a(view);
            return rwaVar;
        }
        return null;
    }

    public static rwa e(View view) {
        Activity X = pl.X(view.getContext());
        ViewGroup viewGroup = null;
        if (X != null) {
            View rootView = X.findViewById(16908290).getRootView();
            if (rootView instanceof ViewGroup) {
                viewGroup = (ViewGroup) rootView;
            }
        }
        return d(0, view, viewGroup);
    }

    public static void f(boolean z) {
        qwa qwaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (rwa rwaVar : hashMap.values()) {
                if (!rwaVar.c && (qwaVar = rwaVar.f) != null) {
                    qwaVar.b = z;
                }
            }
        }
    }

    public final void a(View view) {
        if (!this.i) {
            ArrayList arrayList = this.j;
            if (!arrayList.contains(view)) {
                arrayList.add(view);
                int i = this.l;
                this.l = i + 1;
                this.k.put(view, Integer.valueOf(i));
            }
        }
    }

    public final void b(View view) {
        this.j.remove(view);
        this.k.remove(view);
        if (!this.i) {
            pwa pwaVar = this.m;
            pl.r(pwaVar);
            pl.f3(pwaVar, 30L);
        }
    }

    public final void c(Canvas canvas, View view, int i, int i2, float f, boolean z) {
        if (canvas != null && view != null) {
            canvas.save();
            Integer num = (Integer) this.k.get(view);
            if (num == null) {
                num = 0;
            }
            int i3 = this.g;
            int i4 = this.h;
            if (i > i3 || i2 > i4) {
                float max = Math.max(i / i3, i2 / i4);
                canvas.scale(max, max);
            }
            if (num.intValue() % 4 == 1) {
                canvas.rotate(180.0f, i3 / 2.0f, i4 / 2.0f);
            }
            if (num.intValue() % 4 == 2) {
                canvas.scale(-1.0f, 1.0f, i3 / 2.0f, i4 / 2.0f);
            }
            if (num.intValue() % 4 == 3) {
                canvas.scale(1.0f, -1.0f, i3 / 2.0f, i4 / 2.0f);
            }
            yu5 yu5Var = this.e;
            if (z) {
                Bitmap bitmap = yu5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                yu5Var.setAlpha(f);
                yu5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
