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
public final class bza {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final j09 d;
    public final dx5 e;
    public aza f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final zya m = new zya(this, (byte) 0);

    public bza(int i, j09 j09Var, int i2, int i3) {
        double d = 1.0d / ((int) bm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = j09Var;
        dx5 dx5Var = new dx5((byte) 2, j09Var.getContext(), this);
        this.e = dx5Var;
        dx5Var.setSurfaceTextureListener(new gy5(this, (byte) 3));
        dx5Var.setOpaque(false);
        j09Var.addView(dx5Var);
    }

    public static bza d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            bza bzaVar = (bza) hashMap.get(Integer.valueOf(i));
            if (bzaVar == null) {
                int o = goa.o();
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
                    j09 j09Var = new j09(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(j09Var);
                    bza bzaVar2 = new bza(i, j09Var, min, min);
                    hashMap2.put(valueOf, bzaVar2);
                    bzaVar = bzaVar2;
                } else {
                    return null;
                }
            }
            bzaVar.a(view);
            return bzaVar;
        }
        return null;
    }

    public static bza e(View view) {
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
        aza azaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (bza bzaVar : hashMap.values()) {
                if (!bzaVar.c && (azaVar = bzaVar.f) != null) {
                    azaVar.b = z;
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
            zya zyaVar = this.m;
            bm.r(zyaVar);
            bm.g3(zyaVar, 30L);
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
            dx5 dx5Var = this.e;
            if (z) {
                Bitmap bitmap = dx5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                dx5Var.setAlpha(f);
                dx5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
