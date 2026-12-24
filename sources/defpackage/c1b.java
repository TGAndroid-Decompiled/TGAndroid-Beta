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
public final class c1b {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final y19 d;
    public final rx5 e;
    public b1b f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final a1b m = new a1b(this, (byte) 0);

    public c1b(int i, y19 y19Var, int i2, int i3) {
        double d = 1.0d / ((int) bm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = y19Var;
        rx5 rx5Var = new rx5((byte) 2, y19Var.getContext(), this);
        this.e = rx5Var;
        rx5Var.setSurfaceTextureListener(new uy5(this, (byte) 3));
        rx5Var.setOpaque(false);
        y19Var.addView(rx5Var);
    }

    public static c1b d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            c1b c1bVar = (c1b) hashMap.get(Integer.valueOf(i));
            if (c1bVar == null) {
                int o = hqa.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = bm.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = bm.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = bm.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    y19 y19Var = new y19(viewGroup.getContext(), (byte) 9);
                    viewGroup.addView(y19Var);
                    c1b c1bVar2 = new c1b(i, y19Var, min, min);
                    hashMap2.put(valueOf, c1bVar2);
                    c1bVar = c1bVar2;
                } else {
                    return null;
                }
            }
            c1bVar.a(view);
            return c1bVar;
        }
        return null;
    }

    public static c1b e(View view) {
        Activity X = bm.X(view.getContext());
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
        b1b b1bVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (c1b c1bVar : hashMap.values()) {
                if (!c1bVar.c && (b1bVar = c1bVar.f) != null) {
                    b1bVar.b = z;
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
            a1b a1bVar = this.m;
            bm.r(a1bVar);
            bm.h3(a1bVar, 30L);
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
            rx5 rx5Var = this.e;
            if (z) {
                Bitmap bitmap = rx5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                rx5Var.setAlpha(f);
                rx5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
