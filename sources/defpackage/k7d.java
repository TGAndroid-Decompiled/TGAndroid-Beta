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
public final class k7d implements t49, fw4, ou7, bnb, fj9 {
    public static volatile k7d e;
    public static final d58 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public k7d(Typeface typeface, ol7 ol7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = ol7Var;
        this.c = new ql7(1024);
        int a = ol7Var.a(6);
        if (a != 0) {
            int i6 = a + ol7Var.a;
            i = ol7Var.b.getInt(ol7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = ol7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + ol7Var.a;
            i2 = ol7Var.b.getInt(ol7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            a04 a04Var = new a04(this, i8);
            nl7 b = a04Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            nl7 b2 = a04Var.b();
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
                ql7 ql7Var = (ql7) this.c;
                nl7 b3 = a04Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                ql7Var.a(a04Var, 0, i5 - 1);
            } else {
                ih6.i("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    @Override
    public final void a() {
        cp7 cp7Var = (cp7) this.c;
        if (((nu7) this.b) == null) {
            return;
        }
        k7d k7dVar = (k7d) this.d;
        if (k7dVar != null) {
            k7dVar.a();
            this.d = null;
        }
        int i = cp7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ru7 ru7Var = (ru7) this.a;
            nu7 nu7Var = (nu7) this.b;
            if (i2 >= 0 && i2 < cp7Var.b) {
                ru7Var.n(nu7Var, cp7Var.a[i2]);
            } else {
                ih6.g(cp7Var.b - 1, gp9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        cp7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final k7d b(int i) {
        if (((nu7) this.b) == null) {
            return this;
        }
        cp7 cp7Var = (cp7) this.c;
        int i2 = cp7Var.b + 1;
        int[] iArr = cp7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            cp7Var.a = iArr;
        }
        int i3 = cp7Var.b;
        iArr[i3] = i;
        cp7Var.b = i3 + 1;
        ((ru7) this.a).a((nu7) this.b, i);
        return this;
    }

    public final k7d c(int i) {
        if (((nu7) this.b) == null) {
            return this;
        }
        k7d k7dVar = (k7d) this.d;
        if (k7dVar == null) {
            k7dVar = new k7d(ru7.e(), (nu7) this.b);
            this.d = k7dVar;
        }
        k7dVar.b(i);
        return this;
    }

    @Override
    public final void d() {
        am.g3(new aj9((e) this.a, (Context) this.b, (ewb) this.c, (nx9) this.d, (byte) 2), 200L);
    }

    public final void e(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.c;
        canvas.clipRect(0, 0, i, am.M(14.66f));
        RectF rectF = am.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, am.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (jh6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - am.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yh3 yh3Var = (yh3) arrayList.get(i2);
            M = zr8.D(4.0f, yh3Var.g, M);
            if (M < 0) {
                break;
            }
            if (jh6.a0) {
                canvas.translate(-yh3Var.g, 0.0f);
                yh3Var.a(canvas);
                canvas.translate(-am.M(4.0f), 0.0f);
            } else {
                yh3Var.a(canvas);
                canvas.translate(am.M(4.0f) + yh3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            yh3 yh3Var2 = (yh3) this.d;
            if (yh3Var2 == null || yh3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                ysb ysbVar = new ysb(gp9.k(size, "+"), 10.0f, am.o());
                ysbVar.q((xh3) this.a);
                obj.c = ysbVar;
                int M2 = am.M(9.32f);
                ysb ysbVar2 = obj.c;
                obj.g = M2 + ((int) ysbVar2.c);
                ysbVar2.h();
                int i3 = jwb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = jwb.x0(null, i3, false);
                this.d = obj;
                yh3Var2 = obj;
            }
            if (jh6.a0) {
                canvas.translate(-yh3Var2.g, 0.0f);
                ((yh3) this.d).a(canvas);
                canvas.translate(-am.M(4.0f), 0.0f);
            } else {
                yh3Var2.a(canvas);
                canvas.translate(am.M(4.0f) + ((yh3) this.d).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final void f() {
        am.g3(new yi9((e) this.a, (nx9) this.d, (byte) 2), 200L);
    }

    public final void g(j7d j7dVar) {
        if (((j7d) this.b) != j7dVar) {
            return;
        }
        h7d h7dVar = (h7d) this.c;
        if (h7dVar != null) {
            am.r(h7dVar);
            this.c = null;
        }
        h7d h7dVar2 = (h7d) this.d;
        if (h7dVar2 != null) {
            am.r(h7dVar2);
            this.d = null;
        }
        synchronized (o7d.y) {
            o7d o7dVar = o7d.A;
            if (o7dVar != null) {
                o7dVar.q();
                o7d.A = null;
            }
        }
        this.b = null;
        j7dVar.c.run(-1L);
        p();
    }

    @Override
    public final Object mo8get() {
        return new pm4((sl4) ((u9) this.a).a, (uia) ((t49) this.b).mo8get(), (qz2) ((u9) this.c).a, (sia) ((t49) this.d).mo8get());
    }

    public final ynb h(h9 h9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ynb ynbVar = (ynb) arrayList.get(i);
            if (ynbVar != null && ynbVar.b == h9Var) {
                return ynbVar;
            }
        }
        ynb ynbVar2 = new ynb((Context) this.b, h9Var);
        arrayList.add(ynbVar2);
        return ynbVar2;
    }

    @Override
    public final rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    @Override
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new os8(eVar, 3, true));
    }

    @Override
    public final void k(Throwable th) {
        ((y47) this.d).c.remove((d27) this.a);
        u7f.a((sp5) this.c);
    }

    public final boolean l() {
        return ((ArrayList) this.c).isEmpty();
    }

    public final boolean m(h9 h9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(h(h9Var), new u77((Context) this.b, (dob) menuItem));
    }

    public final boolean n(h9 h9Var, m77 m77Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        ynb h = h(h9Var);
        aua auaVar = (aua) this.d;
        Menu menu = (Menu) auaVar.get(m77Var);
        if (menu == null) {
            menu = new k87((Context) this.b, m77Var);
            auaVar.put(m77Var, menu);
        }
        return callback.onCreateActionMode(h, menu);
    }

    public final rr3 o(String str) {
        if (str != null) {
            vr3 vr3Var = new vr3((ArrayList) this.a, (gv5) this.c, (ArrayList) this.b);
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
                vr3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                vr3Var.i(str.substring(i));
            }
            vr3Var.f(vr3Var.n);
            fv5 Y1 = vr3Var.j.Y1(new it4(vr3Var.k, vr3Var.m, (byte) 4));
            for (y1 y1Var : vr3Var.o) {
                y1Var.g(Y1);
            }
            rr3 rr3Var = (rr3) vr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return rr3Var;
            }
            throw xz6.l(it);
        }
        t8d.i("input must not be null");
        return null;
    }

    @Override
    public final void onSuccess(Object obj) {
        b27 b27Var = (b27) obj;
        sp5 sp5Var = (sp5) this.c;
        e37 e37Var = (e37) this.b;
        y47 y47Var = (y47) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = y47Var.c;
        x27 x27Var = y47Var.b;
        d27 d27Var = (d27) this.a;
        copyOnWriteArraySet.remove(d27Var);
        boolean z = false;
        try {
            if (!e37Var.i()) {
                r47 r47Var = (r47) d27Var.e;
                r47Var.getClass();
                IBinder asBinder = r47Var.a.asBinder();
                b27Var.getClass();
                if (x27Var.X(d27Var)) {
                    hod.f("MediaSessionStub", "Controller " + d27Var + " has sent connection request multiple times");
                }
                x27Var.d(asBinder, d27Var, b27Var.a, b27Var.b);
                e01 R = x27Var.R(d27Var);
                if (R == null) {
                    hod.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    e37Var.t();
                    fo8 fo8Var = e37Var.t;
                    bo8 bo8Var = e37Var.s;
                    e37Var.t();
                    qn8 qn8Var = b27Var.b;
                    bo8 a0 = y47Var.a0(y47Var.b0(bo8Var));
                    if (x27Var.X(d27Var)) {
                        j0c j0cVar = a0.j;
                        lac lacVar = a0.F;
                        x27Var.F0();
                        yu2 yu2Var = (yu2) ((ot) x27Var.c).get(d27Var);
                        if (yu2Var != null) {
                            yu2Var.h = j0cVar;
                            yu2Var.i = lacVar;
                        }
                    }
                    MediaSession.Token token = ((m27) e37Var.h.p.b).c.b;
                    e37Var.t();
                    bu5 bu5Var = b27Var.c;
                    if (bu5Var == null) {
                        e37Var.t();
                        bu5Var = e37Var.y;
                    }
                    bu5 bu5Var2 = b27Var.d;
                    if (bu5Var2 == null) {
                        e37Var.t();
                        bu5Var2 = e37Var.z;
                    }
                    e37Var.t();
                    bu5 bu5Var3 = bu5Var;
                    dh9 dh9Var = e37Var.r;
                    bu5 bu5Var4 = bu5Var2;
                    aha ahaVar = b27Var.a;
                    qn8 q = fo8Var.q();
                    Bundle bundle = new Bundle(e37Var.j.a.d);
                    Bundle bundle2 = b27Var.e;
                    if (bundle2 == null) {
                        e37Var.t();
                        bundle2 = e37Var.A;
                    }
                    bv2 bv2Var = new bv2(y47Var, bu5Var3, bu5Var4, dh9Var, ahaVar, qn8Var, q, bundle, bundle2, a0, token);
                    if (!e37Var.i()) {
                        try {
                            ((rp5) sp5Var).a(R.d(), bv2Var.a(d27Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!e37Var.x || !e37.j(d27Var)) {
                                e37Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        u7f.a(sp5Var);
                        return;
                    }
                }
            }
            u7f.a(sp5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                u7f.a(sp5Var);
            }
            throw th;
        }
    }

    public final void p() {
        boolean z;
        if (((j7d) this.b) == null) {
            j7d j7dVar = (j7d) ((ArrayDeque) this.a).pollFirst();
            this.b = j7dVar;
            if (j7dVar != null) {
                int i = 0;
                h7d h7dVar = new h7d(this, j7dVar, (byte) 0);
                this.c = h7dVar;
                am.g3(h7dVar, 10000L);
                k59 k59Var = j7dVar.b;
                String str = k59Var.b;
                String str2 = k59Var.f;
                i7d i7dVar = new i7d(this, j7dVar);
                op9 k = o7d.k(str);
                byte[] f2 = o7d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = a8d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        lf4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (o7d.y) {
                            o7d o7dVar = o7d.A;
                            if (o7dVar != null) {
                                o7dVar.q();
                                o7d.A = null;
                            }
                            try {
                                o7d o7dVar2 = new o7d(k, str2, f2);
                                o7d.A = o7dVar2;
                                o7dVar2.x = i7dVar;
                                ss ssVar = ss.f;
                                if (ssVar != null) {
                                    ssVar.d.add(o7dVar2);
                                }
                                o7dVar2.j.execute(new l7d(o7dVar2, (byte) 1));
                                am.f3(new l7d(o7dVar2, (byte) 2));
                                i = o7d.A.i.getLocalPort();
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                                o7d o7dVar3 = o7d.A;
                                if (o7dVar3 != null) {
                                    o7dVar3.q();
                                    o7d.A = null;
                                }
                            }
                        }
                    }
                }
                j7dVar.d = i;
                if (i == 0) {
                    g(j7dVar);
                }
            }
        }
    }

    public final synchronized void q(Exception exc) {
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

    @Override
    public final void r(byte[] bArr, int i, int i2, anb anbVar, sv2 sv2Var) {
        t63 t63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        pe8 pe8Var = (pe8) this.c;
        int[] iArr = pe8Var.b;
        o58 o58Var = pe8Var.a;
        o58 o58Var2 = (o58) this.b;
        o58 o58Var3 = (o58) this.a;
        o58Var3.L(i + i2, bArr);
        o58Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (nkc.R(o58Var3, o58Var2, inflater)) {
            o58Var3.L(o58Var2.c, o58Var2.a);
        }
        int i8 = 0;
        pe8Var.d = 0;
        pe8Var.e = 0;
        pe8Var.f = 0;
        pe8Var.g = 0;
        pe8Var.h = 0;
        pe8Var.i = 0;
        o58Var.K(0);
        pe8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (o58Var3.a() >= 3) {
            int i9 = o58Var3.c;
            int A2 = o58Var3.A();
            int H = o58Var3.H();
            int i10 = o58Var3.b + H;
            if (i10 > i9) {
                o58Var3.N(i9);
                i3 = i8;
                t63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                o58Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = o58Var3.A();
                                    char c2 = c;
                                    double A4 = o58Var3.A();
                                    double A5 = o58Var3.A() - 128;
                                    double A6 = o58Var3.A() - 128;
                                    iArr[A3] = (o58Var3.A() << 24) | (nkc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (nkc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | nkc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    pe8Var = pe8Var;
                                }
                                pe8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                o58Var3.O(3);
                                if ((o58Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = o58Var3.D()) >= 4) {
                                        pe8Var.h = o58Var3.H();
                                        pe8Var.i = o58Var3.H();
                                        o58Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = o58Var.b;
                                int i15 = o58Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    o58Var3.k(i14, min, o58Var.a);
                                    o58Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                pe8Var.d = o58Var3.H();
                                pe8Var.e = o58Var3.H();
                                o58Var3.O(11);
                                pe8Var.f = o58Var3.H();
                                pe8Var.g = o58Var3.H();
                                break;
                            }
                            break;
                    }
                    t63Var = null;
                    i3 = 0;
                } else {
                    if (pe8Var.d != 0 && pe8Var.e != 0 && pe8Var.h != 0 && pe8Var.i != 0 && (i4 = o58Var.c) != 0 && o58Var.b == i4 && pe8Var.c) {
                        o58Var.N(0);
                        int i16 = pe8Var.h * pe8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = o58Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = o58Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | o58Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[o58Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, pe8Var.h, pe8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = pe8Var.d;
                        float f3 = pe8Var.e;
                        t63Var = new t63(null, null, null, createBitmap, pe8Var.g / f3, 0, 0, pe8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, pe8Var.h / f2, pe8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        t63Var = null;
                    }
                    i3 = 0;
                    pe8Var.d = 0;
                    pe8Var.e = 0;
                    pe8Var.f = 0;
                    pe8Var.g = 0;
                    pe8Var.h = 0;
                    pe8Var.i = 0;
                    o58Var.K(0);
                    pe8Var.c = false;
                }
                o58Var3.N(i10);
            }
            if (t63Var != null) {
                arrayList.add(t63Var);
            }
            i8 = i3;
        }
        sv2Var.accept(new w63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int s() {
        return 2;
    }

    public final synchronized void t(cwa cwaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cwa cwaVar2 = (cwa) obj;
                    if (cwaVar2 != cwaVar) {
                        cwaVar2.a(new InterruptedException());
                        cwaVar2.interrupt();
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

    public k7d(byte b) {
        switch (b) {
            case 12:
                this.a = new o58();
                this.b = new o58();
                this.c = new pe8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public k7d(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public k7d(ru7 ru7Var, nu7 nu7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = ru7Var;
        this.b = nu7Var;
    }
}
