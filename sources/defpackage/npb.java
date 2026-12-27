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
import org.telegram.tgnet.tl.TL_stories;
public final class npb {
    public static final Comparator X = Comparator$CC.comparingInt(new ho((byte) 20));
    public TL_stories.TL_storiesStealthMode B;
    public final xr7 K;
    public int N;
    public boolean R;
    public xz S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final ypb k;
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
    public final rx3 w;
    public String y;
    public final fv6 b = new fv6();
    public final fv6 c = new fv6();
    public int d = 0;
    public final fv6 e = new fv6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final fv6 i = new fv6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final fv6 m = new fv6();
    public final fv6 x = new fv6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final fv6 E = new fv6();
    public final fv6 F = new fv6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final c21 J = new c21(this, (byte) 11);
    public final HashSet L = new HashSet();
    public final fv6 M = new fv6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public npb(int i) {
        this.o = "";
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        arrayList.add(new TLRPC.TL_inputPeerSelf());
        this.U = false;
        this.V = false;
        this.W = new HashSet();
        this.a = i;
        ?? obj = new Object();
        obj.a = i;
        obj.b = at7.b0(i);
        this.k = obj;
        SharedPreferences sharedPreferences = kq7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_storiesStealthMode = TL_stories.TL_storiesStealthMode.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        this.B = tL_storiesStealthMode;
        ypb ypbVar = this.k;
        ypbVar.b.a.b(new lpb(ypbVar, new rob(this, (byte) 1), (byte) 2));
        this.K = new xr7(this, i, (byte) 26);
        this.w = new rx3(i);
    }

    public static org.telegram.tgnet.TLRPC.Document B(int r10, org.telegram.tgnet.tl.TL_stories.StoryItem r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npb.B(int, org.telegram.tgnet.tl.TL_stories$StoryItem):org.telegram.tgnet.TLRPC$Document");
    }

    public static boolean F(int i, TLRPC.Document document) {
        String t = hk4.t(null, document);
        int lastIndexOf = t.lastIndexOf(46);
        if (!hk4.I(i).V(t)) {
            File B = hk4.B(4);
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
        if (!new File(hk4.B(6), hk4.t(null, document)).exists()) {
            hk4.I(i);
            if (!hk4.M(document, null, true, true).exists()) {
                return false;
            }
        }
        return true;
    }

    public static TL_stories.StoryItem e(TL_stories.StoryItem storyItem, TL_stories.StoryItem storyItem2) {
        if (storyItem2 == null) {
            return storyItem;
        }
        if (storyItem != null && storyItem2.min) {
            storyItem.pinned = storyItem2.pinned;
            storyItem.isPublic = storyItem2.isPublic;
            storyItem.close_friends = storyItem2.close_friends;
            int i = storyItem2.date;
            if (i != 0) {
                storyItem.date = i;
            }
            int i2 = storyItem2.expire_date;
            if (i2 != 0) {
                storyItem.expire_date = i2;
            }
            storyItem.caption = storyItem2.caption;
            storyItem.entities = storyItem2.entities;
            TLRPC.MessageMedia messageMedia = storyItem2.media;
            if (messageMedia != null) {
                storyItem.media = messageMedia;
            }
            return storyItem;
        }
        return storyItem2;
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
                str = str + ((TL_stories.StoryItem) list.get(i)).id + "@" + ((TL_stories.StoryItem) list.get(i)).dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public static String k0(ArrayList arrayList) {
        TL_stories.StoryItem storyItem;
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                if (((vh7) arrayList.get(i)).l == null) {
                    str = str + "null";
                } else {
                    str = str + storyItem.id + "@" + storyItem.dialogId;
                }
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public final bpb A(long j, boolean z) {
        fv6 fv6Var = this.F;
        bpb bpbVar = (bpb) fv6Var.f(j);
        if (bpbVar == null && z) {
            bpb bpbVar2 = new bpb(this.a, j, this);
            fv6Var.k(j, bpbVar2);
            return bpbVar2;
        }
        return bpbVar;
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
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null) {
            return 0;
        }
        if (j == mfe.h(this.a).e() && !Utilities.x((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(peerStories.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
            if (peerStories.stories.get(i2).media instanceof TLRPC.TL_messageMediaVideoStream) {
                return 3;
            }
            if ((i == 0 || peerStories.stories.get(i2).id == i) && peerStories.stories.get(i2).id > max) {
                if (peerStories.stories.get(i2).close_friends) {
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
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null) {
            return false;
        }
        for (int size = peerStories.stories.size() - 1; size >= 0; size--) {
            TL_stories.StoryItem storyItem = peerStories.stories.get(size);
            if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && dm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer) == mfe.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = mfe.h(this.a).n;
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if ((peerStories != null && !peerStories.stories.isEmpty()) || !Utilities.x((Collection) this.b.f(j))) {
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
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null || peerStories.stories.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean K(long j) {
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null) {
            return false;
        }
        if (j == mfe.h(this.a).e() && !Utilities.x((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < peerStories.stories.size(); i++) {
            TL_stories.StoryItem storyItem = peerStories.stories.get(i);
            if (storyItem != null && storyItem.id > peerStories.max_read_id) {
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

    public final boolean M(TL_stories.StoryView storyView) {
        if (storyView == null) {
            return false;
        }
        long j = storyView.user_id;
        fv6 fv6Var = this.M;
        if (fv6Var.d(j)) {
            return ((Boolean) fv6Var.f(storyView.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            if (!storyView.blocked_my_stories_from && !storyView.blocked) {
                return false;
            }
            return true;
        }
        if (!this.L.contains(Long.valueOf(storyView.user_id)) && !storyView.blocked_my_stories_from && !storyView.blocked) {
            return false;
        }
        return true;
    }

    public final boolean N(TLRPC.User user) {
        if (user != null) {
            if (user.contact || user.id == kq7.w1(this.a).r4.t3.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList != null && !arrayList.isEmpty()) {
            return ((mpb) w50.g(1, arrayList)).M;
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
        mk4.b("StoriesController loadAllStoriesForDialog " + j);
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = kq7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pz2(this, j, (byte) 6));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new qob(this, (byte) 1));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new uob(this, z, (lid) tLMethod, z3));
        }
    }

    public final void T() {
        if (!this.U && !this.V) {
            this.U = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new asc((byte) 26), new qob(this, (byte) 0));
        }
    }

    public final void U(final TL_stories.PeerStories peerStories, final boolean z) {
        int i;
        if (peerStories != null) {
            final long n = dm3.n(peerStories.peer);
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
                for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                    if (peerStories.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped) {
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        arrayList.add(Integer.valueOf(peerStories.stories.get(i2).id));
                    }
                    if (arrayList != null && arrayList.size() > 14) {
                        break;
                    }
                }
                if (arrayList != null) {
                    hashSet.add(Long.valueOf(j));
                    qid qidVar = new qid();
                    qidVar.id = arrayList;
                    int i3 = this.a;
                    qidVar.peer = kq7.w1(i3).n1(n);
                    ConnectionsManager.getInstance(i3).sendRequest(qidVar, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            an.h3(new uj4(npb.this, j, z, peerStories, n, tLObject));
                        }
                    });
                }
            }
        }
    }

    public final void V() {
        if (this.A) {
            this.n = true;
            rob robVar = new rob(this, (byte) 2);
            ypb ypbVar = this.k;
            ypbVar.b.a.b(new lpb(ypbVar, robVar, (byte) 4));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        an.h3(new b12(this, j, i, (byte) 8));
    }

    public final boolean X(TL_stories.PeerStories peerStories, TL_stories.StoryItem storyItem, boolean z) {
        if (storyItem != null && peerStories != null) {
            long n = dm3.n(peerStories.peer);
            if (storyItem.justUploaded) {
                storyItem.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(peerStories.max_read_id, Math.max(i, storyItem.id));
            int i2 = this.a;
            c58.o0.b(new t48(c58.n(i2), n, max, (byte) 1));
            peerStories.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.w1(i2).n1(n);
                tLMethod.max_id = storyItem.id;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
                e38.f(i2).k(e38.O5, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Y(long j, TL_stories.StoryItem storyItem) {
        boolean z;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem.attachPath == null) {
            int i = this.a;
            if (cx3.q(i).f()) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null && vh7.W4(messageMedia.getDocument())) {
                    z = true;
                } else {
                    z = false;
                }
                storyItem.dialogId = j;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (z) {
                    TLRPC.PhotoSize y = hk4.y(messageMedia2.getDocument().thumbs, 1000, false, null, false);
                    hk4.I(i).a0(B(i, storyItem), storyItem, 0, 1);
                    hk4.I(i).Y(oz5.c(y, storyItem.media.getDocument()), storyItem, "jpg", 0, 1);
                } else {
                    if (messageMedia2 == null) {
                        photo = null;
                    } else {
                        photo = messageMedia2.photo;
                    }
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        hk4.I(i).Y(oz5.i(hk4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), storyItem, "jpg", 0, 1);
                    }
                }
                if (storyItem.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, storyItem.media_areas.size()); i2++) {
                        if (storyItem.media_areas.get(i2) instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                            jm9 d = jm9.d(((TL_stories.TL_mediaAreaSuggestedReaction) storyItem.media_areas.get(i2)).reaction);
                            if (d.f != null) {
                                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i).r.get(d.f);
                                if (tL_availableReaction != null) {
                                    hk4.I(i).a0(tL_availableReaction.select_animation, d, 0, 0);
                                }
                            } else {
                                pn pnVar = new pn(1, i, d.g);
                                pnVar.m = true;
                                pnVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(TL_stories.PeerStories peerStories) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= peerStories.stories.size()) {
                break;
            } else if (peerStories.stories.get(i2).id > peerStories.max_read_id) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        if (!peerStories.stories.isEmpty()) {
            long n = dm3.n(peerStories.peer);
            Y(n, peerStories.stories.get(i));
            if (i > 0) {
                Y(n, peerStories.stories.get(i - 1));
            }
            if (i < peerStories.stories.size() - 1) {
                Y(n, peerStories.stories.get(i + 1));
            }
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        bpb A = A(j, true);
        A.getClass();
        npb npbVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = kq7.w1(i2).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.add_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            tLMethod.add_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                storyItem.albums = arrayList3;
                arrayList3.add(Integer.valueOf(i));
            } else if (!arrayList2.contains(Integer.valueOf(i))) {
                storyItem.albums.add(Integer.valueOf(i));
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
        fpb z = npbVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            fpb z2 = npbVar.z(0, ((gpb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.add_stories, false);
            }
        }
    }

    public final void a0(TL_stories.TL_stories_allStories tL_stories_allStories, boolean z, boolean z2, boolean z3) {
        ArrayList<TL_stories.StoryItem> arrayList;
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
        if (a41.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < tL_stories_allStories.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(dm3.n(tL_stories_allStories.peer_stories.get(i).peer));
            }
            mk4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        kq7.w1(i2).q4(tL_stories_allStories.users, z2);
        kq7.w1(i2).j4(tL_stories_allStories.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < tL_stories_allStories.peer_stories.size(); i3++) {
            TL_stories.PeerStories peerStories = tL_stories_allStories.peer_stories.get(i3);
            long n = dm3.n(peerStories.peer);
            int i4 = 0;
            while (true) {
                int size = peerStories.stories.size();
                arrayList = peerStories.stories;
                if (i4 >= size) {
                    break;
                }
                TL_stories.StoryItem storyItem = arrayList.get(i4);
                if ((storyItem instanceof TL_stories.TL_storyItemDeleted) || ((storyItem instanceof TL_stories.TL_storyItem) && currentTime > storyItem.expire_date && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream))) {
                    c58.o0.b(new t48(c58.n(i2), n, storyItem.id, (byte) 0));
                    peerStories.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (!arrayList.isEmpty()) {
                d0(n, peerStories);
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
                        } else if (dm3.n(((TL_stories.PeerStories) arrayList2.get(i6)).peer) == n) {
                            arrayList2.remove(i6);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
                if (n > 0) {
                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(peerStories);
                        } else {
                            arrayList4.add(peerStories);
                            Z(peerStories);
                        }
                    }
                } else {
                    TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(peerStories);
                        } else {
                            arrayList4.add(peerStories);
                            Z(peerStories);
                        }
                    }
                }
            } else {
                this.i.l(n);
            }
        }
        if (!z2) {
            ArrayList<TL_stories.PeerStories> arrayList5 = tL_stories_allStories.peer_stories;
            wd wdVar = new wd((byte) 10);
            ypb ypbVar = this.k;
            ypbVar.b.a.b(new ob7(ypbVar, arrayList5, z3, z, wdVar, (byte) 6));
        }
        xr7 xr7Var = this.K;
        an.r(xr7Var);
        xr7Var.run();
    }

    public final void b(int i, long j, TL_stories.StoryItem storyItem) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        a(i, j, arrayList);
    }

    public final void b0(jfc jfcVar) {
        TLRPC.User user;
        if (jfcVar.story == null) {
            return;
        }
        long n = dm3.n(jfcVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i == 0) {
            mk4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        ypb ypbVar = this.k;
        if (i > 0) {
            user = kq7.w1(this.a).b2(Long.valueOf(n));
            if (user != null && (N(user) || user.self)) {
                ypbVar.b.a.b(new lpb(ypbVar, jfcVar, (byte) 6));
            }
        } else {
            ypbVar.b.a.b(new lpb(ypbVar, jfcVar, (byte) 6));
            user = null;
        }
        an.h3(new ni9(this, n, jfcVar, user, (byte) 10));
    }

    public final void c(long j, mpb mpbVar, fv6 fv6Var, boolean z) {
        ArrayList arrayList = (ArrayList) fv6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = qz6.r(fv6Var, j);
        }
        arrayList.add(mpbVar);
    }

    public final void c0(long j, TL_stories.PeerStories peerStories) {
        d0(j, peerStories);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ypb ypbVar = this.k;
        int i2 = this.a;
        if (i > 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                ypbVar.b.a.b(new xpb(ypbVar, peerStories, (byte) 1));
            }
        } else if (yg2.j0(kq7.w1(i2).O0(Long.valueOf(-j)))) {
            ypbVar.b.a.b(new xpb(ypbVar, peerStories, (byte) 1));
        }
    }

    public final void d(TL_stories.PeerStories peerStories) {
        ArrayList arrayList;
        long n = dm3.n(peerStories.peer);
        int i = this.a;
        if (n == mfe.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (dm3.n(((TL_stories.PeerStories) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(peerStories);
        }
        kq7.w1(i).B();
    }

    public final void d0(long j, TL_stories.PeerStories peerStories) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList<TL_stories.StoryItem> arrayList2;
        fv6 fv6Var = this.i;
        TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) fv6Var.f(j);
        if (peerStories2 != null && (arrayList = peerStories2.stories) != null && !arrayList.isEmpty() && peerStories != null && (arrayList2 = peerStories.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < peerStories.stories.size(); i++) {
                if (peerStories.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = peerStories.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= peerStories2.stories.size()) {
                            break;
                        }
                        if (peerStories2.stories.get(i3).id == i2 && (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            peerStories.stories.set(i, peerStories2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        fv6Var.k(j, peerStories);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        bpb A = A(j, true);
        A.getClass();
        npb npbVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = kq7.w1(i2).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.delete_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            tLMethod.delete_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 != null) {
                arrayList2.remove(Integer.valueOf(i));
                if (storyItem.albums.isEmpty()) {
                    storyItem.albums = null;
                }
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
        fpb z = npbVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            fpb z2 = npbVar.z(0, ((gpb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.delete_stories, true);
            }
        }
    }

    public final void f(TL_stories.PeerStories peerStories) {
        TLRPC.Chat O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = dm3.n(peerStories.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        TLRPC.User user = null;
        int i2 = this.a;
        if (i > 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
            if (b2 == null) {
                mk4.b("StoriesController can't apply story user == null");
                return;
            } else {
                user = b2;
                O0 = null;
            }
        } else {
            O0 = kq7.w1(i2).O0(Long.valueOf(-n));
            if (O0 == null) {
                mk4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i3 < arrayList.size()) {
                if (dm3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer) == n) {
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
            } else if (dm3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == n) {
                arrayList2.remove(i4);
                z2 = true;
                break;
            } else {
                i4++;
            }
        }
        if ((user == null || !user.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (a41.a) {
            mk4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, peerStories);
        } else {
            arrayList.add(0, peerStories);
        }
        if (!z2) {
            Q(n);
        }
        kq7.w1(i2).B();
    }

    public final void f0(int i, long j, qhe qheVar) {
        TL_stories.PeerStories x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped)) {
                    qheVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.E.f(j2);
        if (storyItem != null) {
            qheVar.a(storyItem);
            return;
        }
        qid qidVar = new qid();
        qidVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        qidVar.peer = kq7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(qidVar, new wob(this, j2, qheVar));
    }

    public final boolean g(long j) {
        TLRPC.Chat O0;
        if (j >= 0 || (O0 = kq7.w1(this.a).O0(Long.valueOf(-j))) == null) {
            return false;
        }
        if (!O0.creator) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights = O0.admin_rights;
            if (tL_chatAdminRights == null || !tL_chatAdminRights.edit_stories) {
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
        if (mfe.h(this.a).e() != j && !g(j)) {
            return false;
        }
        return true;
    }

    public final void h0(TL_stories.TL_storiesStealthMode tL_storiesStealthMode) {
        this.B = tL_storiesStealthMode;
        int i = this.a;
        e38.f(i).k(e38.M5, new Object[0]);
        SharedPreferences.Editor edit = kq7.w1(i).d4.edit();
        if (tL_storiesStealthMode == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(tL_storiesStealthMode.getObjectSize());
        tL_storiesStealthMode.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        TLRPC.User b2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i < 0) {
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null || !yg2.R(O0)) {
                return false;
            }
            if (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_stories)) {
                return true;
            }
            return false;
        } else if (i > 0 && (b2 = kq7.w1(i2).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        } else {
            return false;
        }
    }

    public final void i0(long j, TL_stories.StoryItem storyItem, jm9 jm9Var) {
        if (storyItem == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.story_id = storyItem.id;
        int i = this.a;
        tLMethod.peer = kq7.w1(i).n1(j);
        if (jm9Var == null) {
            tLMethod.reaction = new TLRPC.TL_reactionEmpty();
            storyItem.flags &= -32769;
            storyItem.sent_reaction = null;
        } else if (jm9Var.g != 0) {
            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
            tL_reactionCustomEmoji.document_id = jm9Var.g;
            tLMethod.reaction = tL_reactionCustomEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionCustomEmoji;
        } else if (jm9Var.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = jm9Var.f;
            tLMethod.reaction = tL_reactionEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionEmoji;
        }
        s0(j, storyItem, false);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new cj2((byte) 0));
    }

    public final void j(long j, qhe qheVar, boolean z, krd krdVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = kq7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new jv0(this, z, j, qheVar, krdVar, (byte) 4), 1024);
    }

    public final void k(ArrayList arrayList) {
        int i;
        ArrayList<TL_stories.StoryItem> arrayList2;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int size = arrayList.size();
            i = this.a;
            if (i2 >= size) {
                break;
            }
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList.get(i2);
            long n = dm3.n(peerStories.peer);
            int i3 = 0;
            while (true) {
                int size2 = peerStories.stories.size();
                arrayList2 = peerStories.stories;
                if (i3 >= size2) {
                    break;
                }
                if (dqb.w(i, arrayList2.get(i3))) {
                    peerStories.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(peerStories);
                z = true;
            }
            i2++;
        }
        if (z) {
            e38.f(i).k(e38.E5, new Object[0]);
        }
    }

    public final void l(TL_stories.PeerStories peerStories) {
        if (peerStories != null && peerStories.stories != null) {
            int i = 0;
            while (i < peerStories.stories.size()) {
                if (dqb.w(this.a, peerStories.stories.get(i))) {
                    peerStories.stories.remove(i);
                    i--;
                }
                i++;
            }
            peerStories.checkedExpired = true;
        }
    }

    public final void l0(long j, boolean z, boolean z2) {
        TL_stories.PeerStories peerStories;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (dm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer) == j) {
                    peerStories = (TL_stories.PeerStories) arrayList.remove(i);
                    break;
                }
                i++;
            } else {
                peerStories = null;
                break;
            }
        }
        if (peerStories != null) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList2.size()) {
                    if (dm3.n(((TL_stories.PeerStories) arrayList2.get(i2)).peer) == j) {
                        break;
                    }
                    i2++;
                } else {
                    arrayList2.add(0, peerStories);
                    xr7 xr7Var = this.K;
                    an.r(xr7Var);
                    xr7Var.run();
                    break;
                }
            }
        }
        int i3 = this.a;
        e38.f(i3).k(e38.E5, new Object[0]);
        kq7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                at7.b0(i3).r1(Collections.singletonList(b2), null, false, true);
                kq7.w1(i3).p4(b2, false, false);
            } else {
                TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                at7.b0(i3).r1(null, Collections.singletonList(O0), false, true);
                kq7.w1(i3).h4(O0, false);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = kq7.w1(i3).n1(j);
            tLMethod.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new cj2((byte) 0));
        }
    }

    public final boolean m(org.telegram.tgnet.TLRPC.TL_error r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npb.m(org.telegram.tgnet.TLRPC$TL_error):boolean");
    }

    public final void m0(long j, boolean z, boolean z2) {
        TLMethod<?> tLMethod;
        int i = this.a;
        TLRPC.InputPeer n1 = kq7.w1(i).n1(j);
        if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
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
        e38.f(i).k(e38.d3, new Object[0]);
    }

    public final xz n() {
        int f;
        int size;
        ArrayList<TL_stories.StoryItem> arrayList;
        int i = this.a;
        if (mfe.h(i).p()) {
            f = kq7.w1(i).r4.N1.f();
        } else {
            f = kq7.w1(i).r4.M1.f();
        }
        ArrayList arrayList2 = (ArrayList) this.c.f(mfe.h(i).e());
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        TL_stories.PeerStories x = x(mfe.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new xz(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(i).n1(mfe.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qob(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = g19.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        mk4.b(o.toString());
        fpb z = z(0, -1, j, false);
        fpb z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        bpb A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fpb z3 = z(0, ((gpb) obj).a, j, false);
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
        qid qidVar = new qid();
        int i2 = this.a;
        qidVar.peer = kq7.w1(i2).n1(j);
        qidVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(qidVar, new ai(this, i, str, j, (byte) 7));
    }

    public final void o0(long j, List list, boolean z) {
        TL_stories.PeerStories peerStories;
        boolean z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            TLRPC.UserFull c2 = kq7.w1(i2).c2(j);
            if (c2 != null) {
                if (c2.stories == null) {
                    if (z) {
                        TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                        c2.stories = tL_peerStories;
                        tL_peerStories.peer = kq7.w1(i2).C1(j);
                        c2.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                peerStories = c2.stories;
            } else {
                return;
            }
        } else {
            TLRPC.ChatFull P0 = kq7.w1(i2).P0(-j);
            if (P0 != null) {
                if (P0.stories == null) {
                    if (z) {
                        TL_stories.TL_peerStories tL_peerStories2 = new TL_stories.TL_peerStories();
                        P0.stories = tL_peerStories2;
                        tL_peerStories2.peer = kq7.w1(i2).C1(j);
                        P0.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                peerStories = P0.stories;
            } else {
                return;
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) list.get(i3);
            int i4 = 0;
            while (true) {
                if (i4 < peerStories.stories.size()) {
                    if (peerStories.stories.get(i4).id == storyItem.id) {
                        boolean z3 = storyItem instanceof TL_stories.TL_storyItemDeleted;
                        ArrayList<TL_stories.StoryItem> arrayList = peerStories.stories;
                        z2 = true;
                        if (z3) {
                            arrayList.remove(i4);
                        } else {
                            TL_stories.StoryItem storyItem2 = arrayList.get(i4);
                            storyItem = e(storyItem2, storyItem);
                            peerStories.stories.set(i4, storyItem);
                            if (storyItem.attachPath == null) {
                                storyItem.attachPath = storyItem2.attachPath;
                            }
                            if (storyItem.firstFramePath == null) {
                                storyItem.firstFramePath = storyItem2.firstFramePath;
                            }
                            w50.q(storyItem.id, new StringBuilder("StoriesController update story for full peer storyId="));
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
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    w50.q(storyItem.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    w50.q(storyItem.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    peerStories.stories.add(storyItem);
                    peerStories.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        rx3 rx3Var = this.w;
        Objects.requireNonNull(rx3Var);
        an.h3(new tcb(rx3Var, (byte) 17));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new qob(this, (byte) 4));
    }

    public final void p0(long j, TL_stories.PeerStories peerStories) {
        TL_stories.PeerStories peerStories2;
        if (peerStories != null && (peerStories2 = (TL_stories.PeerStories) this.i.f(j)) != null) {
            mk4.b("StoriesController update stories from full peer " + j);
            for (int i = 0; i < peerStories2.stories.size(); i++) {
                if (peerStories2.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = peerStories2.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= peerStories.stories.size()) {
                            break;
                        }
                        if (peerStories.stories.get(i3).id == i2 && (peerStories.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            peerStories2.stories.set(i, peerStories.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final void q(long j, String str, qhe qheVar) {
        bpb A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        ?? tLMethod = new TLMethod();
        tLMethod.stories = new ArrayList<>();
        tLMethod.peer = kq7.w1(i).n1(A.b);
        tLMethod.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x3b(A, qheVar, (byte) 14));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = g19.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        mk4.b(o.toString());
        fpb z2 = z(0, -1, j, false);
        fpb z3 = z(1, -1, j, false);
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
            ((apb) obj).D(list, z);
        }
        bpb A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                fpb z4 = z(0, ((gpb) obj2).a, j, false);
                if (z4 != null) {
                    z4.D(list, z);
                }
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        TLRPC.ChatFull P0;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull c2;
        fid fidVar = new fid();
        int i = this.a;
        fidVar.peer = kq7.w1(i).n1(j);
        fv6 fv6Var = this.i;
        TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) fv6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                if (peerStories2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= peerStories2.stories.size()) {
                            break;
                        } else if (peerStories2.stories.get(i3).id == storyItem.id) {
                            peerStories2.stories.remove(i3);
                            if (peerStories2.stories.isEmpty()) {
                                fv6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                fidVar.id.add(Integer.valueOf(storyItem.id));
            }
        }
        if (j < 0 ? !((P0 = kq7.w1(i).P0(-j)) == null || (peerStories = P0.stories) == null) : !((c2 = kq7.w1(i).c2(j)) == null || (peerStories = c2.stories) == null)) {
            peerStories2 = peerStories;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i4);
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && peerStories2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= peerStories2.stories.size()) {
                        break;
                    } else if (peerStories2.stories.get(i5).id == storyItem2.id) {
                        peerStories2.stories.remove(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(fidVar, new qob(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = fidVar.id;
        ypb ypbVar = this.k;
        ypbVar.b.a.b(new nya(ypbVar, arrayList2, j, (byte) 8));
        e38.f(i).k(e38.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, ry1 ry1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = new ArrayList<>();
        TL_stories.PeerStories x = x(j);
        for (int i = 0; i < arrayList.size(); i++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                storyItem.pinned = z;
                tLMethod.id.add(Integer.valueOf(storyItem.id));
                if (x != null) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == storyItem.id) {
                            x.stories.get(i2).pinned = z;
                            this.k.k(j, storyItem);
                        }
                    }
                }
            }
        }
        mk4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        tLMethod.pinned = z;
        int i3 = this.a;
        tLMethod.peer = kq7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new sja(ry1Var, (byte) 7));
    }

    public final mpb s(long j, TL_stories.StoryItem storyItem) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            return (mpb) hashMap.get(Integer.valueOf(storyItem.id));
        }
        return null;
    }

    public final void s0(long j, TL_stories.StoryItem storyItem, boolean z) {
        String str;
        StringBuilder o = g19.o(j, "StoriesController updateStoryItem ", " ");
        if (storyItem == null) {
            str = "null";
        } else {
            str = storyItem.id + "@" + storyItem.dialogId;
        }
        o.append(str);
        mk4.b(o.toString());
        q0(j, Collections.singletonList(storyItem), z);
        this.k.k(j, storyItem);
        o0(j, Collections.singletonList(storyItem), false);
    }

    public final TL_stories.StoryItem t(int i, long j) {
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories != null) {
            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                if (peerStories.stories.get(i2).id == i) {
                    return peerStories.stories.get(i2);
                }
            }
            return null;
        }
        return null;
    }

    public final void t0(long j, int i, TLRPC.Reaction reaction) {
        TL_stories.StoryItem t = t(i, j);
        if (t != null) {
            t.sent_reaction = reaction;
            int i2 = t.flags;
            if (reaction != null) {
                t.flags = i2 | 32768;
            } else {
                t.flags = i2 & (-32769);
            }
            s0(j, t, false);
        }
    }

    public final void u(ArrayList arrayList) {
        boolean z;
        TLRPC.User b2;
        int i = 0;
        while (i < arrayList.size()) {
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList.get(i);
            long n = dm3.n(peerStories.peer);
            if (n > 0 && (b2 = kq7.w1(this.a).b2(Long.valueOf(n))) != null && !N(b2)) {
                arrayList.remove(i);
                i--;
                z = true;
            } else {
                z = false;
            }
            int i2 = 0;
            while (i2 < peerStories.stories.size()) {
                if (peerStories.stories.get(i2) instanceof TL_stories.TL_storyItemDeleted) {
                    peerStories.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && peerStories.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        gpb b;
        bpb A = A(j, false);
        if (A != null && (b = A.b(i)) != null) {
            return b.b;
        }
        return null;
    }

    public final int w(long j) {
        TL_stories.PeerStories x = x(j);
        if (x == null) {
            x = y(j);
        }
        if (x != null) {
            return Math.max(x.max_read_id, this.f.get(j, 0));
        }
        return this.f.get(j, 0);
    }

    public final TL_stories.PeerStories x(long j) {
        return (TL_stories.PeerStories) this.i.f(j);
    }

    public final TL_stories.PeerStories y(long j) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            TLRPC.UserFull c2 = kq7.w1(i2).c2(j);
            if (c2 != null && (peerStories2 = c2.stories) != null && !peerStories2.checkedExpired) {
                l(peerStories2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        TLRPC.ChatFull P0 = kq7.w1(i2).P0(-j);
        if (P0 != null && (peerStories = P0.stories) != null && !peerStories.checkedExpired) {
            l(peerStories);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final fpb z(int i, int i2, long j, boolean z) {
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            fpb fpbVar = (fpb) hashMap3.get(Integer.valueOf(i2));
            if (fpbVar == null && z) {
                fpb fpbVar2 = new fpb(this.a, j, i, i2, new rob(this, (byte) 0));
                hashMap3.put(Integer.valueOf(i2), fpbVar2);
                return fpbVar2;
            }
            return fpbVar;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        fpb fpbVar3 = (fpb) hashMapArr[i].get(Long.valueOf(j));
        if (fpbVar3 == null && z) {
            if (i == 4) {
                HashMap hashMap4 = hashMapArr[i];
                Long valueOf2 = Long.valueOf(j);
                zob zobVar = new zob(this.a, j, null, new rob(this, (byte) 0));
                hashMap4.put(valueOf2, zobVar);
                return zobVar;
            }
            HashMap hashMap5 = hashMapArr[i];
            Long valueOf3 = Long.valueOf(j);
            fpb fpbVar4 = new fpb(this.a, j, i, i2, new rob(this, (byte) 0));
            hashMap5.put(valueOf3, fpbVar4);
            return fpbVar4;
        }
        return fpbVar3;
    }
}
