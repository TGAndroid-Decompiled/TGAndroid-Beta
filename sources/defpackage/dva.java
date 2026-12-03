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
public final class dva {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final rw8 d;
    public final ou5 e;
    public cva f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final bva m = new bva(this, (byte) 0);

    public dva(int i, rw8 rw8Var, int i2, int i3) {
        double d = 1.0d / ((int) ol.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = rw8Var;
        ou5 ou5Var = new ou5((byte) 2, rw8Var.getContext(), this);
        this.e = ou5Var;
        ou5Var.setSurfaceTextureListener(new qv5(this, (byte) 3));
        ou5Var.setOpaque(false);
        rw8Var.addView(ou5Var);
    }

    public static dva d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            dva dvaVar = (dva) hashMap.get(Integer.valueOf(i));
            if (dvaVar == null) {
                int o = lka.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = ol.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = ol.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = ol.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    rw8 rw8Var = new rw8(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(rw8Var);
                    dva dvaVar2 = new dva(i, rw8Var, min, min);
                    hashMap2.put(valueOf, dvaVar2);
                    dvaVar = dvaVar2;
                } else {
                    return null;
                }
            }
            dvaVar.a(view);
            return dvaVar;
        }
        return null;
    }

    public static dva e(View view) {
        Activity X = ol.X(view.getContext());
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
        cva cvaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (dva dvaVar : hashMap.values()) {
                if (!dvaVar.c && (cvaVar = dvaVar.f) != null) {
                    cvaVar.b = z;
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
            bva bvaVar = this.m;
            ol.r(bvaVar);
            ol.e3(bvaVar, 30L);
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
            ou5 ou5Var = this.e;
            if (z) {
                Bitmap bitmap = ou5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                ou5Var.setAlpha(f);
                ou5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
