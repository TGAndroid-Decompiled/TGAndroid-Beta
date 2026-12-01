package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rda implements vu4, kr7, ujb, dg9 {
    public static rda e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public rda(Typeface typeface, kj7 kj7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = kj7Var;
        this.c = new mj7(1024);
        int a = kj7Var.a(6);
        if (a != 0) {
            int i6 = a + kj7Var.a;
            i = kj7Var.b.getInt(kj7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = kj7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + kj7Var.a;
            i2 = kj7Var.b.getInt(kj7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            zy3 zy3Var = new zy3(this, i8);
            jj7 b = zy3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            jj7 b2 = zy3Var.b();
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
                mj7 mj7Var = (mj7) this.c;
                jj7 b3 = zy3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                mj7Var.a(zy3Var, 0, i5 - 1);
            } else {
                ue6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public static void D(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static synchronized rda t() {
        rda rdaVar;
        synchronized (rda.class) {
            rdaVar = e;
            if (rdaVar == null) {
                rdaVar = new rda((byte) 0);
                e = rdaVar;
            }
        }
        return rdaVar;
    }

    public final boolean A(f9 f9Var, k57 k57Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        rkb o = o(f9Var);
        uqa uqaVar = (uqa) this.d;
        Menu menu = (Menu) uqaVar.get(k57Var);
        if (menu == null) {
            menu = new i67((Context) this.b, k57Var);
            uqaVar.put(k57Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    @Override
    public final void B(byte[] bArr, int i, int i2, tjb tjbVar, ru2 ru2Var) {
        s53 s53Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        nb8 nb8Var = (nb8) this.c;
        int[] iArr = nb8Var.b;
        m28 m28Var = nb8Var.a;
        m28 m28Var2 = (m28) this.b;
        m28 m28Var3 = (m28) this.a;
        m28Var3.L(i + i2, bArr);
        m28Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (jhc.R(m28Var3, m28Var2, inflater)) {
            m28Var3.L(m28Var2.c, m28Var2.a);
        }
        int i8 = 0;
        nb8Var.d = 0;
        nb8Var.e = 0;
        nb8Var.f = 0;
        nb8Var.g = 0;
        nb8Var.h = 0;
        nb8Var.i = 0;
        m28Var.K(0);
        nb8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (m28Var3.a() >= 3) {
            int i9 = m28Var3.c;
            int A2 = m28Var3.A();
            int H = m28Var3.H();
            int i10 = m28Var3.b + H;
            if (i10 > i9) {
                m28Var3.N(i9);
                i3 = i8;
                s53Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                m28Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = m28Var3.A();
                                    char c2 = c;
                                    double A4 = m28Var3.A();
                                    double A5 = m28Var3.A() - 128;
                                    double A6 = m28Var3.A() - 128;
                                    iArr[A3] = (m28Var3.A() << 24) | (jhc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (jhc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | jhc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    nb8Var = nb8Var;
                                }
                                nb8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                m28Var3.O(3);
                                if ((m28Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = m28Var3.D()) >= 4) {
                                        nb8Var.h = m28Var3.H();
                                        nb8Var.i = m28Var3.H();
                                        m28Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = m28Var.b;
                                int i15 = m28Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    m28Var3.k(i14, min, m28Var.a);
                                    m28Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                nb8Var.d = m28Var3.H();
                                nb8Var.e = m28Var3.H();
                                m28Var3.O(11);
                                nb8Var.f = m28Var3.H();
                                nb8Var.g = m28Var3.H();
                                break;
                            }
                            break;
                    }
                    s53Var = null;
                    i3 = 0;
                } else {
                    if (nb8Var.d != 0 && nb8Var.e != 0 && nb8Var.h != 0 && nb8Var.i != 0 && (i4 = m28Var.c) != 0 && m28Var.b == i4 && nb8Var.c) {
                        m28Var.N(0);
                        int i16 = nb8Var.h * nb8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = m28Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = m28Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | m28Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[m28Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, nb8Var.h, nb8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = nb8Var.d;
                        float f3 = nb8Var.e;
                        s53Var = new s53(null, null, null, createBitmap, nb8Var.g / f3, 0, 0, nb8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, nb8Var.h / f2, nb8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        s53Var = null;
                    }
                    i3 = 0;
                    nb8Var.d = 0;
                    nb8Var.e = 0;
                    nb8Var.f = 0;
                    nb8Var.g = 0;
                    nb8Var.h = 0;
                    nb8Var.i = 0;
                    m28Var.K(0);
                    nb8Var.c = false;
                }
                m28Var3.N(i10);
            }
            if (s53Var != null) {
                arrayList.add(s53Var);
            }
            i8 = i3;
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final pq3 C(String str) {
        if (str != null) {
            uq3 uq3Var = new uq3((ArrayList) this.a, (us5) this.c, (ArrayList) this.b);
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
                uq3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                uq3Var.i(str.substring(i));
            }
            uq3Var.f(uq3Var.n);
            ts5 f1 = uq3Var.j.f1(new ap4(uq3Var.k, uq3Var.m, (byte) 5));
            for (y1 y1Var : uq3Var.o) {
                y1Var.g(f1);
            }
            pq3 pq3Var = (pq3) uq3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return pq3Var;
            }
            throw sw6.l(it);
        }
        s5d.j("input must not be null");
        return null;
    }

    public final java.lang.Object E(defpackage.ey2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rda.E(ey2):java.lang.Object");
    }

    public final hh0 F(List list) {
        hh0 hh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (hh0) zve.a(f2, null);
        }
        Collections.sort(f2, new sa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((hh0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            hh0 hh0Var2 = (hh0) f2.get(i3);
            if (i2 != hh0Var2.c) {
                if (arrayList.size() == 1) {
                    return (hh0) f2.get(0);
                }
            } else {
                arrayList.add(new Pair(hh0Var2.b, Integer.valueOf(hh0Var2.d)));
                i3++;
            }
        }
        hh0 hh0Var3 = (hh0) hashMap.get(arrayList);
        if (hh0Var3 == null) {
            List subList = f2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((hh0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.d).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    hh0Var = (hh0) subList.get(i);
                    i6 += hh0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    hh0Var = (hh0) zve.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, hh0Var);
            return hh0Var;
        }
        return hh0Var3;
    }

    public final synchronized void G(Exception exc) {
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

    public final Bundle H(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public final synchronized void I(xsa xsaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xsa xsaVar2 = (xsa) obj;
                    if (xsaVar2 != xsaVar) {
                        xsaVar2.a(new InterruptedException());
                        xsaVar2.interrupt();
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
    public final int L() {
        return 2;
    }

    @Override
    public final void a() {
        bn7 bn7Var = (bn7) this.c;
        if (((jr7) this.b) == null) {
            return;
        }
        rda rdaVar = (rda) this.d;
        if (rdaVar != null) {
            rdaVar.a();
            this.d = null;
        }
        int i = bn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            nr7 nr7Var = (nr7) this.a;
            jr7 jr7Var = (jr7) this.b;
            if (i2 >= 0 && i2 < bn7Var.b) {
                nr7Var.n(jr7Var, bn7Var.a[i2]);
            } else {
                ue6.g(bn7Var.b - 1, mm9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        bn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final rda b(int i) {
        if (((jr7) this.b) == null) {
            return this;
        }
        bn7 bn7Var = (bn7) this.c;
        int i2 = bn7Var.b + 1;
        int[] iArr = bn7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            bn7Var.a = iArr;
        }
        int i3 = bn7Var.b;
        iArr[i3] = i;
        bn7Var.b = i3 + 1;
        ((nr7) this.a).a((jr7) this.b, i);
        return this;
    }

    public final void c(gr4 gr4Var) {
        if (!((ArrayList) this.a).contains(gr4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(gr4Var);
            }
            gr4Var.w = true;
            return;
        }
        kk4.h(gr4Var, "Fragment already added: ");
    }

    public final rda d(int i) {
        if (((jr7) this.b) == null) {
            return this;
        }
        rda rdaVar = (rda) this.d;
        if (rdaVar == null) {
            rdaVar = new rda(nr7.e(), (jr7) this.b);
            this.d = rdaVar;
        }
        rdaVar.b(i);
        return this;
    }

    @Override
    public final void e() {
        gl.e3(new yf9((e) this.a, (Context) this.b, (ysb) this.c, (iq9) this.d, (byte) 2), 200L);
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        D(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        D(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            hh0 hh0Var = (hh0) list.get(i);
            if (!hashMap.containsKey(hh0Var.b) && !hashMap2.containsKey(Integer.valueOf(hh0Var.c))) {
                arrayList.add(hh0Var);
            }
        }
        return arrayList;
    }

    public final b40 g() {
        z27 z27Var;
        boolean z;
        if (!((cxb) this.c).p() && (z27Var = (z27) this.d) != null) {
            if (((cxb) this.c).b(z27Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            x1f.f(z);
        }
        return new b40(this);
    }

    @Override
    public final void h() {
        gl.e3(new f49((e) this.a, (iq9) this.d, (byte) 18), 200L);
    }

    public final java.lang.Object i(defpackage.ey2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rda.i(ey2):java.lang.Object");
    }

    public final void j(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((xd) this.c).b;
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                fc4 fc4Var = new fc4(j3, j2, i, "list_view", null, "chat_list", null, cc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                fc4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = cc4.i(i2);
                if (i3 != null) {
                    cc4.e.postRunnable(new vb4(i3, fc4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void k(Throwable th) {
        ((w27) this.d).c.remove((b07) this.a);
        k4f.a((hn5) this.c);
    }

    public final gr4 l(String str) {
        ws4 ws4Var = (ws4) ((HashMap) this.b).get(str);
        if (ws4Var != null) {
            return ws4Var.c;
        }
        return null;
    }

    @Override
    public final void m() {
        e eVar = (e) this.a;
        eVar.showDialog(new np8(eVar, 3, true));
    }

    public final gr4 n(String str) {
        for (ws4 ws4Var : ((HashMap) this.b).values()) {
            if (ws4Var != null) {
                gr4 gr4Var = ws4Var.c;
                if (!str.equals(gr4Var.e)) {
                    gr4Var = gr4Var.M.c.n(str);
                }
                if (gr4Var != null) {
                    return gr4Var;
                }
            }
        }
        return null;
    }

    public final rkb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rkb rkbVar = (rkb) arrayList.get(i);
            if (rkbVar != null && rkbVar.b == f9Var) {
                return rkbVar;
            }
        }
        rkb rkbVar2 = new rkb((Context) this.b, f9Var);
        arrayList.add(rkbVar2);
        return rkbVar2;
    }

    @Override
    public final void onSuccess(Object obj) {
        zz6 zz6Var = (zz6) obj;
        hn5 hn5Var = (hn5) this.c;
        c17 c17Var = (c17) this.b;
        w27 w27Var = (w27) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = w27Var.c;
        v07 v07Var = w27Var.b;
        b07 b07Var = (b07) this.a;
        copyOnWriteArraySet.remove(b07Var);
        boolean z = false;
        try {
            if (!c17Var.i()) {
                p27 p27Var = (p27) b07Var.e;
                p27Var.getClass();
                IBinder asBinder = p27Var.a.asBinder();
                zz6Var.getClass();
                if (v07Var.Y(b07Var)) {
                    ald.f("MediaSessionStub", "Controller " + b07Var + " has sent connection request multiple times");
                }
                v07Var.f(asBinder, b07Var, zz6Var.a, zz6Var.b);
                hz0 S = v07Var.S(b07Var);
                if (S == null) {
                    ald.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    c17Var.t();
                    cl8 cl8Var = c17Var.t;
                    yk8 yk8Var = c17Var.s;
                    c17Var.t();
                    nk8 nk8Var = zz6Var.b;
                    yk8 a0 = w27Var.a0(w27Var.b0(yk8Var));
                    if (v07Var.Y(b07Var)) {
                        cxb cxbVar = a0.j;
                        i7c i7cVar = a0.F;
                        v07Var.F0();
                        xt2 xt2Var = (xt2) ((os) v07Var.c).get(b07Var);
                        if (xt2Var != null) {
                            xt2Var.h = cxbVar;
                            xt2Var.i = i7cVar;
                        }
                    }
                    MediaSession.Token token = ((k07) c17Var.h.p.b).c.b;
                    c17Var.t();
                    pr5 pr5Var = zz6Var.c;
                    if (pr5Var == null) {
                        c17Var.t();
                        pr5Var = c17Var.y;
                    }
                    pr5 pr5Var2 = zz6Var.d;
                    if (pr5Var2 == null) {
                        c17Var.t();
                        pr5Var2 = c17Var.z;
                    }
                    c17Var.t();
                    pr5 pr5Var3 = pr5Var;
                    ce9 ce9Var = c17Var.r;
                    pr5 pr5Var4 = pr5Var2;
                    fea feaVar = zz6Var.a;
                    nk8 q = cl8Var.q();
                    Bundle bundle = new Bundle(c17Var.j.a.d);
                    Bundle bundle2 = zz6Var.e;
                    if (bundle2 == null) {
                        c17Var.t();
                        bundle2 = c17Var.A;
                    }
                    au2 au2Var = new au2(w27Var, pr5Var3, pr5Var4, ce9Var, feaVar, nk8Var, q, bundle, bundle2, a0, token);
                    if (!c17Var.i()) {
                        try {
                            ((gn5) hn5Var).a(S.d(), au2Var.a(b07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!c17Var.x || !c17.j(b07Var)) {
                                c17Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        k4f.a(hn5Var);
                        return;
                    }
                }
            }
            k4f.a(hn5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                k4f.a(hn5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (ws4 ws4Var : ((HashMap) this.b).values()) {
            if (ws4Var != null) {
                arrayList.add(ws4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (ws4 ws4Var : ((HashMap) this.b).values()) {
            if (ws4Var != null) {
                arrayList.add(ws4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List r() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    @Override
    public final kjb s(int i, int i2, byte[] bArr) {
        return mm9.c(this, bArr, i2);
    }

    public final boolean u(Context context) {
        boolean z;
        if (((Boolean) this.c) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = Boolean.valueOf(z);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean v(Context context) {
        boolean z;
        Boolean bool = (Boolean) this.b;
        if (bool == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            this.b = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.b).booleanValue();
    }

    public final void w(ws4 ws4Var) {
        gr4 gr4Var = ws4Var.c;
        String str = gr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(gr4Var.e, ws4Var);
        if (js4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + gr4Var);
        }
    }

    public final void x(ws4 ws4Var) {
        HashMap hashMap = (HashMap) this.b;
        gr4 gr4Var = ws4Var.c;
        if (gr4Var.T) {
            ((ms4) this.d).f(gr4Var);
        }
        if (hashMap.get(gr4Var.e) == ws4Var && ((ws4) hashMap.put(gr4Var.e, null)) != null && js4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + gr4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            j(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new s57((Context) this.b, (wkb) menuItem));
    }

    @Override
    public final void reset() {
    }

    public rda(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public rda(byte b) {
        switch (b) {
            case 3:
                Random random = new Random();
                this.c = new HashMap();
                this.d = random;
                this.a = new HashMap();
                this.b = new HashMap();
                return;
            case 6:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 12:
                this.a = new m28();
                this.b = new m28();
                this.c = new nb8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public rda(kq4 kq4Var) {
        this.a = kq4Var;
        this.b = null;
        this.c = cxb.a;
        this.d = null;
    }

    public rda(nr7 nr7Var, jr7 jr7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = nr7Var;
        this.b = jr7Var;
    }
}
