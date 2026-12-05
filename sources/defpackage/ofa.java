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
public final class ofa implements xv4, ot7, bmb, zh9 {
    public static ofa e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public ofa(Typeface typeface, pk7 pk7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = pk7Var;
        this.c = new rk7(1024);
        int a = pk7Var.a(6);
        if (a != 0) {
            int i6 = a + pk7Var.a;
            i = pk7Var.b.getInt(pk7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = pk7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + pk7Var.a;
            i2 = pk7Var.b.getInt(pk7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            uz3 uz3Var = new uz3(this, i8);
            ok7 b = uz3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            ok7 b2 = uz3Var.b();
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
                rk7 rk7Var = (rk7) this.c;
                ok7 b3 = uz3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                rk7Var.a(uz3Var, 0, i5 - 1);
            } else {
                zf6.i("invalid metadata codepoint length");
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

    public static synchronized ofa v() {
        ofa ofaVar;
        synchronized (ofa.class) {
            ofaVar = e;
            if (ofaVar == null) {
                ofaVar = new ofa((byte) 0);
                e = ofaVar;
            }
        }
        return ofaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            k(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(g9 g9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(r(g9Var), new w67((Context) this.b, (dnb) menuItem));
    }

    public final boolean C(g9 g9Var, o67 o67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        ymb r = r(g9Var);
        xsa xsaVar = (xsa) this.d;
        Menu menu = (Menu) xsaVar.get(o67Var);
        if (menu == null) {
            menu = new m77((Context) this.b, o67Var);
            xsaVar.put(o67Var, menu);
        }
        return callback.onCreateActionMode(r, menu);
    }

    public final kr3 D(String str) {
        if (str != null) {
            pr3 pr3Var = new pr3((ArrayList) this.a, (wt5) this.c, (ArrayList) this.b);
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
                pr3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                pr3Var.i(str.substring(i));
            }
            pr3Var.f(pr3Var.n);
            vt5 f1 = pr3Var.j.f1(new cq4(pr3Var.k, pr3Var.m, (byte) 5));
            for (y1 y1Var : pr3Var.o) {
                y1Var.g(f1);
            }
            kr3 kr3Var = (kr3) pr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return kr3Var;
            }
            throw wx6.l(it);
        }
        b8d.i("input must not be null");
        return null;
    }

    public final java.lang.Object F(defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofa.F(xy2):java.lang.Object");
    }

    public final vh0 G(List list) {
        vh0 vh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (vh0) oye.a(g, null);
        }
        Collections.sort(g, new ta((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((vh0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            vh0 vh0Var2 = (vh0) g.get(i3);
            if (i2 != vh0Var2.c) {
                if (arrayList.size() == 1) {
                    return (vh0) g.get(0);
                }
            } else {
                arrayList.add(new Pair(vh0Var2.b, Integer.valueOf(vh0Var2.d)));
                i3++;
            }
        }
        vh0 vh0Var3 = (vh0) hashMap.get(arrayList);
        if (vh0Var3 == null) {
            List subList = g.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((vh0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.d).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    vh0Var = (vh0) subList.get(i);
                    i6 += vh0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    vh0Var = (vh0) oye.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, vh0Var);
            return vh0Var;
        }
        return vh0Var3;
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

    public final synchronized void J(eva evaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    eva evaVar2 = (eva) obj;
                    if (evaVar2 != evaVar) {
                        evaVar2.a(new InterruptedException());
                        evaVar2.interrupt();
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
        co7 co7Var = (co7) this.c;
        if (((nt7) this.b) == null) {
            return;
        }
        ofa ofaVar = (ofa) this.d;
        if (ofaVar != null) {
            ofaVar.a();
            this.d = null;
        }
        int i = co7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            rt7 rt7Var = (rt7) this.a;
            nt7 nt7Var = (nt7) this.b;
            if (i2 >= 0 && i2 < co7Var.b) {
                rt7Var.n(nt7Var, co7Var.a[i2]);
            } else {
                zf6.g(co7Var.b - 1, io9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        co7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final ofa b(int i) {
        if (((nt7) this.b) == null) {
            return this;
        }
        co7 co7Var = (co7) this.c;
        int i2 = co7Var.b + 1;
        int[] iArr = co7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            co7Var.a = iArr;
        }
        int i3 = co7Var.b;
        iArr[i3] = i;
        co7Var.b = i3 + 1;
        ((rt7) this.a).a((nt7) this.b, i);
        return this;
    }

    public final void c(is4 is4Var) {
        if (!((ArrayList) this.a).contains(is4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(is4Var);
            }
            is4Var.w = true;
            return;
        }
        ol4.h(is4Var, "Fragment already added: ");
    }

    @Override
    public final void d() {
        pl.f3(new uh9((e) this.a, (Context) this.b, (hvb) this.c, (hi9) this.d, (byte) 2), 200L);
    }

    public final ofa e(int i) {
        if (((nt7) this.b) == null) {
            return this;
        }
        ofa ofaVar = (ofa) this.d;
        if (ofaVar == null) {
            ofaVar = new ofa(rt7.e(), (nt7) this.b);
            this.d = ofaVar;
        }
        ofaVar.b(i);
        return this;
    }

    @Override
    public final void f() {
        pl.f3(new qy8((e) this.a, (hi9) this.d, (byte) 29), 200L);
    }

    public final ArrayList g(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        E(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        E(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            vh0 vh0Var = (vh0) list.get(i);
            if (!hashMap.containsKey(vh0Var.b) && !hashMap2.containsKey(Integer.valueOf(vh0Var.c))) {
                arrayList.add(vh0Var);
            }
        }
        return arrayList;
    }

    public final p40 h() {
        d47 d47Var;
        boolean z;
        if (!((nzb) this.c).p() && (d47Var = (d47) this.d) != null) {
            if (((nzb) this.c).b(d47Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            q4f.f(z);
        }
        return new p40(this);
    }

    public final java.lang.Object i(defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofa.i(xy2):java.lang.Object");
    }

    @Override
    public final void j(Throwable th) {
        ((a47) this.d).c.remove((f17) this.a);
        d7f.a((jo5) this.c);
    }

    public final void k(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((ge) this.c).b;
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                jd4 jd4Var = new jd4(j3, j2, i, "list_view", null, "chat_list", null, gd4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                jd4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = gd4.i(i2);
                if (i3 != null) {
                    gd4.e.postRunnable(new zc4(i3, jd4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, amb ambVar, kv2 kv2Var) {
        l63 l63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        md8 md8Var = (md8) this.c;
        int[] iArr = md8Var.b;
        l48 l48Var = md8Var.a;
        l48 l48Var2 = (l48) this.b;
        l48 l48Var3 = (l48) this.a;
        l48Var3.L(i + i2, bArr);
        l48Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (wjc.R(l48Var3, l48Var2, inflater)) {
            l48Var3.L(l48Var2.c, l48Var2.a);
        }
        int i8 = 0;
        md8Var.d = 0;
        md8Var.e = 0;
        md8Var.f = 0;
        md8Var.g = 0;
        md8Var.h = 0;
        md8Var.i = 0;
        l48Var.K(0);
        md8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (l48Var3.a() >= 3) {
            int i9 = l48Var3.c;
            int A2 = l48Var3.A();
            int H = l48Var3.H();
            int i10 = l48Var3.b + H;
            if (i10 > i9) {
                l48Var3.N(i9);
                i3 = i8;
                l63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                l48Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = l48Var3.A();
                                    char c2 = c;
                                    double A4 = l48Var3.A();
                                    double A5 = l48Var3.A() - 128;
                                    double A6 = l48Var3.A() - 128;
                                    iArr[A3] = (l48Var3.A() << 24) | (wjc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (wjc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | wjc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    md8Var = md8Var;
                                }
                                md8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                l48Var3.O(3);
                                if ((l48Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = l48Var3.D()) >= 4) {
                                        md8Var.h = l48Var3.H();
                                        md8Var.i = l48Var3.H();
                                        l48Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = l48Var.b;
                                int i15 = l48Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    l48Var3.k(i14, min, l48Var.a);
                                    l48Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                md8Var.d = l48Var3.H();
                                md8Var.e = l48Var3.H();
                                l48Var3.O(11);
                                md8Var.f = l48Var3.H();
                                md8Var.g = l48Var3.H();
                                break;
                            }
                            break;
                    }
                    l63Var = null;
                    i3 = 0;
                } else {
                    if (md8Var.d != 0 && md8Var.e != 0 && md8Var.h != 0 && md8Var.i != 0 && (i4 = l48Var.c) != 0 && l48Var.b == i4 && md8Var.c) {
                        l48Var.N(0);
                        int i16 = md8Var.h * md8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = l48Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = l48Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | l48Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[l48Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, md8Var.h, md8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = md8Var.d;
                        float f3 = md8Var.e;
                        l63Var = new l63(null, null, null, createBitmap, md8Var.g / f3, 0, 0, md8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, md8Var.h / f2, md8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        l63Var = null;
                    }
                    i3 = 0;
                    md8Var.d = 0;
                    md8Var.e = 0;
                    md8Var.f = 0;
                    md8Var.g = 0;
                    md8Var.h = 0;
                    md8Var.i = 0;
                    l48Var.K(0);
                    md8Var.c = false;
                }
                l48Var3.N(i10);
            }
            if (l63Var != null) {
                arrayList.add(l63Var);
            }
            i8 = i3;
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void n() {
        e eVar = (e) this.a;
        eVar.showDialog(new mr8(eVar, 3, true));
    }

    public final is4 o(String str) {
        yt4 yt4Var = (yt4) ((HashMap) this.b).get(str);
        if (yt4Var != null) {
            return yt4Var.c;
        }
        return null;
    }

    @Override
    public final void onSuccess(Object obj) {
        d17 d17Var = (d17) obj;
        jo5 jo5Var = (jo5) this.c;
        g27 g27Var = (g27) this.b;
        a47 a47Var = (a47) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = a47Var.c;
        z17 z17Var = a47Var.b;
        f17 f17Var = (f17) this.a;
        copyOnWriteArraySet.remove(f17Var);
        boolean z = false;
        try {
            if (!g27Var.i()) {
                t37 t37Var = (t37) f17Var.e;
                t37Var.getClass();
                IBinder asBinder = t37Var.a.asBinder();
                d17Var.getClass();
                if (z17Var.Y(f17Var)) {
                    qnd.f("MediaSessionStub", "Controller " + f17Var + " has sent connection request multiple times");
                }
                z17Var.e(asBinder, f17Var, d17Var.a, d17Var.b);
                uz0 S = z17Var.S(f17Var);
                if (S == null) {
                    qnd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    g27Var.t();
                    bn8 bn8Var = g27Var.t;
                    xm8 xm8Var = g27Var.s;
                    g27Var.t();
                    mm8 mm8Var = d17Var.b;
                    xm8 a0 = a47Var.a0(a47Var.b0(xm8Var));
                    if (z17Var.Y(f17Var)) {
                        nzb nzbVar = a0.j;
                        r9c r9cVar = a0.F;
                        z17Var.F0();
                        qu2 qu2Var = (qu2) ((ct) z17Var.c).get(f17Var);
                        if (qu2Var != null) {
                            qu2Var.h = nzbVar;
                            qu2Var.i = r9cVar;
                        }
                    }
                    MediaSession.Token token = ((o17) g27Var.h.p.b).c.b;
                    g27Var.t();
                    rs5 rs5Var = d17Var.c;
                    if (rs5Var == null) {
                        g27Var.t();
                        rs5Var = g27Var.y;
                    }
                    rs5 rs5Var2 = d17Var.d;
                    if (rs5Var2 == null) {
                        g27Var.t();
                        rs5Var2 = g27Var.z;
                    }
                    g27Var.t();
                    rs5 rs5Var3 = rs5Var;
                    yf9 yf9Var = g27Var.r;
                    rs5 rs5Var4 = rs5Var2;
                    cga cgaVar = d17Var.a;
                    mm8 q = bn8Var.q();
                    Bundle bundle = new Bundle(g27Var.j.a.d);
                    Bundle bundle2 = d17Var.e;
                    if (bundle2 == null) {
                        g27Var.t();
                        bundle2 = g27Var.A;
                    }
                    tu2 tu2Var = new tu2(a47Var, rs5Var3, rs5Var4, yf9Var, cgaVar, mm8Var, q, bundle, bundle2, a0, token);
                    if (!g27Var.i()) {
                        try {
                            ((io5) jo5Var).a(S.d(), tu2Var.a(f17Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!g27Var.x || !g27.j(f17Var)) {
                                g27Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        d7f.a(jo5Var);
                        return;
                    }
                }
            }
            d7f.a(jo5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                d7f.a(jo5Var);
            }
            throw th;
        }
    }

    @Override
    public final int p() {
        return 2;
    }

    public final is4 q(String str) {
        for (yt4 yt4Var : ((HashMap) this.b).values()) {
            if (yt4Var != null) {
                is4 is4Var = yt4Var.c;
                if (!str.equals(is4Var.e)) {
                    is4Var = is4Var.M.c.q(str);
                }
                if (is4Var != null) {
                    return is4Var;
                }
            }
        }
        return null;
    }

    public final ymb r(g9 g9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ymb ymbVar = (ymb) arrayList.get(i);
            if (ymbVar != null && ymbVar.b == g9Var) {
                return ymbVar;
            }
        }
        ymb ymbVar2 = new ymb((Context) this.b, g9Var);
        arrayList.add(ymbVar2);
        return ymbVar2;
    }

    public final ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (yt4 yt4Var : ((HashMap) this.b).values()) {
            if (yt4Var != null) {
                arrayList.add(yt4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (yt4 yt4Var : ((HashMap) this.b).values()) {
            if (yt4Var != null) {
                arrayList.add(yt4Var.c);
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

    public final void y(yt4 yt4Var) {
        is4 is4Var = yt4Var.c;
        String str = is4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(is4Var.e, yt4Var);
        if (lt4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + is4Var);
        }
    }

    public final void z(yt4 yt4Var) {
        HashMap hashMap = (HashMap) this.b;
        is4 is4Var = yt4Var.c;
        if (is4Var.T) {
            ((ot4) this.d).f(is4Var);
        }
        if (hashMap.get(is4Var.e) == yt4Var && ((yt4) hashMap.put(is4Var.e, null)) != null && lt4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + is4Var);
        }
    }

    @Override
    public final void reset() {
    }

    public ofa(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public ofa(byte b) {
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
                this.a = new l48();
                this.b = new l48();
                this.c = new md8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public ofa(mr4 mr4Var) {
        this.a = mr4Var;
        this.b = null;
        this.c = nzb.a;
        this.d = null;
    }

    public ofa(rt7 rt7Var, nt7 nt7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = rt7Var;
        this.b = nt7Var;
    }
}
