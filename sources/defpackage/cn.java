package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public class cn extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final sd w = new sd((byte) 2);
    public static HashMap x;
    public boolean a;
    public ArrayList b;
    public ArrayList c;
    public int d;
    public TLRPC.Document e;
    public long f;
    public int g;
    public int h;
    public String i;
    public boolean j;
    public tm k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public cn(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        w();
        this.f = j;
        g(i2).b(j, new sm(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        if (fna.o() == 0) {
            return 0;
        }
        return 2;
    }

    public static ym g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        ym ymVar = (ym) hashMap.get(Integer.valueOf(i));
        if (ymVar == null) {
            HashMap hashMap2 = s;
            Integer valueOf = Integer.valueOf(i);
            ym ymVar2 = new ym(i);
            hashMap2.put(valueOf, ymVar2);
            return ymVar2;
        }
        return ymVar;
    }

    public static cn l(int i, int i2, TLRPC.Document document) {
        if (r == null) {
            r = new SparseArray();
        }
        int hash = Objects.hash(Integer.valueOf(i), Integer.valueOf(i2));
        LongSparseArray longSparseArray = (LongSparseArray) r.get(hash);
        if (longSparseArray == null) {
            SparseArray sparseArray = r;
            LongSparseArray longSparseArray2 = new LongSparseArray();
            sparseArray.put(hash, longSparseArray2);
            longSparseArray = longSparseArray2;
        }
        cn cnVar = (cn) longSparseArray.get(document.id);
        if (cnVar == null) {
            long j = document.id;
            cn cnVar2 = new cn(i2, i, document);
            longSparseArray.put(j, cnVar2);
            return cnVar2;
        }
        return cnVar;
    }

    public static cn m(int i, long j, String str, int i2) {
        if (r == null) {
            r = new SparseArray();
        }
        int hash = Objects.hash(Integer.valueOf(i), Integer.valueOf(i2));
        LongSparseArray longSparseArray = (LongSparseArray) r.get(hash);
        if (longSparseArray == null) {
            SparseArray sparseArray = r;
            LongSparseArray longSparseArray2 = new LongSparseArray();
            sparseArray.put(hash, longSparseArray2);
            longSparseArray = longSparseArray2;
        }
        cn cnVar = (cn) longSparseArray.get(j);
        if (cnVar == null) {
            ?? drawable = new Drawable();
            drawable.l = 1.0f;
            drawable.n = null;
            drawable.o = null;
            drawable.h = i;
            drawable.g = i2;
            drawable.w();
            drawable.f = j;
            drawable.i = str;
            g(i).b(j, new sm(drawable, (byte) 1));
            longSparseArray.put(j, drawable);
            return drawable;
        }
        return cnVar;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        tm tmVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r != null && (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) != null) {
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    cn cnVar = (cn) longSparseArray.valueAt(i2);
                    if (cnVar != null && (tmVar = cnVar.k) != null) {
                        if (z) {
                            tmVar.y0 = true;
                            tmVar.x0 = true;
                            tmVar.L(1);
                            rn l = tmVar.l();
                            if (l != null) {
                                boolean z3 = tmVar.z0;
                                if (!l.r0) {
                                    l.x0 = z3;
                                }
                                l.start();
                            } else {
                                pa9 x2 = tmVar.x();
                                if (x2 != null) {
                                    x2.start();
                                }
                            }
                        } else {
                            tmVar.x0 = false;
                            tmVar.y0 = false;
                            tmVar.L(0);
                            tmVar.v0();
                        }
                    }
                }
            }
        }
    }

    public static void s() {
        if (r != null) {
            v();
            for (int i = 0; i < r.size(); i++) {
                LongSparseArray longSparseArray = (LongSparseArray) r.valueAt(i);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    long keyAt = longSparseArray.keyAt(i2);
                    cn cnVar = (cn) longSparseArray.get(keyAt);
                    if (cnVar != null && cnVar.a) {
                        cnVar.i(true);
                    } else {
                        longSparseArray.remove(keyAt);
                    }
                }
            }
        }
    }

    public static void v() {
        t = crh.e(16388);
        u = crh.e(8200);
    }

    public final void a(kn knVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(knVar)) {
            this.c.add(knVar);
        }
        t();
    }

    public final void b(View view) {
        if (!(view instanceof y8a)) {
            this.m = false;
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList(10);
                this.b = arrayList;
            }
            if (!arrayList.contains(view)) {
                this.b.add(view);
            }
            t();
            return;
        }
        throw new RuntimeException();
    }

    public final boolean c() {
        boolean z = true;
        if (this.g == 19) {
            return true;
        }
        Boolean bool = this.n;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.e == null) {
            return false;
        }
        if (!k() && !xa7.O4(this.e)) {
            z = false;
        }
        this.n = Boolean.valueOf(z);
        return z;
    }

    public final void d() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        this.m = false;
        t();
    }

    @Override
    public final void draw(Canvas canvas) {
        tm tmVar = this.k;
        if (tmVar == null) {
            return;
        }
        tmVar.h0(getBounds());
        this.k.setAlpha(this.l);
        this.k.g(canvas);
    }

    @Override
    public final int getAlpha() {
        return (int) (this.l * 255.0f);
    }

    @Override
    public final ColorFilter getColorFilter() {
        return this.q;
    }

    @Override
    public int getIntrinsicHeight() {
        return nm.M(this.d);
    }

    @Override
    public int getIntrinsicWidth() {
        return nm.M(this.d);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final long h() {
        TLRPC.Document document = this.e;
        if (document != null) {
            return document.id;
        }
        return this.f;
    }

    public final void i(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn.i(boolean):void");
    }

    public final void j() {
        if (this.b != null) {
            for (int i = 0; i < this.b.size(); i++) {
                View view = (View) this.b.get(i);
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (this.c != null) {
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                kn knVar = (kn) this.c.get(i2);
                if (knVar != null) {
                    knVar.invalidate();
                }
            }
        }
    }

    public final boolean k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn.k():boolean");
    }

    public final void n(kn knVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(knVar);
        }
        this.m = false;
        t();
    }

    public final void o(View view) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        this.m = false;
        t();
    }

    public final void p(long j) {
        tm tmVar = this.k;
        if (tmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            tmVar.s = j;
        }
    }

    public final void q(String str) {
        tm tmVar;
        int i = this.g;
        if ((i != 20 && i != 21) || TextUtils.isEmpty(str) || (tmVar = this.k) != null) {
            return;
        }
        if (tmVar == null) {
            tmVar = new tm(this, (byte) 0);
            this.k = tmVar;
            tmVar.d = this.h;
            tmVar.C1 = true;
            if (i == 12) {
                tmVar.y = true;
            }
        }
        this.j = true;
        tmVar.e0(nz3.g(str));
        this.k.E0 = true;
    }

    @Override
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        tm tmVar = this.k;
        if (tmVar != null) {
            tmVar.setAlpha(f);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q = colorFilter;
        if (this.k != null && this.e != null) {
            if (c()) {
                this.k.r1 = colorFilter;
                return;
            }
            return;
        }
        this.p = colorFilter;
    }

    public final void t() {
        ArrayList arrayList;
        boolean z;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            if ((arrayList2 != null && arrayList2.size() > 0) || (((arrayList = this.c) != null && arrayList.size() > 0) || this.m)) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.a) {
                this.a = z;
                tm tmVar = this.k;
                if (z) {
                    tmVar.H();
                } else {
                    tmVar.J();
                }
                if (!this.a) {
                    sd sdVar = w;
                    nm.r(sdVar);
                    nm.i3(sdVar, 5000L);
                }
            }
        }
    }

    public final String toString() {
        String W;
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        if (document == null) {
            W = "null";
        } else {
            W = xa7.W(document, null, null);
        }
        return h50.k(sb, W, "}");
    }

    public final void u(tm tmVar) {
        int i = this.g;
        if (i != 7 && i != 9 && i != 10) {
            if (i != 11 && i != 18 && i != 14 && i != 6 && i != 5 && i != 22) {
                if (i == 17) {
                    tmVar.M(0);
                    return;
                }
                return;
            }
            tmVar.M(1);
            return;
        }
        tmVar.M(2);
    }

    public final void w() {
        int i = this.g;
        if (i != 0 && i != 26) {
            TextPaint[] textPaintArr = aje.s2;
            if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
                this.d = (int) (((Math.abs(aje.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / nm.p);
                return;
            } else if (textPaintArr != null && i == 8) {
                this.d = (int) (((Math.abs(aje.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / nm.p);
                return;
            } else if (i != 14 && i != 15 && i != 17) {
                if (i != 11 && i != 22) {
                    if (i == 27) {
                        this.d = 50;
                        return;
                    } else if (i == 24) {
                        this.d = 140;
                        return;
                    } else if (i == 23) {
                        this.d = 14;
                        return;
                    } else if (i == 21) {
                        this.d = 90;
                        return;
                    } else {
                        this.d = 34;
                        return;
                    }
                }
                this.d = 56;
                return;
            } else {
                this.d = 100;
                return;
            }
        }
        this.d = (int) (((Math.abs(aje.i2.descent()) + Math.abs(aje.i2.ascent())) * 1.15f) / nm.p);
    }

    public cn(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        w();
        v();
        i(false);
    }
}
