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
public final class jza {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final sn8 d;
    public final sx5 e;
    public iza f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final hza m = new hza(this, (byte) 0);

    public jza(int i, sn8 sn8Var, int i2, int i3) {
        double d = 1.0d / ((int) nm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = sn8Var;
        sx5 sx5Var = new sx5((byte) 2, sn8Var.getContext(), this);
        this.e = sx5Var;
        sx5Var.setSurfaceTextureListener(new zy5(this, (byte) 4));
        sx5Var.setOpaque(false);
        sn8Var.addView(sx5Var);
    }

    public static jza d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            jza jzaVar = (jza) hashMap.get(Integer.valueOf(i));
            if (jzaVar == null) {
                int o = apa.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = nm.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = nm.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = nm.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    sn8 sn8Var = new sn8(viewGroup.getContext(), (byte) 15);
                    viewGroup.addView(sn8Var);
                    jza jzaVar2 = new jza(i, sn8Var, min, min);
                    hashMap2.put(valueOf, jzaVar2);
                    jzaVar = jzaVar2;
                } else {
                    return null;
                }
            }
            jzaVar.a(view);
            return jzaVar;
        }
        return null;
    }

    public static jza e(View view) {
        Activity X = nm.X(view.getContext());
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
        iza izaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (jza jzaVar : hashMap.values()) {
                if (!jzaVar.c && (izaVar = jzaVar.f) != null) {
                    izaVar.b = z;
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
            hza hzaVar = this.m;
            nm.r(hzaVar);
            nm.i3(hzaVar, 30L);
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
            sx5 sx5Var = this.e;
            if (z) {
                Bitmap bitmap = sx5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                sx5Var.setAlpha(f);
                sx5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
