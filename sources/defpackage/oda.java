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
public final class oda implements uu4, hr7, rjb, ag9 {
    public static oda e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public oda(Typeface typeface, jj7 jj7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        this.d = typeface;
        this.a = jj7Var;
        this.c = new lj7(1024);
        int a = jj7Var.a(6);
        if (a != 0) {
            int i6 = a + jj7Var.a;
            i = jj7Var.b.getInt(jj7Var.b.getInt(i6) + i6);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = jj7Var.a(6);
        if (a2 != 0) {
            int i7 = a2 + jj7Var.a;
            i2 = jj7Var.b.getInt(jj7Var.b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            yy3 yy3Var = new yy3(this, i8);
            ij7 b = yy3Var.b();
            int a3 = b.a(4);
            if (a3 != 0) {
                i3 = b.b.getInt(a3 + b.a);
            } else {
                i3 = 0;
            }
            Character.toChars(i3, (char[]) this.b, i8 << 1);
            ij7 b2 = yy3Var.b();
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
                lj7 lj7Var = (lj7) this.c;
                ij7 b3 = yy3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i10 = a5 + b3.a;
                    i5 = b3.b.getInt(b3.b.getInt(i10) + i10);
                } else {
                    i5 = 0;
                }
                lj7Var.a(yy3Var, 0, i5 - 1);
            } else {
                te6.j("invalid metadata codepoint length");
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

    public static synchronized oda t() {
        oda odaVar;
        synchronized (oda.class) {
            odaVar = e;
            if (odaVar == null) {
                odaVar = new oda((byte) 0);
                e = odaVar;
            }
        }
        return odaVar;
    }

    public final boolean A(f9 f9Var, j57 j57Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        okb o = o(f9Var);
        rqa rqaVar = (rqa) this.d;
        Menu menu = (Menu) rqaVar.get(j57Var);
        if (menu == null) {
            menu = new h67((Context) this.b, j57Var);
            rqaVar.put(j57Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    @Override
    public final void B(byte[] bArr, int i, int i2, qjb qjbVar, ru2 ru2Var) {
        s53 s53Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        kb8 kb8Var = (kb8) this.c;
        int[] iArr = kb8Var.b;
        j28 j28Var = kb8Var.a;
        j28 j28Var2 = (j28) this.b;
        j28 j28Var3 = (j28) this.a;
        j28Var3.L(i + i2, bArr);
        j28Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (ghc.R(j28Var3, j28Var2, inflater)) {
            j28Var3.L(j28Var2.c, j28Var2.a);
        }
        int i8 = 0;
        kb8Var.d = 0;
        kb8Var.e = 0;
        kb8Var.f = 0;
        kb8Var.g = 0;
        kb8Var.h = 0;
        kb8Var.i = 0;
        j28Var.K(0);
        kb8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (j28Var3.a() >= 3) {
            int i9 = j28Var3.c;
            int A2 = j28Var3.A();
            int H = j28Var3.H();
            int i10 = j28Var3.b + H;
            if (i10 > i9) {
                j28Var3.N(i9);
                i3 = i8;
                s53Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                j28Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = j28Var3.A();
                                    char c2 = c;
                                    double A4 = j28Var3.A();
                                    double A5 = j28Var3.A() - 128;
                                    double A6 = j28Var3.A() - 128;
                                    iArr[A3] = (j28Var3.A() << 24) | (ghc.i((int) ((1.402d * A5) + A4), 0, 255) << 16) | (ghc.i((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | ghc.i((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    kb8Var = kb8Var;
                                }
                                kb8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                j28Var3.O(3);
                                if ((j28Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = j28Var3.D()) >= 4) {
                                        kb8Var.h = j28Var3.H();
                                        kb8Var.i = j28Var3.H();
                                        j28Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = j28Var.b;
                                int i15 = j28Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    j28Var3.k(i14, min, j28Var.a);
                                    j28Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                kb8Var.d = j28Var3.H();
                                kb8Var.e = j28Var3.H();
                                j28Var3.O(11);
                                kb8Var.f = j28Var3.H();
                                kb8Var.g = j28Var3.H();
                                break;
                            }
                            break;
                    }
                    s53Var = null;
                    i3 = 0;
                } else {
                    if (kb8Var.d != 0 && kb8Var.e != 0 && kb8Var.h != 0 && kb8Var.i != 0 && (i4 = j28Var.c) != 0 && j28Var.b == i4 && kb8Var.c) {
                        j28Var.N(0);
                        int i16 = kb8Var.h * kb8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = j28Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = j28Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | j28Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[j28Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, kb8Var.h, kb8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = kb8Var.d;
                        float f3 = kb8Var.e;
                        s53Var = new s53(null, null, null, createBitmap, kb8Var.g / f3, 0, 0, kb8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, kb8Var.h / f2, kb8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        s53Var = null;
                    }
                    i3 = 0;
                    kb8Var.d = 0;
                    kb8Var.e = 0;
                    kb8Var.f = 0;
                    kb8Var.g = 0;
                    kb8Var.h = 0;
                    kb8Var.i = 0;
                    j28Var.K(0);
                    kb8Var.c = false;
                }
                j28Var3.N(i10);
            }
            if (s53Var != null) {
                arrayList.add(s53Var);
            }
            i8 = i3;
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final oq3 C(String str) {
        if (str != null) {
            tq3 tq3Var = new tq3((ArrayList) this.a, (ts5) this.c, (ArrayList) this.b);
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
                tq3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                tq3Var.i(str.substring(i));
            }
            tq3Var.f(tq3Var.n);
            ss5 f1 = tq3Var.j.f1(new zo4(tq3Var.k, tq3Var.m, (byte) 5));
            for (y1 y1Var : tq3Var.o) {
                y1Var.g(f1);
            }
            oq3 oq3Var = (oq3) tq3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return oq3Var;
            }
            throw rw6.l(it);
        }
        p5d.j("input must not be null");
        return null;
    }

    public final java.lang.Object E(defpackage.ey2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oda.E(ey2):java.lang.Object");
    }

    public final hh0 F(List list) {
        hh0 hh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (hh0) wve.a(f2, null);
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
                    hh0Var = (hh0) wve.b(subList);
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

    public final synchronized void I(usa usaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) != null && (arrayList = (ArrayList) this.b) != null) {
            if (((Socket) this.c) == null) {
                this.c = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    usa usaVar2 = (usa) obj;
                    if (usaVar2 != usaVar) {
                        usaVar2.a(new InterruptedException());
                        usaVar2.interrupt();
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
        an7 an7Var = (an7) this.c;
        if (((gr7) this.b) == null) {
            return;
        }
        oda odaVar = (oda) this.d;
        if (odaVar != null) {
            odaVar.a();
            this.d = null;
        }
        int i = an7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            kr7 kr7Var = (kr7) this.a;
            gr7 gr7Var = (gr7) this.b;
            if (i2 >= 0 && i2 < an7Var.b) {
                kr7Var.n(gr7Var, an7Var.a[i2]);
            } else {
                te6.g(an7Var.b - 1, jm9.l(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        an7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final oda b(int i) {
        if (((gr7) this.b) == null) {
            return this;
        }
        an7 an7Var = (an7) this.c;
        int i2 = an7Var.b + 1;
        int[] iArr = an7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            an7Var.a = iArr;
        }
        int i3 = an7Var.b;
        iArr[i3] = i;
        an7Var.b = i3 + 1;
        ((kr7) this.a).a((gr7) this.b, i);
        return this;
    }

    public final void c(fr4 fr4Var) {
        if (!((ArrayList) this.a).contains(fr4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(fr4Var);
            }
            fr4Var.w = true;
            return;
        }
        kk4.h(fr4Var, "Fragment already added: ");
    }

    public final oda d(int i) {
        if (((gr7) this.b) == null) {
            return this;
        }
        oda odaVar = (oda) this.d;
        if (odaVar == null) {
            odaVar = new oda(kr7.e(), (gr7) this.b);
            this.d = odaVar;
        }
        odaVar.b(i);
        return this;
    }

    @Override
    public final void e() {
        gl.e3(new vf9((e) this.a, (Context) this.b, (vsb) this.c, (fq9) this.d, (byte) 2), 200L);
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

    @Override
    public final void g() {
        gl.e3(new c49((e) this.a, (fq9) this.d, (byte) 18), 200L);
    }

    public final b40 h() {
        y27 y27Var;
        boolean z;
        if (!((zwb) this.c).p() && (y27Var = (y27) this.d) != null) {
            if (((zwb) this.c).b(y27Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            u1f.f(z);
        }
        return new b40(this);
    }

    public final java.lang.Object i(defpackage.ey2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oda.i(ey2):java.lang.Object");
    }

    @Override
    public final void j(Throwable th) {
        ((v27) this.d).c.remove((a07) this.a);
        h4f.a((gn5) this.c);
    }

    public final void k(long[] jArr, long j) {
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
                ec4 ec4Var = new ec4(j3, j2, i, "list_view", null, "chat_list", null, bc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                ec4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = bc4.i(i2);
                if (i3 != null) {
                    bc4.e.postRunnable(new ub4(i3, ec4Var, (byte) 0));
                }
            }
        }
    }

    public final fr4 l(String str) {
        vs4 vs4Var = (vs4) ((HashMap) this.b).get(str);
        if (vs4Var != null) {
            return vs4Var.c;
        }
        return null;
    }

    @Override
    public final void m() {
        e eVar = (e) this.a;
        eVar.showDialog(new kp8(eVar, 3, true));
    }

    public final fr4 n(String str) {
        for (vs4 vs4Var : ((HashMap) this.b).values()) {
            if (vs4Var != null) {
                fr4 fr4Var = vs4Var.c;
                if (!str.equals(fr4Var.e)) {
                    fr4Var = fr4Var.M.c.n(str);
                }
                if (fr4Var != null) {
                    return fr4Var;
                }
            }
        }
        return null;
    }

    public final okb o(f9 f9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            okb okbVar = (okb) arrayList.get(i);
            if (okbVar != null && okbVar.b == f9Var) {
                return okbVar;
            }
        }
        okb okbVar2 = new okb((Context) this.b, f9Var);
        arrayList.add(okbVar2);
        return okbVar2;
    }

    @Override
    public final void onSuccess(Object obj) {
        yz6 yz6Var = (yz6) obj;
        gn5 gn5Var = (gn5) this.c;
        b17 b17Var = (b17) this.b;
        v27 v27Var = (v27) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = v27Var.c;
        u07 u07Var = v27Var.b;
        a07 a07Var = (a07) this.a;
        copyOnWriteArraySet.remove(a07Var);
        boolean z = false;
        try {
            if (!b17Var.i()) {
                o27 o27Var = (o27) a07Var.e;
                o27Var.getClass();
                IBinder asBinder = o27Var.a.asBinder();
                yz6Var.getClass();
                if (u07Var.Y(a07Var)) {
                    xkd.f("MediaSessionStub", "Controller " + a07Var + " has sent connection request multiple times");
                }
                u07Var.f(asBinder, a07Var, yz6Var.a, yz6Var.b);
                hz0 S = u07Var.S(a07Var);
                if (S == null) {
                    xkd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    b17Var.t();
                    al8 al8Var = b17Var.t;
                    wk8 wk8Var = b17Var.s;
                    b17Var.t();
                    lk8 lk8Var = yz6Var.b;
                    wk8 a0 = v27Var.a0(v27Var.b0(wk8Var));
                    if (u07Var.Y(a07Var)) {
                        zwb zwbVar = a0.j;
                        f7c f7cVar = a0.F;
                        u07Var.F0();
                        xt2 xt2Var = (xt2) ((os) u07Var.c).get(a07Var);
                        if (xt2Var != null) {
                            xt2Var.h = zwbVar;
                            xt2Var.i = f7cVar;
                        }
                    }
                    MediaSession.Token token = ((j07) b17Var.h.p.b).c.b;
                    b17Var.t();
                    or5 or5Var = yz6Var.c;
                    if (or5Var == null) {
                        b17Var.t();
                        or5Var = b17Var.y;
                    }
                    or5 or5Var2 = yz6Var.d;
                    if (or5Var2 == null) {
                        b17Var.t();
                        or5Var2 = b17Var.z;
                    }
                    b17Var.t();
                    or5 or5Var3 = or5Var;
                    zd9 zd9Var = b17Var.r;
                    or5 or5Var4 = or5Var2;
                    cea ceaVar = yz6Var.a;
                    lk8 q = al8Var.q();
                    Bundle bundle = new Bundle(b17Var.j.a.d);
                    Bundle bundle2 = yz6Var.e;
                    if (bundle2 == null) {
                        b17Var.t();
                        bundle2 = b17Var.A;
                    }
                    au2 au2Var = new au2(v27Var, or5Var3, or5Var4, zd9Var, ceaVar, lk8Var, q, bundle, bundle2, a0, token);
                    if (!b17Var.i()) {
                        try {
                            ((fn5) gn5Var).a(S.d(), au2Var.a(a07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!b17Var.x || !b17.j(a07Var)) {
                                b17Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        h4f.a(gn5Var);
                        return;
                    }
                }
            }
            h4f.a(gn5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                h4f.a(gn5Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (vs4 vs4Var : ((HashMap) this.b).values()) {
            if (vs4Var != null) {
                arrayList.add(vs4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (vs4 vs4Var : ((HashMap) this.b).values()) {
            if (vs4Var != null) {
                arrayList.add(vs4Var.c);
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
    public final hjb s(int i, int i2, byte[] bArr) {
        return jm9.c(this, bArr, i2);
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

    public final void w(vs4 vs4Var) {
        fr4 fr4Var = vs4Var.c;
        String str = fr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(fr4Var.e, vs4Var);
        if (is4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fr4Var);
        }
    }

    public final void x(vs4 vs4Var) {
        HashMap hashMap = (HashMap) this.b;
        fr4 fr4Var = vs4Var.c;
        if (fr4Var.T) {
            ((ls4) this.d).f(fr4Var);
        }
        if (hashMap.get(fr4Var.e) == vs4Var && ((vs4) hashMap.put(fr4Var.e, null)) != null && is4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fr4Var);
        }
    }

    public final void y() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            k(jArr, uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean z(f9 f9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(o(f9Var), new r57((Context) this.b, (tkb) menuItem));
    }

    @Override
    public final void reset() {
    }

    public oda(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public oda(byte b) {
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
                this.a = new j28();
                this.b = new j28();
                this.c = new kb8();
                return;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                return;
        }
    }

    public oda(jq4 jq4Var) {
        this.a = jq4Var;
        this.b = null;
        this.c = zwb.a;
        this.d = null;
    }

    public oda(kr7 kr7Var, gr7 gr7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = kr7Var;
        this.b = gr7Var;
    }
}
