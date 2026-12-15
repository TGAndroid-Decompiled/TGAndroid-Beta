package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.ui.ActionBar.e;
public final class s9d implements b69, xw4, rv7, yob, nk9 {
    public static volatile s9d e;
    public static final k68 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public s9d(Typeface typeface, rm7 rm7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = rm7Var;
        this.c = new tm7(1024);
        int a = rm7Var.a(6);
        if (a != 0) {
            int i6 = a + rm7Var.a;
            i = rm7Var.b.getInt(rm7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = rm7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + rm7Var.a;
            i2 = rm7Var.b.getInt(rm7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            r04 r04Var = new r04(this, i8);
            qm7 b = r04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            qm7 b2 = r04Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i9 = a4 + b2.a;
                i4 = b2.b.getInt(b2.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            if (i4 > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                tm7 tm7Var = (tm7) this.c;
                qm7 b3 = r04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                tm7Var.a(r04Var, 0, i5 - 1);
            } else {
                ji6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        eq7 eq7Var = (eq7) this.c;
        if (((qv7) this.b) == null) {
            return;
        }
        s9d s9dVar = (s9d) this.d;
        if (s9dVar != null) {
            s9dVar.a();
            this.d = null;
        }
        int i = eq7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            uv7 uv7Var = (uv7) this.a;
            qv7 qv7Var = (qv7) this.b;
            if (i2 >= 0 && i2 < eq7Var.b) {
                uv7Var.n(qv7Var, eq7Var.a[i2]);
            } else {
                ji6.h(eq7Var.b - 1, ss9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        eq7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final s9d b(int i) {
        if (((qv7) this.b) == null) {
            return this;
        }
        eq7 eq7Var = (eq7) this.c;
        int i2 = eq7Var.b + 1;
        int[] iArr = eq7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            eq7Var.a = iArr;
        }
        int i3 = eq7Var.b;
        iArr[i3] = i;
        eq7Var.b = i3 + 1;
        ((uv7) this.a).a((qv7) this.b, i);
        return this;
    }

    public final s9d c(int i) {
        if (((qv7) this.b) == null) {
            return this;
        }
        s9d s9dVar = (s9d) this.d;
        if (s9dVar == null) {
            s9dVar = new s9d(uv7.e(), (qv7) this.b);
            this.d = s9dVar;
        }
        s9dVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        bm.g3(new ik9((e) this.a, (Context) this.b, (cyb) this.c, (wy9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, bm.M(14.66f));
        RectF rectF = bm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, bm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (ki6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - bm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            li3 li3Var = (li3) arrayList.get(i2);
            M = ft8.C(4.0f, li3Var.g, M);
            if (M < 0) {
                break;
            }
            if (ki6.a0) {
                canvas.translate(-li3Var.g, 0.0f);
                li3Var.a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                li3Var.a(canvas);
                canvas.translate(bm.M(4.0f) + li3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            li3 li3Var2 = (li3) this.d;
            if (li3Var2 == null || li3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                xub xubVar = new xub(ss9.j(size, "+"), 10.0f, bm.o());
                xubVar.q((ki3) this.a);
                obj.c = xubVar;
                int M2 = bm.M(9.32f);
                xub xubVar2 = obj.c;
                obj.g = M2 + ((int) xubVar2.c);
                xubVar2.h();
                int i3 = gyb.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = gyb.v0(null, i3, false);
                this.d = obj;
                li3Var2 = obj;
            }
            if (ki6.a0) {
                canvas.translate(-li3Var2.g, 0.0f);
                ((li3) this.d).a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                li3Var2.a(canvas);
                canvas.translate(bm.M(4.0f) + ((li3) this.d).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final void f(r9d r9dVar) {
        if (((r9d) this.b) != r9dVar) {
            return;
        }
        p9d p9dVar = (p9d) this.c;
        if (p9dVar != null) {
            bm.r(p9dVar);
            this.c = null;
        }
        p9d p9dVar2 = (p9d) this.d;
        if (p9dVar2 != null) {
            bm.r(p9dVar2);
            this.d = null;
        }
        synchronized (w9d.y) {
            w9d w9dVar = w9d.A;
            if (w9dVar != null) {
                w9dVar.q();
                w9d.A = null;
            }
        }
        this.b = null;
        r9dVar.c.run(-1L);
        r();
    }

    @Override
    public final void g() {
        bm.g3(new gk9((e) this.a, (wy9) this.d, (byte) 3), 200L);
    }

    @Override
    public final Object mo22get() {
        return new gn4((jm4) ((ax5) this.a).a, (kka) ((b69) this.b).mo22get(), (d03) ((ax5) this.c).a, (ika) ((b69) this.d).mo22get());
    }

    public final wpb h(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wpb wpbVar = (wpb) arrayList.get(i);
            if (wpbVar != null && wpbVar.b == i9Var) {
                return wpbVar;
            }
        }
        wpb wpbVar2 = new wpb((Context) this.b, i9Var);
        arrayList.add(wpbVar2);
        return wpbVar2;
    }

    public final boolean i() {
        return ((ArrayList) this.c).isEmpty();
    }

    @Override
    public final oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    @Override
    public final void k() {
        e eVar = (e) this.a;
        eVar.showDialog(new ut8(eVar, 3, true));
    }

    @Override
    public final void l(Throwable th) {
        ((z57) this.d).c.remove((d37) this.a);
        caf.a((sq5) this.c);
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, xob xobVar, ew2 ew2Var) {
        h73 h73Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        xf8 xf8Var = (xf8) this.c;
        int[] iArr = xf8Var.b;
        v68 v68Var = xf8Var.a;
        v68 v68Var2 = (v68) this.b;
        v68 v68Var3 = (v68) this.a;
        v68Var3.L(i + i2, bArr);
        v68Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (smc.R(v68Var3, v68Var2, inflater)) {
            v68Var3.L(v68Var2.c, v68Var2.a);
        }
        int i8 = 0;
        xf8Var.d = 0;
        xf8Var.e = 0;
        xf8Var.f = 0;
        xf8Var.g = 0;
        xf8Var.h = 0;
        xf8Var.i = 0;
        v68Var.K(0);
        xf8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (v68Var3.a() >= 3) {
            int i9 = v68Var3.c;
            int A2 = v68Var3.A();
            int H = v68Var3.H();
            int i10 = v68Var3.b + H;
            if (i10 > i9) {
                v68Var3.N(i9);
                i3 = i8;
                h73Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                v68Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = v68Var3.A();
                                    char c2 = c;
                                    double A4 = v68Var3.A();
                                    double A5 = v68Var3.A() - 128;
                                    double A6 = v68Var3.A() - 128;
                                    iArr[A3] = (v68Var3.A() << 24) | (smc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (smc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | smc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    xf8Var = xf8Var;
                                }
                                xf8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                v68Var3.O(3);
                                if ((v68Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = v68Var3.D()) >= 4) {
                                        xf8Var.h = v68Var3.H();
                                        xf8Var.i = v68Var3.H();
                                        v68Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = v68Var.b;
                                int i15 = v68Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    v68Var3.k(i14, min, v68Var.a);
                                    v68Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                xf8Var.d = v68Var3.H();
                                xf8Var.e = v68Var3.H();
                                v68Var3.O(11);
                                xf8Var.f = v68Var3.H();
                                xf8Var.g = v68Var3.H();
                                break;
                            }
                            break;
                    }
                    h73Var = null;
                    i3 = 0;
                } else {
                    if (xf8Var.d != 0 && xf8Var.e != 0 && xf8Var.h != 0 && xf8Var.i != 0 && (i4 = v68Var.c) != 0 && v68Var.b == i4 && xf8Var.c) {
                        v68Var.N(0);
                        int i16 = xf8Var.h * xf8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = v68Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = v68Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | v68Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[v68Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, xf8Var.h, xf8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = xf8Var.d;
                        float f3 = xf8Var.e;
                        h73Var = new h73(null, null, null, createBitmap, xf8Var.g / f3, 0, 0, xf8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, xf8Var.h / f2, xf8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        h73Var = null;
                    }
                    i3 = 0;
                    xf8Var.d = 0;
                    xf8Var.e = 0;
                    xf8Var.f = 0;
                    xf8Var.g = 0;
                    xf8Var.h = 0;
                    xf8Var.i = 0;
                    v68Var.K(0);
                    xf8Var.c = false;
                }
                v68Var3.N(i10);
            }
            if (h73Var != null) {
                arrayList.add(h73Var);
            }
            i8 = i3;
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean n(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(h(i9Var), new v87((Context) this.b, (bqb) menuItem));
    }

    public final boolean o(i9 i9Var, n87 n87Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        wpb h = h(i9Var);
        ova ovaVar = (ova) this.d;
        Menu menu = (Menu) ovaVar.get(n87Var);
        if (menu == null) {
            menu = new l97((Context) this.b, n87Var);
            ovaVar.put(n87Var, menu);
        }
        return callback.onCreateActionMode(h, menu);
    }

    @Override
    public final void onSuccess(Object obj) {
        b37 b37Var = (b37) obj;
        sq5 sq5Var = (sq5) this.c;
        g47 g47Var = (g47) this.b;
        z57 z57Var = (z57) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = z57Var.c;
        y37 y37Var = z57Var.b;
        d37 d37Var = (d37) this.a;
        copyOnWriteArraySet.remove(d37Var);
        boolean z = false;
        try {
            if (!g47Var.i()) {
                s57 s57Var = (s57) d37Var.e;
                s57Var.getClass();
                IBinder asBinder = s57Var.a.asBinder();
                b37Var.getClass();
                if (y37Var.X(d37Var)) {
                    nqd.f("MediaSessionStub", "Controller " + d37Var + " has sent connection request multiple times");
                }
                y37Var.d(asBinder, d37Var, b37Var.a, b37Var.b);
                e01 Q = y37Var.Q(d37Var);
                if (Q == null) {
                    nqd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    g47Var.t();
                    lp8 lp8Var = g47Var.t;
                    hp8 hp8Var = g47Var.s;
                    g47Var.t();
                    wo8 wo8Var = b37Var.b;
                    hp8 a0 = z57Var.a0(z57Var.b0(hp8Var));
                    if (y37Var.X(d37Var)) {
                        l2c l2cVar = a0.j;
                        pcc pccVar = a0.F;
                        y37Var.y0();
                        kv2 kv2Var = (kv2) ((pt) y37Var.c).get(d37Var);
                        if (kv2Var != null) {
                            kv2Var.h = l2cVar;
                            kv2Var.i = pccVar;
                        }
                    }
                    MediaSession.Token token = ((n37) g47Var.h.p.b).c.b;
                    g47Var.t();
                    bv5 bv5Var = b37Var.c;
                    if (bv5Var == null) {
                        g47Var.t();
                        bv5Var = g47Var.y;
                    }
                    bv5 bv5Var2 = b37Var.d;
                    if (bv5Var2 == null) {
                        g47Var.t();
                        bv5Var2 = g47Var.z;
                    }
                    g47Var.t();
                    bv5 bv5Var3 = bv5Var;
                    li9 li9Var = g47Var.r;
                    bv5 bv5Var4 = bv5Var2;
                    qia qiaVar = b37Var.a;
                    wo8 q = lp8Var.q();
                    Bundle bundle = new Bundle(g47Var.j.a.d);
                    Bundle bundle2 = b37Var.e;
                    if (bundle2 == null) {
                        g47Var.t();
                        bundle2 = g47Var.A;
                    }
                    nv2 nv2Var = new nv2(z57Var, bv5Var3, bv5Var4, li9Var, qiaVar, wo8Var, q, bundle, bundle2, a0, token);
                    if (!g47Var.i()) {
                        try {
                            ((rq5) sq5Var).a(Q.d(), nv2Var.a(d37Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!g47Var.x || !g47.j(d37Var)) {
                                g47Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        caf.a(sq5Var);
                        return;
                    }
                }
            }
            caf.a(sq5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                caf.a(sq5Var);
            }
            throw th;
        }
    }

    @Override
    public final int p() {
        return 2;
    }

    public final is3 q(String str) {
        if (str != null) {
            ms3 ms3Var = new ms3((ArrayList) this.a, (gw5) this.c, (ArrayList) this.b);
            int i = 0;
            while (true) {
                int length = str.length();
                int i2 = i;
                while (true) {
                    if (i2 < length) {
                        char charAt = str.charAt(i2);
                        if (charAt == '\n' || charAt == '\r') {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 == -1) {
                    break;
                }
                ms3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                ms3Var.i(str.substring(i));
            }
            ms3Var.f(ms3Var.n);
            fw5 v1 = ms3Var.j.v1(new yt4(ms3Var.k, ms3Var.m, (byte) 4));
            for (y1 y1Var : ms3Var.o) {
                y1Var.g(v1);
            }
            is3 is3Var = (is3) ms3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return is3Var;
            }
            throw g37.l(it);
        }
        bbd.f("input must not be null");
        return null;
    }

    public final void r() {
        boolean z;
        if (((r9d) this.b) == null) {
            r9d r9dVar = (r9d) ((ArrayDeque) this.a).pollFirst();
            this.b = r9dVar;
            if (r9dVar != null) {
                int i = 0;
                p9d p9dVar = new p9d(this, r9dVar, (byte) 0);
                this.c = p9dVar;
                bm.g3(p9dVar, 10000L);
                r69 r69Var = r9dVar.b;
                String str = r69Var.b;
                String str2 = r69Var.f;
                q9d q9dVar = new q9d(this, r9dVar);
                en9 k = w9d.k(str);
                byte[] f2 = w9d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = iad.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        cg4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (w9d.y) {
                            w9d w9dVar = w9d.A;
                            if (w9dVar != null) {
                                w9dVar.q();
                                w9d.A = null;
                            }
                            try {
                                w9d w9dVar2 = new w9d(k, str2, f2);
                                w9d.A = w9dVar2;
                                w9dVar2.x = q9dVar;
                                ts tsVar = ts.f;
                                if (tsVar != null) {
                                    tsVar.d.add(w9dVar2);
                                }
                                w9dVar2.j.execute(new t9d(w9dVar2, (byte) 1));
                                bm.f3(new t9d(w9dVar2, (byte) 2));
                                i = w9d.A.i.getLocalPort();
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                                w9d w9dVar3 = w9d.A;
                                if (w9dVar3 != null) {
                                    w9dVar3.q();
                                    w9d.A = null;
                                }
                            }
                        }
                    }
                }
                r9dVar.d = i;
                if (i == 0) {
                    f(r9dVar);
                }
            }
        }
    }

    public final synchronized void s(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch != null && ((ArrayList) this.b) != null) {
            if (((Exception) this.d) == null) {
                this.d = exc;
            }
            countDownLatch.countDown();
        } else {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
    }

    public final synchronized void t(rxa rxaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    rxa rxaVar2 = (rxa) obj;
                    if (rxaVar2 != rxaVar) {
                        rxaVar2.a(new InterruptedException());
                        rxaVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            ((CountDownLatch) this.a).countDown();
        } else {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
    }

    @Override
    public final void reset() {
    }

    public s9d(byte b) {
        switch (b) {
            case 12:
                this.a = new v68();
                this.b = new v68();
                this.c = new xf8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public s9d(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public s9d(uv7 uv7Var, qv7 qv7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = uv7Var;
        this.b = qv7Var;
    }
}
