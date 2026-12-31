package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.Comparator$CC;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t8b {
    public static final Comparator X = Comparator$CC.comparingInt(new vn((byte) 20));
    public b0d B;
    public final uh7 K;
    public int N;
    public boolean R;
    public ez S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final e9b k;
    public final SharedPreferences l;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final HashSet t;
    public int u;
    public int v;
    public final at3 w;
    public String y;
    public final bm6 b = new bm6();
    public final bm6 c = new bm6();
    public int d = 0;
    public final bm6 e = new bm6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final bm6 i = new bm6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final bm6 m = new bm6();
    public final bm6 x = new bm6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final bm6 E = new bm6();
    public final bm6 F = new bm6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final q01 J = new q01(this, (byte) 11);
    public final HashSet L = new HashSet();
    public final bm6 M = new bm6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public t8b(int i) {
        this.o = "";
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        arrayList.add(new TLObject());
        this.U = false;
        this.V = false;
        this.W = new HashSet();
        this.a = i;
        ?? obj = new Object();
        obj.a = i;
        obj.b = wi7.c0(i);
        this.k = obj;
        SharedPreferences sharedPreferences = gg7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        b0d b0dVar = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                b0dVar = b0d.a(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        this.B = b0dVar;
        e9b e9bVar = this.k;
        e9bVar.b.a.b(new q8b(e9bVar, new z7b(this, (byte) 1), (byte) 4));
        this.K = new uh7(this, i, (byte) 26);
        this.w = new at3(i);
    }

    public static org.telegram.tgnet.TLRPC.Document B(int r10, defpackage.e0d r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t8b.B(int, e0d):org.telegram.tgnet.TLRPC$Document");
    }

    public static boolean F(int i, TLRPC.Document document) {
        String t = le4.t(null, document);
        int lastIndexOf = t.lastIndexOf(46);
        if (!le4.I(i).V(t)) {
            File B = le4.B(4);
            if (lastIndexOf > 0) {
                t = t.substring(0, lastIndexOf);
            }
            if (!new File(B, t.concat(".temp")).exists()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean O(int i, TLRPC.Document document) {
        if (!new File(le4.B(6), le4.t(null, document)).exists()) {
            le4.I(i);
            if (!le4.M(document, null, true, true).exists()) {
                return false;
            }
        }
        return true;
    }

    public static e0d e(e0d e0dVar, e0d e0dVar2) {
        if (e0dVar2 == null) {
            return e0dVar;
        }
        if (e0dVar != null && e0dVar2.min) {
            e0dVar.pinned = e0dVar2.pinned;
            e0dVar.isPublic = e0dVar2.isPublic;
            e0dVar.close_friends = e0dVar2.close_friends;
            int i = e0dVar2.date;
            if (i != 0) {
                e0dVar.date = i;
            }
            int i2 = e0dVar2.expire_date;
            if (i2 != 0) {
                e0dVar.expire_date = i2;
            }
            e0dVar.caption = e0dVar2.caption;
            e0dVar.entities = e0dVar2.entities;
            mfc mfcVar = e0dVar2.media;
            if (mfcVar != null) {
                e0dVar.media = mfcVar;
            }
            return e0dVar;
        }
        return e0dVar2;
    }

    public static String j0(List list) {
        if (list == null) {
            return "null";
        }
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                str = str + ((e0d) list.get(i)).id + "@" + ((e0d) list.get(i)).dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public static String k0(ArrayList arrayList) {
        e0d e0dVar;
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                if (((z77) arrayList.get(i)).l == null) {
                    str = str + "null";
                } else {
                    str = str + e0dVar.id + "@" + e0dVar.dialogId;
                }
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public final h8b A(long j, boolean z) {
        bm6 bm6Var = this.F;
        h8b h8bVar = (h8b) bm6Var.f(j);
        if (h8bVar == null && z) {
            h8b h8bVar2 = new h8b(this.a, j, this);
            bm6Var.k(j, h8bVar2);
            return h8bVar2;
        }
        return h8bVar;
    }

    public final int C(boolean z) {
        if (z) {
            if (this.z) {
                return Math.max(1, this.v);
            }
            return this.h.size();
        } else if (this.p) {
            return Math.max(1, this.u);
        } else {
            return this.g.size();
        }
    }

    public final int D(int i, long j) {
        if (j == 0) {
            return 0;
        }
        qnc qncVar = (qnc) this.i.f(j);
        if (qncVar == null) {
            qncVar = y(j);
        }
        if (qncVar == null) {
            return 0;
        }
        if (j == zhf.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(qncVar.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < qncVar.stories.size(); i2++) {
            if (qncVar.stories.get(i2).media instanceof ngc) {
                return 3;
            }
            if ((i == 0 || qncVar.stories.get(i2).id == i) && qncVar.stories.get(i2).id > max) {
                if (qncVar.stories.get(i2).close_friends) {
                    return 2;
                }
                z = true;
            }
        }
        if (P(j) || !z) {
            return 0;
        }
        return 1;
    }

    public final ArrayList E(long j) {
        return (ArrayList) this.b.f(j);
    }

    public final boolean G(long j) {
        qnc qncVar = (qnc) this.i.f(j);
        if (qncVar == null) {
            qncVar = y(j);
        }
        if (qncVar == null) {
            return false;
        }
        for (int size = qncVar.stories.size() - 1; size >= 0; size--) {
            e0d e0dVar = qncVar.stories.get(size);
            if (e0dVar != null && (e0dVar.media instanceof ngc)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && nth.n(((qnc) arrayList.get(0)).peer) == zhf.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = zhf.h(this.a).n;
        qnc qncVar = (qnc) this.i.f(j);
        if ((qncVar != null && !qncVar.stories.isEmpty()) || !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        return false;
    }

    public final boolean J(long j) {
        if (j == 0) {
            return false;
        }
        if (L(j) || P(j)) {
            return true;
        }
        qnc qncVar = (qnc) this.i.f(j);
        if (qncVar == null) {
            qncVar = y(j);
        }
        if (qncVar == null || qncVar.stories.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean K(long j) {
        qnc qncVar = (qnc) this.i.f(j);
        if (qncVar == null) {
            qncVar = y(j);
        }
        if (qncVar == null) {
            return false;
        }
        if (j == zhf.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < qncVar.stories.size(); i++) {
            e0d e0dVar = qncVar.stories.get(i);
            if (e0dVar != null && e0dVar.id > qncVar.max_read_id) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        HashMap hashMap = (HashMap) this.e.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            if (hashMap != null && !hashMap.isEmpty()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean M(s0d s0dVar) {
        if (s0dVar == null) {
            return false;
        }
        long j = s0dVar.user_id;
        bm6 bm6Var = this.M;
        if (bm6Var.d(j)) {
            return ((Boolean) bm6Var.f(s0dVar.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            if (!s0dVar.blocked_my_stories_from && !s0dVar.blocked) {
                return false;
            }
            return true;
        }
        if (!this.L.contains(Long.valueOf(s0dVar.user_id)) && !s0dVar.blocked_my_stories_from && !s0dVar.blocked) {
            return false;
        }
        return true;
    }

    public final boolean N(s8d s8dVar) {
        if (s8dVar != null) {
            if (s8dVar.contact || s8dVar.id == gg7.w1(this.a).r4.u3.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList != null && !arrayList.isEmpty()) {
            return ((s8b) c50.g(1, arrayList)).M;
        }
        return false;
    }

    public final void Q(long j) {
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.C;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Long.valueOf(j));
        qe4.b("StoriesController loadAllStoriesForDialog " + j);
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = gg7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hv2(this, j, (byte) 8));
    }

    public final void R() {
        if (this.P || this.O) {
            return;
        }
        this.P = true;
        ?? tLMethod = new TLMethod();
        tLMethod.my_stories_from = true;
        tLMethod.offset = this.L.size();
        tLMethod.limit = 25;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new y7b(this, (byte) 1));
    }

    public final void S(boolean z) {
        String str;
        boolean z2;
        if (z) {
            if (this.r) {
                return;
            }
        } else if (this.q) {
            return;
        }
        if (!this.n) {
            boolean z3 = true;
            if (z) {
                this.r = true;
            } else {
                this.q = true;
            }
            ?? tLMethod = new TLMethod();
            if (z) {
                str = this.y;
                z2 = this.z;
            } else {
                str = this.o;
                z2 = this.p;
            }
            if (!TextUtils.isEmpty(str)) {
                tLMethod.state = str;
            }
            if (z2 && !TextUtils.isEmpty(str)) {
                tLMethod.next = true;
            } else {
                z3 = false;
            }
            tLMethod.hidden = z;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new c8b(this, z, (gme) tLMethod, z3));
        }
    }

    public final void T() {
        if (!this.U && !this.V) {
            this.U = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new e9e((byte) 9), new y7b(this, (byte) 0));
        }
    }

    public final void U(final qnc qncVar, final boolean z) {
        int i;
        if (qncVar != null) {
            final long n = nth.n(qncVar.peer);
            if (z) {
                i = -1;
            } else {
                i = 1;
            }
            final long j = n * i;
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.D;
            if (!hashSet.contains(valueOf)) {
                ArrayList<Integer> arrayList = null;
                for (int i2 = 0; i2 < qncVar.stories.size(); i2++) {
                    if (qncVar.stories.get(i2) instanceof h0d) {
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        arrayList.add(Integer.valueOf(qncVar.stories.get(i2).id));
                    }
                    if (arrayList != null && arrayList.size() > 14) {
                        break;
                    }
                }
                if (arrayList != null) {
                    hashSet.add(Long.valueOf(j));
                    lme lmeVar = new lme();
                    lmeVar.id = arrayList;
                    int i3 = this.a;
                    lmeVar.peer = gg7.w1(i3).n1(n);
                    ConnectionsManager.getInstance(i3).sendRequest(lmeVar, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            pm.h3(new zd4(t8b.this, j, z, qncVar, n, tLObject));
                        }
                    });
                }
            }
        }
    }

    public final void V() {
        if (this.A) {
            this.n = true;
            z7b z7bVar = new z7b(this, (byte) 2);
            e9b e9bVar = this.k;
            e9bVar.b.a.b(new q8b(e9bVar, z7bVar, (byte) 6));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        pm.h3(new gy1(this, j, i, (byte) 8));
    }

    public final boolean X(qnc qncVar, e0d e0dVar, boolean z) {
        if (e0dVar != null && qncVar != null) {
            long n = nth.n(qncVar.peer);
            if (e0dVar.justUploaded) {
                e0dVar.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(qncVar.max_read_id, Math.max(i, e0dVar.id));
            int i2 = this.a;
            vu7.o0.b(new mu7(vu7.o(i2), n, max, (byte) 1));
            qncVar.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(i2).n1(n);
                tLMethod.max_id = e0dVar.id;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
                ws7.f(i2).k(ws7.O5, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Y(long j, e0d e0dVar) {
        boolean z;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (e0dVar.attachPath == null) {
            int i = this.a;
            if (ls3.q(i).f()) {
                mfc mfcVar = e0dVar.media;
                if (mfcVar != null && z77.Y4(lvd.b(mfcVar))) {
                    z = true;
                } else {
                    z = false;
                }
                e0dVar.dialogId = j;
                mfc mfcVar2 = e0dVar.media;
                if (z) {
                    TLRPC.PhotoSize y = le4.y(lvd.b(mfcVar2).thumbs, 1000, false, null, false);
                    le4.I(i).a0(B(i, e0dVar), e0dVar, 0, 1);
                    le4.I(i).Y(tq5.d(y, lvd.b(e0dVar.media)), e0dVar, "jpg", 0, 1);
                } else {
                    if (mfcVar2 == null) {
                        photo = null;
                    } else {
                        photo = mfcVar2.photo;
                    }
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        le4.I(i).Y(tq5.j(le4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), e0dVar, "jpg", 0, 1);
                    }
                }
                if (e0dVar.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, e0dVar.media_areas.size()); i2++) {
                        if (e0dVar.media_areas.get(i2) instanceof bac) {
                            p99 e = p99.e(((bac) e0dVar.media_areas.get(i2)).reaction);
                            if (e.f != null) {
                                blb blbVar = (blb) cw6.e0(i).r.get(e.f);
                                if (blbVar != null) {
                                    le4.I(i).a0(blbVar.select_animation, e, 0, 0);
                                }
                            } else {
                                en enVar = new en(1, i, e.g);
                                enVar.m = true;
                                enVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(qnc qncVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= qncVar.stories.size()) {
                break;
            } else if (qncVar.stories.get(i2).id > qncVar.max_read_id) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        if (!qncVar.stories.isEmpty()) {
            long n = nth.n(qncVar.peer);
            Y(n, qncVar.stories.get(i));
            if (i > 0) {
                Y(n, qncVar.stories.get(i - 1));
            }
            if (i < qncVar.stories.size() - 1) {
                Y(n, qncVar.stories.get(i + 1));
            }
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        h8b A = A(j, true);
        A.getClass();
        t8b t8bVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = gg7.w1(i2).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.add_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            tLMethod.add_stories.add(Integer.valueOf(((e0d) obj).id));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            e0d e0dVar = (e0d) obj2;
            ArrayList<Integer> arrayList2 = e0dVar.albums;
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                e0dVar.albums = arrayList3;
                arrayList3.add(Integer.valueOf(i));
            } else if (!arrayList2.contains(Integer.valueOf(i))) {
                e0dVar.albums.add(Integer.valueOf(i));
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
        l8b z = t8bVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            l8b z2 = t8bVar.z(0, ((m8b) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.add_stories, false);
            }
        }
    }

    public final void a0(dtd dtdVar, boolean z, boolean z2, boolean z3) {
        ArrayList<e0d> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.h;
        ArrayList arrayList4 = this.g;
        if (!z3) {
            if (!z) {
                arrayList4.clear();
            } else {
                arrayList3.clear();
            }
        }
        if (n21.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < dtdVar.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(nth.n(dtdVar.peer_stories.get(i).peer));
            }
            qe4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        gg7.w1(i2).o4(dtdVar.users, z2);
        gg7.w1(i2).h4(dtdVar.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < dtdVar.peer_stories.size(); i3++) {
            qnc qncVar = dtdVar.peer_stories.get(i3);
            long n = nth.n(qncVar.peer);
            int i4 = 0;
            while (true) {
                int size = qncVar.stories.size();
                arrayList = qncVar.stories;
                if (i4 >= size) {
                    break;
                }
                e0d e0dVar = arrayList.get(i4);
                if ((e0dVar instanceof g0d) || ((e0dVar instanceof f0d) && currentTime > e0dVar.expire_date && !(e0dVar.media instanceof ngc))) {
                    vu7.o0.b(new mu7(vu7.o(i2), n, e0dVar.id, (byte) 0));
                    qncVar.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (!arrayList.isEmpty()) {
                d0(n, qncVar);
                for (int i5 = 0; i5 < 2; i5++) {
                    if (i5 == 0) {
                        arrayList2 = arrayList3;
                    } else {
                        arrayList2 = arrayList4;
                    }
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            break;
                        } else if (nth.n(((qnc) arrayList2.get(i6)).peer) == n) {
                            arrayList2.remove(i6);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
                if (n > 0) {
                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(qncVar);
                        } else {
                            arrayList4.add(qncVar);
                            Z(qncVar);
                        }
                    }
                } else {
                    iqb O0 = gg7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(qncVar);
                        } else {
                            arrayList4.add(qncVar);
                            Z(qncVar);
                        }
                    }
                }
            } else {
                this.i.l(n);
            }
        }
        if (!z2) {
            ArrayList<qnc> arrayList5 = dtdVar.peer_stories;
            ud udVar = new ud((byte) 10);
            e9b e9bVar = this.k;
            e9bVar.b.a.b(new d27(e9bVar, arrayList5, z3, z, udVar, (byte) 6));
        }
        uh7 uh7Var = this.K;
        pm.r(uh7Var);
        uh7Var.run();
    }

    public final void b(int i, long j, e0d e0dVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(e0dVar);
        a(i, j, arrayList);
    }

    public final void b0(m7d m7dVar) {
        s8d s8dVar;
        if (m7dVar.story == null) {
            return;
        }
        long n = nth.n(m7dVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i == 0) {
            qe4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        e9b e9bVar = this.k;
        if (i > 0) {
            s8dVar = gg7.w1(this.a).b2(Long.valueOf(n));
            if (s8dVar != null && (N(s8dVar) || s8dVar.self)) {
                e9bVar.b.a.b(new q8b(e9bVar, m7dVar, (byte) 8));
            }
        } else {
            e9bVar.b.a.b(new q8b(e9bVar, m7dVar, (byte) 8));
            s8dVar = null;
        }
        pm.h3(new a69(this, n, m7dVar, s8dVar, (byte) 10));
    }

    public final void c(long j, s8b s8bVar, bm6 bm6Var, boolean z) {
        ArrayList arrayList = (ArrayList) bm6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = zo6.s(bm6Var, j);
        }
        arrayList.add(s8bVar);
    }

    public final void c0(long j, qnc qncVar) {
        d0(j, qncVar);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e9b e9bVar = this.k;
        int i2 = this.a;
        if (i > 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                e9bVar.b.a.b(new d9b(e9bVar, qncVar, (byte) 1));
            }
        } else if (gd2.j0(gg7.w1(i2).O0(Long.valueOf(-j)))) {
            e9bVar.b.a.b(new d9b(e9bVar, qncVar, (byte) 1));
        }
    }

    public final void d(qnc qncVar) {
        ArrayList arrayList;
        long n = nth.n(qncVar.peer);
        int i = this.a;
        if (n == zhf.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (nth.n(((qnc) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(qncVar);
        }
        gg7.w1(i).B();
    }

    public final void d0(long j, qnc qncVar) {
        ArrayList<e0d> arrayList;
        ArrayList<e0d> arrayList2;
        bm6 bm6Var = this.i;
        qnc qncVar2 = (qnc) bm6Var.f(j);
        if (qncVar2 != null && (arrayList = qncVar2.stories) != null && !arrayList.isEmpty() && qncVar != null && (arrayList2 = qncVar.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < qncVar.stories.size(); i++) {
                if (qncVar.stories.get(i) instanceof h0d) {
                    int i2 = qncVar.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= qncVar2.stories.size()) {
                            break;
                        }
                        if (qncVar2.stories.get(i3).id == i2 && (qncVar2.stories.get(i3) instanceof f0d)) {
                            qncVar.stories.set(i, qncVar2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        bm6Var.k(j, qncVar);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        h8b A = A(j, true);
        A.getClass();
        t8b t8bVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = gg7.w1(i2).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.delete_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            tLMethod.delete_stories.add(Integer.valueOf(((e0d) obj).id));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            e0d e0dVar = (e0d) obj2;
            ArrayList<Integer> arrayList2 = e0dVar.albums;
            if (arrayList2 != null) {
                arrayList2.remove(Integer.valueOf(i));
                if (e0dVar.albums.isEmpty()) {
                    e0dVar.albums = null;
                }
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
        l8b z = t8bVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            l8b z2 = t8bVar.z(0, ((m8b) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.delete_stories, true);
            }
        }
    }

    public final void f(qnc qncVar) {
        iqb O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = nth.n(qncVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        s8d s8dVar = null;
        int i2 = this.a;
        if (i > 0) {
            s8d b2 = gg7.w1(i2).b2(Long.valueOf(n));
            if (b2 == null) {
                qe4.b("StoriesController can't apply story user == null");
                return;
            } else {
                s8dVar = b2;
                O0 = null;
            }
        } else {
            O0 = gg7.w1(i2).O0(Long.valueOf(-n));
            if (O0 == null) {
                qe4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i3 < arrayList.size()) {
                if (nth.n(((qnc) arrayList.get(i3)).peer) == n) {
                    arrayList.remove(i3);
                    z2 = true;
                    break;
                }
                i3++;
            } else {
                z2 = false;
                break;
            }
        }
        int i4 = 0;
        while (true) {
            arrayList2 = this.h;
            if (i4 >= arrayList2.size()) {
                break;
            } else if (nth.n(((qnc) arrayList2.get(i4)).peer) == n) {
                arrayList2.remove(i4);
                z2 = true;
                break;
            } else {
                i4++;
            }
        }
        if ((s8dVar == null || !s8dVar.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (n21.a) {
            qe4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, qncVar);
        } else {
            arrayList.add(0, qncVar);
        }
        if (!z2) {
            Q(n);
        }
        gg7.w1(i2).B();
    }

    public final void f0(int i, long j, yjf yjfVar) {
        qnc x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof h0d)) {
                    yjfVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        e0d e0dVar = (e0d) this.E.f(j2);
        if (e0dVar != null) {
            yjfVar.a(e0dVar);
            return;
        }
        lme lmeVar = new lme();
        lmeVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        lmeVar.peer = gg7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(lmeVar, new d8b(this, j2, yjfVar, (byte) 1));
    }

    public final boolean g(long j) {
        iqb O0;
        if (j >= 0 || (O0 = gg7.w1(this.a).O0(Long.valueOf(-j))) == null) {
            return false;
        }
        if (!O0.creator) {
            jqb jqbVar = O0.admin_rights;
            if (jqbVar == null || !jqbVar.edit_stories) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void g0(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.j;
        if (z) {
            longSparseIntArray.put(j, 1);
        } else {
            longSparseIntArray.delete(j);
        }
    }

    public final boolean h(long j) {
        if (zhf.h(this.a).e() != j && !g(j)) {
            return false;
        }
        return true;
    }

    public final void h0(b0d b0dVar) {
        this.B = b0dVar;
        int i = this.a;
        ws7.f(i).k(ws7.M5, new Object[0]);
        SharedPreferences.Editor edit = gg7.w1(i).d4.edit();
        if (b0dVar == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(b0dVar.getObjectSize());
        b0dVar.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        s8d b2;
        jqb jqbVar;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i < 0) {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null || !gd2.R(O0)) {
                return false;
            }
            if (O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.post_stories)) {
                return true;
            }
            return false;
        } else if (i > 0 && (b2 = gg7.w1(i2).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        } else {
            return false;
        }
    }

    public final void i0(long j, e0d e0dVar, p99 p99Var) {
        if (e0dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.story_id = e0dVar.id;
        int i = this.a;
        tLMethod.peer = gg7.w1(i).n1(j);
        if (p99Var == null) {
            tLMethod.reaction = new TLObject();
            e0dVar.flags &= -32769;
            e0dVar.sent_reaction = null;
        } else if (p99Var.g != 0) {
            ?? tLObject = new TLObject();
            tLObject.document_id = p99Var.g;
            tLMethod.reaction = tLObject;
            e0dVar.flags |= 32768;
            e0dVar.sent_reaction = tLObject;
        } else if (p99Var.f != null) {
            ?? tLObject2 = new TLObject();
            tLObject2.emoticon = p99Var.f;
            tLMethod.reaction = tLObject2;
            e0dVar.flags |= 32768;
            e0dVar.sent_reaction = tLObject2;
        }
        s0(j, e0dVar, false);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new mf1((byte) 2));
    }

    public final void j(long j, yjf yjfVar, boolean z, wue wueVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = gg7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new yt0(this, z, j, yjfVar, wueVar, (byte) 4), 1024);
    }

    public final void k(qnc qncVar) {
        if (qncVar != null && qncVar.stories != null) {
            int i = 0;
            while (i < qncVar.stories.size()) {
                if (h9b.w(this.a, qncVar.stories.get(i))) {
                    qncVar.stories.remove(i);
                    i--;
                }
                i++;
            }
            qncVar.checkedExpired = true;
        }
    }

    public final void l(ArrayList arrayList) {
        int i;
        ArrayList<e0d> arrayList2;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int size = arrayList.size();
            i = this.a;
            if (i2 >= size) {
                break;
            }
            qnc qncVar = (qnc) arrayList.get(i2);
            long n = nth.n(qncVar.peer);
            int i3 = 0;
            while (true) {
                int size2 = qncVar.stories.size();
                arrayList2 = qncVar.stories;
                if (i3 >= size2) {
                    break;
                }
                if (h9b.w(i, arrayList2.get(i3))) {
                    qncVar.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(qncVar);
                z = true;
            }
            i2++;
        }
        if (z) {
            ws7.f(i).k(ws7.E5, new Object[0]);
        }
    }

    public final void l0(long j, boolean z, boolean z2) {
        qnc qncVar;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (nth.n(((qnc) arrayList.get(i)).peer) == j) {
                    qncVar = (qnc) arrayList.remove(i);
                    break;
                }
                i++;
            } else {
                qncVar = null;
                break;
            }
        }
        if (qncVar != null) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList2.size()) {
                    if (nth.n(((qnc) arrayList2.get(i2)).peer) == j) {
                        break;
                    }
                    i2++;
                } else {
                    arrayList2.add(0, qncVar);
                    uh7 uh7Var = this.K;
                    pm.r(uh7Var);
                    uh7Var.run();
                    break;
                }
            }
        }
        int i3 = this.a;
        ws7.f(i3).k(ws7.E5, new Object[0]);
        gg7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                s8d b2 = gg7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                wi7.c0(i3).s1(Collections.singletonList(b2), null, false, true);
                gg7.w1(i3).n4(b2, false, false);
            } else {
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                wi7.c0(i3).s1(null, Collections.singletonList(O0), false, true);
                gg7.w1(i3).f4(false, O0);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gg7.w1(i3).n1(j);
            tLMethod.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new mf1((byte) 2));
        }
    }

    public final boolean m(defpackage.jxb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t8b.m(jxb):boolean");
    }

    public final void m0(long j, boolean z, boolean z2) {
        TLMethod<?> tLMethod;
        int i = this.a;
        h4c n1 = gg7.w1(i).n1(j);
        if (n1 instanceof p4c) {
            return;
        }
        this.M.k(j, Boolean.valueOf(z));
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf) != z) {
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.N++;
            } else {
                hashSet.remove(Long.valueOf(j));
                this.N--;
            }
        }
        if (z2) {
            if (z) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.my_stories_from = true;
                tLMethod2.id = n1;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.my_stories_from = true;
                tLMethod3.id = n1;
                tLMethod = tLMethod3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
        }
        ws7.f(i).k(ws7.d3, new Object[0]);
    }

    public final ez n() {
        int f;
        int size;
        ArrayList<e0d> arrayList;
        int i = this.a;
        if (zhf.h(i).p()) {
            f = gg7.w1(i).r4.O1.f();
        } else {
            f = gg7.w1(i).r4.N1.f();
        }
        ArrayList arrayList2 = (ArrayList) this.c.f(zhf.h(i).e());
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        qnc x = x(zhf.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new ez(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i).n1(zhf.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new y7b(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = qp8.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        qe4.b(o.toString());
        l8b z = z(0, -1, j, false);
        l8b z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        h8b A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l8b z3 = z(0, ((m8b) obj).a, j, false);
                if (z3 != null) {
                    z3.A(list);
                }
            }
        }
    }

    public final void o(int i, long j) {
        String str = "240:" + j + ":" + i;
        HashSet hashSet = this.W;
        if (hashSet.contains(str) || this.t.contains(str)) {
            return;
        }
        hashSet.add(str);
        lme lmeVar = new lme();
        int i2 = this.a;
        lmeVar.peer = gg7.w1(i2).n1(j);
        lmeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(lmeVar, new ai(this, i, str, j, (byte) 8));
    }

    public final void o0(long j, List list, boolean z) {
        qnc qncVar;
        boolean z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            t8d c2 = gg7.w1(i2).c2(j);
            if (c2 != null) {
                if (c2.stories == null) {
                    if (z) {
                        qnc qncVar2 = new qnc();
                        c2.stories = qncVar2;
                        qncVar2.peer = gg7.w1(i2).C1(j);
                        c2.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                qncVar = c2.stories;
            } else {
                return;
            }
        } else {
            lqb P0 = gg7.w1(i2).P0(-j);
            if (P0 != null) {
                if (P0.stories == null) {
                    if (z) {
                        qnc qncVar3 = new qnc();
                        P0.stories = qncVar3;
                        qncVar3.peer = gg7.w1(i2).C1(j);
                        P0.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                qncVar = P0.stories;
            } else {
                return;
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            e0d e0dVar = (e0d) list.get(i3);
            int i4 = 0;
            while (true) {
                if (i4 < qncVar.stories.size()) {
                    if (qncVar.stories.get(i4).id == e0dVar.id) {
                        boolean z3 = e0dVar instanceof g0d;
                        ArrayList<e0d> arrayList = qncVar.stories;
                        z2 = true;
                        if (z3) {
                            arrayList.remove(i4);
                        } else {
                            e0d e0dVar2 = arrayList.get(i4);
                            e0dVar = e(e0dVar2, e0dVar);
                            qncVar.stories.set(i4, e0dVar);
                            if (e0dVar.attachPath == null) {
                                e0dVar.attachPath = e0dVar2.attachPath;
                            }
                            if (e0dVar.firstFramePath == null) {
                                e0dVar.firstFramePath = e0dVar2.firstFramePath;
                            }
                            c50.q(e0dVar.id, new StringBuilder("StoriesController update story for full peer storyId="));
                        }
                    } else {
                        i4++;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                if (e0dVar instanceof g0d) {
                    c50.q(e0dVar.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    c50.q(e0dVar.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    qncVar.stories.add(e0dVar);
                    qncVar.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        at3 at3Var = this.w;
        Objects.requireNonNull(at3Var);
        pm.h3(new jva(at3Var, (byte) 19));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new e9e((byte) 8), new y7b(this, (byte) 4));
    }

    public final void p0(long j, qnc qncVar) {
        qnc qncVar2;
        if (qncVar != null && (qncVar2 = (qnc) this.i.f(j)) != null) {
            qe4.b("StoriesController update stories from full peer " + j);
            for (int i = 0; i < qncVar2.stories.size(); i++) {
                if (qncVar2.stories.get(i) instanceof h0d) {
                    int i2 = qncVar2.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= qncVar.stories.size()) {
                            break;
                        }
                        if (qncVar.stories.get(i3).id == i2 && (qncVar.stories.get(i3) instanceof f0d)) {
                            qncVar2.stories.set(i, qncVar.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final void q(long j, String str, yjf yjfVar) {
        h8b A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        ?? tLMethod = new TLMethod();
        tLMethod.stories = new ArrayList<>();
        tLMethod.peer = gg7.w1(i).n1(A.b);
        tLMethod.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new boa(A, yjfVar, (byte) 14));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = qp8.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        qe4.b(o.toString());
        l8b z2 = z(0, -1, j, false);
        l8b z3 = z(1, -1, j, false);
        if (z2 != null) {
            z2.D(list, z);
        }
        if (z3 != null) {
            z3.D(list, z);
        }
        ArrayList arrayList2 = this.I;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((g8b) obj).D(list, z);
        }
        h8b A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                l8b z4 = z(0, ((m8b) obj2).a, j, false);
                if (z4 != null) {
                    z4.D(list, z);
                }
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        lqb P0;
        qnc qncVar;
        t8d c2;
        bme bmeVar = new bme();
        int i = this.a;
        bmeVar.peer = gg7.w1(i).n1(j);
        bm6 bm6Var = this.i;
        qnc qncVar2 = (qnc) bm6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e0d e0dVar = (e0d) arrayList.get(i2);
            if (!(e0dVar instanceof g0d)) {
                if (qncVar2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= qncVar2.stories.size()) {
                            break;
                        } else if (qncVar2.stories.get(i3).id == e0dVar.id) {
                            qncVar2.stories.remove(i3);
                            if (qncVar2.stories.isEmpty()) {
                                bm6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                bmeVar.id.add(Integer.valueOf(e0dVar.id));
            }
        }
        if (j < 0 ? !((P0 = gg7.w1(i).P0(-j)) == null || (qncVar = P0.stories) == null) : !((c2 = gg7.w1(i).c2(j)) == null || (qncVar = c2.stories) == null)) {
            qncVar2 = qncVar;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            e0d e0dVar2 = (e0d) arrayList.get(i4);
            if (!(e0dVar2 instanceof g0d) && qncVar2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= qncVar2.stories.size()) {
                        break;
                    } else if (qncVar2.stories.get(i5).id == e0dVar2.id) {
                        qncVar2.stories.remove(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(bmeVar, new y7b(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = bmeVar.id;
        e9b e9bVar = this.k;
        e9bVar.b.a.b(new nx9(e9bVar, arrayList2, j, (byte) 9));
        ws7.f(i).k(ws7.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, vv1 vv1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = new ArrayList<>();
        qnc x = x(j);
        for (int i = 0; i < arrayList.size(); i++) {
            e0d e0dVar = (e0d) arrayList.get(i);
            if (!(e0dVar instanceof g0d)) {
                e0dVar.pinned = z;
                tLMethod.id.add(Integer.valueOf(e0dVar.id));
                if (x != null) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == e0dVar.id) {
                            x.stories.get(i2).pinned = z;
                            this.k.k(j, e0dVar);
                        }
                    }
                }
            }
        }
        qe4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        tLMethod.pinned = z;
        int i3 = this.a;
        tLMethod.peer = gg7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new oka(vv1Var, (byte) 6));
    }

    public final s8b s(long j, e0d e0dVar) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            return (s8b) hashMap.get(Integer.valueOf(e0dVar.id));
        }
        return null;
    }

    public final void s0(long j, e0d e0dVar, boolean z) {
        String str;
        StringBuilder o = qp8.o(j, "StoriesController updateStoryItem ", " ");
        if (e0dVar == null) {
            str = "null";
        } else {
            str = e0dVar.id + "@" + e0dVar.dialogId;
        }
        o.append(str);
        qe4.b(o.toString());
        q0(j, Collections.singletonList(e0dVar), z);
        this.k.k(j, e0dVar);
        o0(j, Collections.singletonList(e0dVar), false);
    }

    public final e0d t(int i, long j) {
        qnc qncVar = (qnc) this.i.f(j);
        if (qncVar != null) {
            for (int i2 = 0; i2 < qncVar.stories.size(); i2++) {
                if (qncVar.stories.get(i2).id == i) {
                    return qncVar.stories.get(i2);
                }
            }
            return null;
        }
        return null;
    }

    public final void t0(long j, int i, qqc qqcVar) {
        e0d t = t(i, j);
        if (t != null) {
            t.sent_reaction = qqcVar;
            int i2 = t.flags;
            if (qqcVar != null) {
                t.flags = i2 | 32768;
            } else {
                t.flags = i2 & (-32769);
            }
            s0(j, t, false);
        }
    }

    public final void u(ArrayList arrayList) {
        boolean z;
        s8d b2;
        int i = 0;
        while (i < arrayList.size()) {
            qnc qncVar = (qnc) arrayList.get(i);
            long n = nth.n(qncVar.peer);
            if (n > 0 && (b2 = gg7.w1(this.a).b2(Long.valueOf(n))) != null && !N(b2)) {
                arrayList.remove(i);
                i--;
                z = true;
            } else {
                z = false;
            }
            int i2 = 0;
            while (i2 < qncVar.stories.size()) {
                if (qncVar.stories.get(i2) instanceof g0d) {
                    qncVar.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && qncVar.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        m8b b;
        h8b A = A(j, false);
        if (A != null && (b = A.b(i)) != null) {
            return b.b;
        }
        return null;
    }

    public final int w(long j) {
        qnc x = x(j);
        if (x == null) {
            x = y(j);
        }
        if (x != null) {
            return Math.max(x.max_read_id, this.f.get(j, 0));
        }
        return this.f.get(j, 0);
    }

    public final qnc x(long j) {
        return (qnc) this.i.f(j);
    }

    public final qnc y(long j) {
        qnc qncVar;
        qnc qncVar2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            t8d c2 = gg7.w1(i2).c2(j);
            if (c2 != null && (qncVar2 = c2.stories) != null && !qncVar2.checkedExpired) {
                k(qncVar2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        lqb P0 = gg7.w1(i2).P0(-j);
        if (P0 != null && (qncVar = P0.stories) != null && !qncVar.checkedExpired) {
            k(qncVar);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final l8b z(int i, int i2, long j, boolean z) {
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            l8b l8bVar = (l8b) hashMap3.get(Integer.valueOf(i2));
            if (l8bVar == null && z) {
                l8b l8bVar2 = new l8b(this.a, j, i, i2, new z7b(this, (byte) 0));
                hashMap3.put(Integer.valueOf(i2), l8bVar2);
                return l8bVar2;
            }
            return l8bVar;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        l8b l8bVar3 = (l8b) hashMapArr[i].get(Long.valueOf(j));
        if (l8bVar3 == null && z) {
            if (i == 4) {
                HashMap hashMap4 = hashMapArr[i];
                Long valueOf2 = Long.valueOf(j);
                f8b f8bVar = new f8b(this.a, j, null, new z7b(this, (byte) 0));
                hashMap4.put(valueOf2, f8bVar);
                return f8bVar;
            }
            HashMap hashMap5 = hashMapArr[i];
            Long valueOf3 = Long.valueOf(j);
            l8b l8bVar4 = new l8b(this.a, j, i, i2, new z7b(this, (byte) 0));
            hashMap5.put(valueOf3, l8bVar4);
            return l8bVar4;
        }
        return l8bVar3;
    }
}
