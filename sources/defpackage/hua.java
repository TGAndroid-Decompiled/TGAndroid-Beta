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
public final class hua {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final xv8 d;
    public final ut5 e;
    public gua f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final fua m = new fua(this, (byte) 0);

    public hua(int i, xv8 xv8Var, int i2, int i3) {
        double d = 1.0d / ((int) gl.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = xv8Var;
        ut5 ut5Var = new ut5((byte) 2, xv8Var.getContext(), this);
        this.e = ut5Var;
        ut5Var.setSurfaceTextureListener(new wu5(this, (byte) 3));
        ut5Var.setOpaque(false);
        xv8Var.addView(ut5Var);
    }

    public static hua d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            hua huaVar = (hua) hashMap.get(Integer.valueOf(i));
            if (huaVar == null) {
                int o = sja.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = gl.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = gl.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = gl.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    xv8 xv8Var = new xv8(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(xv8Var);
                    hua huaVar2 = new hua(i, xv8Var, min, min);
                    hashMap2.put(valueOf, huaVar2);
                    huaVar = huaVar2;
                } else {
                    return null;
                }
            }
            huaVar.a(view);
            return huaVar;
        }
        return null;
    }

    public static hua e(View view) {
        Activity X = gl.X(view.getContext());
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
        gua guaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (hua huaVar : hashMap.values()) {
                if (!huaVar.c && (guaVar = huaVar.f) != null) {
                    guaVar.b = z;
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
            fua fuaVar = this.m;
            gl.r(fuaVar);
            gl.e3(fuaVar, 30L);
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
            ut5 ut5Var = this.e;
            if (z) {
                Bitmap bitmap = ut5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                ut5Var.setAlpha(f);
                ut5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
