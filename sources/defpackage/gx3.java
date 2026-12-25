package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getAutoDownloadSettings;
import org.telegram.tlgen.TLMethod_account_saveAutoDownloadSettings;
public final class gx3 extends li0 implements r28 {
    public static volatile gx3[] X = new gx3[4];
    public int H;
    public boolean I;
    public final jv6 J;
    public final ArrayList K;
    public final ArrayList L;
    public final SparseArray M;
    public final fx3 N;
    public final fx3 O;
    public final fx3 P;
    public final fx3 Q;
    public final fx3 R;
    public final fx3 S;
    public int T;
    public int U;
    public int V;
    public final o1 W;
    public int a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final HashMap f;
    public final HashMap h;
    public final HashMap n;
    public final HashMap r;
    public final SparseArray s;
    public boolean w;
    public final HashMap x;
    public final ArrayList y;

    public gx3(int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx3.<init>(int):void");
    }

    public static gx3 q(int i) {
        gx3 gx3Var;
        gx3 gx3Var2 = X[i];
        if (gx3Var2 == null) {
            synchronized (gx3.class) {
                gx3Var = X[i];
                if (gx3Var == null) {
                    gx3[] gx3VarArr = X;
                    gx3 gx3Var3 = new gx3(i);
                    gx3VarArr[i] = gx3Var3;
                    gx3Var = gx3Var3;
                }
            }
            return gx3Var;
        }
        return gx3Var2;
    }

    public static float r(long[] jArr) {
        if (jArr.length >= 2) {
            long j = jArr[1];
            if (j != 0) {
                return Math.min(1.0f, ((float) jArr[0]) / ((float) j));
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public static int x(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 4) {
            return 1;
        }
        if (i != 8) {
            return 0;
        }
        return 2;
    }

    public final void a(String str, qh7 qh7Var, ex3 ex3Var) {
        if (this.w) {
            this.x.put(str, ex3Var);
            return;
        }
        v(ex3Var);
        HashMap hashMap = this.n;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(new WeakReference(ex3Var));
        if (qh7Var != null) {
            HashMap hashMap2 = this.r;
            ArrayList arrayList2 = (ArrayList) hashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap2.put(str, arrayList2);
            }
            arrayList2.add(qh7Var);
        }
        this.s.put(ex3Var.getObserverTag(), str);
    }

    public final int b(org.telegram.tgnet.TLRPC.Message r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx3.b(org.telegram.tgnet.TLRPC$Message):int");
    }

    public final boolean c(int i, long j) {
        fx3 n;
        int e = a.e();
        if (e == 1) {
            if (this.R.g) {
                n = p();
            } else {
                return false;
            }
        } else if (e == 2) {
            if (this.S.g) {
                n = o();
            } else {
                return false;
            }
        } else if (this.Q.g) {
            n = n();
        } else {
            return false;
        }
        int i2 = n.a[1];
        long j2 = n.b[x(i)];
        if (i == 1 || (j != 0 && j <= j2)) {
            if (i == 2 || (i2 & i) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean d(qh7 qh7Var) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        if (qh7Var.D == 23) {
            boolean z = xwa.a;
            if (ml6.e(1024) && (storyItem = ((TLRPC.TL_messageMediaStory) qh7.q1(qh7Var)).storyItem) != null && (messageMedia = storyItem.media) != null && messageMedia.document != null && storyItem.isPublic) {
                return true;
            }
            return false;
        } else if (qh7Var.a1 != null) {
            return true;
        } else {
            if (!qh7Var.J3() && e(qh7Var) == 1) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        jv6 jv6Var = this.J;
        int i3 = v28.b2;
        SparseArray sparseArray = this.s;
        HashMap hashMap = this.n;
        if (i != i3 && i != v28.U1) {
            if (i != v28.a2 && i != v28.T1) {
                if (i == v28.Z1) {
                    this.w = true;
                    ArrayList arrayList = (ArrayList) hashMap.get((String) objArr[0]);
                    if (arrayList != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            WeakReference weakReference = (WeakReference) arrayList.get(i4);
                            if (weakReference.get() != null) {
                                ((ex3) weakReference.get()).i(l.longValue(), l2.longValue());
                            }
                        }
                    }
                    this.w = false;
                    u();
                    return;
                } else if (i == v28.Y1) {
                    this.w = true;
                    String str = (String) objArr[0];
                    ArrayList arrayList2 = (ArrayList) hashMap.get(str);
                    if (arrayList2 != null) {
                        Long l3 = (Long) objArr[1];
                        Long l4 = (Long) objArr[2];
                        Boolean bool = (Boolean) objArr[3];
                        int size2 = arrayList2.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            WeakReference weakReference2 = (WeakReference) arrayList2.get(i5);
                            if (weakReference2.get() != null) {
                                long longValue = l3.longValue();
                                long longValue2 = l4.longValue();
                                bool.getClass();
                                ((ex3) weakReference2.get()).n(longValue, longValue2);
                            }
                        }
                    }
                    this.w = false;
                    u();
                    try {
                        ArrayList arrayList3 = (ArrayList) getSendMessagesHelper().a.get(str);
                        if (arrayList3 != null) {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                qoa qoaVar = (qoa) arrayList3.get(i6);
                                if (qoaVar.n == null) {
                                    long j = qoaVar.a;
                                    Long l5 = (Long) jv6Var.f(j);
                                    if (qoaVar.e == 4) {
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            qh7 qh7Var = (qh7) qoaVar.E.get(str + "_i");
                                            if (qh7Var != null) {
                                                if (qh7.X4(qh7Var.k)) {
                                                    getMessagesController().V4(5, 0, j, 0L, null);
                                                } else if (qh7Var.I0() != null) {
                                                    getMessagesController().V4(3, 0, j, 0L, null);
                                                }
                                                jv6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                            }
                                            getMessagesController().V4(4, 0, j, 0L, null);
                                            jv6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    } else {
                                        qoaVar.m.I0();
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            if (qoaVar.m.s4()) {
                                                getMessagesController().V4(8, 0, j, 0L, null);
                                            } else if (qh7.X4(qoaVar.m.k)) {
                                                getMessagesController().V4(5, 0, j, 0L, null);
                                            } else if (qh7.d5(qoaVar.m.k)) {
                                                getMessagesController().V4(9, 0, j, 0L, null);
                                            } else if (qoaVar.m.I0() != null) {
                                                getMessagesController().V4(3, 0, j, 0L, null);
                                            } else if (qoaVar.g != null) {
                                                getMessagesController().V4(4, 0, j, 0L, null);
                                            }
                                            jv6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.w = true;
            String str2 = (String) objArr[0];
            HashMap hashMap2 = this.r;
            ArrayList arrayList4 = (ArrayList) hashMap2.get(str2);
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    ((qh7) arrayList4.get(i7)).z0 = true;
                }
                hashMap2.remove(str2);
            }
            ArrayList arrayList5 = (ArrayList) hashMap.get(str2);
            if (arrayList5 != null) {
                int size4 = arrayList5.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    WeakReference weakReference3 = (WeakReference) arrayList5.get(i8);
                    if (weakReference3.get() != null) {
                        ((ex3) weakReference3.get()).S(str2);
                        sparseArray.remove(((ex3) weakReference3.get()).getObserverTag());
                    }
                }
                hashMap.remove(str2);
            }
            this.w = false;
            u();
            h(0, str2);
            return;
        }
        String str3 = (String) objArr[0];
        Integer num = (Integer) objArr[1];
        this.w = true;
        ArrayList arrayList6 = (ArrayList) hashMap.get(str3);
        if (arrayList6 != null) {
            int size5 = arrayList6.size();
            for (int i9 = 0; i9 < size5; i9++) {
                WeakReference weakReference4 = (WeakReference) arrayList6.get(i9);
                if (weakReference4.get() != null) {
                    ex3 ex3Var = (ex3) weakReference4.get();
                    if (num.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ex3Var.G(z);
                    if (num.intValue() != 1) {
                        sparseArray.remove(((ex3) weakReference4.get()).getObserverTag());
                    }
                }
            }
            if (num.intValue() != 1) {
                hashMap.remove(str3);
            }
        }
        this.w = false;
        u();
        h(num.intValue(), str3);
    }

    public final int e(defpackage.qh7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx3.e(qh7):int");
    }

    public final boolean f() {
        fx3 n;
        int e = a.e();
        if (e == 1) {
            if (!this.R.g) {
                return false;
            }
            n = p();
        } else if (e == 2) {
            if (!this.S.g) {
                return false;
            }
            n = o();
        } else if (!this.Q.g) {
            return false;
        } else {
            n = n();
        }
        return n.e;
    }

    public final void g() {
        boolean z;
        int m = m();
        if (m != this.a) {
            this.a = m;
            int i = m & 1;
            ArrayList arrayList = this.b;
            if (i != 0) {
                if (arrayList.isEmpty()) {
                    t(1);
                }
            } else {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hx3 hx3Var = (hx3) arrayList.get(i2);
                    TLObject tLObject = hx3Var.a;
                    if (tLObject instanceof TLRPC.Photo) {
                        getFileLoader().f(mk4.y(((TLRPC.Photo) tLObject).sizes, cn.b1(false), false, null, false));
                    } else if (tLObject instanceof TLRPC.Document) {
                        getFileLoader().g((TLRPC.Document) hx3Var.a);
                    }
                }
                arrayList.clear();
            }
            int i3 = m & 2;
            ArrayList arrayList2 = this.c;
            if (i3 != 0) {
                if (arrayList2.isEmpty()) {
                    t(2);
                }
            } else {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    getFileLoader().g((TLRPC.Document) ((hx3) arrayList2.get(i4)).a);
                }
                arrayList2.clear();
            }
            int i5 = m & 8;
            ArrayList arrayList3 = this.d;
            if (i5 != 0) {
                if (arrayList3.isEmpty()) {
                    t(8);
                }
            } else {
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    getFileLoader().g((TLRPC.Document) ((hx3) arrayList3.get(i6)).a);
                }
                arrayList3.clear();
            }
            int i7 = m & 4;
            ArrayList arrayList4 = this.e;
            if (i7 != 0) {
                if (arrayList4.isEmpty()) {
                    t(4);
                }
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    getFileLoader().g((TLRPC.Document) ((hx3) arrayList4.get(i8)).a);
                }
                arrayList4.clear();
            }
            if (!this.Q.g && !this.S.g && !this.R.g) {
                z = false;
            } else {
                z = false;
                for (int i9 = 0; i9 < 4; i9++) {
                    if ((n().a[i9] & 1) != 0 || (p().a[i9] & 1) != 0 || (o().a[i9] & 1) != 0) {
                        z |= true;
                    }
                    if ((n().a[i9] & 2) != 0 || (p().a[i9] & 2) != 0 || (o().a[i9] & 2) != 0) {
                        z |= true;
                    }
                    if ((n().a[i9] & 4) != 0 || (p().a[i9] & 4) != 0 || (o().a[i9] & 4) != 0) {
                        z |= true;
                    }
                    if ((n().a[i9] & 8) != 0 || (p().a[i9] & 8) != 0 || (o().a[i9] & 8) != 0) {
                        z |= true;
                    }
                }
            }
            if (!z) {
                getMessagesStorage().s(0);
                return;
            }
            if (!(z & true)) {
                getMessagesStorage().s(1);
            }
            if (!(z & true)) {
                getMessagesStorage().s(2);
            }
            if (!(z & true)) {
                getMessagesStorage().s(4);
            }
            if (!(z & true)) {
                getMessagesStorage().s(8);
            }
        }
    }

    public final void h(int i, String str) {
        HashMap hashMap = this.f;
        hx3 hx3Var = (hx3) hashMap.get(str);
        if (hx3Var != null) {
            hashMap.remove(str);
            this.h.remove(new Pair(Long.valueOf(hx3Var.c), Integer.valueOf(hx3Var.b)));
            if (i == 0 || i == 2) {
                qs7 messagesStorage = getMessagesStorage();
                long j = hx3Var.c;
                messagesStorage.a.b(new tq7(messagesStorage, hx3Var.b, j, (byte) 6));
            }
            int i2 = hx3Var.b;
            if (i2 == 1) {
                ArrayList arrayList = this.b;
                arrayList.remove(hx3Var);
                if (arrayList.isEmpty()) {
                    t(1);
                }
            } else if (i2 == 2) {
                ArrayList arrayList2 = this.c;
                arrayList2.remove(hx3Var);
                if (arrayList2.isEmpty()) {
                    t(2);
                }
            } else if (i2 == 4) {
                ArrayList arrayList3 = this.e;
                arrayList3.remove(hx3Var);
                if (arrayList3.isEmpty()) {
                    t(4);
                }
            } else if (i2 == 8) {
                ArrayList arrayList4 = this.d;
                arrayList4.remove(hx3Var);
                if (arrayList4.isEmpty()) {
                    t(8);
                }
            }
        }
    }

    public final void i(int i, long j) {
        SparseArray sparseArray = this.M;
        qh7 qh7Var = (qh7) sparseArray.get(i);
        if (qh7Var != null && qh7.E0(qh7Var.k) == j) {
            sparseArray.remove(i);
            if (sparseArray.size() == 0) {
                getNotificationCenter().k(v28.k5, new Object[0]);
            }
        }
    }

    public final void j(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 < arrayList2.size()) {
                    if (((qh7) arrayList.get(i)).i1() == ((qh7) arrayList2.get(i2)).i1() && qh7.E0(((qh7) arrayList2.get(i2)).k) == qh7.E0(((qh7) arrayList.get(i)).k)) {
                        arrayList2.remove(i2);
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.K;
                        if (i3 >= arrayList3.size()) {
                            break;
                        }
                        if (((qh7) arrayList.get(i)).i1() == ((qh7) arrayList3.get(i3)).i1() && qh7.E0(((qh7) arrayList3.get(i3)).k) == qh7.E0(((qh7) arrayList.get(i)).k)) {
                            arrayList3.remove(i3);
                            break;
                        }
                        i3++;
                    }
                }
            }
            ((qh7) arrayList.get(i)).P = false;
            mk4.I(this.currentAccount).a0(((qh7) arrayList.get(i)).I0(), arrayList.get(i), 0, 0);
            mk4.I(this.currentAccount).g(((qh7) arrayList.get(i)).I0());
        }
        getNotificationCenter().k(v28.k5, new Object[0]);
        getMessagesStorage().a.b(new hj2(this, arrayList, (byte) 3));
    }

    public final int k() {
        int i = this.H;
        this.H = i + 1;
        return i;
    }

    public final int l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx3.l():int");
    }

    public final int m() {
        int e = a.e();
        int i = 0;
        if (e == 1) {
            if (this.R.g) {
                int i2 = 0;
                while (i < 4) {
                    i2 |= p().a[i];
                    i++;
                }
                return i2;
            }
        } else if (e == 2) {
            if (this.S.g) {
                int i3 = 0;
                while (i < 4) {
                    i3 |= o().a[i];
                    i++;
                }
                return i3;
            }
        } else if (this.Q.g) {
            int i4 = 0;
            while (i < 4) {
                i4 |= n().a[i];
                i++;
            }
            return i4;
        }
        return 0;
    }

    public final fx3 n() {
        int i = this.T;
        if (i == 0) {
            return this.N;
        }
        if (i == 1) {
            return this.O;
        }
        if (i == 2) {
            return this.P;
        }
        return this.Q;
    }

    public final fx3 o() {
        int i = this.V;
        if (i == 0) {
            return this.N;
        }
        if (i == 1) {
            return this.O;
        }
        if (i == 2) {
            return this.P;
        }
        return this.S;
    }

    public final fx3 p() {
        int i = this.U;
        if (i == 0) {
            return this.N;
        }
        if (i == 1) {
            return this.O;
        }
        if (i == 2) {
            return this.P;
        }
        return this.R;
    }

    public final void s(boolean z) {
        if (!this.I) {
            if (z || Math.abs(System.currentTimeMillis() - getUserConfig().e0) >= 86400000) {
                this.I = true;
                getConnectionsManager().sendRequest(new TLMethod_account_getAutoDownloadSettings(), new ug(this, (byte) 21));
            }
        }
    }

    public final void t(int i) {
        int m = m();
        if ((m & 1) != 0 && (i & 1) != 0 && this.b.isEmpty()) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ds7(messagesStorage, 1, (byte) 1));
        }
        if ((m & 2) != 0 && (i & 2) != 0 && this.c.isEmpty()) {
            qs7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new ds7(messagesStorage2, 2, (byte) 1));
        }
        if ((m & 4) != 0 && (i & 4) != 0 && this.e.isEmpty()) {
            qs7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new ds7(messagesStorage3, 4, (byte) 1));
        }
        if ((m & 8) != 0 && (i & 8) != 0 && this.d.isEmpty()) {
            qs7 messagesStorage4 = getMessagesStorage();
            messagesStorage4.a.b(new ds7(messagesStorage4, 8, (byte) 1));
        }
    }

    public final void u() {
        HashMap hashMap = this.x;
        for (Map.Entry entry : hashMap.entrySet()) {
            a((String) entry.getKey(), null, (ex3) entry.getValue());
        }
        hashMap.clear();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v((ex3) obj);
        }
        arrayList.clear();
    }

    public final void v(ex3 ex3Var) {
        if (this.w) {
            this.y.add(ex3Var);
            return;
        }
        int observerTag = ex3Var.getObserverTag();
        SparseArray sparseArray = this.s;
        String str = (String) sparseArray.get(observerTag);
        if (str != null) {
            HashMap hashMap = this.n;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList != null) {
                int i = 0;
                while (i < arrayList.size()) {
                    WeakReference weakReference = (WeakReference) arrayList.get(i);
                    if (weakReference.get() == null || weakReference.get() == ex3Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList.isEmpty()) {
                    hashMap.remove(str);
                }
            }
            sparseArray.remove(ex3Var.getObserverTag());
        }
    }

    public final void w(int i) {
        fx3 o;
        boolean z;
        int i2;
        long j;
        TLMethod_account_saveAutoDownloadSettings tLMethod_account_saveAutoDownloadSettings = new TLMethod_account_saveAutoDownloadSettings();
        if (i == 0) {
            o = n();
            z = this.Q.g;
        } else if (i == 1) {
            o = p();
            z = this.R.g;
        } else {
            o = o();
            z = this.S.g;
        }
        TLRPC.TL_autoDownloadSettings tL_autoDownloadSettings = new TLRPC.TL_autoDownloadSettings();
        tLMethod_account_saveAutoDownloadSettings.settings = tL_autoDownloadSettings;
        boolean z2 = o.d;
        long[] jArr = o.b;
        tL_autoDownloadSettings.audio_preload_next = z2;
        tL_autoDownloadSettings.video_preload_large = o.c;
        tL_autoDownloadSettings.phonecalls_less_data = o.f;
        tL_autoDownloadSettings.video_upload_maxbitrate = o.h;
        tL_autoDownloadSettings.disabled = !z;
        int i3 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            int[] iArr = o.a;
            if (i3 >= iArr.length) {
                break;
            }
            int i4 = iArr[i3];
            if ((i4 & 1) != 0) {
                z3 = true;
            }
            if ((i4 & 4) != 0) {
                z4 = true;
            }
            if ((i4 & 8) != 0) {
                z5 = true;
            }
            if (z3 && z4 && z5) {
                break;
            }
            i3++;
        }
        TLRPC.TL_autoDownloadSettings tL_autoDownloadSettings2 = tLMethod_account_saveAutoDownloadSettings.settings;
        if (z3) {
            i2 = (int) jArr[0];
        } else {
            i2 = 0;
        }
        tL_autoDownloadSettings2.photo_size_max = i2;
        long j2 = 0;
        if (z4) {
            j = jArr[1];
        } else {
            j = 0;
        }
        tL_autoDownloadSettings2.video_size_max = j;
        if (z5) {
            j2 = jArr[2];
        }
        tL_autoDownloadSettings2.file_size_max = j2;
        getConnectionsManager().sendRequest(tLMethod_account_saveAutoDownloadSettings, new jj2((byte) 0));
    }

    public final void y() {
        ArrayList arrayList = this.K;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (getFileLoader().V(((qh7) arrayList.get(size)).W0())) {
                getFileLoader().a0(((qh7) arrayList.get(size)).I0(), arrayList.get(size), 2, 0);
            }
        }
    }
}
