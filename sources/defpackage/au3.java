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
public final class au3 extends ph0 implements uv7 {
    public static volatile au3[] X = new au3[4];
    public int H;
    public boolean I;
    public final xo6 J;
    public final ArrayList K;
    public final ArrayList L;
    public final SparseArray M;
    public final zt3 N;
    public final zt3 O;
    public final zt3 P;
    public final zt3 Q;
    public final zt3 R;
    public final zt3 S;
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

    public au3(int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au3.<init>(int):void");
    }

    public static au3 q(int i) {
        au3 au3Var;
        au3 au3Var2 = X[i];
        if (au3Var2 == null) {
            synchronized (au3.class) {
                au3Var = X[i];
                if (au3Var == null) {
                    au3[] au3VarArr = X;
                    au3 au3Var3 = new au3(i);
                    au3VarArr[i] = au3Var3;
                    au3Var = au3Var3;
                }
            }
            return au3Var;
        }
        return au3Var2;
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

    public final void a(String str, xa7 xa7Var, yt3 yt3Var) {
        if (this.w) {
            this.x.put(str, yt3Var);
            return;
        }
        v(yt3Var);
        HashMap hashMap = this.n;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(new WeakReference(yt3Var));
        if (xa7Var != null) {
            HashMap hashMap2 = this.r;
            ArrayList arrayList2 = (ArrayList) hashMap2.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap2.put(str, arrayList2);
            }
            arrayList2.add(xa7Var);
        }
        this.s.put(yt3Var.getObserverTag(), str);
    }

    public final int b(org.telegram.tgnet.TLRPC.Message r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au3.b(org.telegram.tgnet.TLRPC$Message):int");
    }

    public final boolean c(int i, long j) {
        zt3 n;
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

    public final boolean d(xa7 xa7Var) {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        if (xa7Var.D == 23) {
            boolean z = fna.a;
            if (crh.e(1024) && (storyItem = ((TLRPC.TL_messageMediaStory) xa7.r1(xa7Var)).storyItem) != null && (messageMedia = storyItem.media) != null && messageMedia.document != null && storyItem.isPublic) {
                return true;
            }
            return false;
        } else if (xa7Var.a1 != null) {
            return true;
        } else {
            if (!xa7Var.K3() && e(xa7Var) == 1) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        xo6 xo6Var = this.J;
        int i3 = yv7.b2;
        SparseArray sparseArray = this.s;
        HashMap hashMap = this.n;
        if (i != i3 && i != yv7.U1) {
            if (i != yv7.a2 && i != yv7.T1) {
                if (i == yv7.Z1) {
                    this.w = true;
                    ArrayList arrayList = (ArrayList) hashMap.get((String) objArr[0]);
                    if (arrayList != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            WeakReference weakReference = (WeakReference) arrayList.get(i4);
                            if (weakReference.get() != null) {
                                ((yt3) weakReference.get()).j(l.longValue(), l2.longValue());
                            }
                        }
                    }
                    this.w = false;
                    u();
                    return;
                } else if (i == yv7.Y1) {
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
                                ((yt3) weakReference2.get()).n(longValue, longValue2);
                            }
                        }
                    }
                    this.w = false;
                    u();
                    try {
                        ArrayList arrayList3 = (ArrayList) getSendMessagesHelper().a.get(str);
                        if (arrayList3 != null) {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                hfa hfaVar = (hfa) arrayList3.get(i6);
                                if (hfaVar.n == null) {
                                    long j = hfaVar.a;
                                    Long l5 = (Long) xo6Var.f(j);
                                    if (hfaVar.e == 4) {
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            xa7 xa7Var = (xa7) hfaVar.E.get(str + "_i");
                                            if (xa7Var != null) {
                                                if (xa7.Y4(xa7Var.k)) {
                                                    getMessagesController().W4(5, 0, j, 0L, null);
                                                } else if (xa7Var.I0() != null) {
                                                    getMessagesController().W4(3, 0, j, 0L, null);
                                                }
                                                xo6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                            }
                                            getMessagesController().W4(4, 0, j, 0L, null);
                                            xo6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    } else {
                                        hfaVar.m.I0();
                                        if (l5 == null || l5.longValue() + 4000 < System.currentTimeMillis()) {
                                            if (hfaVar.m.t4()) {
                                                getMessagesController().W4(8, 0, j, 0L, null);
                                            } else if (xa7.Y4(hfaVar.m.k)) {
                                                getMessagesController().W4(5, 0, j, 0L, null);
                                            } else if (xa7.e5(hfaVar.m.k)) {
                                                getMessagesController().W4(9, 0, j, 0L, null);
                                            } else if (hfaVar.m.I0() != null) {
                                                getMessagesController().W4(3, 0, j, 0L, null);
                                            } else if (hfaVar.g != null) {
                                                getMessagesController().W4(4, 0, j, 0L, null);
                                            }
                                            xo6Var.k(j, Long.valueOf(System.currentTimeMillis()));
                                        }
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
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
                    ((xa7) arrayList4.get(i7)).z0 = true;
                }
                hashMap2.remove(str2);
            }
            ArrayList arrayList5 = (ArrayList) hashMap.get(str2);
            if (arrayList5 != null) {
                int size4 = arrayList5.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    WeakReference weakReference3 = (WeakReference) arrayList5.get(i8);
                    if (weakReference3.get() != null) {
                        ((yt3) weakReference3.get()).T(str2);
                        sparseArray.remove(((yt3) weakReference3.get()).getObserverTag());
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
                    yt3 yt3Var = (yt3) weakReference4.get();
                    if (num.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yt3Var.H(z);
                    if (num.intValue() != 1) {
                        sparseArray.remove(((yt3) weakReference4.get()).getObserverTag());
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

    public final int e(defpackage.xa7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au3.e(xa7):int");
    }

    public final boolean f() {
        zt3 n;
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
                    bu3 bu3Var = (bu3) arrayList.get(i2);
                    TLObject tLObject = bu3Var.a;
                    if (tLObject instanceof TLRPC.Photo) {
                        getFileLoader().f(og4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false));
                    } else if (tLObject instanceof TLRPC.Document) {
                        getFileLoader().g((TLRPC.Document) bu3Var.a);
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
                    getFileLoader().g((TLRPC.Document) ((bu3) arrayList2.get(i4)).a);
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
                    getFileLoader().g((TLRPC.Document) ((bu3) arrayList3.get(i6)).a);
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
                    getFileLoader().g((TLRPC.Document) ((bu3) arrayList4.get(i8)).a);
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
        bu3 bu3Var = (bu3) hashMap.get(str);
        if (bu3Var != null) {
            hashMap.remove(str);
            this.h.remove(new Pair(Long.valueOf(bu3Var.c), Integer.valueOf(bu3Var.b)));
            if (i == 0 || i == 2) {
                xl7 messagesStorage = getMessagesStorage();
                long j = bu3Var.c;
                messagesStorage.a.b(new wj7(messagesStorage, bu3Var.b, j, (byte) 6));
            }
            int i2 = bu3Var.b;
            if (i2 == 1) {
                ArrayList arrayList = this.b;
                arrayList.remove(bu3Var);
                if (arrayList.isEmpty()) {
                    t(1);
                }
            } else if (i2 == 2) {
                ArrayList arrayList2 = this.c;
                arrayList2.remove(bu3Var);
                if (arrayList2.isEmpty()) {
                    t(2);
                }
            } else if (i2 == 4) {
                ArrayList arrayList3 = this.e;
                arrayList3.remove(bu3Var);
                if (arrayList3.isEmpty()) {
                    t(4);
                }
            } else if (i2 == 8) {
                ArrayList arrayList4 = this.d;
                arrayList4.remove(bu3Var);
                if (arrayList4.isEmpty()) {
                    t(8);
                }
            }
        }
    }

    public final void i(int i, long j) {
        SparseArray sparseArray = this.M;
        xa7 xa7Var = (xa7) sparseArray.get(i);
        if (xa7Var != null && xa7.E0(xa7Var.k) == j) {
            sparseArray.remove(i);
            if (sparseArray.size() == 0) {
                getNotificationCenter().k(yv7.k5, new Object[0]);
            }
        }
    }

    public final void j(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 < arrayList2.size()) {
                    if (((xa7) arrayList.get(i)).j1() == ((xa7) arrayList2.get(i2)).j1() && xa7.E0(((xa7) arrayList2.get(i2)).k) == xa7.E0(((xa7) arrayList.get(i)).k)) {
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
                        if (((xa7) arrayList.get(i)).j1() == ((xa7) arrayList3.get(i3)).j1() && xa7.E0(((xa7) arrayList3.get(i3)).k) == xa7.E0(((xa7) arrayList.get(i)).k)) {
                            arrayList3.remove(i3);
                            break;
                        }
                        i3++;
                    }
                }
            }
            ((xa7) arrayList.get(i)).P = false;
            og4.I(this.currentAccount).a0(((xa7) arrayList.get(i)).I0(), arrayList.get(i), 0, 0);
            og4.I(this.currentAccount).g(((xa7) arrayList.get(i)).I0());
        }
        getNotificationCenter().k(yv7.k5, new Object[0]);
        getMessagesStorage().a.b(new og2(this, arrayList, (byte) 3));
    }

    public final int k() {
        int i = this.H;
        this.H = i + 1;
        return i;
    }

    public final int l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au3.l():int");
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

    public final zt3 n() {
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

    public final zt3 o() {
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

    public final zt3 p() {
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
                getConnectionsManager().sendRequest(new hkd((byte) 3), new fg(this, (byte) 21));
            }
        }
    }

    public final void t(int i) {
        int m = m();
        if ((m & 1) != 0 && (i & 1) != 0 && this.b.isEmpty()) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new il7(messagesStorage, 1, (byte) 1));
        }
        if ((m & 2) != 0 && (i & 2) != 0 && this.c.isEmpty()) {
            xl7 messagesStorage2 = getMessagesStorage();
            messagesStorage2.a.b(new il7(messagesStorage2, 2, (byte) 1));
        }
        if ((m & 4) != 0 && (i & 4) != 0 && this.e.isEmpty()) {
            xl7 messagesStorage3 = getMessagesStorage();
            messagesStorage3.a.b(new il7(messagesStorage3, 4, (byte) 1));
        }
        if ((m & 8) != 0 && (i & 8) != 0 && this.d.isEmpty()) {
            xl7 messagesStorage4 = getMessagesStorage();
            messagesStorage4.a.b(new il7(messagesStorage4, 8, (byte) 1));
        }
    }

    public final void u() {
        HashMap hashMap = this.x;
        for (Map.Entry entry : hashMap.entrySet()) {
            a((String) entry.getKey(), null, (yt3) entry.getValue());
        }
        hashMap.clear();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v((yt3) obj);
        }
        arrayList.clear();
    }

    public final void v(yt3 yt3Var) {
        if (this.w) {
            this.y.add(yt3Var);
            return;
        }
        int observerTag = yt3Var.getObserverTag();
        SparseArray sparseArray = this.s;
        String str = (String) sparseArray.get(observerTag);
        if (str != null) {
            HashMap hashMap = this.n;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList != null) {
                int i = 0;
                while (i < arrayList.size()) {
                    WeakReference weakReference = (WeakReference) arrayList.get(i);
                    if (weakReference.get() == null || weakReference.get() == yt3Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList.isEmpty()) {
                    hashMap.remove(str);
                }
            }
            sparseArray.remove(yt3Var.getObserverTag());
        }
    }

    public final void w(int i) {
        zt3 o;
        boolean z;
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
        ?? tLObject = new TLObject();
        tLMethod.settings = tLObject;
        boolean z2 = o.d;
        long[] jArr = o.b;
        tLObject.audio_preload_next = z2;
        tLObject.video_preload_large = o.c;
        tLObject.phonecalls_less_data = o.f;
        tLObject.video_upload_maxbitrate = o.h;
        tLObject.disabled = !z;
        int i2 = 0;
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
        bqb bqbVar = tLMethod.settings;
        if (z3) {
            i2 = (int) jArr[0];
        }
        bqbVar.photo_size_max = i2;
        long j2 = 0;
        if (z4) {
            j = jArr[1];
        } else {
            j = 0;
        }
        bqbVar.video_size_max = j;
        if (z5) {
            j2 = jArr[2];
        }
        bqbVar.file_size_max = j2;
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
    }

    public final void y() {
        ArrayList arrayList = this.K;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (getFileLoader().V(((xa7) arrayList.get(size)).W0())) {
                getFileLoader().a0(((xa7) arrayList.get(size)).I0(), arrayList.get(size), 2, 0);
            }
        }
    }
}
