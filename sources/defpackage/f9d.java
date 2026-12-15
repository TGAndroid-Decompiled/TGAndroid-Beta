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
public final class f9d implements v59, sw4, lv7, mob, hk9 {
    public static volatile f9d e;
    public static final e68 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public f9d(Typeface typeface, lm7 lm7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = lm7Var;
        this.c = new nm7(1024);
        int a = lm7Var.a(6);
        if (a != 0) {
            int i6 = a + lm7Var.a;
            i = lm7Var.b.getInt(lm7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = lm7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + lm7Var.a;
            i2 = lm7Var.b.getInt(lm7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            o04 o04Var = new o04(this, i8);
            km7 b = o04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            km7 b2 = o04Var.b();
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
                nm7 nm7Var = (nm7) this.c;
                km7 b3 = o04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                nm7Var.a(o04Var, 0, i5 - 1);
            } else {
                ei6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        yp7 yp7Var = (yp7) this.c;
        if (((kv7) this.b) == null) {
            return;
        }
        f9d f9dVar = (f9d) this.d;
        if (f9dVar != null) {
            f9dVar.a();
            this.d = null;
        }
        int i = yp7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ov7 ov7Var = (ov7) this.a;
            kv7 kv7Var = (kv7) this.b;
            if (i2 >= 0 && i2 < yp7Var.b) {
                ov7Var.n(kv7Var, yp7Var.a[i2]);
            } else {
                ei6.h(yp7Var.b - 1, ms9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        yp7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final f9d b(int i) {
        if (((kv7) this.b) == null) {
            return this;
        }
        yp7 yp7Var = (yp7) this.c;
        int i2 = yp7Var.b + 1;
        int[] iArr = yp7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            yp7Var.a = iArr;
        }
        int i3 = yp7Var.b;
        iArr[i3] = i;
        yp7Var.b = i3 + 1;
        ((ov7) this.a).a((kv7) this.b, i);
        return this;
    }

    public final f9d c(int i) {
        if (((kv7) this.b) == null) {
            return this;
        }
        f9d f9dVar = (f9d) this.d;
        if (f9dVar == null) {
            f9dVar = new f9d(ov7.e(), (kv7) this.b);
            this.d = f9dVar;
        }
        f9dVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        bm.g3(new ck9((e) this.a, (Context) this.b, (rxb) this.c, (ty9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, bm.M(14.66f));
        RectF rectF = bm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, bm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (fi6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - bm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ki3 ki3Var = (ki3) arrayList.get(i2);
            M = zs8.C(4.0f, ki3Var.g, M);
            if (M < 0) {
                break;
            }
            if (fi6.a0) {
                canvas.translate(-ki3Var.g, 0.0f);
                ki3Var.a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                ki3Var.a(canvas);
                canvas.translate(bm.M(4.0f) + ki3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            ki3 ki3Var2 = (ki3) this.d;
            if (ki3Var2 == null || ki3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                mub mubVar = new mub(ms9.j(size, "+"), 10.0f, bm.o());
                mubVar.q((ji3) this.a);
                obj.c = mubVar;
                int M2 = bm.M(9.32f);
                mub mubVar2 = obj.c;
                obj.g = M2 + ((int) mubVar2.c);
                mubVar2.h();
                int i3 = vxb.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = vxb.v0(null, i3, false);
                this.d = obj;
                ki3Var2 = obj;
            }
            if (fi6.a0) {
                canvas.translate(-ki3Var2.g, 0.0f);
                ((ki3) this.d).a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                ki3Var2.a(canvas);
                canvas.translate(bm.M(4.0f) + ((ki3) this.d).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final void f(e9d e9dVar) {
        if (((e9d) this.b) != e9dVar) {
            return;
        }
        c9d c9dVar = (c9d) this.c;
        if (c9dVar != null) {
            bm.r(c9dVar);
            this.c = null;
        }
        c9d c9dVar2 = (c9d) this.d;
        if (c9dVar2 != null) {
            bm.r(c9dVar2);
            this.d = null;
        }
        synchronized (j9d.y) {
            j9d j9dVar = j9d.A;
            if (j9dVar != null) {
                j9dVar.q();
                j9d.A = null;
            }
        }
        this.b = null;
        e9dVar.c.run(-1L);
        r();
    }

    @Override
    public final void g() {
        bm.g3(new ak9((e) this.a, (ty9) this.d, (byte) 2), 200L);
    }

    @Override
    public final Object mo21get() {
        return new dn4((gm4) ((vw5) this.a).a, (eka) ((v59) this.b).mo21get(), (d03) ((vw5) this.c).a, (cka) ((v59) this.d).mo21get());
    }

    public final jpb h(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jpb jpbVar = (jpb) arrayList.get(i);
            if (jpbVar != null && jpbVar.b == i9Var) {
                return jpbVar;
            }
        }
        jpb jpbVar2 = new jpb((Context) this.b, i9Var);
        arrayList.add(jpbVar2);
        return jpbVar2;
    }

    @Override
    public final cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    @Override
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new ot8(eVar, 3, true));
    }

    @Override
    public final void k(Throwable th) {
        ((t57) this.d).c.remove((x27) this.a);
        o9f.a((nq5) this.c);
    }

    @Override
    public final void l(byte[] bArr, int i, int i2, lob lobVar, ew2 ew2Var) {
        h73 h73Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        rf8 rf8Var = (rf8) this.c;
        int[] iArr = rf8Var.b;
        p68 p68Var = rf8Var.a;
        p68 p68Var2 = (p68) this.b;
        p68 p68Var3 = (p68) this.a;
        p68Var3.L(i + i2, bArr);
        p68Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (gmc.R(p68Var3, p68Var2, inflater)) {
            p68Var3.L(p68Var2.c, p68Var2.a);
        }
        int i8 = 0;
        rf8Var.d = 0;
        rf8Var.e = 0;
        rf8Var.f = 0;
        rf8Var.g = 0;
        rf8Var.h = 0;
        rf8Var.i = 0;
        p68Var.K(0);
        rf8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (p68Var3.a() >= 3) {
            int i9 = p68Var3.c;
            int A2 = p68Var3.A();
            int H = p68Var3.H();
            int i10 = p68Var3.b + H;
            if (i10 > i9) {
                p68Var3.N(i9);
                i3 = i8;
                h73Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                p68Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = p68Var3.A();
                                    char c2 = c;
                                    double A4 = p68Var3.A();
                                    double A5 = p68Var3.A() - 128;
                                    double A6 = p68Var3.A() - 128;
                                    iArr[A3] = (p68Var3.A() << 24) | (gmc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (gmc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | gmc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    rf8Var = rf8Var;
                                }
                                rf8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                p68Var3.O(3);
                                if ((p68Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = p68Var3.D()) >= 4) {
                                        rf8Var.h = p68Var3.H();
                                        rf8Var.i = p68Var3.H();
                                        p68Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = p68Var.b;
                                int i15 = p68Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    p68Var3.k(i14, min, p68Var.a);
                                    p68Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                rf8Var.d = p68Var3.H();
                                rf8Var.e = p68Var3.H();
                                p68Var3.O(11);
                                rf8Var.f = p68Var3.H();
                                rf8Var.g = p68Var3.H();
                                break;
                            }
                            break;
                    }
                    h73Var = null;
                    i3 = 0;
                } else {
                    if (rf8Var.d != 0 && rf8Var.e != 0 && rf8Var.h != 0 && rf8Var.i != 0 && (i4 = p68Var.c) != 0 && p68Var.b == i4 && rf8Var.c) {
                        p68Var.N(0);
                        int i16 = rf8Var.h * rf8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = p68Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = p68Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | p68Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[p68Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, rf8Var.h, rf8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = rf8Var.d;
                        float f3 = rf8Var.e;
                        h73Var = new h73(null, null, null, createBitmap, rf8Var.g / f3, 0, 0, rf8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, rf8Var.h / f2, rf8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        h73Var = null;
                    }
                    i3 = 0;
                    rf8Var.d = 0;
                    rf8Var.e = 0;
                    rf8Var.f = 0;
                    rf8Var.g = 0;
                    rf8Var.h = 0;
                    rf8Var.i = 0;
                    p68Var.K(0);
                    rf8Var.c = false;
                }
                p68Var3.N(i10);
            }
            if (h73Var != null) {
                arrayList.add(h73Var);
            }
            i8 = i3;
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean m() {
        return ((ArrayList) this.c).isEmpty();
    }

    public final boolean n(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(h(i9Var), new p87((Context) this.b, (opb) menuItem));
    }

    public final boolean o(i9 i9Var, h87 h87Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        jpb h = h(i9Var);
        iva ivaVar = (iva) this.d;
        Menu menu = (Menu) ivaVar.get(h87Var);
        if (menu == null) {
            menu = new f97((Context) this.b, h87Var);
            ivaVar.put(h87Var, menu);
        }
        return callback.onCreateActionMode(h, menu);
    }

    @Override
    public final void onSuccess(Object obj) {
        v27 v27Var = (v27) obj;
        nq5 nq5Var = (nq5) this.c;
        a47 a47Var = (a47) this.b;
        t57 t57Var = (t57) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = t57Var.c;
        s37 s37Var = t57Var.b;
        x27 x27Var = (x27) this.a;
        copyOnWriteArraySet.remove(x27Var);
        boolean z = false;
        try {
            if (!a47Var.i()) {
                m57 m57Var = (m57) x27Var.e;
                m57Var.getClass();
                IBinder asBinder = m57Var.a.asBinder();
                v27Var.getClass();
                if (s37Var.X(x27Var)) {
                    zpd.f("MediaSessionStub", "Controller " + x27Var + " has sent connection request multiple times");
                }
                s37Var.d(asBinder, x27Var, v27Var.a, v27Var.b);
                e01 Q = s37Var.Q(x27Var);
                if (Q == null) {
                    zpd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    a47Var.t();
                    fp8 fp8Var = a47Var.t;
                    bp8 bp8Var = a47Var.s;
                    a47Var.t();
                    qo8 qo8Var = v27Var.b;
                    bp8 a0 = t57Var.a0(t57Var.b0(bp8Var));
                    if (s37Var.X(x27Var)) {
                        a2c a2cVar = a0.j;
                        ecc eccVar = a0.F;
                        s37Var.y0();
                        kv2 kv2Var = (kv2) ((pt) s37Var.c).get(x27Var);
                        if (kv2Var != null) {
                            kv2Var.h = a2cVar;
                            kv2Var.i = eccVar;
                        }
                    }
                    MediaSession.Token token = ((h37) a47Var.h.p.b).c.b;
                    a47Var.t();
                    wu5 wu5Var = v27Var.c;
                    if (wu5Var == null) {
                        a47Var.t();
                        wu5Var = a47Var.y;
                    }
                    wu5 wu5Var2 = v27Var.d;
                    if (wu5Var2 == null) {
                        a47Var.t();
                        wu5Var2 = a47Var.z;
                    }
                    a47Var.t();
                    wu5 wu5Var3 = wu5Var;
                    fi9 fi9Var = a47Var.r;
                    wu5 wu5Var4 = wu5Var2;
                    kia kiaVar = v27Var.a;
                    qo8 q = fp8Var.q();
                    Bundle bundle = new Bundle(a47Var.j.a.d);
                    Bundle bundle2 = v27Var.e;
                    if (bundle2 == null) {
                        a47Var.t();
                        bundle2 = a47Var.A;
                    }
                    nv2 nv2Var = new nv2(t57Var, wu5Var3, wu5Var4, fi9Var, kiaVar, qo8Var, q, bundle, bundle2, a0, token);
                    if (!a47Var.i()) {
                        try {
                            ((mq5) nq5Var).a(Q.d(), nv2Var.a(x27Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!a47Var.x || !a47.j(x27Var)) {
                                a47Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        o9f.a(nq5Var);
                        return;
                    }
                }
            }
            o9f.a(nq5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                o9f.a(nq5Var);
            }
            throw th;
        }
    }

    @Override
    public final int p() {
        return 2;
    }

    public final fs3 q(String str) {
        if (str != null) {
            js3 js3Var = new js3((ArrayList) this.a, (bw5) this.c, (ArrayList) this.b);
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
                js3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                js3Var.i(str.substring(i));
            }
            js3Var.f(js3Var.n);
            aw5 v1 = js3Var.j.v1(new vt4(js3Var.k, js3Var.m, (byte) 4));
            for (y1 y1Var : js3Var.o) {
                y1Var.g(v1);
            }
            fs3 fs3Var = (fs3) js3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return fs3Var;
            }
            throw a37.l(it);
        }
        oad.f("input must not be null");
        return null;
    }

    public final void r() {
        boolean z;
        if (((e9d) this.b) == null) {
            e9d e9dVar = (e9d) ((ArrayDeque) this.a).pollFirst();
            this.b = e9dVar;
            if (e9dVar != null) {
                int i = 0;
                c9d c9dVar = new c9d(this, e9dVar, (byte) 0);
                this.c = c9dVar;
                bm.g3(c9dVar, 10000L);
                l69 l69Var = e9dVar.b;
                String str = l69Var.b;
                String str2 = l69Var.f;
                d9d d9dVar = new d9d(this, e9dVar);
                ym9 k = j9d.k(str);
                byte[] f2 = j9d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = v9d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        zf4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (j9d.y) {
                            j9d j9dVar = j9d.A;
                            if (j9dVar != null) {
                                j9dVar.q();
                                j9d.A = null;
                            }
                            try {
                                j9d j9dVar2 = new j9d(k, str2, f2);
                                j9d.A = j9dVar2;
                                j9dVar2.x = d9dVar;
                                ts tsVar = ts.f;
                                if (tsVar != null) {
                                    tsVar.d.add(j9dVar2);
                                }
                                j9dVar2.j.execute(new g9d(j9dVar2, (byte) 1));
                                bm.f3(new g9d(j9dVar2, (byte) 2));
                                i = j9d.A.i.getLocalPort();
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                                j9d j9dVar3 = j9d.A;
                                if (j9dVar3 != null) {
                                    j9dVar3.q();
                                    j9d.A = null;
                                }
                            }
                        }
                    }
                }
                e9dVar.d = i;
                if (i == 0) {
                    f(e9dVar);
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

    public final synchronized void t(lxa lxaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    lxa lxaVar2 = (lxa) obj;
                    if (lxaVar2 != lxaVar) {
                        lxaVar2.a(new InterruptedException());
                        lxaVar2.interrupt();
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

    public f9d(byte b) {
        switch (b) {
            case 12:
                this.a = new p68();
                this.b = new p68();
                this.c = new rf8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public f9d(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public f9d(ov7 ov7Var, kv7 kv7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = ov7Var;
        this.b = kv7Var;
    }
}
