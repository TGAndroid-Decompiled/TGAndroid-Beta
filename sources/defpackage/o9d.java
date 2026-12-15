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
public final class o9d implements y59, uw4, ov7, tob, kk9 {
    public static volatile o9d e;
    public static final h68 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public o9d(Typeface typeface, om7 om7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = om7Var;
        this.c = new qm7(1024);
        int a = om7Var.a(6);
        if (a != 0) {
            int i6 = a + om7Var.a;
            i = om7Var.b.getInt(om7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = om7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + om7Var.a;
            i2 = om7Var.b.getInt(om7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            q04 q04Var = new q04(this, i8);
            nm7 b = q04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            nm7 b2 = q04Var.b();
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
                qm7 qm7Var = (qm7) this.c;
                nm7 b3 = q04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                qm7Var.a(q04Var, 0, i5 - 1);
            } else {
                gi6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        bq7 bq7Var = (bq7) this.c;
        if (((nv7) this.b) == null) {
            return;
        }
        o9d o9dVar = (o9d) this.d;
        if (o9dVar != null) {
            o9dVar.a();
            this.d = null;
        }
        int i = bq7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            rv7 rv7Var = (rv7) this.a;
            nv7 nv7Var = (nv7) this.b;
            if (i2 >= 0 && i2 < bq7Var.b) {
                rv7Var.n(nv7Var, bq7Var.a[i2]);
            } else {
                gi6.h(bq7Var.b - 1, ps9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        bq7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final o9d b(int i) {
        if (((nv7) this.b) == null) {
            return this;
        }
        bq7 bq7Var = (bq7) this.c;
        int i2 = bq7Var.b + 1;
        int[] iArr = bq7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            bq7Var.a = iArr;
        }
        int i3 = bq7Var.b;
        iArr[i3] = i;
        bq7Var.b = i3 + 1;
        ((rv7) this.a).a((nv7) this.b, i);
        return this;
    }

    public final o9d c(int i) {
        if (((nv7) this.b) == null) {
            return this;
        }
        o9d o9dVar = (o9d) this.d;
        if (o9dVar == null) {
            o9dVar = new o9d(rv7.e(), (nv7) this.b);
            this.d = o9dVar;
        }
        o9dVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        bm.g3(new fk9((e) this.a, (Context) this.b, (yxb) this.c, (ty9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, bm.M(14.66f));
        RectF rectF = bm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, bm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (hi6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - bm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            li3 li3Var = (li3) arrayList.get(i2);
            M = ct8.C(4.0f, li3Var.g, M);
            if (M < 0) {
                break;
            }
            if (hi6.a0) {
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
                tub tubVar = new tub(ps9.j(size, "+"), 10.0f, bm.o());
                tubVar.q((ki3) this.a);
                obj.c = tubVar;
                int M2 = bm.M(9.32f);
                tub tubVar2 = obj.c;
                obj.g = M2 + ((int) tubVar2.c);
                tubVar2.h();
                int i3 = cyb.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = cyb.v0(null, i3, false);
                this.d = obj;
                li3Var2 = obj;
            }
            if (hi6.a0) {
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

    public final void f(n9d n9dVar) {
        if (((n9d) this.b) != n9dVar) {
            return;
        }
        l9d l9dVar = (l9d) this.c;
        if (l9dVar != null) {
            bm.r(l9dVar);
            this.c = null;
        }
        l9d l9dVar2 = (l9d) this.d;
        if (l9dVar2 != null) {
            bm.r(l9dVar2);
            this.d = null;
        }
        synchronized (s9d.y) {
            s9d s9dVar = s9d.A;
            if (s9dVar != null) {
                s9dVar.q();
                s9d.A = null;
            }
        }
        this.b = null;
        n9dVar.c.run(-1L);
        r();
    }

    @Override
    public final void g() {
        bm.g3(new dk9((e) this.a, (ty9) this.d, (byte) 3), 200L);
    }

    @Override
    public final Object mo22get() {
        return new fn4((im4) ((xw5) this.a).a, (hka) ((y59) this.b).mo22get(), (d03) ((xw5) this.c).a, (fka) ((y59) this.d).mo22get());
    }

    public final qpb h(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qpb qpbVar = (qpb) arrayList.get(i);
            if (qpbVar != null && qpbVar.b == i9Var) {
                return qpbVar;
            }
        }
        qpb qpbVar2 = new qpb((Context) this.b, i9Var);
        arrayList.add(qpbVar2);
        return qpbVar2;
    }

    public final boolean i() {
        return ((ArrayList) this.c).isEmpty();
    }

    @Override
    public final job j(int i, int i2, byte[] bArr) {
        return ps9.c(this, bArr, i2);
    }

    @Override
    public final void k() {
        e eVar = (e) this.a;
        eVar.showDialog(new rt8(eVar, 3, true));
    }

    @Override
    public final void l(Throwable th) {
        ((w57) this.d).c.remove((a37) this.a);
        y9f.a((pq5) this.c);
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, sob sobVar, ew2 ew2Var) {
        h73 h73Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        uf8 uf8Var = (uf8) this.c;
        int[] iArr = uf8Var.b;
        s68 s68Var = uf8Var.a;
        s68 s68Var2 = (s68) this.b;
        s68 s68Var3 = (s68) this.a;
        s68Var3.L(i + i2, bArr);
        s68Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (nmc.R(s68Var3, s68Var2, inflater)) {
            s68Var3.L(s68Var2.c, s68Var2.a);
        }
        int i8 = 0;
        uf8Var.d = 0;
        uf8Var.e = 0;
        uf8Var.f = 0;
        uf8Var.g = 0;
        uf8Var.h = 0;
        uf8Var.i = 0;
        s68Var.K(0);
        uf8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (s68Var3.a() >= 3) {
            int i9 = s68Var3.c;
            int A2 = s68Var3.A();
            int H = s68Var3.H();
            int i10 = s68Var3.b + H;
            if (i10 > i9) {
                s68Var3.N(i9);
                i3 = i8;
                h73Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                s68Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = s68Var3.A();
                                    char c2 = c;
                                    double A4 = s68Var3.A();
                                    double A5 = s68Var3.A() - 128;
                                    double A6 = s68Var3.A() - 128;
                                    iArr[A3] = (s68Var3.A() << 24) | (nmc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (nmc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | nmc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    uf8Var = uf8Var;
                                }
                                uf8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                s68Var3.O(3);
                                if ((s68Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = s68Var3.D()) >= 4) {
                                        uf8Var.h = s68Var3.H();
                                        uf8Var.i = s68Var3.H();
                                        s68Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = s68Var.b;
                                int i15 = s68Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    s68Var3.k(i14, min, s68Var.a);
                                    s68Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                uf8Var.d = s68Var3.H();
                                uf8Var.e = s68Var3.H();
                                s68Var3.O(11);
                                uf8Var.f = s68Var3.H();
                                uf8Var.g = s68Var3.H();
                                break;
                            }
                            break;
                    }
                    h73Var = null;
                    i3 = 0;
                } else {
                    if (uf8Var.d != 0 && uf8Var.e != 0 && uf8Var.h != 0 && uf8Var.i != 0 && (i4 = s68Var.c) != 0 && s68Var.b == i4 && uf8Var.c) {
                        s68Var.N(0);
                        int i16 = uf8Var.h * uf8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = s68Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = s68Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | s68Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[s68Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, uf8Var.h, uf8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = uf8Var.d;
                        float f3 = uf8Var.e;
                        h73Var = new h73(null, null, null, createBitmap, uf8Var.g / f3, 0, 0, uf8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, uf8Var.h / f2, uf8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        h73Var = null;
                    }
                    i3 = 0;
                    uf8Var.d = 0;
                    uf8Var.e = 0;
                    uf8Var.f = 0;
                    uf8Var.g = 0;
                    uf8Var.h = 0;
                    uf8Var.i = 0;
                    s68Var.K(0);
                    uf8Var.c = false;
                }
                s68Var3.N(i10);
            }
            if (h73Var != null) {
                arrayList.add(h73Var);
            }
            i8 = i3;
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean n(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(h(i9Var), new s87((Context) this.b, (vpb) menuItem));
    }

    public final boolean o(i9 i9Var, k87 k87Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        qpb h = h(i9Var);
        lva lvaVar = (lva) this.d;
        Menu menu = (Menu) lvaVar.get(k87Var);
        if (menu == null) {
            menu = new i97((Context) this.b, k87Var);
            lvaVar.put(k87Var, menu);
        }
        return callback.onCreateActionMode(h, menu);
    }

    @Override
    public final void onSuccess(Object obj) {
        y27 y27Var = (y27) obj;
        pq5 pq5Var = (pq5) this.c;
        d47 d47Var = (d47) this.b;
        w57 w57Var = (w57) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = w57Var.c;
        v37 v37Var = w57Var.b;
        a37 a37Var = (a37) this.a;
        copyOnWriteArraySet.remove(a37Var);
        boolean z = false;
        try {
            if (!d47Var.i()) {
                p57 p57Var = (p57) a37Var.e;
                p57Var.getClass();
                IBinder asBinder = p57Var.a.asBinder();
                y27Var.getClass();
                if (v37Var.X(a37Var)) {
                    jqd.f("MediaSessionStub", "Controller " + a37Var + " has sent connection request multiple times");
                }
                v37Var.d(asBinder, a37Var, y27Var.a, y27Var.b);
                e01 Q = v37Var.Q(a37Var);
                if (Q == null) {
                    jqd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    d47Var.t();
                    ip8 ip8Var = d47Var.t;
                    ep8 ep8Var = d47Var.s;
                    d47Var.t();
                    to8 to8Var = y27Var.b;
                    ep8 a0 = w57Var.a0(w57Var.b0(ep8Var));
                    if (v37Var.X(a37Var)) {
                        h2c h2cVar = a0.j;
                        lcc lccVar = a0.F;
                        v37Var.y0();
                        kv2 kv2Var = (kv2) ((pt) v37Var.c).get(a37Var);
                        if (kv2Var != null) {
                            kv2Var.h = h2cVar;
                            kv2Var.i = lccVar;
                        }
                    }
                    MediaSession.Token token = ((k37) d47Var.h.p.b).c.b;
                    d47Var.t();
                    yu5 yu5Var = y27Var.c;
                    if (yu5Var == null) {
                        d47Var.t();
                        yu5Var = d47Var.y;
                    }
                    yu5 yu5Var2 = y27Var.d;
                    if (yu5Var2 == null) {
                        d47Var.t();
                        yu5Var2 = d47Var.z;
                    }
                    d47Var.t();
                    yu5 yu5Var3 = yu5Var;
                    ii9 ii9Var = d47Var.r;
                    yu5 yu5Var4 = yu5Var2;
                    nia niaVar = y27Var.a;
                    to8 q = ip8Var.q();
                    Bundle bundle = new Bundle(d47Var.j.a.d);
                    Bundle bundle2 = y27Var.e;
                    if (bundle2 == null) {
                        d47Var.t();
                        bundle2 = d47Var.A;
                    }
                    nv2 nv2Var = new nv2(w57Var, yu5Var3, yu5Var4, ii9Var, niaVar, to8Var, q, bundle, bundle2, a0, token);
                    if (!d47Var.i()) {
                        try {
                            ((oq5) pq5Var).a(Q.d(), nv2Var.a(a37Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!d47Var.x || !d47.j(a37Var)) {
                                d47Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        y9f.a(pq5Var);
                        return;
                    }
                }
            }
            y9f.a(pq5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                y9f.a(pq5Var);
            }
            throw th;
        }
    }

    @Override
    public final int p() {
        return 2;
    }

    public final hs3 q(String str) {
        if (str != null) {
            ls3 ls3Var = new ls3((ArrayList) this.a, (dw5) this.c, (ArrayList) this.b);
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
                ls3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                ls3Var.i(str.substring(i));
            }
            ls3Var.f(ls3Var.n);
            cw5 v1 = ls3Var.j.v1(new xt4(ls3Var.k, ls3Var.m, (byte) 4));
            for (y1 y1Var : ls3Var.o) {
                y1Var.g(v1);
            }
            hs3 hs3Var = (hs3) ls3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return hs3Var;
            }
            throw d37.l(it);
        }
        xad.f("input must not be null");
        return null;
    }

    public final void r() {
        boolean z;
        if (((n9d) this.b) == null) {
            n9d n9dVar = (n9d) ((ArrayDeque) this.a).pollFirst();
            this.b = n9dVar;
            if (n9dVar != null) {
                int i = 0;
                l9d l9dVar = new l9d(this, n9dVar, (byte) 0);
                this.c = l9dVar;
                bm.g3(l9dVar, 10000L);
                o69 o69Var = n9dVar.b;
                String str = o69Var.b;
                String str2 = o69Var.f;
                m9d m9dVar = new m9d(this, n9dVar);
                bn9 k = s9d.k(str);
                byte[] f2 = s9d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = ead.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        bg4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (s9d.y) {
                            s9d s9dVar = s9d.A;
                            if (s9dVar != null) {
                                s9dVar.q();
                                s9d.A = null;
                            }
                            try {
                                s9d s9dVar2 = new s9d(k, str2, f2);
                                s9d.A = s9dVar2;
                                s9dVar2.x = m9dVar;
                                ts tsVar = ts.f;
                                if (tsVar != null) {
                                    tsVar.d.add(s9dVar2);
                                }
                                s9dVar2.j.execute(new p9d(s9dVar2, (byte) 1));
                                bm.f3(new p9d(s9dVar2, (byte) 2));
                                i = s9d.A.i.getLocalPort();
                            } catch (Exception e2) {
                                bg4.g(e2, true);
                                s9d s9dVar3 = s9d.A;
                                if (s9dVar3 != null) {
                                    s9dVar3.q();
                                    s9d.A = null;
                                }
                            }
                        }
                    }
                }
                n9dVar.d = i;
                if (i == 0) {
                    f(n9dVar);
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

    public final synchronized void t(oxa oxaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    oxa oxaVar2 = (oxa) obj;
                    if (oxaVar2 != oxaVar) {
                        oxaVar2.a(new InterruptedException());
                        oxaVar2.interrupt();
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

    public o9d(byte b) {
        switch (b) {
            case 12:
                this.a = new s68();
                this.b = new s68();
                this.c = new uf8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public o9d(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public o9d(rv7 rv7Var, nv7 nv7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = rv7Var;
        this.b = nv7Var;
    }
}
