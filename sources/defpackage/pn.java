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
public class pn extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final wd w = new wd((byte) 2);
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
    public gn k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public pn(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        w();
        this.f = j;
        g(i2).b(j, new fn(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        if (pxa.o() == 0) {
            return 0;
        }
        return 2;
    }

    public static ln g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        ln lnVar = (ln) hashMap.get(Integer.valueOf(i));
        if (lnVar == null) {
            HashMap hashMap2 = s;
            Integer valueOf = Integer.valueOf(i);
            ln lnVar2 = new ln(i);
            hashMap2.put(valueOf, lnVar2);
            return lnVar2;
        }
        return lnVar;
    }

    public static pn l(int i, int i2, TLRPC.Document document) {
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
        pn pnVar = (pn) longSparseArray.get(document.id);
        if (pnVar == null) {
            long j = document.id;
            pn pnVar2 = new pn(i2, i, document);
            longSparseArray.put(j, pnVar2);
            return pnVar2;
        }
        return pnVar;
    }

    public static pn m(int i, long j, String str, int i2) {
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
        pn pnVar = (pn) longSparseArray.get(j);
        if (pnVar == null) {
            ?? drawable = new Drawable();
            drawable.l = 1.0f;
            drawable.n = null;
            drawable.o = null;
            drawable.h = i;
            drawable.g = i2;
            drawable.w();
            drawable.f = j;
            drawable.i = str;
            g(i).b(j, new fn(drawable, (byte) 1));
            longSparseArray.put(j, drawable);
            return drawable;
        }
        return pnVar;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        gn gnVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r != null && (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) != null) {
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    pn pnVar = (pn) longSparseArray.valueAt(i2);
                    if (pnVar != null && (gnVar = pnVar.k) != null) {
                        if (z) {
                            gnVar.y0 = true;
                            gnVar.x0 = true;
                            gnVar.L(1);
                            fo l = gnVar.l();
                            if (l != null) {
                                boolean z3 = gnVar.z0;
                                if (!l.r0) {
                                    l.x0 = z3;
                                }
                                l.start();
                            } else {
                                qj9 x2 = gnVar.x();
                                if (x2 != null) {
                                    x2.start();
                                }
                            }
                        } else {
                            gnVar.x0 = false;
                            gnVar.y0 = false;
                            gnVar.L(0);
                            gnVar.w0();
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
                    pn pnVar = (pn) longSparseArray.get(keyAt);
                    if (pnVar != null && pnVar.a) {
                        pnVar.i(true);
                    } else {
                        longSparseArray.remove(keyAt);
                    }
                }
            }
        }
    }

    public static void v() {
        t = il6.e(16388);
        u = il6.e(8200);
    }

    public final void a(xn xnVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(xnVar)) {
            this.c.add(xnVar);
        }
        t();
    }

    public final void b(View view) {
        if (!(view instanceof sia)) {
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
        if (!k() && !vh7.N4(this.e)) {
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
        gn gnVar = this.k;
        if (gnVar == null) {
            return;
        }
        gnVar.i0(getBounds());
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
        return an.M(this.d);
    }

    @Override
    public int getIntrinsicWidth() {
        return an.M(this.d);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn.i(boolean):void");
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
                xn xnVar = (xn) this.c.get(i2);
                if (xnVar != null) {
                    xnVar.invalidate();
                }
            }
        }
    }

    public final boolean k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn.k():boolean");
    }

    public final void n(xn xnVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(xnVar);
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
        gn gnVar = this.k;
        if (gnVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            gnVar.s = j;
        }
    }

    public final void q(String str) {
        gn gnVar;
        int i = this.g;
        if ((i != 20 && i != 21) || TextUtils.isEmpty(str) || (gnVar = this.k) != null) {
            return;
        }
        if (gnVar == null) {
            gnVar = new gn(this, (byte) 0);
            this.k = gnVar;
            gnVar.d = this.h;
            gnVar.C1 = true;
            if (i == 12) {
                gnVar.y = true;
            }
        }
        this.j = true;
        gnVar.f0(p24.g(str));
        this.k.E0 = true;
    }

    @Override
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        gn gnVar = this.k;
        if (gnVar != null) {
            gnVar.setAlpha(f);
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
                gn gnVar = this.k;
                if (z) {
                    gnVar.H();
                } else {
                    gnVar.J();
                }
                if (!this.a) {
                    wd wdVar = w;
                    an.r(wdVar);
                    an.i3(wdVar, 5000L);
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
            W = vh7.W(document, null, null);
        }
        return w50.k(sb, W, "}");
    }

    public final void u(gn gnVar) {
        int i = this.g;
        if (i != 7 && i != 9 && i != 10) {
            if (i != 11 && i != 18 && i != 14 && i != 6 && i != 5 && i != 22) {
                if (i == 17) {
                    gnVar.M(0);
                    return;
                }
                return;
            }
            gnVar.M(1);
            return;
        }
        gnVar.M(2);
    }

    public final void w() {
        int i = this.g;
        if (i != 0 && i != 26) {
            TextPaint[] textPaintArr = ord.s2;
            if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
                this.d = (int) (((Math.abs(ord.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / an.p);
                return;
            } else if (textPaintArr != null && i == 8) {
                this.d = (int) (((Math.abs(ord.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / an.p);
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
        this.d = (int) (((Math.abs(ord.i2.descent()) + Math.abs(ord.i2.ascent())) * 1.15f) / an.p);
    }

    public pn(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        w();
        v();
        i(false);
    }
}
