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
public class em extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final sc w = new sc((byte) 2);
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
    public vl k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public em(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        x();
        this.f = j;
        g(i2).b(j, new ul(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        if (tla.o() == 0) {
            return 0;
        }
        return 2;
    }

    public static am g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        am amVar = (am) hashMap.get(Integer.valueOf(i));
        if (amVar == null) {
            HashMap hashMap2 = s;
            Integer valueOf = Integer.valueOf(i);
            am amVar2 = new am(i);
            hashMap2.put(valueOf, amVar2);
            return amVar2;
        }
        return amVar;
    }

    public static em l(int i, int i2, TLRPC.Document document) {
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
        em emVar = (em) longSparseArray.get(document.id);
        if (emVar == null) {
            long j = document.id;
            em emVar2 = new em(i2, i, document);
            longSparseArray.put(j, emVar2);
            return emVar2;
        }
        return emVar;
    }

    public static em m(int i, long j, String str, int i2) {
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
        em emVar = (em) longSparseArray.get(j);
        if (emVar == null) {
            ?? drawable = new Drawable();
            drawable.l = 1.0f;
            drawable.n = null;
            drawable.o = null;
            drawable.h = i;
            drawable.g = i2;
            drawable.x();
            drawable.f = j;
            drawable.i = str;
            g(i).b(j, new ul(drawable, (byte) 1));
            longSparseArray.put(j, drawable);
            return drawable;
        }
        return emVar;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        vl vlVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r != null && (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) != null) {
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    em emVar = (em) longSparseArray.valueAt(i2);
                    if (emVar != null && (vlVar = emVar.k) != null) {
                        if (z) {
                            vlVar.v0 = true;
                            vlVar.u0 = true;
                            vlVar.M(1);
                            tm m = vlVar.m();
                            if (m != null) {
                                boolean z3 = vlVar.w0;
                                if (!m.o0) {
                                    m.w0 = z3;
                                }
                                m.start();
                            } else {
                                u89 y = vlVar.y();
                                if (y != null) {
                                    y.start();
                                }
                            }
                        } else {
                            vlVar.u0 = false;
                            vlVar.v0 = false;
                            vlVar.M(0);
                            vlVar.x0();
                        }
                    }
                }
            }
        }
    }

    public static void t() {
        if (r != null) {
            w();
            for (int i = 0; i < r.size(); i++) {
                LongSparseArray longSparseArray = (LongSparseArray) r.valueAt(i);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    long keyAt = longSparseArray.keyAt(i2);
                    em emVar = (em) longSparseArray.get(keyAt);
                    if (emVar != null && emVar.a) {
                        emVar.i(true);
                    } else {
                        longSparseArray.remove(keyAt);
                    }
                }
            }
        }
    }

    public static void w() {
        t = rc6.e(16388);
        u = rc6.e(8200);
    }

    public final void a(mm mmVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(mmVar)) {
            this.c.add(mmVar);
        }
        u();
    }

    public final void b(View view) {
        if (!(view instanceof i7a)) {
            this.m = false;
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList(10);
                this.b = arrayList;
            }
            if (!arrayList.contains(view)) {
                this.b.add(view);
            }
            u();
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
        if (!k() && !e97.C4(this.e)) {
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
        u();
    }

    @Override
    public final void draw(Canvas canvas) {
        vl vlVar = this.k;
        if (vlVar == null) {
            return;
        }
        vlVar.j0(getBounds());
        this.k.setAlpha(this.l);
        this.k.h(canvas, null);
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
        return pl.M(this.d);
    }

    @Override
    public int getIntrinsicWidth() {
        return pl.M(this.d);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em.i(boolean):void");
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
                mm mmVar = (mm) this.c.get(i2);
                if (mmVar != null) {
                    mmVar.invalidate();
                }
            }
        }
    }

    public final boolean k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em.k():boolean");
    }

    public final void n(mm mmVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(mmVar);
        }
        this.m = false;
        u();
    }

    public final void o(View view) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        this.m = false;
        u();
    }

    public final void p(long j) {
        vl vlVar = this.k;
        if (vlVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            vlVar.s = j;
        }
    }

    public final void q(String str) {
        vl vlVar;
        int i = this.g;
        if ((i != 20 && i != 21) || TextUtils.isEmpty(str) || (vlVar = this.k) != null) {
            return;
        }
        if (vlVar == null) {
            vlVar = new vl(this, (byte) 0);
            this.k = vlVar;
            vlVar.d = this.h;
            vlVar.A1 = true;
            if (i == 12) {
                vlVar.y = true;
            }
        }
        this.j = true;
        vlVar.g0(ux3.g(str));
        this.k.B0 = true;
    }

    public final void s(long j) {
        vl vlVar = this.k;
        if (vlVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            if (vlVar.y() != null) {
                this.k.y().R(j);
            }
            if (this.k.m() != null) {
                this.k.m().D(j);
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        vl vlVar = this.k;
        if (vlVar != null) {
            vlVar.setAlpha(f);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q = colorFilter;
        if (this.k != null && this.e != null) {
            if (c()) {
                this.k.p1 = colorFilter;
                return;
            }
            return;
        }
        this.p = colorFilter;
    }

    public final String toString() {
        String V;
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        if (document == null) {
            V = "null";
        } else {
            V = e97.V(document, null, null);
        }
        return a10.k(sb, V, "}");
    }

    public final void u() {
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
                vl vlVar = this.k;
                if (z) {
                    vlVar.I();
                } else {
                    vlVar.K();
                }
                if (!this.a) {
                    sc scVar = w;
                    pl.r(scVar);
                    pl.f3(scVar, 5000L);
                }
            }
        }
    }

    public final void v(vl vlVar) {
        int i = this.g;
        if (i != 7 && i != 9 && i != 10) {
            if (i != 11 && i != 18 && i != 14 && i != 6 && i != 5 && i != 22) {
                if (i == 17) {
                    vlVar.N(0);
                    return;
                }
                return;
            }
            vlVar.N(1);
            return;
        }
        vlVar.N(2);
    }

    public final void x() {
        int i = this.g;
        if (i != 0 && i != 26) {
            TextPaint[] textPaintArr = lvb.y2;
            if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
                this.d = (int) (((Math.abs(lvb.y2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / pl.p);
                return;
            } else if (textPaintArr != null && i == 8) {
                this.d = (int) (((Math.abs(lvb.y2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / pl.p);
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
        this.d = (int) (((Math.abs(lvb.o2.descent()) + Math.abs(lvb.o2.ascent())) * 1.15f) / pl.p);
    }

    public em(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        x();
        w();
        i(false);
    }
}
