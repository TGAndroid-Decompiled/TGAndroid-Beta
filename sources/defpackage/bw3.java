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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
public final class bw3 extends kh0 implements r18 {
    public static volatile bw3[] X = new bw3[4];
    public int H;
    public boolean I;
    public final cu6 J;
    public final ArrayList K;
    public final ArrayList L;
    public final SparseArray M;
    public final aw3 N;
    public final aw3 O;
    public final aw3 P;
    public final aw3 Q;
    public final aw3 R;
    public final aw3 S;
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

    public bw3(int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.<init>(int):void");
    }

    public static bw3 q(int i) {
        bw3 bw3Var;
        bw3 bw3Var2 = X[i];
        if (bw3Var2 == null) {
            synchronized (bw3.class) {
                bw3Var = X[i];
                if (bw3Var == null) {
                    bw3[] bw3VarArr = X;
                    bw3 bw3Var3 = new bw3(i);
                    bw3VarArr[i] = bw3Var3;
                    bw3Var = bw3Var3;
                }
            }
            return bw3Var;
        }
        return bw3Var2;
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

    public final void a(String str, ug7 ug7Var, zv3 zv3Var) {
        if (this.w) {
            this.x.put(str, zv3Var);
            return;
        }
        v(zv3Var);
        HashMap hashMap = this.n;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(new WeakReference(zv3Var));
        if (ug7Var != null) {
            HashMap hashMap2 = this.r;
            ArrayList arrayList2 = (ArrayList) hashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap2.put(str, arrayList2);
            }
            arrayList2.add(ug7Var);
        }
        this.s.put(zv3Var.getObserverTag(), str);
    }

    public final int b(org.telegram.tgnet.TLRPC.Message r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.b(org.telegram.tgnet.TLRPC$Message):int");
    }

    public final boolean c(int i, long j) {
        aw3 n;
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

    public final boolean d(ug7 ug7Var) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        if (ug7Var.D == 23) {
            boolean z = hwa.a;
            if (fk6.e(1024) && (storyItem = ((TLRPC.TL_messageMediaStory) ug7.n1(ug7Var)).storyItem) != null && (messageMedia = storyItem.media) != null && messageMedia.document != null && storyItem.isPublic) {
                return true;
            }
            return false;
        } else if (ug7Var.a1 != null) {
            return true;
        } else {
            if (!ug7Var.C3() && e(ug7Var) == 1) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        cu6 cu6Var = this.J;
        int i3 = v18.b2;
        SparseArray sparseArray = this.s;
        HashMap hashMap = this.n;
        if (i != i3 && i != v18.U1) {
            if (i != v18.a2 && i != v18.T1) {
                if (i == v18.Z1) {
                    this.w = true;
                    ArrayList arrayList = (ArrayList) hashMap.get((String) objArr[0]);
                    if (arrayList != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            WeakReference weakReference = (WeakReference) arrayList.get(i4);
                            if (weakReference.get() != null) {
                                ((zv3) weakReference.get()).i(l.longValue(), l2.longValue());
                            }
                        }
                    }
                    this.w = false;
                    u();
                    return;
                } else if (i == v18.Y1) {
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
                                ((zv3) weakReference2.get()).n(longValue, longValue2);
                            }
                        }
                    }
                    this.w = false;
                    u();
                    try {
                        ArrayList arrayList3 = (ArrayList) getSendMessagesHelper().a.get(str);
                        if (arrayList3 != null) {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                zna znaVar = (zna) arrayList3.get(i6);
                                if (znaVar.n == null) {
                                    long j = znaVar.a;
                                    Long l5 = (Long) cu6Var.f(j);
                                    if (znaVar.e == 4) {
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            ug7 ug7Var = (ug7) znaVar.E.get(str + "_i");
                                            if (ug7Var != null) {
                                                if (ug7.Q4(ug7Var.k)) {
                                                    getMessagesController().Q4(5, 0, j, 0L, null);
                                                } else if (ug7Var.F0() != null) {
                                                    getMessagesController().Q4(3, 0, j, 0L, null);
                                                }
                                                cu6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                            }
                                            getMessagesController().Q4(4, 0, j, 0L, null);
                                            cu6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    } else {
                                        znaVar.m.F0();
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            if (znaVar.m.l4()) {
                                                getMessagesController().Q4(8, 0, j, 0L, null);
                                            } else if (ug7.Q4(znaVar.m.k)) {
                                                getMessagesController().Q4(5, 0, j, 0L, null);
                                            } else if (ug7.W4(znaVar.m.k)) {
                                                getMessagesController().Q4(9, 0, j, 0L, null);
                                            } else if (znaVar.m.F0() != null) {
                                                getMessagesController().Q4(3, 0, j, 0L, null);
                                            } else if (znaVar.g != null) {
                                                getMessagesController().Q4(4, 0, j, 0L, null);
                                            }
                                            cu6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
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
                    ((ug7) arrayList4.get(i7)).z0 = true;
                }
                hashMap2.remove(str2);
            }
            ArrayList arrayList5 = (ArrayList) hashMap.get(str2);
            if (arrayList5 != null) {
                int size4 = arrayList5.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    WeakReference weakReference3 = (WeakReference) arrayList5.get(i8);
                    if (weakReference3.get() != null) {
                        ((zv3) weakReference3.get()).S(str2);
                        sparseArray.remove(((zv3) weakReference3.get()).getObserverTag());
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
                    zv3 zv3Var = (zv3) weakReference4.get();
                    if (num.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zv3Var.F(z);
                    if (num.intValue() != 1) {
                        sparseArray.remove(((zv3) weakReference4.get()).getObserverTag());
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

    public final int e(defpackage.ug7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.e(ug7):int");
    }

    public final boolean f() {
        aw3 n;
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
                    cw3 cw3Var = (cw3) arrayList.get(i2);
                    TLObject tLObject = cw3Var.a;
                    if (tLObject instanceof TLRPC.Photo) {
                        getFileLoader().f(kj4.x(((TLRPC.Photo) tLObject).sizes, cm.a1(false), false, null, false));
                    } else if (tLObject instanceof TLRPC.Document) {
                        getFileLoader().g((TLRPC.Document) cw3Var.a);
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
                    getFileLoader().g((TLRPC.Document) ((cw3) arrayList2.get(i4)).a);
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
                    getFileLoader().g((TLRPC.Document) ((cw3) arrayList3.get(i6)).a);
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
                    getFileLoader().g((TLRPC.Document) ((cw3) arrayList4.get(i8)).a);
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
        cw3 cw3Var = (cw3) hashMap.get(str);
        if (cw3Var != null) {
            hashMap.remove(str);
            this.h.remove(new Pair(Long.valueOf(cw3Var.c), Integer.valueOf(cw3Var.b)));
            if (i == 0 || i == 2) {
                sr7 messagesStorage = getMessagesStorage();
                long j = cw3Var.c;
                messagesStorage.a.b(new vp7(messagesStorage, cw3Var.b, j, (byte) 6));
            }
            int i2 = cw3Var.b;
            if (i2 == 1) {
                ArrayList arrayList = this.b;
                arrayList.remove(cw3Var);
                if (arrayList.isEmpty()) {
                    t(1);
                }
            } else if (i2 == 2) {
                ArrayList arrayList2 = this.c;
                arrayList2.remove(cw3Var);
                if (arrayList2.isEmpty()) {
                    t(2);
                }
            } else if (i2 == 4) {
                ArrayList arrayList3 = this.e;
                arrayList3.remove(cw3Var);
                if (arrayList3.isEmpty()) {
                    t(4);
                }
            } else if (i2 == 8) {
                ArrayList arrayList4 = this.d;
                arrayList4.remove(cw3Var);
                if (arrayList4.isEmpty()) {
                    t(8);
                }
            }
        }
    }

    public final void i(int i, long j) {
        SparseArray sparseArray = this.M;
        ug7 ug7Var = (ug7) sparseArray.get(i);
        if (ug7Var != null && ug7.B0(ug7Var.k) == j) {
            sparseArray.remove(i);
            if (sparseArray.size() == 0) {
                getNotificationCenter().k(v18.g5, new Object[0]);
            }
        }
    }

    public final void j(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 < arrayList2.size()) {
                    if (((ug7) arrayList.get(i)).f1() == ((ug7) arrayList2.get(i2)).f1() && ug7.B0(((ug7) arrayList2.get(i2)).k) == ug7.B0(((ug7) arrayList.get(i)).k)) {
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
                        if (((ug7) arrayList.get(i)).f1() == ((ug7) arrayList3.get(i3)).f1() && ug7.B0(((ug7) arrayList3.get(i3)).k) == ug7.B0(((ug7) arrayList.get(i)).k)) {
                            arrayList3.remove(i3);
                            break;
                        }
                        i3++;
                    }
                }
            }
            ((ug7) arrayList.get(i)).P = false;
            kj4.H(this.currentAccount).Z(((ug7) arrayList.get(i)).F0(), arrayList.get(i), 0, 0);
            kj4.H(this.currentAccount).g(((ug7) arrayList.get(i)).F0());
        }
        getNotificationCenter().k(v18.g5, new Object[0]);
        getMessagesStorage().a.b(new fi2(this, arrayList, (byte) 3));
    }

    public final int k() {
        int i = this.H;
        this.H = i + 1;
        return i;
    }

    public final int l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.l():int");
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

    public final aw3 n() {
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

    public final aw3 o() {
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

    public final aw3 p() {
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
                getConnectionsManager().sendRequest(new TL_account.getAutoDownloadSettings(), new uf(this, (byte) 21));
            }
        }
    }

    public final void t(int i) {
        int m = m();
        if ((m & 1) != 0 && (i & 1) != 0 && this.b.isEmpty()) {
            sr7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new fr7(messagesStorage, 1, (byte) 1));
        }
        if ((m & 2) != 0 && (i & 2) != 0 && this.c.isEmpty()) {
            sr7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new fr7(messagesStorage2, 2, (byte) 1));
        }
        if ((m & 4) != 0 && (i & 4) != 0 && this.e.isEmpty()) {
            sr7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new fr7(messagesStorage3, 4, (byte) 1));
        }
        if ((m & 8) != 0 && (i & 8) != 0 && this.d.isEmpty()) {
            sr7 messagesStorage4 = getMessagesStorage();
            messagesStorage4.a.b(new fr7(messagesStorage4, 8, (byte) 1));
        }
    }

    public final void u() {
        HashMap hashMap = this.x;
        for (Map.Entry entry : hashMap.entrySet()) {
            a((String) entry.getKey(), null, (zv3) entry.getValue());
        }
        hashMap.clear();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v((zv3) obj);
        }
        arrayList.clear();
    }

    public final void v(zv3 zv3Var) {
        if (this.w) {
            this.y.add(zv3Var);
            return;
        }
        int observerTag = zv3Var.getObserverTag();
        SparseArray sparseArray = this.s;
        String str = (String) sparseArray.get(observerTag);
        if (str != null) {
            HashMap hashMap = this.n;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList != null) {
                int i = 0;
                while (i < arrayList.size()) {
                    WeakReference weakReference = (WeakReference) arrayList.get(i);
                    if (weakReference.get() == null || weakReference.get() == zv3Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList.isEmpty()) {
                    hashMap.remove(str);
                }
            }
            sparseArray.remove(zv3Var.getObserverTag());
        }
    }

    public final void w(int i) {
        aw3 o;
        boolean z;
        int i2;
        long j;
        TL_account.saveAutoDownloadSettings saveautodownloadsettings = new TL_account.saveAutoDownloadSettings();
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
        saveautodownloadsettings.settings = tL_autoDownloadSettings;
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
        TLRPC.TL_autoDownloadSettings tL_autoDownloadSettings2 = saveautodownloadsettings.settings;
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
        getConnectionsManager().sendRequest(saveautodownloadsettings, new hi2((byte) 0));
    }

    public final void y() {
        ArrayList arrayList = this.K;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (getFileLoader().U(((ug7) arrayList.get(size)).T0())) {
                getFileLoader().Z(((ug7) arrayList.get(size)).F0(), arrayList.get(size), 2, 0);
            }
        }
    }
}
