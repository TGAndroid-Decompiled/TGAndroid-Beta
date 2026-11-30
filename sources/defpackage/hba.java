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
public final class hba implements tt4, bp7, ihb, sd9 {
    public static hba e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public hba(Typeface typeface, gh7 gh7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = gh7Var;
        this.c = new ih7(1024);
        int a = gh7Var.a(6);
        if (a != 0) {
            int i6 = a + gh7Var.a;
            i = gh7Var.b.getInt(gh7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = gh7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + gh7Var.a;
            i2 = gh7Var.b.getInt(gh7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            yx3 yx3Var = new yx3(this, i8);
            fh7 b = yx3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            fh7 b2 = yx3Var.b();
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
                ih7 ih7Var = (ih7) this.c;
                fh7 b3 = yx3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                ih7Var.a(yx3Var, 0, i5 - 1);
            } else {
                kr5.i("invalid metadata codepoint length");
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

    public static synchronized hba v() {
        hba hbaVar;
        synchronized (hba.class) {
            hbaVar = e;
            if (hbaVar == null) {
                hbaVar = new hba((byte) 0);
                e = hbaVar;
            }
        }
        return hbaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            n(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(q(f9Var), new r37((Context) this.b, (kib) menuItem));
    }

    public final boolean C(f9 f9Var, j37 j37Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        fib q = q(f9Var);
        goa goaVar = (goa) this.d;
        Menu menu = (Menu) goaVar.get(j37Var);
        if (menu == null) {
            menu = new h47((Context) this.b, j37Var);
            goaVar.put(j37Var, menu);
        }
        return callback.onCreateActionMode(q, menu);
    }

    public final sp3 D(String str) {
        if (str != null) {
            wp3 wp3Var = new wp3((ArrayList) this.a, (tq5) this.c, (ArrayList) this.b);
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
                wp3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                wp3Var.i(str.substring(i));
            }
            wp3Var.f(wp3Var.n);
            sq5 q = wp3Var.j.q(new rn4(wp3Var.k, wp3Var.m, (byte) 6));
            for (y1 y1Var : wp3Var.o) {
                y1Var.g(q);
            }
            sp3 sp3Var = (sp3) wp3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return sp3Var;
            }
            throw uv6.l(it);
        }
        m6d.h("input must not be null");
        return null;
    }

    public final java.lang.Object F(defpackage.jx2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.F(jx2):java.lang.Object");
    }

    public final xg0 G(List list) {
        xg0 xg0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (xg0) ate.a(g, null);
        }
        Collections.sort(g, new sa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((xg0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            xg0 xg0Var2 = (xg0) g.get(i3);
            if (i2 != xg0Var2.c) {
                if (arrayList.size() == 1) {
                    return (xg0) g.get(0);
                }
            } else {
                arrayList.add(new Pair(xg0Var2.b, Integer.valueOf(xg0Var2.d)));
                i3++;
            }
        }
        xg0 xg0Var3 = (xg0) hashMap.get(arrayList);
        if (xg0Var3 == null) {
            List subList = g.subList(0, arrayList.size());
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
                    xg0Var = (xg0) ate.b(subList);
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

    public final synchronized void J(lqa lqaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    lqa lqaVar2 = (lqa) obj;
                    if (lqaVar2 != lqaVar) {
                        lqaVar2.a(new InterruptedException());
                        lqaVar2.interrupt();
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
        zk7 zk7Var = (zk7) this.c;
        if (((ap7) this.b) == null) {
            return;
        }
        hba hbaVar = (hba) this.d;
        if (hbaVar != null) {
            hbaVar.a();
            this.d = null;
        }
        int i = zk7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ep7 ep7Var = (ep7) this.a;
            ap7 ap7Var = (ap7) this.b;
            if (i2 >= 0 && i2 < zk7Var.b) {
                ep7Var.n(ap7Var, zk7Var.a[i2]);
            } else {
                kr5.g(zk7Var.b - 1, ck9.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        zk7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final hba b(int i) {
        if (((ap7) this.b) == null) {
            return this;
        }
        zk7 zk7Var = (zk7) this.c;
        int i2 = zk7Var.b + 1;
        int[] iArr = zk7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            zk7Var.a = iArr;
        }
        int i3 = zk7Var.b;
        iArr[i3] = i;
        zk7Var.b = i3 + 1;
        ((ep7) this.a).a((ap7) this.b, i);
        return this;
    }

    public final void c(eq4 eq4Var) {
        if (!((ArrayList) this.a).contains(eq4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(eq4Var);
            }
            eq4Var.w = true;
            return;
        }
        uj4.k(eq4Var, "Fragment already added: ");
    }

    @Override
    public final void d() {
        gl.e3(new nd9((e) this.a, (Context) this.b, (kqb) this.c, (ep9) this.d, (byte) 2), 200L);
    }

    public final hba e(int i) {
        if (((ap7) this.b) == null) {
            return this;
        }
        hba hbaVar = (hba) this.d;
        if (hbaVar == null) {
            hbaVar = new hba(ep7.e(), (ap7) this.b);
            this.d = hbaVar;
        }
        hbaVar.b(i);
        return this;
    }

    @Override
    public final void f() {
        gl.e3(new v19((e) this.a, (ep9) this.d, (byte) 17), 200L);
    }

    public final ArrayList g(List list) {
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

    public final r30 h() {
        z07 z07Var;
        boolean z;
        if (!((qub) this.c).p() && (z07Var = (z07) this.d) != null) {
            if (((qub) this.c).b(z07Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            yye.f(z);
        }
        return new r30(this);
    }

    @Override
    public final void i() {
        e eVar = (e) this.a;
        eVar.showDialog(new an8(eVar, 3, true));
    }

    @Override
    public final ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    @Override
    public final void k(Throwable th) {
        ((w07) this.d).c.remove((by6) this.a);
        n1f.a((fl5) this.c);
    }

    @Override
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
        v43 v43Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        c98 c98Var = (c98) this.c;
        int[] iArr = c98Var.b;
        b08 b08Var = c98Var.a;
        b08 b08Var2 = (b08) this.b;
        b08 b08Var3 = (b08) this.a;
        b08Var3.L(i + i2, bArr);
        b08Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (xec.R(b08Var3, b08Var2, inflater)) {
            b08Var3.L(b08Var2.c, b08Var2.a);
        }
        int i8 = 0;
        c98Var.d = 0;
        c98Var.e = 0;
        c98Var.f = 0;
        c98Var.g = 0;
        c98Var.h = 0;
        c98Var.i = 0;
        b08Var.K(0);
        c98Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (b08Var3.a() >= 3) {
            int i9 = b08Var3.c;
            int A2 = b08Var3.A();
            int H = b08Var3.H();
            int i10 = b08Var3.b + H;
            if (i10 > i9) {
                b08Var3.N(i9);
                i3 = i8;
                v43Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                b08Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = b08Var3.A();
                                    char c2 = c;
                                    double A4 = b08Var3.A();
                                    double A5 = b08Var3.A() - 128;
                                    double A6 = b08Var3.A() - 128;
                                    iArr[A3] = (b08Var3.A() << 24) | (xec.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (xec.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | xec.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    c98Var = c98Var;
                                }
                                c98Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                b08Var3.O(3);
                                if ((b08Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = b08Var3.D()) >= 4) {
                                        c98Var.h = b08Var3.H();
                                        c98Var.i = b08Var3.H();
                                        b08Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = b08Var.b;
                                int i15 = b08Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    b08Var3.k(i14, min, b08Var.a);
                                    b08Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                c98Var.d = b08Var3.H();
                                c98Var.e = b08Var3.H();
                                b08Var3.O(11);
                                c98Var.f = b08Var3.H();
                                c98Var.g = b08Var3.H();
                                break;
                            }
                            break;
                    }
                    v43Var = null;
                    i3 = 0;
                } else {
                    if (c98Var.d != 0 && c98Var.e != 0 && c98Var.h != 0 && c98Var.i != 0 && (i4 = b08Var.c) != 0 && b08Var.b == i4 && c98Var.c) {
                        b08Var.N(0);
                        int i16 = c98Var.h * c98Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = b08Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = b08Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | b08Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[b08Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, c98Var.h, c98Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = c98Var.d;
                        float f3 = c98Var.e;
                        v43Var = new v43(null, null, null, createBitmap, c98Var.g / f3, 0, 0, c98Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, c98Var.h / f2, c98Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        v43Var = null;
                    }
                    i3 = 0;
                    c98Var.d = 0;
                    c98Var.e = 0;
                    c98Var.f = 0;
                    c98Var.g = 0;
                    c98Var.h = 0;
                    c98Var.i = 0;
                    b08Var.K(0);
                    c98Var.c = false;
                }
                b08Var3.N(i10);
            }
            if (v43Var != null) {
                arrayList.add(v43Var);
            }
            i8 = i3;
        }
        xt2Var.accept(new y43(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final java.lang.Object m(defpackage.jx2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.m(jx2):java.lang.Object");
    }

    public final void n(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((xd) this.c).b;
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                db4 db4Var = new db4(j3, j2, i, "list_view", null, "chat_list", null, ab4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                db4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = ab4.i(i2);
                if (i3 != null) {
                    ab4.e.postRunnable(new ta4(i3, db4Var, (byte) 0));
                }
            }
        }
    }

    public final eq4 o(String str) {
        ur4 ur4Var = (ur4) ((HashMap) this.b).get(str);
        if (ur4Var != null) {
            return ur4Var.c;
        }
        return null;
    }

    @Override
    public final void onSuccess(Object obj) {
        zx6 zx6Var = (zx6) obj;
        fl5 fl5Var = (fl5) this.c;
        cz6 cz6Var = (cz6) this.b;
        w07 w07Var = (w07) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = w07Var.c;
        vy6 vy6Var = w07Var.b;
        by6 by6Var = (by6) this.a;
        copyOnWriteArraySet.remove(by6Var);
        boolean z = false;
        try {
            if (!cz6Var.i()) {
                p07 p07Var = (p07) by6Var.e;
                p07Var.getClass();
                IBinder asBinder = p07Var.a.asBinder();
                zx6Var.getClass();
                if (vy6Var.Y(by6Var)) {
                    bid.f("MediaSessionStub", "Controller " + by6Var + " has sent connection request multiple times");
                }
                vy6Var.i(asBinder, by6Var, zx6Var.a, zx6Var.b);
                wy0 Q = vy6Var.Q(by6Var);
                if (Q == null) {
                    bid.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    cz6Var.t();
                    qi8 qi8Var = cz6Var.t;
                    mi8 mi8Var = cz6Var.s;
                    cz6Var.t();
                    bi8 bi8Var = zx6Var.b;
                    mi8 a0 = w07Var.a0(w07Var.b0(mi8Var));
                    if (vy6Var.Y(by6Var)) {
                        qub qubVar = a0.j;
                        w4c w4cVar = a0.F;
                        vy6Var.D0();
                        dt2 dt2Var = (dt2) ((ps) vy6Var.c).get(by6Var);
                        if (dt2Var != null) {
                            dt2Var.h = qubVar;
                            dt2Var.i = w4cVar;
                        }
                    }
                    MediaSession.Token token = ((ky6) cz6Var.h.p.b).c.b;
                    cz6Var.t();
                    op5 op5Var = zx6Var.c;
                    if (op5Var == null) {
                        cz6Var.t();
                        op5Var = cz6Var.y;
                    }
                    op5 op5Var2 = zx6Var.d;
                    if (op5Var2 == null) {
                        cz6Var.t();
                        op5Var2 = cz6Var.z;
                    }
                    cz6Var.t();
                    op5 op5Var3 = op5Var;
                    rb9 rb9Var = cz6Var.r;
                    op5 op5Var4 = op5Var2;
                    vba vbaVar = zx6Var.a;
                    bi8 q = qi8Var.q();
                    Bundle bundle = new Bundle(cz6Var.j.a.d);
                    Bundle bundle2 = zx6Var.e;
                    if (bundle2 == null) {
                        cz6Var.t();
                        bundle2 = cz6Var.A;
                    }
                    gt2 gt2Var = new gt2(w07Var, op5Var3, op5Var4, rb9Var, vbaVar, bi8Var, q, bundle, bundle2, a0, token);
                    if (!cz6Var.i()) {
                        try {
                            ((el5) fl5Var).a(Q.d(), gt2Var.a(by6Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!cz6Var.x || !cz6.j(by6Var)) {
                                cz6Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        n1f.a(fl5Var);
                        return;
                    }
                }
            }
            n1f.a(fl5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                n1f.a(fl5Var);
            }
            throw th;
        }
    }

    public final eq4 p(String str) {
        for (ur4 ur4Var : ((HashMap) this.b).values()) {
            if (ur4Var != null) {
                eq4 eq4Var = ur4Var.c;
                if (!str.equals(eq4Var.e)) {
                    eq4Var = eq4Var.M.c.p(str);
                }
                if (eq4Var != null) {
                    return eq4Var;
                }
            }
        }
        return null;
    }

    public final fib q(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fib fibVar = (fib) arrayList.get(i);
            if (fibVar != null && fibVar.b == f9Var) {
                return fibVar;
            }
        }
        fib fibVar2 = new fib((Context) this.b, f9Var);
        arrayList.add(fibVar2);
        return fibVar2;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (ur4 ur4Var : ((HashMap) this.b).values()) {
            if (ur4Var != null) {
                arrayList.add(ur4Var);
            }
        }
        return arrayList;
    }

    @Override
    public final int s() {
        return 2;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (ur4 ur4Var : ((HashMap) this.b).values()) {
            if (ur4Var != null) {
                arrayList.add(ur4Var.c);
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

    public final void y(ur4 ur4Var) {
        eq4 eq4Var = ur4Var.c;
        String str = eq4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(eq4Var.e, ur4Var);
        if (hr4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + eq4Var);
        }
    }

    public final void z(ur4 ur4Var) {
        HashMap hashMap = (HashMap) this.b;
        eq4 eq4Var = ur4Var.c;
        if (eq4Var.T) {
            ((kr4) this.d).f(eq4Var);
        }
        if (hashMap.get(eq4Var.e) == ur4Var && ((ur4) hashMap.put(eq4Var.e, null)) != null && hr4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + eq4Var);
        }
    }

    @Override
    public final void reset() {
    }

    public hba(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public hba(byte b) {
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
                this.a = new b08();
                this.b = new b08();
                this.c = new c98();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public hba(ip4 ip4Var) {
        this.a = ip4Var;
        this.b = null;
        this.c = qub.a;
        this.d = null;
    }

    public hba(ep7 ep7Var, ap7 ap7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = ep7Var;
        this.b = ap7Var;
    }
}
