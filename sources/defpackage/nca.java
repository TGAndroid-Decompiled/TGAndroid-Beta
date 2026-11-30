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
public final class nca implements yt4, iq7, pib, af9 {
    public static nca e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public nca(Typeface typeface, ji7 ji7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = ji7Var;
        this.c = new li7(1024);
        int a = ji7Var.a(6);
        if (a != 0) {
            int i6 = a + ji7Var.a;
            i = ji7Var.b.getInt(ji7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = ji7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + ji7Var.a;
            i2 = ji7Var.b.getInt(ji7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            by3 by3Var = new by3(this, i8);
            ii7 b = by3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            ii7 b2 = by3Var.b();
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
                li7 li7Var = (li7) this.c;
                ii7 b3 = by3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                li7Var.a(by3Var, 0, i5 - 1);
            } else {
                wd6.i("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public static void E(long j, HashMap hashMap) {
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

    public static synchronized nca v() {
        nca ncaVar;
        synchronized (nca.class) {
            ncaVar = e;
            if (ncaVar == null) {
                ncaVar = new nca((byte) 0);
                e = ncaVar;
            }
        }
        return ncaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            n(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(q(f9Var), new t47((Context) this.b, (rjb) menuItem));
    }

    public final boolean C(f9 f9Var, l47 l47Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        mjb q = q(f9Var);
        npa npaVar = (npa) this.d;
        Menu menu = (Menu) npaVar.get(l47Var);
        if (menu == null) {
            menu = new j57((Context) this.b, l47Var);
            npaVar.put(l47Var, menu);
        }
        return callback.onCreateActionMode(q, menu);
    }

    public final vp3 D(String str) {
        if (str != null) {
            zp3 zp3Var = new zp3((ArrayList) this.a, (xr5) this.c, (ArrayList) this.b);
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
                zp3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                zp3Var.i(str.substring(i));
            }
            zp3Var.f(zp3Var.n);
            wr5 r = zp3Var.j.r(new wn4(zp3Var.k, zp3Var.m, (byte) 6));
            for (y1 y1Var : zp3Var.o) {
                y1Var.g(r);
            }
            vp3 vp3Var = (vp3) zp3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return vp3Var;
            }
            throw uv6.l(it);
        }
        p4d.j("input must not be null");
        return null;
    }

    public final java.lang.Object F(defpackage.lx2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nca.F(lx2):java.lang.Object");
    }

    public final xg0 G(List list) {
        xg0 xg0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList h2 = h(list);
        if (h2.size() < 2) {
            return (xg0) wue.a(h2, null);
        }
        Collections.sort(h2, new ta((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((xg0) h2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= h2.size()) {
                break;
            }
            xg0 xg0Var2 = (xg0) h2.get(i3);
            if (i2 != xg0Var2.c) {
                if (arrayList.size() == 1) {
                    return (xg0) h2.get(0);
                }
            } else {
                arrayList.add(new Pair(xg0Var2.b, Integer.valueOf(xg0Var2.d)));
                i3++;
            }
        }
        xg0 xg0Var3 = (xg0) hashMap.get(arrayList);
        if (xg0Var3 == null) {
            List subList = h2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((xg0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.d).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    xg0Var = (xg0) subList.get(i);
                    i6 += xg0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    xg0Var = (xg0) wue.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, xg0Var);
            return xg0Var;
        }
        return xg0Var3;
    }

    public final synchronized void H(Exception exc) {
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

    public final Bundle I(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public final synchronized void J(tra traVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tra traVar2 = (tra) obj;
                    if (traVar2 != traVar) {
                        traVar2.a(new InterruptedException());
                        traVar2.interrupt();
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
    public final void a() {
        bm7 bm7Var = (bm7) this.c;
        if (((hq7) this.b) == null) {
            return;
        }
        nca ncaVar = (nca) this.d;
        if (ncaVar != null) {
            ncaVar.a();
            this.d = null;
        }
        int i = bm7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            lq7 lq7Var = (lq7) this.a;
            hq7 hq7Var = (hq7) this.b;
            if (i2 >= 0 && i2 < bm7Var.b) {
                lq7Var.n(hq7Var, bm7Var.a[i2]);
            } else {
                wd6.g(bm7Var.b - 1, jl9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        bm7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final nca b(int i) {
        if (((hq7) this.b) == null) {
            return this;
        }
        bm7 bm7Var = (bm7) this.c;
        int i2 = bm7Var.b + 1;
        int[] iArr = bm7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            bm7Var.a = iArr;
        }
        int i3 = bm7Var.b;
        iArr[i3] = i;
        bm7Var.b = i3 + 1;
        ((lq7) this.a).a((hq7) this.b, i);
        return this;
    }

    public final void c(jq4 jq4Var) {
        if (!((ArrayList) this.a).contains(jq4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(jq4Var);
            }
            jq4Var.w = true;
            return;
        }
        oj4.h(jq4Var, "Fragment already added: ");
    }

    @Override
    public final void d() {
        hl.e3(new ve9((e) this.a, (Context) this.b, (trb) this.c, (fp9) this.d, (byte) 2), 200L);
    }

    @Override
    public final fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    @Override
    public final void f() {
        hl.e3(new c39((e) this.a, (fp9) this.d, (byte) 18), 200L);
    }

    public final nca g(int i) {
        if (((hq7) this.b) == null) {
            return this;
        }
        nca ncaVar = (nca) this.d;
        if (ncaVar == null) {
            ncaVar = new nca(lq7.e(), (hq7) this.b);
            this.d = ncaVar;
        }
        ncaVar.b(i);
        return this;
    }

    public final ArrayList h(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        E(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        E(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            xg0 xg0Var = (xg0) list.get(i);
            if (!hashMap.containsKey(xg0Var.b) && !hashMap2.containsKey(Integer.valueOf(xg0Var.c))) {
                arrayList.add(xg0Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void i() {
        e eVar = (e) this.a;
        eVar.showDialog(new io8(eVar, 3, true));
    }

    @Override
    public final void j(Throwable th) {
        ((x17) this.d).c.remove((cz6) this.a);
        h3f.a((jm5) this.c);
    }

    public final r30 k() {
        a27 a27Var;
        boolean z;
        if (!((xvb) this.c).p() && (a27Var = (a27) this.d) != null) {
            if (((xvb) this.c).b(a27Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            u0f.f(z);
        }
        return new r30(this);
    }

    @Override
    public final void l(byte[] bArr, int i, int i2, oib oibVar, xt2 xt2Var) {
        x43 x43Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        ja8 ja8Var = (ja8) this.c;
        int[] iArr = ja8Var.b;
        i18 i18Var = ja8Var.a;
        i18 i18Var2 = (i18) this.b;
        i18 i18Var3 = (i18) this.a;
        i18Var3.L(i + i2, bArr);
        i18Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (egc.R(i18Var3, i18Var2, inflater)) {
            i18Var3.L(i18Var2.c, i18Var2.a);
        }
        int i8 = 0;
        ja8Var.d = 0;
        ja8Var.e = 0;
        ja8Var.f = 0;
        ja8Var.g = 0;
        ja8Var.h = 0;
        ja8Var.i = 0;
        i18Var.K(0);
        ja8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (i18Var3.a() >= 3) {
            int i9 = i18Var3.c;
            int A2 = i18Var3.A();
            int H = i18Var3.H();
            int i10 = i18Var3.b + H;
            if (i10 > i9) {
                i18Var3.N(i9);
                i3 = i8;
                x43Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                i18Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = i18Var3.A();
                                    char c2 = c;
                                    double A4 = i18Var3.A();
                                    double A5 = i18Var3.A() - 128;
                                    double A6 = i18Var3.A() - 128;
                                    iArr[A3] = (i18Var3.A() << 24) | (egc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (egc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | egc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    ja8Var = ja8Var;
                                }
                                ja8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                i18Var3.O(3);
                                if ((i18Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = i18Var3.D()) >= 4) {
                                        ja8Var.h = i18Var3.H();
                                        ja8Var.i = i18Var3.H();
                                        i18Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = i18Var.b;
                                int i15 = i18Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    i18Var3.k(i14, min, i18Var.a);
                                    i18Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                ja8Var.d = i18Var3.H();
                                ja8Var.e = i18Var3.H();
                                i18Var3.O(11);
                                ja8Var.f = i18Var3.H();
                                ja8Var.g = i18Var3.H();
                                break;
                            }
                            break;
                    }
                    x43Var = null;
                    i3 = 0;
                } else {
                    if (ja8Var.d != 0 && ja8Var.e != 0 && ja8Var.h != 0 && ja8Var.i != 0 && (i4 = i18Var.c) != 0 && i18Var.b == i4 && ja8Var.c) {
                        i18Var.N(0);
                        int i16 = ja8Var.h * ja8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = i18Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = i18Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | i18Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[i18Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, ja8Var.h, ja8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = ja8Var.d;
                        float f3 = ja8Var.e;
                        x43Var = new x43(null, null, null, createBitmap, ja8Var.g / f3, 0, 0, ja8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, ja8Var.h / f2, ja8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        x43Var = null;
                    }
                    i3 = 0;
                    ja8Var.d = 0;
                    ja8Var.e = 0;
                    ja8Var.f = 0;
                    ja8Var.g = 0;
                    ja8Var.h = 0;
                    ja8Var.i = 0;
                    i18Var.K(0);
                    ja8Var.c = false;
                }
                i18Var3.N(i10);
            }
            if (x43Var != null) {
                arrayList.add(x43Var);
            }
            i8 = i3;
        }
        xt2Var.accept(new a53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final java.lang.Object m(defpackage.lx2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nca.m(lx2):java.lang.Object");
    }

    public final void n(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((yd) this.c).b;
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                jb4 jb4Var = new jb4(j3, j2, i, "list_view", null, "chat_list", null, gb4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                jb4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = gb4.i(i2);
                if (i3 != null) {
                    gb4.e.postRunnable(new za4(i3, jb4Var, (byte) 0));
                }
            }
        }
    }

    public final jq4 o(String str) {
        zr4 zr4Var = (zr4) ((HashMap) this.b).get(str);
        if (zr4Var != null) {
            return zr4Var.c;
        }
        return null;
    }

    @Override
    public final void onSuccess(Object obj) {
        az6 az6Var = (az6) obj;
        jm5 jm5Var = (jm5) this.c;
        d07 d07Var = (d07) this.b;
        x17 x17Var = (x17) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = x17Var.c;
        wz6 wz6Var = x17Var.b;
        cz6 cz6Var = (cz6) this.a;
        copyOnWriteArraySet.remove(cz6Var);
        boolean z = false;
        try {
            if (!d07Var.i()) {
                q17 q17Var = (q17) cz6Var.e;
                q17Var.getClass();
                IBinder asBinder = q17Var.a.asBinder();
                az6Var.getClass();
                if (wz6Var.W(cz6Var)) {
                    xjd.f("MediaSessionStub", "Controller " + cz6Var + " has sent connection request multiple times");
                }
                wz6Var.i(asBinder, cz6Var, az6Var.a, az6Var.b);
                wy0 Q = wz6Var.Q(cz6Var);
                if (Q == null) {
                    xjd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    d07Var.t();
                    yj8 yj8Var = d07Var.t;
                    uj8 uj8Var = d07Var.s;
                    d07Var.t();
                    jj8 jj8Var = az6Var.b;
                    uj8 a0 = x17Var.a0(x17Var.b0(uj8Var));
                    if (wz6Var.W(cz6Var)) {
                        xvb xvbVar = a0.j;
                        d6c d6cVar = a0.F;
                        wz6Var.B0();
                        et2 et2Var = (et2) ((ps) wz6Var.c).get(cz6Var);
                        if (et2Var != null) {
                            et2Var.h = xvbVar;
                            et2Var.i = d6cVar;
                        }
                    }
                    MediaSession.Token token = ((lz6) d07Var.h.p.b).c.b;
                    d07Var.t();
                    sq5 sq5Var = az6Var.c;
                    if (sq5Var == null) {
                        d07Var.t();
                        sq5Var = d07Var.y;
                    }
                    sq5 sq5Var2 = az6Var.d;
                    if (sq5Var2 == null) {
                        d07Var.t();
                        sq5Var2 = d07Var.z;
                    }
                    d07Var.t();
                    sq5 sq5Var3 = sq5Var;
                    yc9 yc9Var = d07Var.r;
                    sq5 sq5Var4 = sq5Var2;
                    bda bdaVar = az6Var.a;
                    jj8 q = yj8Var.q();
                    Bundle bundle = new Bundle(d07Var.j.a.d);
                    Bundle bundle2 = az6Var.e;
                    if (bundle2 == null) {
                        d07Var.t();
                        bundle2 = d07Var.A;
                    }
                    ht2 ht2Var = new ht2(x17Var, sq5Var3, sq5Var4, yc9Var, bdaVar, jj8Var, q, bundle, bundle2, a0, token);
                    if (!d07Var.i()) {
                        try {
                            ((im5) jm5Var).a(Q.d(), ht2Var.a(cz6Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!d07Var.x || !d07.j(cz6Var)) {
                                d07Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        h3f.a(jm5Var);
                        return;
                    }
                }
            }
            h3f.a(jm5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                h3f.a(jm5Var);
            }
            throw th;
        }
    }

    public final jq4 p(String str) {
        for (zr4 zr4Var : ((HashMap) this.b).values()) {
            if (zr4Var != null) {
                jq4 jq4Var = zr4Var.c;
                if (!str.equals(jq4Var.e)) {
                    jq4Var = jq4Var.M.c.p(str);
                }
                if (jq4Var != null) {
                    return jq4Var;
                }
            }
        }
        return null;
    }

    public final mjb q(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mjb mjbVar = (mjb) arrayList.get(i);
            if (mjbVar != null && mjbVar.b == f9Var) {
                return mjbVar;
            }
        }
        mjb mjbVar2 = new mjb((Context) this.b, f9Var);
        arrayList.add(mjbVar2);
        return mjbVar2;
    }

    @Override
    public final int r() {
        return 2;
    }

    public final ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (zr4 zr4Var : ((HashMap) this.b).values()) {
            if (zr4Var != null) {
                arrayList.add(zr4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (zr4 zr4Var : ((HashMap) this.b).values()) {
            if (zr4Var != null) {
                arrayList.add(zr4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List u() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    public final boolean w(Context context) {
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

    public final boolean x(Context context) {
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

    public final void y(zr4 zr4Var) {
        jq4 jq4Var = zr4Var.c;
        String str = jq4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(jq4Var.e, zr4Var);
        if (mr4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + jq4Var);
        }
    }

    public final void z(zr4 zr4Var) {
        HashMap hashMap = (HashMap) this.b;
        jq4 jq4Var = zr4Var.c;
        if (jq4Var.T) {
            ((pr4) this.d).f(jq4Var);
        }
        if (hashMap.get(jq4Var.e) == zr4Var && ((zr4) hashMap.put(jq4Var.e, null)) != null && mr4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + jq4Var);
        }
    }

    @Override
    public final void reset() {
    }

    public nca(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public nca(byte b) {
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
                this.a = new i18();
                this.b = new i18();
                this.c = new ja8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public nca(np4 np4Var) {
        this.a = np4Var;
        this.b = null;
        this.c = xvb.a;
        this.d = null;
    }

    public nca(lq7 lq7Var, hq7 hq7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = lq7Var;
        this.b = hq7Var;
    }
}
