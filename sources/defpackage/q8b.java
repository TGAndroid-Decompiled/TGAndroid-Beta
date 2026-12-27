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
public final class q8b {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final k79 d;
    public final g36 e;
    public p8b f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final o8b m = new o8b(this, (byte) 0);

    public q8b(int i, k79 k79Var, int i2, int i3) {
        double d = 1.0d / ((int) an.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = k79Var;
        g36 g36Var = new g36((byte) 2, k79Var.getContext(), this);
        this.e = g36Var;
        g36Var.setSurfaceTextureListener(new l46(this, (byte) 3));
        g36Var.setOpaque(false);
        k79Var.addView(g36Var);
    }

    public static q8b d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            q8b q8bVar = (q8b) hashMap.get(Integer.valueOf(i));
            if (q8bVar == null) {
                int o = pxa.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = an.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = an.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = an.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    k79 k79Var = new k79(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(k79Var);
                    q8b q8bVar2 = new q8b(i, k79Var, min, min);
                    hashMap2.put(valueOf, q8bVar2);
                    q8bVar = q8bVar2;
                } else {
                    return null;
                }
            }
            q8bVar.a(view);
            return q8bVar;
        }
        return null;
    }

    public static q8b e(View view) {
        Activity X = an.X(view.getContext());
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
        p8b p8bVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (q8b q8bVar : hashMap.values()) {
                if (!q8bVar.c && (p8bVar = q8bVar.f) != null) {
                    p8bVar.b = z;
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
            o8b o8bVar = this.m;
            an.r(o8bVar);
            an.i3(o8bVar, 30L);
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
            g36 g36Var = this.e;
            if (z) {
                Bitmap bitmap = g36Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                g36Var.setAlpha(f);
                g36Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
