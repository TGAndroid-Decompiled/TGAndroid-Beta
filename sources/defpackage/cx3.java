package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cx3 extends ii0 implements a38 {
    public static volatile cx3[] X = new cx3[4];
    public int H;
    public boolean I;
    public final fv6 J;
    public final ArrayList K;
    public final ArrayList L;
    public final SparseArray M;
    public final bx3 N;
    public final bx3 O;
    public final bx3 P;
    public final bx3 Q;
    public final bx3 R;
    public final bx3 S;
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

    public cx3(int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx3.<init>(int):void");
    }

    public static cx3 q(int i) {
        cx3 cx3Var;
        cx3 cx3Var2 = X[i];
        if (cx3Var2 == null) {
            synchronized (cx3.class) {
                cx3Var = X[i];
                if (cx3Var == null) {
                    cx3[] cx3VarArr = X;
                    cx3 cx3Var3 = new cx3(i);
                    cx3VarArr[i] = cx3Var3;
                    cx3Var = cx3Var3;
                }
            }
            return cx3Var;
        }
        return cx3Var2;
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

    public final void a(String str, vh7 vh7Var, ax3 ax3Var) {
        if (this.w) {
            this.x.put(str, ax3Var);
            return;
        }
        v(ax3Var);
        HashMap hashMap = this.n;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(new WeakReference(ax3Var));
        if (vh7Var != null) {
            HashMap hashMap2 = this.r;
            ArrayList arrayList2 = (ArrayList) hashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap2.put(str, arrayList2);
            }
            arrayList2.add(vh7Var);
        }
        this.s.put(ax3Var.getObserverTag(), str);
    }

    public final int b(org.telegram.tgnet.TLRPC.Message r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx3.b(org.telegram.tgnet.TLRPC$Message):int");
    }

    public final boolean c(int i, long j) {
        bx3 n;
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

    public final boolean d(vh7 vh7Var) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        if (vh7Var.D == 23) {
            boolean z = pxa.a;
            if (il6.e(1024) && (storyItem = ((TLRPC.TL_messageMediaStory) vh7.q1(vh7Var)).storyItem) != null && (messageMedia = storyItem.media) != null && messageMedia.document != null && storyItem.isPublic) {
                return true;
            }
            return false;
        } else if (vh7Var.a1 != null) {
            return true;
        } else {
            if (!vh7Var.J3() && e(vh7Var) == 1) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        fv6 fv6Var = this.J;
        int i3 = e38.b2;
        SparseArray sparseArray = this.s;
        HashMap hashMap = this.n;
        if (i != i3 && i != e38.U1) {
            if (i != e38.a2 && i != e38.T1) {
                if (i == e38.Z1) {
                    this.w = true;
                    ArrayList arrayList = (ArrayList) hashMap.get((String) objArr[0]);
                    if (arrayList != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            WeakReference weakReference = (WeakReference) arrayList.get(i4);
                            if (weakReference.get() != null) {
                                ((ax3) weakReference.get()).i(l.longValue(), l2.longValue());
                            }
                        }
                    }
                    this.w = false;
                    u();
                    return;
                } else if (i == e38.Y1) {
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
                                ((ax3) weakReference2.get()).n(longValue, longValue2);
                            }
                        }
                    }
                    this.w = false;
                    u();
                    try {
                        ArrayList arrayList3 = (ArrayList) getSendMessagesHelper().a.get(str);
                        if (arrayList3 != null) {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                ipa ipaVar = (ipa) arrayList3.get(i6);
                                if (ipaVar.n == null) {
                                    long j = ipaVar.a;
                                    Long l5 = (Long) fv6Var.f(j);
                                    if (ipaVar.e == 4) {
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            vh7 vh7Var = (vh7) ipaVar.E.get(str + "_i");
                                            if (vh7Var != null) {
                                                if (vh7.X4(vh7Var.k)) {
                                                    getMessagesController().W4(5, 0, j, 0L, null);
                                                } else if (vh7Var.I0() != null) {
                                                    getMessagesController().W4(3, 0, j, 0L, null);
                                                }
                                                fv6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                            }
                                            getMessagesController().W4(4, 0, j, 0L, null);
                                            fv6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    } else {
                                        ipaVar.m.I0();
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            if (ipaVar.m.s4()) {
                                                getMessagesController().W4(8, 0, j, 0L, null);
                                            } else if (vh7.X4(ipaVar.m.k)) {
                                                getMessagesController().W4(5, 0, j, 0L, null);
                                            } else if (vh7.d5(ipaVar.m.k)) {
                                                getMessagesController().W4(9, 0, j, 0L, null);
                                            } else if (ipaVar.m.I0() != null) {
                                                getMessagesController().W4(3, 0, j, 0L, null);
                                            } else if (ipaVar.g != null) {
                                                getMessagesController().W4(4, 0, j, 0L, null);
                                            }
                                            fv6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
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
                    ((vh7) arrayList4.get(i7)).z0 = true;
                }
                hashMap2.remove(str2);
            }
            ArrayList arrayList5 = (ArrayList) hashMap.get(str2);
            if (arrayList5 != null) {
                int size4 = arrayList5.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    WeakReference weakReference3 = (WeakReference) arrayList5.get(i8);
                    if (weakReference3.get() != null) {
                        ((ax3) weakReference3.get()).S(str2);
                        sparseArray.remove(((ax3) weakReference3.get()).getObserverTag());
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
                    ax3 ax3Var = (ax3) weakReference4.get();
                    if (num.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ax3Var.F(z);
                    if (num.intValue() != 1) {
                        sparseArray.remove(((ax3) weakReference4.get()).getObserverTag());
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

    public final int e(defpackage.vh7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx3.e(vh7):int");
    }

    public final boolean f() {
        bx3 n;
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
                    dx3 dx3Var = (dx3) arrayList.get(i2);
                    TLObject tLObject = dx3Var.a;
                    if (tLObject instanceof TLRPC.Photo) {
                        getFileLoader().f(hk4.y(((TLRPC.Photo) tLObject).sizes, an.b1(false), false, null, false));
                    } else if (tLObject instanceof TLRPC.Document) {
                        getFileLoader().g((TLRPC.Document) dx3Var.a);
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
                    getFileLoader().g((TLRPC.Document) ((dx3) arrayList2.get(i4)).a);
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
                    getFileLoader().g((TLRPC.Document) ((dx3) arrayList3.get(i6)).a);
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
                    getFileLoader().g((TLRPC.Document) ((dx3) arrayList4.get(i8)).a);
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
        dx3 dx3Var = (dx3) hashMap.get(str);
        if (dx3Var != null) {
            hashMap.remove(str);
            this.h.remove(new Pair(Long.valueOf(dx3Var.c), Integer.valueOf(dx3Var.b)));
            if (i == 0 || i == 2) {
                at7 messagesStorage = getMessagesStorage();
                long j = dx3Var.c;
                messagesStorage.a.b(new cr7(messagesStorage, dx3Var.b, j, (byte) 6));
            }
            int i2 = dx3Var.b;
            if (i2 == 1) {
                ArrayList arrayList = this.b;
                arrayList.remove(dx3Var);
                if (arrayList.isEmpty()) {
                    t(1);
                }
            } else if (i2 == 2) {
                ArrayList arrayList2 = this.c;
                arrayList2.remove(dx3Var);
                if (arrayList2.isEmpty()) {
                    t(2);
                }
            } else if (i2 == 4) {
                ArrayList arrayList3 = this.e;
                arrayList3.remove(dx3Var);
                if (arrayList3.isEmpty()) {
                    t(4);
                }
            } else if (i2 == 8) {
                ArrayList arrayList4 = this.d;
                arrayList4.remove(dx3Var);
                if (arrayList4.isEmpty()) {
                    t(8);
                }
            }
        }
    }

    public final void i(int i, long j) {
        SparseArray sparseArray = this.M;
        vh7 vh7Var = (vh7) sparseArray.get(i);
        if (vh7Var != null && vh7.E0(vh7Var.k) == j) {
            sparseArray.remove(i);
            if (sparseArray.size() == 0) {
                getNotificationCenter().k(e38.k5, new Object[0]);
            }
        }
    }

    public final void j(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 < arrayList2.size()) {
                    if (((vh7) arrayList.get(i)).i1() == ((vh7) arrayList2.get(i2)).i1() && vh7.E0(((vh7) arrayList2.get(i2)).k) == vh7.E0(((vh7) arrayList.get(i)).k)) {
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
                        if (((vh7) arrayList.get(i)).i1() == ((vh7) arrayList3.get(i3)).i1() && vh7.E0(((vh7) arrayList3.get(i3)).k) == vh7.E0(((vh7) arrayList.get(i)).k)) {
                            arrayList3.remove(i3);
                            break;
                        }
                        i3++;
                    }
                }
            }
            ((vh7) arrayList.get(i)).P = false;
            hk4.I(this.currentAccount).a0(((vh7) arrayList.get(i)).I0(), arrayList.get(i), 0, 0);
            hk4.I(this.currentAccount).g(((vh7) arrayList.get(i)).I0());
        }
        getNotificationCenter().k(e38.k5, new Object[0]);
        getMessagesStorage().a.b(new aj2(this, arrayList, (byte) 3));
    }

    public final int k() {
        int i = this.H;
        this.H = i + 1;
        return i;
    }

    public final int l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx3.l():int");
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

    public final bx3 n() {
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

    public final bx3 o() {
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

    public final bx3 p() {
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
                getConnectionsManager().sendRequest(new asc((byte) 1), new sg(this, (byte) 21));
            }
        }
    }

    public final void t(int i) {
        int m = m();
        if ((m & 1) != 0 && (i & 1) != 0 && this.b.isEmpty()) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ms7(messagesStorage, 1, (byte) 1));
        }
        if ((m & 2) != 0 && (i & 2) != 0 && this.c.isEmpty()) {
            at7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new ms7(messagesStorage2, 2, (byte) 1));
        }
        if ((m & 4) != 0 && (i & 4) != 0 && this.e.isEmpty()) {
            at7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new ms7(messagesStorage3, 4, (byte) 1));
        }
        if ((m & 8) != 0 && (i & 8) != 0 && this.d.isEmpty()) {
            at7 messagesStorage4 = getMessagesStorage();
            messagesStorage4.a.b(new ms7(messagesStorage4, 8, (byte) 1));
        }
    }

    public final void u() {
        HashMap hashMap = this.x;
        for (Map.Entry entry : hashMap.entrySet()) {
            a((String) entry.getKey(), null, (ax3) entry.getValue());
        }
        hashMap.clear();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v((ax3) obj);
        }
        arrayList.clear();
    }

    public final void v(ax3 ax3Var) {
        if (this.w) {
            this.y.add(ax3Var);
            return;
        }
        int observerTag = ax3Var.getObserverTag();
        SparseArray sparseArray = this.s;
        String str = (String) sparseArray.get(observerTag);
        if (str != null) {
            HashMap hashMap = this.n;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList != null) {
                int i = 0;
                while (i < arrayList.size()) {
                    WeakReference weakReference = (WeakReference) arrayList.get(i);
                    if (weakReference.get() == null || weakReference.get() == ax3Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList.isEmpty()) {
                    hashMap.remove(str);
                }
            }
            sparseArray.remove(ax3Var.getObserverTag());
        }
    }

    public final void w(int i) {
        bx3 o;
        boolean z;
        int i2;
        long j;
        ?? tLMethod = new TLMethod();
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
        tLMethod.settings = tL_autoDownloadSettings;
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
        TLRPC.TL_autoDownloadSettings tL_autoDownloadSettings2 = tLMethod.settings;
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
        getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
    }

    public final void y() {
        ArrayList arrayList = this.K;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (getFileLoader().V(((vh7) arrayList.get(size)).W0())) {
                getFileLoader().a0(((vh7) arrayList.get(size)).I0(), arrayList.get(size), 2, 0);
            }
        }
    }
}
