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
public final class q9d implements z59, vw4, pv7, wob, lk9 {
    public static volatile q9d e;
    public static final i68 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public q9d(Typeface typeface, pm7 pm7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = pm7Var;
        this.c = new rm7(1024);
        int a = pm7Var.a(6);
        if (a != 0) {
            int i6 = a + pm7Var.a;
            i = pm7Var.b.getInt(pm7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = pm7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + pm7Var.a;
            i2 = pm7Var.b.getInt(pm7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            r04 r04Var = new r04(this, i8);
            om7 b = r04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            om7 b2 = r04Var.b();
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
                rm7 rm7Var = (rm7) this.c;
                om7 b3 = r04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                rm7Var.a(r04Var, 0, i5 - 1);
            } else {
                hi6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        cq7 cq7Var = (cq7) this.c;
        if (((ov7) this.b) == null) {
            return;
        }
        q9d q9dVar = (q9d) this.d;
        if (q9dVar != null) {
            q9dVar.a();
            this.d = null;
        }
        int i = cq7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            sv7 sv7Var = (sv7) this.a;
            ov7 ov7Var = (ov7) this.b;
            if (i2 >= 0 && i2 < cq7Var.b) {
                sv7Var.n(ov7Var, cq7Var.a[i2]);
            } else {
                hi6.h(cq7Var.b - 1, qs9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        cq7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final q9d b(int i) {
        if (((ov7) this.b) == null) {
            return this;
        }
        cq7 cq7Var = (cq7) this.c;
        int i2 = cq7Var.b + 1;
        int[] iArr = cq7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            cq7Var.a = iArr;
        }
        int i3 = cq7Var.b;
        iArr[i3] = i;
        cq7Var.b = i3 + 1;
        ((sv7) this.a).a((ov7) this.b, i);
        return this;
    }

    public final q9d c(int i) {
        if (((ov7) this.b) == null) {
            return this;
        }
        q9d q9dVar = (q9d) this.d;
        if (q9dVar == null) {
            q9dVar = new q9d(sv7.e(), (ov7) this.b);
            this.d = q9dVar;
        }
        q9dVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        bm.g3(new gk9((e) this.a, (Context) this.b, (ayb) this.c, (uy9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, bm.M(14.66f));
        RectF rectF = bm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, bm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (ii6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - bm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            li3 li3Var = (li3) arrayList.get(i2);
            M = dt8.C(4.0f, li3Var.g, M);
            if (M < 0) {
                break;
            }
            if (ii6.a0) {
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
                vub vubVar = new vub(qs9.j(size, "+"), 10.0f, bm.o());
                vubVar.q((ki3) this.a);
                obj.c = vubVar;
                int M2 = bm.M(9.32f);
                vub vubVar2 = obj.c;
                obj.g = M2 + ((int) vubVar2.c);
                vubVar2.h();
                int i3 = eyb.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = eyb.v0(null, i3, false);
                this.d = obj;
                li3Var2 = obj;
            }
            if (ii6.a0) {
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

    public final void f(p9d p9dVar) {
        if (((p9d) this.b) != p9dVar) {
            return;
        }
        n9d n9dVar = (n9d) this.c;
        if (n9dVar != null) {
            bm.r(n9dVar);
            this.c = null;
        }
        n9d n9dVar2 = (n9d) this.d;
        if (n9dVar2 != null) {
            bm.r(n9dVar2);
            this.d = null;
        }
        synchronized (u9d.y) {
            u9d u9dVar = u9d.A;
            if (u9dVar != null) {
                u9dVar.q();
                u9d.A = null;
            }
        }
        this.b = null;
        p9dVar.c.run(-1L);
        r();
    }

    @Override
    public final void g() {
        bm.g3(new ek9((e) this.a, (uy9) this.d, (byte) 3), 200L);
    }

    @Override
    public final Object mo22get() {
        return new gn4((jm4) ((yw5) this.a).a, (ika) ((z59) this.b).mo22get(), (d03) ((yw5) this.c).a, (gka) ((z59) this.d).mo22get());
    }

    public final upb h(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            upb upbVar = (upb) arrayList.get(i);
            if (upbVar != null && upbVar.b == i9Var) {
                return upbVar;
            }
        }
        upb upbVar2 = new upb((Context) this.b, i9Var);
        arrayList.add(upbVar2);
        return upbVar2;
    }

    public final boolean i() {
        return ((ArrayList) this.c).isEmpty();
    }

    @Override
    public final mob j(int i, int i2, byte[] bArr) {
        return qs9.c(this, bArr, i2);
    }

    @Override
    public final void k() {
        e eVar = (e) this.a;
        eVar.showDialog(new st8(eVar, 3, true));
    }

    @Override
    public final void l(Throwable th) {
        ((x57) this.d).c.remove((b37) this.a);
        aaf.a((qq5) this.c);
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, vob vobVar, ew2 ew2Var) {
        h73 h73Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        vf8 vf8Var = (vf8) this.c;
        int[] iArr = vf8Var.b;
        t68 t68Var = vf8Var.a;
        t68 t68Var2 = (t68) this.b;
        t68 t68Var3 = (t68) this.a;
        t68Var3.L(i + i2, bArr);
        t68Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (pmc.R(t68Var3, t68Var2, inflater)) {
            t68Var3.L(t68Var2.c, t68Var2.a);
        }
        int i8 = 0;
        vf8Var.d = 0;
        vf8Var.e = 0;
        vf8Var.f = 0;
        vf8Var.g = 0;
        vf8Var.h = 0;
        vf8Var.i = 0;
        t68Var.K(0);
        vf8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (t68Var3.a() >= 3) {
            int i9 = t68Var3.c;
            int A2 = t68Var3.A();
            int H = t68Var3.H();
            int i10 = t68Var3.b + H;
            if (i10 > i9) {
                t68Var3.N(i9);
                i3 = i8;
                h73Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                t68Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = t68Var3.A();
                                    char c2 = c;
                                    double A4 = t68Var3.A();
                                    double A5 = t68Var3.A() - 128;
                                    double A6 = t68Var3.A() - 128;
                                    iArr[A3] = (t68Var3.A() << 24) | (pmc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (pmc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | pmc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    vf8Var = vf8Var;
                                }
                                vf8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                t68Var3.O(3);
                                if ((t68Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = t68Var3.D()) >= 4) {
                                        vf8Var.h = t68Var3.H();
                                        vf8Var.i = t68Var3.H();
                                        t68Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = t68Var.b;
                                int i15 = t68Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    t68Var3.k(i14, min, t68Var.a);
                                    t68Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                vf8Var.d = t68Var3.H();
                                vf8Var.e = t68Var3.H();
                                t68Var3.O(11);
                                vf8Var.f = t68Var3.H();
                                vf8Var.g = t68Var3.H();
                                break;
                            }
                            break;
                    }
                    h73Var = null;
                    i3 = 0;
                } else {
                    if (vf8Var.d != 0 && vf8Var.e != 0 && vf8Var.h != 0 && vf8Var.i != 0 && (i4 = t68Var.c) != 0 && t68Var.b == i4 && vf8Var.c) {
                        t68Var.N(0);
                        int i16 = vf8Var.h * vf8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = t68Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = t68Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | t68Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[t68Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, vf8Var.h, vf8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = vf8Var.d;
                        float f3 = vf8Var.e;
                        h73Var = new h73(null, null, null, createBitmap, vf8Var.g / f3, 0, 0, vf8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, vf8Var.h / f2, vf8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        h73Var = null;
                    }
                    i3 = 0;
                    vf8Var.d = 0;
                    vf8Var.e = 0;
                    vf8Var.f = 0;
                    vf8Var.g = 0;
                    vf8Var.h = 0;
                    vf8Var.i = 0;
                    t68Var.K(0);
                    vf8Var.c = false;
                }
                t68Var3.N(i10);
            }
            if (h73Var != null) {
                arrayList.add(h73Var);
            }
            i8 = i3;
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean n(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(h(i9Var), new t87((Context) this.b, (zpb) menuItem));
    }

    public final boolean o(i9 i9Var, l87 l87Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        upb h = h(i9Var);
        mva mvaVar = (mva) this.d;
        Menu menu = (Menu) mvaVar.get(l87Var);
        if (menu == null) {
            menu = new j97((Context) this.b, l87Var);
            mvaVar.put(l87Var, menu);
        }
        return callback.onCreateActionMode(h, menu);
    }

    @Override
    public final void onSuccess(Object obj) {
        z27 z27Var = (z27) obj;
        qq5 qq5Var = (qq5) this.c;
        e47 e47Var = (e47) this.b;
        x57 x57Var = (x57) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = x57Var.c;
        w37 w37Var = x57Var.b;
        b37 b37Var = (b37) this.a;
        copyOnWriteArraySet.remove(b37Var);
        boolean z = false;
        try {
            if (!e47Var.i()) {
                q57 q57Var = (q57) b37Var.e;
                q57Var.getClass();
                IBinder asBinder = q57Var.a.asBinder();
                z27Var.getClass();
                if (w37Var.X(b37Var)) {
                    lqd.f("MediaSessionStub", "Controller " + b37Var + " has sent connection request multiple times");
                }
                w37Var.d(asBinder, b37Var, z27Var.a, z27Var.b);
                e01 Q = w37Var.Q(b37Var);
                if (Q == null) {
                    lqd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    e47Var.t();
                    jp8 jp8Var = e47Var.t;
                    fp8 fp8Var = e47Var.s;
                    e47Var.t();
                    uo8 uo8Var = z27Var.b;
                    fp8 a0 = x57Var.a0(x57Var.b0(fp8Var));
                    if (w37Var.X(b37Var)) {
                        j2c j2cVar = a0.j;
                        ncc nccVar = a0.F;
                        w37Var.y0();
                        kv2 kv2Var = (kv2) ((pt) w37Var.c).get(b37Var);
                        if (kv2Var != null) {
                            kv2Var.h = j2cVar;
                            kv2Var.i = nccVar;
                        }
                    }
                    MediaSession.Token token = ((l37) e47Var.h.p.b).c.b;
                    e47Var.t();
                    zu5 zu5Var = z27Var.c;
                    if (zu5Var == null) {
                        e47Var.t();
                        zu5Var = e47Var.y;
                    }
                    zu5 zu5Var2 = z27Var.d;
                    if (zu5Var2 == null) {
                        e47Var.t();
                        zu5Var2 = e47Var.z;
                    }
                    e47Var.t();
                    zu5 zu5Var3 = zu5Var;
                    ji9 ji9Var = e47Var.r;
                    zu5 zu5Var4 = zu5Var2;
                    oia oiaVar = z27Var.a;
                    uo8 q = jp8Var.q();
                    Bundle bundle = new Bundle(e47Var.j.a.d);
                    Bundle bundle2 = z27Var.e;
                    if (bundle2 == null) {
                        e47Var.t();
                        bundle2 = e47Var.A;
                    }
                    nv2 nv2Var = new nv2(x57Var, zu5Var3, zu5Var4, ji9Var, oiaVar, uo8Var, q, bundle, bundle2, a0, token);
                    if (!e47Var.i()) {
                        try {
                            ((pq5) qq5Var).a(Q.d(), nv2Var.a(b37Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!e47Var.x || !e47.j(b37Var)) {
                                e47Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        aaf.a(qq5Var);
                        return;
                    }
                }
            }
            aaf.a(qq5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                aaf.a(qq5Var);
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
            ms3 ms3Var = new ms3((ArrayList) this.a, (ew5) this.c, (ArrayList) this.b);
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
            dw5 v1 = ms3Var.j.v1(new yt4(ms3Var.k, ms3Var.m, (byte) 4));
            for (y1 y1Var : ms3Var.o) {
                y1Var.g(v1);
            }
            is3 is3Var = (is3) ms3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return is3Var;
            }
            throw e37.l(it);
        }
        zad.f("input must not be null");
        return null;
    }

    public final void r() {
        boolean z;
        if (((p9d) this.b) == null) {
            p9d p9dVar = (p9d) ((ArrayDeque) this.a).pollFirst();
            this.b = p9dVar;
            if (p9dVar != null) {
                int i = 0;
                n9d n9dVar = new n9d(this, p9dVar, (byte) 0);
                this.c = n9dVar;
                bm.g3(n9dVar, 10000L);
                p69 p69Var = p9dVar.b;
                String str = p69Var.b;
                String str2 = p69Var.f;
                o9d o9dVar = new o9d(this, p9dVar);
                cn9 k = u9d.k(str);
                byte[] f2 = u9d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = gad.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        cg4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (u9d.y) {
                            u9d u9dVar = u9d.A;
                            if (u9dVar != null) {
                                u9dVar.q();
                                u9d.A = null;
                            }
                            try {
                                u9d u9dVar2 = new u9d(k, str2, f2);
                                u9d.A = u9dVar2;
                                u9dVar2.x = o9dVar;
                                ts tsVar = ts.f;
                                if (tsVar != null) {
                                    tsVar.d.add(u9dVar2);
                                }
                                u9dVar2.j.execute(new r9d(u9dVar2, (byte) 1));
                                bm.f3(new r9d(u9dVar2, (byte) 2));
                                i = u9d.A.i.getLocalPort();
                            } catch (Exception e2) {
                                cg4.g(e2, true);
                                u9d u9dVar3 = u9d.A;
                                if (u9dVar3 != null) {
                                    u9dVar3.q();
                                    u9d.A = null;
                                }
                            }
                        }
                    }
                }
                p9dVar.d = i;
                if (i == 0) {
                    f(p9dVar);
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

    public final synchronized void t(pxa pxaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    pxa pxaVar2 = (pxa) obj;
                    if (pxaVar2 != pxaVar) {
                        pxaVar2.a(new InterruptedException());
                        pxaVar2.interrupt();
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

    public q9d(byte b) {
        switch (b) {
            case 12:
                this.a = new t68();
                this.b = new t68();
                this.c = new vf8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public q9d(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public q9d(sv7 sv7Var, ov7 ov7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = sv7Var;
        this.b = ov7Var;
    }
}
