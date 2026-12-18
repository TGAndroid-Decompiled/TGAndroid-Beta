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
public final class a7b {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final d79 d;
    public final i26 e;
    public z6b f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final y6b m = new y6b(this, (byte) 0);

    public a7b(int i, d79 d79Var, int i2, int i3) {
        double d = 1.0d / ((int) cm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = d79Var;
        i26 i26Var = new i26((byte) 2, d79Var.getContext(), this);
        this.e = i26Var;
        i26Var.setSurfaceTextureListener(new m36(this, (byte) 3));
        i26Var.setOpaque(false);
        d79Var.addView(i26Var);
    }

    public static a7b d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            a7b a7bVar = (a7b) hashMap.get(Integer.valueOf(i));
            if (a7bVar == null) {
                int o = hwa.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = cm.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = cm.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = cm.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    d79 d79Var = new d79(viewGroup.getContext(), (byte) 9);
                    viewGroup.addView(d79Var);
                    a7b a7bVar2 = new a7b(i, d79Var, min, min);
                    hashMap2.put(valueOf, a7bVar2);
                    a7bVar = a7bVar2;
                } else {
                    return null;
                }
            }
            a7bVar.a(view);
            return a7bVar;
        }
        return null;
    }

    public static a7b e(View view) {
        Activity X = cm.X(view.getContext());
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
        z6b z6bVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (a7b a7bVar : hashMap.values()) {
                if (!a7bVar.c && (z6bVar = a7bVar.f) != null) {
                    z6bVar.b = z;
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
            y6b y6bVar = this.m;
            cm.r(y6bVar);
            cm.g3(y6bVar, 30L);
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
            i26 i26Var = this.e;
            if (z) {
                Bitmap bitmap = i26Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                i26Var.setAlpha(f);
                i26Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
