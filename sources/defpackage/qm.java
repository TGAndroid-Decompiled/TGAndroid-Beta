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
public class qm extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final vc w = new vc((byte) 2);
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
    public hm k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public qm(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        w();
        this.f = j;
        g(i2).b(j, new gm(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        if (hqa.o() == 0) {
            return 0;
        }
        return 2;
    }

    public static mm g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        mm mmVar = (mm) hashMap.get(Integer.valueOf(i));
        if (mmVar == null) {
            HashMap hashMap2 = s;
            Integer valueOf = Integer.valueOf(i);
            mm mmVar2 = new mm(i);
            hashMap2.put(valueOf, mmVar2);
            return mmVar2;
        }
        return mmVar;
    }

    public static qm l(int i, int i2, TLRPC.Document document) {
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
        qm qmVar = (qm) longSparseArray.get(document.id);
        if (qmVar == null) {
            long j = document.id;
            qm qmVar2 = new qm(i2, i, document);
            longSparseArray.put(j, qmVar2);
            return qmVar2;
        }
        return qmVar;
    }

    public static qm m(int i, long j, String str, int i2) {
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
        qm qmVar = (qm) longSparseArray.get(j);
        if (qmVar == null) {
            ?? drawable = new Drawable();
            drawable.l = 1.0f;
            drawable.n = null;
            drawable.o = null;
            drawable.h = i;
            drawable.g = i2;
            drawable.w();
            drawable.f = j;
            drawable.i = str;
            g(i).b(j, new gm(drawable, (byte) 1));
            longSparseArray.put(j, drawable);
            return drawable;
        }
        return qmVar;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        hm hmVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r != null && (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) != null) {
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    qm qmVar = (qm) longSparseArray.valueAt(i2);
                    if (qmVar != null && (hmVar = qmVar.k) != null) {
                        if (z) {
                            hmVar.v0 = true;
                            hmVar.u0 = true;
                            hmVar.L(1);
                            fn l = hmVar.l();
                            if (l != null) {
                                boolean z3 = hmVar.w0;
                                if (!l.o0) {
                                    l.u0 = z3;
                                }
                                l.start();
                            } else {
                                cd9 x2 = hmVar.x();
                                if (x2 != null) {
                                    x2.start();
                                }
                            }
                        } else {
                            hmVar.u0 = false;
                            hmVar.v0 = false;
                            hmVar.L(0);
                            hmVar.v0();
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
                    qm qmVar = (qm) longSparseArray.get(keyAt);
                    if (qmVar != null && qmVar.a) {
                        qmVar.i(true);
                    } else {
                        longSparseArray.remove(keyAt);
                    }
                }
            }
        }
    }

    public static void v() {
        t = nf6.e(16388);
        u = nf6.e(8200);
    }

    public final void a(ym ymVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(ymVar)) {
            this.c.add(ymVar);
        }
        t();
    }

    public final void b(View view) {
        if (!(view instanceof lba)) {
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
        if (!k() && !fc7.L4(this.e)) {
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
        hm hmVar = this.k;
        if (hmVar == null) {
            return;
        }
        hmVar.h0(getBounds());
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
        return bm.M(this.d);
    }

    @Override
    public int getIntrinsicWidth() {
        return bm.M(this.d);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm.i(boolean):void");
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
                ym ymVar = (ym) this.c.get(i2);
                if (ymVar != null) {
                    ymVar.invalidate();
                }
            }
        }
    }

    public final boolean k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm.k():boolean");
    }

    public final void n(ym ymVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(ymVar);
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
        hm hmVar = this.k;
        if (hmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            hmVar.s = j;
        }
    }

    public final void q(String str) {
        hm hmVar;
        int i = this.g;
        if ((i != 20 && i != 21) || TextUtils.isEmpty(str) || (hmVar = this.k) != null) {
            return;
        }
        if (hmVar == null) {
            hmVar = new hm(this, (byte) 0);
            this.k = hmVar;
            hmVar.d = this.h;
            hmVar.z1 = true;
            if (i == 12) {
                hmVar.y = true;
            }
        }
        this.j = true;
        hmVar.e0(sy3.g(str));
        this.k.B0 = true;
    }

    @Override
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        hm hmVar = this.k;
        if (hmVar != null) {
            hmVar.setAlpha(f);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q = colorFilter;
        if (this.k != null && this.e != null) {
            if (c()) {
                this.k.o1 = colorFilter;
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
                hm hmVar = this.k;
                if (z) {
                    hmVar.H();
                } else {
                    hmVar.J();
                }
                if (!this.a) {
                    vc vcVar = w;
                    bm.r(vcVar);
                    bm.h3(vcVar, 5000L);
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
            W = fc7.W(document, null, null);
        }
        return o40.l(sb, W, "}");
    }

    public final void u(hm hmVar) {
        int i = this.g;
        if (i != 7 && i != 9 && i != 10) {
            if (i != 11 && i != 18 && i != 14 && i != 6 && i != 5 && i != 22) {
                if (i == 17) {
                    hmVar.M(0);
                    return;
                }
                return;
            }
            hmVar.M(1);
            return;
        }
        hmVar.M(2);
    }

    public final void w() {
        int i = this.g;
        if (i != 0 && i != 26) {
            TextPaint[] textPaintArr = p0c.s2;
            if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
                this.d = (int) (((Math.abs(p0c.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / bm.p);
                return;
            } else if (textPaintArr != null && i == 8) {
                this.d = (int) (((Math.abs(p0c.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / bm.p);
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
        this.d = (int) (((Math.abs(p0c.i2.descent()) + Math.abs(p0c.i2.ascent())) * 1.15f) / bm.p);
    }

    public qm(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        w();
        v();
        i(false);
    }
}
