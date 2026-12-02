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
public final class hea implements ov4, bs7, okb, ug9 {
    public static hea e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public hea(Typeface typeface, ek7 ek7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = ek7Var;
        this.c = new gk7(1024);
        int a = ek7Var.a(6);
        if (a != 0) {
            int i6 = a + ek7Var.a;
            i = ek7Var.b.getInt(ek7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = ek7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + ek7Var.a;
            i2 = ek7Var.b.getInt(ek7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            tz3 tz3Var = new tz3(this, i8);
            dk7 b = tz3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            dk7 b2 = tz3Var.b();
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
                gk7 gk7Var = (gk7) this.c;
                dk7 b3 = tz3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                gk7Var.a(tz3Var, 0, i5 - 1);
            } else {
                of6.i("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public static void C(long j, HashMap hashMap) {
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

    public static synchronized hea t() {
        hea heaVar;
        synchronized (hea.class) {
            heaVar = e;
            if (heaVar == null) {
                heaVar = new hea((byte) 0);
                e = heaVar;
            }
        }
        return heaVar;
    }

    public final boolean A(f9 f9Var, d67 d67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        llb o = o(f9Var);
        lra lraVar = (lra) this.d;
        Menu menu = (Menu) lraVar.get(d67Var);
        if (menu == null) {
            menu = new b77((Context) this.b, d67Var);
            lraVar.put(d67Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    public final jr3 B(String str) {
        if (str != null) {
            nr3 nr3Var = new nr3((ArrayList) this.a, (ot5) this.c, (ArrayList) this.b);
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
                nr3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                nr3Var.i(str.substring(i));
            }
            nr3Var.f(nr3Var.n);
            nt5 g1 = nr3Var.j.g1(new tp4(nr3Var.k, nr3Var.m, (byte) 5));
            for (y1 y1Var : nr3Var.o) {
                y1Var.g(g1);
            }
            jr3 jr3Var = (jr3) nr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return jr3Var;
            }
            throw ny6.l(it);
        }
        h7d.j("input must not be null");
        return null;
    }

    public final java.lang.Object D(defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hea.D(xy2):java.lang.Object");
    }

    @Override
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, kv2 kv2Var) {
        l63 l63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        ec8 ec8Var = (ec8) this.c;
        int[] iArr = ec8Var.b;
        d38 d38Var = ec8Var.a;
        d38 d38Var2 = (d38) this.b;
        d38 d38Var3 = (d38) this.a;
        d38Var3.L(i + i2, bArr);
        d38Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (hic.R(d38Var3, d38Var2, inflater)) {
            d38Var3.L(d38Var2.c, d38Var2.a);
        }
        int i8 = 0;
        ec8Var.d = 0;
        ec8Var.e = 0;
        ec8Var.f = 0;
        ec8Var.g = 0;
        ec8Var.h = 0;
        ec8Var.i = 0;
        d38Var.K(0);
        ec8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (d38Var3.a() >= 3) {
            int i9 = d38Var3.c;
            int A2 = d38Var3.A();
            int H = d38Var3.H();
            int i10 = d38Var3.b + H;
            if (i10 > i9) {
                d38Var3.N(i9);
                i3 = i8;
                l63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                d38Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = d38Var3.A();
                                    char c2 = c;
                                    double A4 = d38Var3.A();
                                    double A5 = d38Var3.A() - 128;
                                    double A6 = d38Var3.A() - 128;
                                    iArr[A3] = (d38Var3.A() << 24) | (hic.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (hic.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | hic.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    ec8Var = ec8Var;
                                }
                                ec8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                d38Var3.O(3);
                                if ((d38Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = d38Var3.D()) >= 4) {
                                        ec8Var.h = d38Var3.H();
                                        ec8Var.i = d38Var3.H();
                                        d38Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = d38Var.b;
                                int i15 = d38Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    d38Var3.k(i14, min, d38Var.a);
                                    d38Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                ec8Var.d = d38Var3.H();
                                ec8Var.e = d38Var3.H();
                                d38Var3.O(11);
                                ec8Var.f = d38Var3.H();
                                ec8Var.g = d38Var3.H();
                                break;
                            }
                            break;
                    }
                    l63Var = null;
                    i3 = 0;
                } else {
                    if (ec8Var.d != 0 && ec8Var.e != 0 && ec8Var.h != 0 && ec8Var.i != 0 && (i4 = d38Var.c) != 0 && d38Var.b == i4 && ec8Var.c) {
                        d38Var.N(0);
                        int i16 = ec8Var.h * ec8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = d38Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = d38Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | d38Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[d38Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, ec8Var.h, ec8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = ec8Var.d;
                        float f3 = ec8Var.e;
                        l63Var = new l63(null, null, null, createBitmap, ec8Var.g / f3, 0, 0, ec8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, ec8Var.h / f2, ec8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        l63Var = null;
                    }
                    i3 = 0;
                    ec8Var.d = 0;
                    ec8Var.e = 0;
                    ec8Var.f = 0;
                    ec8Var.g = 0;
                    ec8Var.h = 0;
                    ec8Var.i = 0;
                    d38Var.K(0);
                    ec8Var.c = false;
                }
                d38Var3.N(i10);
            }
            if (l63Var != null) {
                arrayList.add(l63Var);
            }
            i8 = i3;
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final uh0 F(List list) {
        uh0 uh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (uh0) ywe.a(f2, null);
        }
        Collections.sort(f2, new ta((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((uh0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            uh0 uh0Var2 = (uh0) f2.get(i3);
            if (i2 != uh0Var2.c) {
                if (arrayList.size() == 1) {
                    return (uh0) f2.get(0);
                }
            } else {
                arrayList.add(new Pair(uh0Var2.b, Integer.valueOf(uh0Var2.d)));
                i3++;
            }
        }
        uh0 uh0Var3 = (uh0) hashMap.get(arrayList);
        if (uh0Var3 == null) {
            List subList = f2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((uh0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.d).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    uh0Var = (uh0) subList.get(i);
                    i6 += uh0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    uh0Var = (uh0) ywe.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, uh0Var);
            return uh0Var;
        }
        return uh0Var3;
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

    public final synchronized void I(rta rtaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    rta rtaVar2 = (rta) obj;
                    if (rtaVar2 != rtaVar) {
                        rtaVar2.a(new InterruptedException());
                        rtaVar2.interrupt();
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
    public final int K() {
        return 2;
    }

    @Override
    public final void a() {
        rn7 rn7Var = (rn7) this.c;
        if (((as7) this.b) == null) {
            return;
        }
        hea heaVar = (hea) this.d;
        if (heaVar != null) {
            heaVar.a();
            this.d = null;
        }
        int i = rn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            es7 es7Var = (es7) this.a;
            as7 as7Var = (as7) this.b;
            if (i2 >= 0 && i2 < rn7Var.b) {
                es7Var.n(as7Var, rn7Var.a[i2]);
            } else {
                of6.g(rn7Var.b - 1, dn9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        rn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final hea b(int i) {
        if (((as7) this.b) == null) {
            return this;
        }
        rn7 rn7Var = (rn7) this.c;
        int i2 = rn7Var.b + 1;
        int[] iArr = rn7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            rn7Var.a = iArr;
        }
        int i3 = rn7Var.b;
        iArr[i3] = i;
        rn7Var.b = i3 + 1;
        ((es7) this.a).a((as7) this.b, i);
        return this;
    }

    public final void c(zr4 zr4Var) {
        if (!((ArrayList) this.a).contains(zr4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(zr4Var);
            }
            zr4Var.w = true;
            return;
        }
        el4.h(zr4Var, "Fragment already added: ");
    }

    public final hea d(int i) {
        if (((as7) this.b) == null) {
            return this;
        }
        hea heaVar = (hea) this.d;
        if (heaVar == null) {
            heaVar = new hea(es7.e(), (as7) this.b);
            this.d = heaVar;
        }
        heaVar.b(i);
        return this;
    }

    @Override
    public final void e() {
        ol.e3(new pg9((e) this.a, (Context) this.b, (stb) this.c, (ap9) this.d, (byte) 2), 200L);
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        C(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        C(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            uh0 uh0Var = (uh0) list.get(i);
            if (!hashMap.containsKey(uh0Var.b) && !hashMap2.containsKey(Integer.valueOf(uh0Var.c))) {
                arrayList.add(uh0Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void g() {
        ol.e3(new s49((e) this.a, (ap9) this.d, (byte) 19), 200L);
    }

    public final o40 h() {
        s37 s37Var;
        boolean z;
        if (!((xxb) this.c).p() && (s37Var = (s37) this.d) != null) {
            if (((xxb) this.c).b(s37Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            w2f.f(z);
        }
        return new o40(this);
    }

    public final java.lang.Object i(defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hea.i(xy2):java.lang.Object");
    }

    @Override
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new dq8(eVar, 3, true));
    }

    @Override
    public final void k(Throwable th) {
        ((p37) this.d).c.remove((u07) this.a);
        j5f.a((bo5) this.c);
    }

    public final void l(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((fe) this.c).b;
                TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                zc4 zc4Var = new zc4(j3, j2, i, "list_view", null, "chat_list", null, wc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                zc4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = wc4.i(i2);
                if (i3 != null) {
                    wc4.e.postRunnable(new pc4(i3, zc4Var, (byte) 0));
                }
            }
        }
    }

    public final zr4 m(String str) {
        pt4 pt4Var = (pt4) ((HashMap) this.b).get(str);
        if (pt4Var != null) {
            return pt4Var.c;
        }
        return null;
    }

    public final zr4 n(String str) {
        for (pt4 pt4Var : ((HashMap) this.b).values()) {
            if (pt4Var != null) {
                zr4 zr4Var = pt4Var.c;
                if (!str.equals(zr4Var.e)) {
                    zr4Var = zr4Var.M.c.n(str);
                }
                if (zr4Var != null) {
                    return zr4Var;
                }
            }
        }
        return null;
    }

    public final llb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            llb llbVar = (llb) arrayList.get(i);
            if (llbVar != null && llbVar.b == f9Var) {
                return llbVar;
            }
        }
        llb llbVar2 = new llb((Context) this.b, f9Var);
        arrayList.add(llbVar2);
        return llbVar2;
    }

    @Override
    public final void onSuccess(Object obj) {
        s07 s07Var = (s07) obj;
        bo5 bo5Var = (bo5) this.c;
        v17 v17Var = (v17) this.b;
        p37 p37Var = (p37) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = p37Var.c;
        o17 o17Var = p37Var.b;
        u07 u07Var = (u07) this.a;
        copyOnWriteArraySet.remove(u07Var);
        boolean z = false;
        try {
            if (!v17Var.i()) {
                i37 i37Var = (i37) u07Var.e;
                i37Var.getClass();
                IBinder asBinder = i37Var.a.asBinder();
                s07Var.getClass();
                if (o17Var.Y(u07Var)) {
                    bmd.f("MediaSessionStub", "Controller " + u07Var + " has sent connection request multiple times");
                }
                o17Var.a(asBinder, u07Var, s07Var.a, s07Var.b);
                tz0 S = o17Var.S(u07Var);
                if (S == null) {
                    bmd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    v17Var.t();
                    ul8 ul8Var = v17Var.t;
                    ql8 ql8Var = v17Var.s;
                    v17Var.t();
                    fl8 fl8Var = s07Var.b;
                    ql8 a0 = p37Var.a0(p37Var.b0(ql8Var));
                    if (o17Var.Y(u07Var)) {
                        xxb xxbVar = a0.j;
                        d8c d8cVar = a0.F;
                        o17Var.F0();
                        pu2 pu2Var = (pu2) ((bt) o17Var.c).get(u07Var);
                        if (pu2Var != null) {
                            pu2Var.h = xxbVar;
                            pu2Var.i = d8cVar;
                        }
                    }
                    MediaSession.Token token = ((d17) v17Var.h.p.b).c.b;
                    v17Var.t();
                    js5 js5Var = s07Var.c;
                    if (js5Var == null) {
                        v17Var.t();
                        js5Var = v17Var.y;
                    }
                    js5 js5Var2 = s07Var.d;
                    if (js5Var2 == null) {
                        v17Var.t();
                        js5Var2 = v17Var.z;
                    }
                    v17Var.t();
                    js5 js5Var3 = js5Var;
                    te9 te9Var = v17Var.r;
                    js5 js5Var4 = js5Var2;
                    vea veaVar = s07Var.a;
                    fl8 q = ul8Var.q();
                    Bundle bundle = new Bundle(v17Var.j.a.d);
                    Bundle bundle2 = s07Var.e;
                    if (bundle2 == null) {
                        v17Var.t();
                        bundle2 = v17Var.A;
                    }
                    su2 su2Var = new su2(p37Var, js5Var3, js5Var4, te9Var, veaVar, fl8Var, q, bundle, bundle2, a0, token);
                    if (!v17Var.i()) {
                        try {
                            ((ao5) bo5Var).a(S.d(), su2Var.a(u07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!v17Var.x || !v17.j(u07Var)) {
                                v17Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        j5f.a(bo5Var);
                        return;
                    }
                }
            }
            j5f.a(bo5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                j5f.a(bo5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (pt4 pt4Var : ((HashMap) this.b).values()) {
            if (pt4Var != null) {
                arrayList.add(pt4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (pt4 pt4Var : ((HashMap) this.b).values()) {
            if (pt4Var != null) {
                arrayList.add(pt4Var.c);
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
    public final ekb s(int i, int i2, byte[] bArr) {
        return dn9.c(this, bArr, i2);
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

    public final void w(pt4 pt4Var) {
        zr4 zr4Var = pt4Var.c;
        String str = zr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(zr4Var.e, pt4Var);
        if (ct4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + zr4Var);
        }
    }

    public final void x(pt4 pt4Var) {
        HashMap hashMap = (HashMap) this.b;
        zr4 zr4Var = pt4Var.c;
        if (zr4Var.T) {
            ((ft4) this.d).f(zr4Var);
        }
        if (hashMap.get(zr4Var.e) == pt4Var && ((pt4) hashMap.put(zr4Var.e, null)) != null && ct4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + zr4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            l(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new l67((Context) this.b, (qlb) menuItem));
    }

    @Override
    public final void reset() {
    }

    public hea(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public hea(byte b) {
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
                this.a = new d38();
                this.b = new d38();
                this.c = new ec8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public hea(dr4 dr4Var) {
        this.a = dr4Var;
        this.b = null;
        this.c = xxb.a;
        this.d = null;
    }

    public hea(es7 es7Var, as7 as7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = es7Var;
        this.b = as7Var;
    }
}
