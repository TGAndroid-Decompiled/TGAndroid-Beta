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
public final class hsa {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final xt8 d;
    public final ps5 e;
    public gsa f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final fsa m = new fsa(this, (byte) 0);

    public hsa(int i, xt8 xt8Var, int i2, int i3) {
        double d = 1.0d / ((int) hm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = xt8Var;
        ps5 ps5Var = new ps5((byte) 2, xt8Var.getContext(), this);
        this.e = ps5Var;
        ps5Var.setSurfaceTextureListener(new rt5(this, (byte) 3));
        ps5Var.setOpaque(false);
        xt8Var.addView(ps5Var);
    }

    public static hsa d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            hsa hsaVar = (hsa) hashMap.get(Integer.valueOf(i));
            if (hsaVar == null) {
                int o = rha.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = hm.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = hm.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = hm.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    xt8 xt8Var = new xt8(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(xt8Var);
                    hsa hsaVar2 = new hsa(i, xt8Var, min, min);
                    hashMap2.put(valueOf, hsaVar2);
                    hsaVar = hsaVar2;
                } else {
                    return null;
                }
            }
            hsaVar.a(view);
            return hsaVar;
        }
        return null;
    }

    public static hsa e(View view) {
        Activity W = hm.W(view.getContext());
        ViewGroup viewGroup = null;
        if (W != null) {
            View rootView = W.findViewById(16908290).getRootView();
            if (rootView instanceof ViewGroup) {
                viewGroup = (ViewGroup) rootView;
            }
        }
        return d(0, view, viewGroup);
    }

    public static void f(boolean z) {
        gsa gsaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (hsa hsaVar : hashMap.values()) {
                if (!hsaVar.c && (gsaVar = hsaVar.f) != null) {
                    gsaVar.b = z;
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
            fsa fsaVar = this.m;
            hm.r(fsaVar);
            hm.d3(fsaVar, 30L);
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
            ps5 ps5Var = this.e;
            if (z) {
                Bitmap bitmap = ps5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                ps5Var.setAlpha(f);
                ps5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}
