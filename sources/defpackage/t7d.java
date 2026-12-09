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
public final class t7d implements e59, hw4, av7, fnb, oj9 {
    public static volatile t7d e;
    public static final o58 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public t7d(Typeface typeface, bm7 bm7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = bm7Var;
        this.c = new dm7(1024);
        int a = bm7Var.a(6);
        if (a != 0) {
            int i6 = a + bm7Var.a;
            i = bm7Var.b.getInt(bm7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = bm7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + bm7Var.a;
            i2 = bm7Var.b.getInt(bm7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            c04 c04Var = new c04(this, i8);
            am7 b = c04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            am7 b2 = c04Var.b();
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
                dm7 dm7Var = (dm7) this.c;
                am7 b3 = c04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                dm7Var.a(c04Var, 0, i5 - 1);
            } else {
                jh6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        pp7 pp7Var = (pp7) this.c;
        if (((zu7) this.b) == null) {
            return;
        }
        t7d t7dVar = (t7d) this.d;
        if (t7dVar != null) {
            t7dVar.a();
            this.d = null;
        }
        int i = pp7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            dv7 dv7Var = (dv7) this.a;
            zu7 zu7Var = (zu7) this.b;
            if (i2 >= 0 && i2 < pp7Var.b) {
                dv7Var.n(zu7Var, pp7Var.a[i2]);
            } else {
                jh6.g(pp7Var.b - 1, op9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        pp7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final t7d b(int i) {
        if (((zu7) this.b) == null) {
            return this;
        }
        pp7 pp7Var = (pp7) this.c;
        int i2 = pp7Var.b + 1;
        int[] iArr = pp7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            pp7Var.a = iArr;
        }
        int i3 = pp7Var.b;
        iArr[i3] = i;
        pp7Var.b = i3 + 1;
        ((dv7) this.a).a((zu7) this.b, i);
        return this;
    }

    public final t7d c(int i) {
        if (((zu7) this.b) == null) {
            return this;
        }
        t7d t7dVar = (t7d) this.d;
        if (t7dVar == null) {
            t7dVar = new t7d(dv7.e(), (zu7) this.b);
            this.d = t7dVar;
        }
        t7dVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        bm.g3(new jj9((e) this.a, (Context) this.b, (iwb) this.c, (wx9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, bm.M(14.66f));
        RectF rectF = bm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, bm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (kh6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - bm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            zh3 zh3Var = (zh3) arrayList.get(i2);
            M = js8.D(4.0f, zh3Var.g, M);
            if (M < 0) {
                break;
            }
            if (kh6.a0) {
                canvas.translate(-zh3Var.g, 0.0f);
                zh3Var.a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                zh3Var.a(canvas);
                canvas.translate(bm.M(4.0f) + zh3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            zh3 zh3Var2 = (zh3) this.d;
            if (zh3Var2 == null || zh3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                dtb dtbVar = new dtb(op9.k(size, "+"), 10.0f, bm.o());
                dtbVar.q((yh3) this.a);
                obj.c = dtbVar;
                int M2 = bm.M(9.32f);
                dtb dtbVar2 = obj.c;
                obj.g = M2 + ((int) dtbVar2.c);
                dtbVar2.h();
                int i3 = nwb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = nwb.x0(null, i3, false);
                this.d = obj;
                zh3Var2 = obj;
            }
            if (kh6.a0) {
                canvas.translate(-zh3Var2.g, 0.0f);
                ((zh3) this.d).a(canvas);
                canvas.translate(-bm.M(4.0f), 0.0f);
            } else {
                zh3Var2.a(canvas);
                canvas.translate(bm.M(4.0f) + ((zh3) this.d).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final void f() {
        bm.g3(new hj9((e) this.a, (wx9) this.d, (byte) 2), 200L);
    }

    public final void g(s7d s7dVar) {
        if (((s7d) this.b) != s7dVar) {
            return;
        }
        q7d q7dVar = (q7d) this.c;
        if (q7dVar != null) {
            bm.r(q7dVar);
            this.c = null;
        }
        q7d q7dVar2 = (q7d) this.d;
        if (q7dVar2 != null) {
            bm.r(q7dVar2);
            this.d = null;
        }
        synchronized (x7d.y) {
            x7d x7dVar = x7d.A;
            if (x7dVar != null) {
                x7dVar.q();
                x7d.A = null;
            }
        }
        this.b = null;
        s7dVar.c.run(-1L);
        q();
    }

    @Override
    public final Object mo9get() {
        return new pm4((sl4) ((bw5) this.a).a, (bja) ((e59) this.b).mo9get(), (tz2) ((bw5) this.c).a, (zia) ((e59) this.d).mo9get());
    }

    @Override
    public final vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    public final cob i(h9 h9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cob cobVar = (cob) arrayList.get(i);
            if (cobVar != null && cobVar.b == h9Var) {
                return cobVar;
            }
        }
        cob cobVar2 = new cob((Context) this.b, h9Var);
        arrayList.add(cobVar2);
        return cobVar2;
    }

    @Override
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new ys8(eVar, 3, true));
    }

    @Override
    public final void k(Throwable th) {
        ((k57) this.d).c.remove((p27) this.a);
        d8f.a((tp5) this.c);
    }

    public final boolean l() {
        return ((ArrayList) this.c).isEmpty();
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, enb enbVar, uv2 uv2Var) {
        v63 v63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        ye8 ye8Var = (ye8) this.c;
        int[] iArr = ye8Var.b;
        z58 z58Var = ye8Var.a;
        z58 z58Var2 = (z58) this.b;
        z58 z58Var3 = (z58) this.a;
        z58Var3.L(i + i2, bArr);
        z58Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (wkc.R(z58Var3, z58Var2, inflater)) {
            z58Var3.L(z58Var2.c, z58Var2.a);
        }
        int i8 = 0;
        ye8Var.d = 0;
        ye8Var.e = 0;
        ye8Var.f = 0;
        ye8Var.g = 0;
        ye8Var.h = 0;
        ye8Var.i = 0;
        z58Var.K(0);
        ye8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (z58Var3.a() >= 3) {
            int i9 = z58Var3.c;
            int A2 = z58Var3.A();
            int H = z58Var3.H();
            int i10 = z58Var3.b + H;
            if (i10 > i9) {
                z58Var3.N(i9);
                i3 = i8;
                v63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                z58Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = z58Var3.A();
                                    char c2 = c;
                                    double A4 = z58Var3.A();
                                    double A5 = z58Var3.A() - 128;
                                    double A6 = z58Var3.A() - 128;
                                    iArr[A3] = (z58Var3.A() << 24) | (wkc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (wkc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | wkc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    ye8Var = ye8Var;
                                }
                                ye8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                z58Var3.O(3);
                                if ((z58Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = z58Var3.D()) >= 4) {
                                        ye8Var.h = z58Var3.H();
                                        ye8Var.i = z58Var3.H();
                                        z58Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = z58Var.b;
                                int i15 = z58Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    z58Var3.k(i14, min, z58Var.a);
                                    z58Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                ye8Var.d = z58Var3.H();
                                ye8Var.e = z58Var3.H();
                                z58Var3.O(11);
                                ye8Var.f = z58Var3.H();
                                ye8Var.g = z58Var3.H();
                                break;
                            }
                            break;
                    }
                    v63Var = null;
                    i3 = 0;
                } else {
                    if (ye8Var.d != 0 && ye8Var.e != 0 && ye8Var.h != 0 && ye8Var.i != 0 && (i4 = z58Var.c) != 0 && z58Var.b == i4 && ye8Var.c) {
                        z58Var.N(0);
                        int i16 = ye8Var.h * ye8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = z58Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = z58Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | z58Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[z58Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, ye8Var.h, ye8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = ye8Var.d;
                        float f3 = ye8Var.e;
                        v63Var = new v63(null, null, null, createBitmap, ye8Var.g / f3, 0, 0, ye8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, ye8Var.h / f2, ye8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        v63Var = null;
                    }
                    i3 = 0;
                    ye8Var.d = 0;
                    ye8Var.e = 0;
                    ye8Var.f = 0;
                    ye8Var.g = 0;
                    ye8Var.h = 0;
                    ye8Var.i = 0;
                    z58Var.K(0);
                    ye8Var.c = false;
                }
                z58Var3.N(i10);
            }
            if (v63Var != null) {
                arrayList.add(v63Var);
            }
            i8 = i3;
        }
        uv2Var.accept(new y63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final boolean n(h9 h9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(i(h9Var), new g87((Context) this.b, (hob) menuItem));
    }

    public final boolean o(h9 h9Var, y77 y77Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        cob i = i(h9Var);
        hua huaVar = (hua) this.d;
        Menu menu = (Menu) huaVar.get(y77Var);
        if (menu == null) {
            menu = new w87((Context) this.b, y77Var);
            huaVar.put(y77Var, menu);
        }
        return callback.onCreateActionMode(i, menu);
    }

    @Override
    public final void onSuccess(Object obj) {
        n27 n27Var = (n27) obj;
        tp5 tp5Var = (tp5) this.c;
        q37 q37Var = (q37) this.b;
        k57 k57Var = (k57) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = k57Var.c;
        j37 j37Var = k57Var.b;
        p27 p27Var = (p27) this.a;
        copyOnWriteArraySet.remove(p27Var);
        boolean z = false;
        try {
            if (!q37Var.i()) {
                d57 d57Var = (d57) p27Var.e;
                d57Var.getClass();
                IBinder asBinder = d57Var.a.asBinder();
                n27Var.getClass();
                if (j37Var.b0(p27Var)) {
                    ood.f("MediaSessionStub", "Controller " + p27Var + " has sent connection request multiple times");
                }
                j37Var.d(asBinder, p27Var, n27Var.a, n27Var.b);
                e01 U = j37Var.U(p27Var);
                if (U == null) {
                    ood.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    q37Var.t();
                    po8 po8Var = q37Var.t;
                    lo8 lo8Var = q37Var.s;
                    q37Var.t();
                    ao8 ao8Var = n27Var.b;
                    lo8 a0 = k57Var.a0(k57Var.b0(lo8Var));
                    if (j37Var.b0(p27Var)) {
                        o0c o0cVar = a0.j;
                        rac racVar = a0.F;
                        j37Var.F0();
                        zu2 zu2Var = (zu2) ((ot) j37Var.c).get(p27Var);
                        if (zu2Var != null) {
                            zu2Var.h = o0cVar;
                            zu2Var.i = racVar;
                        }
                    }
                    MediaSession.Token token = ((y27) q37Var.h.p.b).c.b;
                    q37Var.t();
                    cu5 cu5Var = n27Var.c;
                    if (cu5Var == null) {
                        q37Var.t();
                        cu5Var = q37Var.y;
                    }
                    cu5 cu5Var2 = n27Var.d;
                    if (cu5Var2 == null) {
                        q37Var.t();
                        cu5Var2 = q37Var.z;
                    }
                    q37Var.t();
                    cu5 cu5Var3 = cu5Var;
                    mh9 mh9Var = q37Var.r;
                    cu5 cu5Var4 = cu5Var2;
                    iha ihaVar = n27Var.a;
                    ao8 q = po8Var.q();
                    Bundle bundle = new Bundle(q37Var.j.a.d);
                    Bundle bundle2 = n27Var.e;
                    if (bundle2 == null) {
                        q37Var.t();
                        bundle2 = q37Var.A;
                    }
                    cv2 cv2Var = new cv2(k57Var, cu5Var3, cu5Var4, mh9Var, ihaVar, ao8Var, q, bundle, bundle2, a0, token);
                    if (!q37Var.i()) {
                        try {
                            ((sp5) tp5Var).a(U.d(), cv2Var.a(p27Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!q37Var.x || !q37.j(p27Var)) {
                                q37Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        d8f.a(tp5Var);
                        return;
                    }
                }
            }
            d8f.a(tp5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                d8f.a(tp5Var);
            }
            throw th;
        }
    }

    public final sr3 p(String str) {
        if (str != null) {
            xr3 xr3Var = new xr3((ArrayList) this.a, (hv5) this.c, (ArrayList) this.b);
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
                xr3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                xr3Var.i(str.substring(i));
            }
            xr3Var.f(xr3Var.n);
            gv5 T1 = xr3Var.j.T1(new kt4(xr3Var.k, xr3Var.m, (byte) 4));
            for (y1 y1Var : xr3Var.o) {
                y1Var.g(T1);
            }
            sr3 sr3Var = (sr3) xr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return sr3Var;
            }
            throw j07.l(it);
        }
        c9d.i("input must not be null");
        return null;
    }

    public final void q() {
        boolean z;
        if (((s7d) this.b) == null) {
            s7d s7dVar = (s7d) ((ArrayDeque) this.a).pollFirst();
            this.b = s7dVar;
            if (s7dVar != null) {
                int i = 0;
                q7d q7dVar = new q7d(this, s7dVar, (byte) 0);
                this.c = q7dVar;
                bm.g3(q7dVar, 10000L);
                u59 u59Var = s7dVar.b;
                String str = u59Var.b;
                String str2 = u59Var.f;
                r7d r7dVar = new r7d(this, s7dVar);
                kv9 k = x7d.k(str);
                byte[] f2 = x7d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = j8d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        mf4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (x7d.y) {
                            x7d x7dVar = x7d.A;
                            if (x7dVar != null) {
                                x7dVar.q();
                                x7d.A = null;
                            }
                            try {
                                x7d x7dVar2 = new x7d(k, str2, f2);
                                x7d.A = x7dVar2;
                                x7dVar2.x = r7dVar;
                                ss ssVar = ss.f;
                                if (ssVar != null) {
                                    ssVar.d.add(x7dVar2);
                                }
                                x7dVar2.j.execute(new u7d(x7dVar2, (byte) 1));
                                bm.f3(new u7d(x7dVar2, (byte) 2));
                                i = x7d.A.i.getLocalPort();
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                                x7d x7dVar3 = x7d.A;
                                if (x7dVar3 != null) {
                                    x7dVar3.q();
                                    x7d.A = null;
                                }
                            }
                        }
                    }
                }
                s7dVar.d = i;
                if (i == 0) {
                    g(s7dVar);
                }
            }
        }
    }

    @Override
    public final int r() {
        return 2;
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

    public final synchronized void t(iwa iwaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    iwa iwaVar2 = (iwa) obj;
                    if (iwaVar2 != iwaVar) {
                        iwaVar2.a(new InterruptedException());
                        iwaVar2.interrupt();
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

    public t7d(byte b) {
        switch (b) {
            case 12:
                this.a = new z58();
                this.b = new z58();
                this.c = new ye8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public t7d(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public t7d(dv7 dv7Var, zu7 zu7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = dv7Var;
        this.b = zu7Var;
    }
}
