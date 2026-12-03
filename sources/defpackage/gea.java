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
public final class gea implements nv4, as7, nkb, tg9 {
    public static gea e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public gea(Typeface typeface, dk7 dk7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = dk7Var;
        this.c = new fk7(1024);
        int a = dk7Var.a(6);
        if (a != 0) {
            int i6 = a + dk7Var.a;
            i = dk7Var.b.getInt(dk7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = dk7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + dk7Var.a;
            i2 = dk7Var.b.getInt(dk7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            tz3 tz3Var = new tz3(this, i8);
            ck7 b = tz3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            ck7 b2 = tz3Var.b();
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
                fk7 fk7Var = (fk7) this.c;
                ck7 b3 = tz3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                fk7Var.a(tz3Var, 0, i5 - 1);
            } else {
                nf6.i("invalid metadata codepoint length");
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

    public static synchronized gea t() {
        gea geaVar;
        synchronized (gea.class) {
            geaVar = e;
            if (geaVar == null) {
                geaVar = new gea((byte) 0);
                e = geaVar;
            }
        }
        return geaVar;
    }

    public final boolean A(f9 f9Var, c67 c67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        klb o = o(f9Var);
        kra kraVar = (kra) this.d;
        Menu menu = (Menu) kraVar.get(c67Var);
        if (menu == null) {
            menu = new a77((Context) this.b, c67Var);
            kraVar.put(c67Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    public final jr3 B(String str) {
        if (str != null) {
            nr3 nr3Var = new nr3((ArrayList) this.a, (nt5) this.c, (ArrayList) this.b);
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
            mt5 g1 = nr3Var.j.g1(new sp4(nr3Var.k, nr3Var.m, (byte) 5));
            for (y1 y1Var : nr3Var.o) {
                y1Var.g(g1);
            }
            jr3 jr3Var = (jr3) nr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return jr3Var;
            }
            throw my6.l(it);
        }
        g7d.j("input must not be null");
        return null;
    }

    public final java.lang.Object D(defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gea.D(xy2):java.lang.Object");
    }

    @Override
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        l63 l63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        dc8 dc8Var = (dc8) this.c;
        int[] iArr = dc8Var.b;
        c38 c38Var = dc8Var.a;
        c38 c38Var2 = (c38) this.b;
        c38 c38Var3 = (c38) this.a;
        c38Var3.L(i + i2, bArr);
        c38Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (gic.R(c38Var3, c38Var2, inflater)) {
            c38Var3.L(c38Var2.c, c38Var2.a);
        }
        int i8 = 0;
        dc8Var.d = 0;
        dc8Var.e = 0;
        dc8Var.f = 0;
        dc8Var.g = 0;
        dc8Var.h = 0;
        dc8Var.i = 0;
        c38Var.K(0);
        dc8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (c38Var3.a() >= 3) {
            int i9 = c38Var3.c;
            int A2 = c38Var3.A();
            int H = c38Var3.H();
            int i10 = c38Var3.b + H;
            if (i10 > i9) {
                c38Var3.N(i9);
                i3 = i8;
                l63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                c38Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = c38Var3.A();
                                    char c2 = c;
                                    double A4 = c38Var3.A();
                                    double A5 = c38Var3.A() - 128;
                                    double A6 = c38Var3.A() - 128;
                                    iArr[A3] = (c38Var3.A() << 24) | (gic.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (gic.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | gic.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    dc8Var = dc8Var;
                                }
                                dc8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                c38Var3.O(3);
                                if ((c38Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = c38Var3.D()) >= 4) {
                                        dc8Var.h = c38Var3.H();
                                        dc8Var.i = c38Var3.H();
                                        c38Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = c38Var.b;
                                int i15 = c38Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    c38Var3.k(i14, min, c38Var.a);
                                    c38Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                dc8Var.d = c38Var3.H();
                                dc8Var.e = c38Var3.H();
                                c38Var3.O(11);
                                dc8Var.f = c38Var3.H();
                                dc8Var.g = c38Var3.H();
                                break;
                            }
                            break;
                    }
                    l63Var = null;
                    i3 = 0;
                } else {
                    if (dc8Var.d != 0 && dc8Var.e != 0 && dc8Var.h != 0 && dc8Var.i != 0 && (i4 = c38Var.c) != 0 && c38Var.b == i4 && dc8Var.c) {
                        c38Var.N(0);
                        int i16 = dc8Var.h * dc8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = c38Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = c38Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | c38Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[c38Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, dc8Var.h, dc8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = dc8Var.d;
                        float f3 = dc8Var.e;
                        l63Var = new l63(null, null, null, createBitmap, dc8Var.g / f3, 0, 0, dc8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, dc8Var.h / f2, dc8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        l63Var = null;
                    }
                    i3 = 0;
                    dc8Var.d = 0;
                    dc8Var.e = 0;
                    dc8Var.f = 0;
                    dc8Var.g = 0;
                    dc8Var.h = 0;
                    dc8Var.i = 0;
                    c38Var.K(0);
                    dc8Var.c = false;
                }
                c38Var3.N(i10);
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
            return (uh0) xwe.a(f2, null);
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
                    uh0Var = (uh0) xwe.b(subList);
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

    public final synchronized void I(qta qtaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qta qtaVar2 = (qta) obj;
                    if (qtaVar2 != qtaVar) {
                        qtaVar2.a(new InterruptedException());
                        qtaVar2.interrupt();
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
        qn7 qn7Var = (qn7) this.c;
        if (((zr7) this.b) == null) {
            return;
        }
        gea geaVar = (gea) this.d;
        if (geaVar != null) {
            geaVar.a();
            this.d = null;
        }
        int i = qn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ds7 ds7Var = (ds7) this.a;
            zr7 zr7Var = (zr7) this.b;
            if (i2 >= 0 && i2 < qn7Var.b) {
                ds7Var.n(zr7Var, qn7Var.a[i2]);
            } else {
                nf6.g(qn7Var.b - 1, cn9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        qn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final gea b(int i) {
        if (((zr7) this.b) == null) {
            return this;
        }
        qn7 qn7Var = (qn7) this.c;
        int i2 = qn7Var.b + 1;
        int[] iArr = qn7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            qn7Var.a = iArr;
        }
        int i3 = qn7Var.b;
        iArr[i3] = i;
        qn7Var.b = i3 + 1;
        ((ds7) this.a).a((zr7) this.b, i);
        return this;
    }

    public final void c(yr4 yr4Var) {
        if (!((ArrayList) this.a).contains(yr4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(yr4Var);
            }
            yr4Var.w = true;
            return;
        }
        dl4.h(yr4Var, "Fragment already added: ");
    }

    public final gea d(int i) {
        if (((zr7) this.b) == null) {
            return this;
        }
        gea geaVar = (gea) this.d;
        if (geaVar == null) {
            geaVar = new gea(ds7.e(), (zr7) this.b);
            this.d = geaVar;
        }
        geaVar.b(i);
        return this;
    }

    @Override
    public final void e() {
        ol.e3(new og9((e) this.a, (Context) this.b, (rtb) this.c, (zo9) this.d, (byte) 2), 200L);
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
        ol.e3(new r49((e) this.a, (zo9) this.d, (byte) 19), 200L);
    }

    public final o40 h() {
        r37 r37Var;
        boolean z;
        if (!((wxb) this.c).p() && (r37Var = (r37) this.d) != null) {
            if (((wxb) this.c).b(r37Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            v2f.f(z);
        }
        return new o40(this);
    }

    public final java.lang.Object i(defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gea.i(xy2):java.lang.Object");
    }

    @Override
    public final void j() {
        e eVar = (e) this.a;
        eVar.showDialog(new cq8(eVar, 3, true));
    }

    @Override
    public final void k(Throwable th) {
        ((o37) this.d).c.remove((t07) this.a);
        i5f.a((ao5) this.c);
    }

    public final void l(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((fe) this.c).b;
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                yc4 yc4Var = new yc4(j3, j2, i, "list_view", null, "chat_list", null, vc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                yc4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = vc4.i(i2);
                if (i3 != null) {
                    vc4.e.postRunnable(new oc4(i3, yc4Var, (byte) 0));
                }
            }
        }
    }

    public final yr4 m(String str) {
        ot4 ot4Var = (ot4) ((HashMap) this.b).get(str);
        if (ot4Var != null) {
            return ot4Var.c;
        }
        return null;
    }

    public final yr4 n(String str) {
        for (ot4 ot4Var : ((HashMap) this.b).values()) {
            if (ot4Var != null) {
                yr4 yr4Var = ot4Var.c;
                if (!str.equals(yr4Var.e)) {
                    yr4Var = yr4Var.M.c.n(str);
                }
                if (yr4Var != null) {
                    return yr4Var;
                }
            }
        }
        return null;
    }

    public final klb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            klb klbVar = (klb) arrayList.get(i);
            if (klbVar != null && klbVar.b == f9Var) {
                return klbVar;
            }
        }
        klb klbVar2 = new klb((Context) this.b, f9Var);
        arrayList.add(klbVar2);
        return klbVar2;
    }

    @Override
    public final void onSuccess(Object obj) {
        r07 r07Var = (r07) obj;
        ao5 ao5Var = (ao5) this.c;
        u17 u17Var = (u17) this.b;
        o37 o37Var = (o37) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = o37Var.c;
        n17 n17Var = o37Var.b;
        t07 t07Var = (t07) this.a;
        copyOnWriteArraySet.remove(t07Var);
        boolean z = false;
        try {
            if (!u17Var.i()) {
                h37 h37Var = (h37) t07Var.e;
                h37Var.getClass();
                IBinder asBinder = h37Var.a.asBinder();
                r07Var.getClass();
                if (n17Var.Y(t07Var)) {
                    amd.f("MediaSessionStub", "Controller " + t07Var + " has sent connection request multiple times");
                }
                n17Var.a(asBinder, t07Var, r07Var.a, r07Var.b);
                tz0 S = n17Var.S(t07Var);
                if (S == null) {
                    amd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    u17Var.t();
                    tl8 tl8Var = u17Var.t;
                    pl8 pl8Var = u17Var.s;
                    u17Var.t();
                    el8 el8Var = r07Var.b;
                    pl8 a0 = o37Var.a0(o37Var.b0(pl8Var));
                    if (n17Var.Y(t07Var)) {
                        wxb wxbVar = a0.j;
                        c8c c8cVar = a0.F;
                        n17Var.F0();
                        pu2 pu2Var = (pu2) ((bt) n17Var.c).get(t07Var);
                        if (pu2Var != null) {
                            pu2Var.h = wxbVar;
                            pu2Var.i = c8cVar;
                        }
                    }
                    MediaSession.Token token = ((c17) u17Var.h.p.b).c.b;
                    u17Var.t();
                    is5 is5Var = r07Var.c;
                    if (is5Var == null) {
                        u17Var.t();
                        is5Var = u17Var.y;
                    }
                    is5 is5Var2 = r07Var.d;
                    if (is5Var2 == null) {
                        u17Var.t();
                        is5Var2 = u17Var.z;
                    }
                    u17Var.t();
                    is5 is5Var3 = is5Var;
                    se9 se9Var = u17Var.r;
                    is5 is5Var4 = is5Var2;
                    uea ueaVar = r07Var.a;
                    el8 q = tl8Var.q();
                    Bundle bundle = new Bundle(u17Var.j.a.d);
                    Bundle bundle2 = r07Var.e;
                    if (bundle2 == null) {
                        u17Var.t();
                        bundle2 = u17Var.A;
                    }
                    su2 su2Var = new su2(o37Var, is5Var3, is5Var4, se9Var, ueaVar, el8Var, q, bundle, bundle2, a0, token);
                    if (!u17Var.i()) {
                        try {
                            ((zn5) ao5Var).a(S.d(), su2Var.a(t07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!u17Var.x || !u17.j(t07Var)) {
                                u17Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        i5f.a(ao5Var);
                        return;
                    }
                }
            }
            i5f.a(ao5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                i5f.a(ao5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (ot4 ot4Var : ((HashMap) this.b).values()) {
            if (ot4Var != null) {
                arrayList.add(ot4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (ot4 ot4Var : ((HashMap) this.b).values()) {
            if (ot4Var != null) {
                arrayList.add(ot4Var.c);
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
    public final dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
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

    public final void w(ot4 ot4Var) {
        yr4 yr4Var = ot4Var.c;
        String str = yr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(yr4Var.e, ot4Var);
        if (bt4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + yr4Var);
        }
    }

    public final void x(ot4 ot4Var) {
        HashMap hashMap = (HashMap) this.b;
        yr4 yr4Var = ot4Var.c;
        if (yr4Var.T) {
            ((et4) this.d).f(yr4Var);
        }
        if (hashMap.get(yr4Var.e) == ot4Var && ((ot4) hashMap.put(yr4Var.e, null)) != null && bt4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + yr4Var);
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
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new k67((Context) this.b, (plb) menuItem));
    }

    @Override
    public final void reset() {
    }

    public gea(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public gea(byte b) {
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
                this.a = new c38();
                this.b = new c38();
                this.c = new dc8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public gea(cr4 cr4Var) {
        this.a = cr4Var;
        this.b = null;
        this.c = wxb.a;
        this.d = null;
    }

    public gea(ds7 ds7Var, zr7 zr7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = ds7Var;
        this.b = zr7Var;
    }
}
