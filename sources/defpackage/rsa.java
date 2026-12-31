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
public final class rsa {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final yi8 d;
    public final iu5 e;
    public qsa f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final psa m = new psa(this, (byte) 0);

    public rsa(int i, yi8 yi8Var, int i2, int i3) {
        double d = 1.0d / ((int) pm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = yi8Var;
        iu5 iu5Var = new iu5((byte) 2, yi8Var.getContext(), this);
        this.e = iu5Var;
        iu5Var.setSurfaceTextureListener(new nv5(this, (byte) 4));
        iu5Var.setOpaque(false);
        yi8Var.addView(iu5Var);
    }

    public static rsa d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            rsa rsaVar = (rsa) hashMap.get(Integer.valueOf(i));
            if (rsaVar == null) {
                int o = oia.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = pm.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = pm.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = pm.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    yi8 yi8Var = new yi8(viewGroup.getContext(), (byte) 15);
                    viewGroup.addView(yi8Var);
                    rsa rsaVar2 = new rsa(i, yi8Var, min, min);
                    hashMap2.put(valueOf, rsaVar2);
                    rsaVar = rsaVar2;
                } else {
                    return null;
                }
            }
            rsaVar.a(view);
            return rsaVar;
        }
        return null;
    }

    public static rsa e(View view) {
        Activity X = pm.X(view.getContext());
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
        qsa qsaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (rsa rsaVar : hashMap.values()) {
                if (!rsaVar.c && (qsaVar = rsaVar.f) != null) {
                    qsaVar.b = z;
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
            psa psaVar = this.m;
            pm.r(psaVar);
            pm.i3(psaVar, 30L);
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
            iu5 iu5Var = this.e;
            if (z) {
                Bitmap bitmap = iu5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                iu5Var.setAlpha(f);
                iu5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
