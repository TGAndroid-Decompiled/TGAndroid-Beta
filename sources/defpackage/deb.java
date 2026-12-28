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
public final class deb {
    public static final Comparator X = Comparator$CC.comparingInt(new tn((byte) 20));
    public wrc B;
    public final sk7 K;
    public int N;
    public boolean R;
    public iz S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final peb k;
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
    public final pu3 w;
    public String y;
    public final xo6 b = new xo6();
    public final xo6 c = new xo6();
    public int d = 0;
    public final xo6 e = new xo6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final xo6 i = new xo6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final xo6 m = new xo6();
    public final xo6 x = new xo6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final xo6 E = new xo6();
    public final xo6 F = new xo6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final a11 J = new a11(this, (byte) 11);
    public final HashSet L = new HashSet();
    public final xo6 M = new xo6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public deb(int i) {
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
        obj.b = xl7.b0(i);
        this.k = obj;
        SharedPreferences sharedPreferences = gj7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        wrc wrcVar = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                wrcVar = wrc.a(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        this.B = wrcVar;
        peb pebVar = this.k;
        pebVar.b.a.b(new r0b(pebVar, new idb(this, (byte) 1), (byte) 29));
        this.K = new sk7(this, i, (byte) 26);
        this.w = new pu3(i);
    }

    public static org.telegram.tgnet.TLRPC.Document B(int r10, org.telegram.tgnet.tl.TL_stories.StoryItem r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.deb.B(int, org.telegram.tgnet.tl.TL_stories$StoryItem):org.telegram.tgnet.TLRPC$Document");
    }

    public static boolean F(int i, TLRPC.Document document) {
        String t = og4.t(null, document);
        int lastIndexOf = t.lastIndexOf(46);
        if (!og4.I(i).V(t)) {
            File B = og4.B(4);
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
        if (!new File(og4.B(6), og4.t(null, document)).exists()) {
            og4.I(i);
            if (!og4.M(document, null, true, true).exists()) {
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
                if (((xa7) arrayList.get(i)).l == null) {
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

    public final sdb A(long j, boolean z) {
        xo6 xo6Var = this.F;
        sdb sdbVar = (sdb) xo6Var.f(j);
        if (sdbVar == null && z) {
            sdb sdbVar2 = new sdb(this.a, j, this);
            xo6Var.k(j, sdbVar2);
            return sdbVar2;
        }
        return sdbVar;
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
        nic nicVar = (nic) this.i.f(j);
        if (nicVar == null) {
            nicVar = y(j);
        }
        if (nicVar == null) {
            return 0;
        }
        if (j == b6f.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(nicVar.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < nicVar.stories.size(); i2++) {
            if (nicVar.stories.get(i2).media instanceof TLRPC.TL_messageMediaVideoStream) {
                return 3;
            }
            if ((i == 0 || nicVar.stories.get(i2).id == i) && nicVar.stories.get(i2).id > max) {
                if (nicVar.stories.get(i2).close_friends) {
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
        nic nicVar = (nic) this.i.f(j);
        if (nicVar == null) {
            nicVar = y(j);
        }
        if (nicVar == null) {
            return false;
        }
        for (int size = nicVar.stories.size() - 1; size >= 0; size--) {
            TL_stories.StoryItem storyItem = nicVar.stories.get(size);
            if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && fj3.n(((nic) arrayList.get(0)).peer) == b6f.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = b6f.h(this.a).n;
        nic nicVar = (nic) this.i.f(j);
        if ((nicVar != null && !nicVar.stories.isEmpty()) || !Utilities.y((Collection) this.b.f(j))) {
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
        nic nicVar = (nic) this.i.f(j);
        if (nicVar == null) {
            nicVar = y(j);
        }
        if (nicVar == null || nicVar.stories.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean K(long j) {
        nic nicVar = (nic) this.i.f(j);
        if (nicVar == null) {
            nicVar = y(j);
        }
        if (nicVar == null) {
            return false;
        }
        if (j == b6f.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < nicVar.stories.size(); i++) {
            TL_stories.StoryItem storyItem = nicVar.stories.get(i);
            if (storyItem != null && storyItem.id > nicVar.max_read_id) {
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

    public final boolean M(zrc zrcVar) {
        if (zrcVar == null) {
            return false;
        }
        long j = zrcVar.user_id;
        xo6 xo6Var = this.M;
        if (xo6Var.d(j)) {
            return ((Boolean) xo6Var.f(zrcVar.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            if (!zrcVar.blocked_my_stories_from && !zrcVar.blocked) {
                return false;
            }
            return true;
        }
        if (!this.L.contains(Long.valueOf(zrcVar.user_id)) && !zrcVar.blocked_my_stories_from && !zrcVar.blocked) {
            return false;
        }
        return true;
    }

    public final boolean N(qzc qzcVar) {
        if (qzcVar != null) {
            if (qzcVar.contact || qzcVar.id == gj7.w1(this.a).r4.s3.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList != null && !arrayList.isEmpty()) {
            return ((ceb) h50.g(1, arrayList)).M;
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
        tg4.b("StoriesController loadAllStoriesForDialog " + j);
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = gj7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vw2(this, j, (byte) 7));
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new hdb(this, (byte) 1));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ldb(this, z, (iae) tLMethod, z3));
        }
    }

    public final void T() {
        if (!this.U && !this.V) {
            this.U = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new wxd((byte) 8), new hdb(this, (byte) 0));
        }
    }

    public final void U(final nic nicVar, final boolean z) {
        int i;
        if (nicVar != null) {
            final long n = fj3.n(nicVar.peer);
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
                for (int i2 = 0; i2 < nicVar.stories.size(); i2++) {
                    if (nicVar.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped) {
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        arrayList.add(Integer.valueOf(nicVar.stories.get(i2).id));
                    }
                    if (arrayList != null && arrayList.size() > 14) {
                        break;
                    }
                }
                if (arrayList != null) {
                    hashSet.add(Long.valueOf(j));
                    nae naeVar = new nae();
                    naeVar.id = arrayList;
                    int i3 = this.a;
                    naeVar.peer = gj7.w1(i3).n1(n);
                    ConnectionsManager.getInstance(i3).sendRequest(naeVar, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            nm.h3(new cg4(deb.this, j, z, nicVar, n, tLObject));
                        }
                    });
                }
            }
        }
    }

    public final void V() {
        if (this.A) {
            this.n = true;
            idb idbVar = new idb(this, (byte) 2);
            peb pebVar = this.k;
            pebVar.b.a.b(new oeb(pebVar, idbVar, (byte) 1));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        nm.h3(new gz1(this, j, i, (byte) 8));
    }

    public final boolean X(nic nicVar, TL_stories.StoryItem storyItem, boolean z) {
        if (storyItem != null && nicVar != null) {
            long n = fj3.n(nicVar.peer);
            if (storyItem.justUploaded) {
                storyItem.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(nicVar.max_read_id, Math.max(i, storyItem.id));
            int i2 = this.a;
            xx7.o0.b(new ox7(xx7.n(i2), n, max, (byte) 1));
            nicVar.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(i2).n1(n);
                tLMethod.max_id = storyItem.id;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
                yv7.f(i2).k(yv7.O5, new Object[0]);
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
            if (au3.q(i).f()) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null && xa7.X4(ojd.a(messageMedia))) {
                    z = true;
                } else {
                    z = false;
                }
                storyItem.dialogId = j;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (z) {
                    TLRPC.PhotoSize y = og4.y(ojd.a(messageMedia2).thumbs, 1000, false, null, false);
                    og4.I(i).a0(B(i, storyItem), storyItem, 0, 1);
                    og4.I(i).Y(yt5.c(y, ojd.a(storyItem.media)), storyItem, "jpg", 0, 1);
                } else {
                    if (messageMedia2 == null) {
                        photo = null;
                    } else {
                        photo = messageMedia2.photo;
                    }
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        og4.I(i).Y(yt5.i(og4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), storyItem, "jpg", 0, 1);
                    }
                }
                if (storyItem.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, storyItem.media_areas.size()); i2++) {
                        if (storyItem.media_areas.get(i2) instanceof ebc) {
                            id9 e = id9.e(((ebc) storyItem.media_areas.get(i2)).reaction);
                            if (e.f != null) {
                                dqb dqbVar = (dqb) sy6.e0(i).r.get(e.f);
                                if (dqbVar != null) {
                                    og4.I(i).a0(dqbVar.select_animation, e, 0, 0);
                                }
                            } else {
                                cn cnVar = new cn(1, i, e.g);
                                cnVar.m = true;
                                cnVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(nic nicVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= nicVar.stories.size()) {
                break;
            } else if (nicVar.stories.get(i2).id > nicVar.max_read_id) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        if (!nicVar.stories.isEmpty()) {
            long n = fj3.n(nicVar.peer);
            Y(n, nicVar.stories.get(i));
            if (i > 0) {
                Y(n, nicVar.stories.get(i - 1));
            }
            if (i < nicVar.stories.size() - 1) {
                Y(n, nicVar.stories.get(i + 1));
            }
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        sdb A = A(j, true);
        A.getClass();
        deb debVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = gj7.w1(i2).n1(A.b);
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
        wdb z = debVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            wdb z2 = debVar.z(0, ((xdb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.add_stories, false);
            }
        }
    }

    public final void a0(phd phdVar, boolean z, boolean z2, boolean z3) {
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
        if (y21.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < phdVar.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(fj3.n(phdVar.peer_stories.get(i).peer));
            }
            tg4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        gj7.w1(i2).q4(phdVar.users, z2);
        gj7.w1(i2).j4(phdVar.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < phdVar.peer_stories.size(); i3++) {
            nic nicVar = phdVar.peer_stories.get(i3);
            long n = fj3.n(nicVar.peer);
            int i4 = 0;
            while (true) {
                int size = nicVar.stories.size();
                arrayList = nicVar.stories;
                if (i4 >= size) {
                    break;
                }
                TL_stories.StoryItem storyItem = arrayList.get(i4);
                if ((storyItem instanceof TL_stories.TL_storyItemDeleted) || ((storyItem instanceof TL_stories.TL_storyItem) && currentTime > storyItem.expire_date && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream))) {
                    xx7.o0.b(new ox7(xx7.n(i2), n, storyItem.id, (byte) 0));
                    nicVar.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (!arrayList.isEmpty()) {
                d0(n, nicVar);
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
                        } else if (fj3.n(((nic) arrayList2.get(i6)).peer) == n) {
                            arrayList2.remove(i6);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
                if (n > 0) {
                    qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(nicVar);
                        } else {
                            arrayList4.add(nicVar);
                            Z(nicVar);
                        }
                    }
                } else {
                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(nicVar);
                        } else {
                            arrayList4.add(nicVar);
                            Z(nicVar);
                        }
                    }
                }
            } else {
                this.i.l(n);
            }
        }
        if (!z2) {
            ArrayList<nic> arrayList5 = phdVar.peer_stories;
            sd sdVar = new sd((byte) 10);
            peb pebVar = this.k;
            pebVar.b.a.b(new r47(pebVar, arrayList5, z3, z, sdVar, (byte) 6));
        }
        sk7 sk7Var = this.K;
        nm.r(sk7Var);
        sk7Var.run();
    }

    public final void b(int i, long j, TL_stories.StoryItem storyItem) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        a(i, j, arrayList);
    }

    public final void b0(lyc lycVar) {
        qzc qzcVar;
        if (lycVar.story == null) {
            return;
        }
        long n = fj3.n(lycVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i == 0) {
            tg4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        peb pebVar = this.k;
        if (i > 0) {
            qzcVar = gj7.w1(this.a).b2(Long.valueOf(n));
            if (qzcVar != null && (N(qzcVar) || qzcVar.self)) {
                pebVar.b.a.b(new oeb(pebVar, lycVar, (byte) 3));
            }
        } else {
            pebVar.b.a.b(new oeb(pebVar, lycVar, (byte) 3));
            qzcVar = null;
        }
        nm.h3(new o99(this, n, lycVar, qzcVar, (byte) 10));
    }

    public final void c(long j, ceb cebVar, xo6 xo6Var, boolean z) {
        ArrayList arrayList = (ArrayList) xo6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = ss6.s(xo6Var, j);
        }
        arrayList.add(cebVar);
    }

    public final void c0(long j, nic nicVar) {
        d0(j, nicVar);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        peb pebVar = this.k;
        int i2 = this.a;
        if (i > 0) {
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                pebVar.b.a.b(new neb(pebVar, nicVar, (byte) 1));
            }
        } else if (pe2.j0(gj7.w1(i2).O0(Long.valueOf(-j)))) {
            pebVar.b.a.b(new neb(pebVar, nicVar, (byte) 1));
        }
    }

    public final void d(nic nicVar) {
        ArrayList arrayList;
        long n = fj3.n(nicVar.peer);
        int i = this.a;
        if (n == b6f.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (fj3.n(((nic) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(nicVar);
        }
        gj7.w1(i).B();
    }

    public final void d0(long j, nic nicVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList<TL_stories.StoryItem> arrayList2;
        xo6 xo6Var = this.i;
        nic nicVar2 = (nic) xo6Var.f(j);
        if (nicVar2 != null && (arrayList = nicVar2.stories) != null && !arrayList.isEmpty() && nicVar != null && (arrayList2 = nicVar.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < nicVar.stories.size(); i++) {
                if (nicVar.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = nicVar.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= nicVar2.stories.size()) {
                            break;
                        }
                        if (nicVar2.stories.get(i3).id == i2 && (nicVar2.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            nicVar.stories.set(i, nicVar2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        xo6Var.k(j, nicVar);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        sdb A = A(j, true);
        A.getClass();
        deb debVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = gj7.w1(i2).n1(A.b);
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
        wdb z = debVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            wdb z2 = debVar.z(0, ((xdb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.delete_stories, true);
            }
        }
    }

    public final void f(nic nicVar) {
        tub O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = fj3.n(nicVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        qzc qzcVar = null;
        int i2 = this.a;
        if (i > 0) {
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(n));
            if (b2 == null) {
                tg4.b("StoriesController can't apply story user == null");
                return;
            } else {
                qzcVar = b2;
                O0 = null;
            }
        } else {
            O0 = gj7.w1(i2).O0(Long.valueOf(-n));
            if (O0 == null) {
                tg4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i3 < arrayList.size()) {
                if (fj3.n(((nic) arrayList.get(i3)).peer) == n) {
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
            } else if (fj3.n(((nic) arrayList2.get(i4)).peer) == n) {
                arrayList2.remove(i4);
                z2 = true;
                break;
            } else {
                i4++;
            }
        }
        if ((qzcVar == null || !qzcVar.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (y21.a) {
            tg4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, nicVar);
        } else {
            arrayList.add(0, nicVar);
        }
        if (!z2) {
            Q(n);
        }
        gj7.w1(i2).B();
    }

    public final void f0(int i, long j, d8f d8fVar) {
        nic x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped)) {
                    d8fVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.E.f(j2);
        if (storyItem != null) {
            d8fVar.a(storyItem);
            return;
        }
        nae naeVar = new nae();
        naeVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        naeVar.peer = gj7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(naeVar, new ndb(this, j2, d8fVar));
    }

    public final boolean g(long j) {
        tub O0;
        if (j >= 0 || (O0 = gj7.w1(this.a).O0(Long.valueOf(-j))) == null) {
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
        if (b6f.h(this.a).e() != j && !g(j)) {
            return false;
        }
        return true;
    }

    public final void h0(wrc wrcVar) {
        this.B = wrcVar;
        int i = this.a;
        yv7.f(i).k(yv7.M5, new Object[0]);
        SharedPreferences.Editor edit = gj7.w1(i).d4.edit();
        if (wrcVar == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(wrcVar.getObjectSize());
        wrcVar.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        qzc b2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i < 0) {
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null || !pe2.R(O0)) {
                return false;
            }
            if (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_stories)) {
                return true;
            }
            return false;
        } else if (i > 0 && (b2 = gj7.w1(i2).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        } else {
            return false;
        }
    }

    public final void i0(long j, TL_stories.StoryItem storyItem, id9 id9Var) {
        if (storyItem == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.story_id = storyItem.id;
        int i = this.a;
        tLMethod.peer = gj7.w1(i).n1(j);
        if (id9Var == null) {
            tLMethod.reaction = new TLRPC.TL_reactionEmpty();
            storyItem.flags &= -32769;
            storyItem.sent_reaction = null;
        } else if (id9Var.g != 0) {
            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
            tL_reactionCustomEmoji.document_id = id9Var.g;
            tLMethod.reaction = tL_reactionCustomEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionCustomEmoji;
        } else if (id9Var.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = id9Var.f;
            tLMethod.reaction = tL_reactionEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionEmoji;
        }
        s0(j, storyItem, false);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ag1((byte) 2));
    }

    public final void j(long j, d8f d8fVar, boolean z, wie wieVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = gj7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ju0(this, z, j, d8fVar, wieVar, (byte) 4), 1024);
    }

    public final void k(nic nicVar) {
        if (nicVar != null && nicVar.stories != null) {
            int i = 0;
            while (i < nicVar.stories.size()) {
                if (teb.w(this.a, nicVar.stories.get(i))) {
                    nicVar.stories.remove(i);
                    i--;
                }
                i++;
            }
            nicVar.checkedExpired = true;
        }
    }

    public final void l(ArrayList arrayList) {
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
            nic nicVar = (nic) arrayList.get(i2);
            long n = fj3.n(nicVar.peer);
            int i3 = 0;
            while (true) {
                int size2 = nicVar.stories.size();
                arrayList2 = nicVar.stories;
                if (i3 >= size2) {
                    break;
                }
                if (teb.w(i, arrayList2.get(i3))) {
                    nicVar.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(nicVar);
                z = true;
            }
            i2++;
        }
        if (z) {
            yv7.f(i).k(yv7.E5, new Object[0]);
        }
    }

    public final void l0(long j, boolean z, boolean z2) {
        nic nicVar;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (fj3.n(((nic) arrayList.get(i)).peer) == j) {
                    nicVar = (nic) arrayList.remove(i);
                    break;
                }
                i++;
            } else {
                nicVar = null;
                break;
            }
        }
        if (nicVar != null) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList2.size()) {
                    if (fj3.n(((nic) arrayList2.get(i2)).peer) == j) {
                        break;
                    }
                    i2++;
                } else {
                    arrayList2.add(0, nicVar);
                    sk7 sk7Var = this.K;
                    nm.r(sk7Var);
                    sk7Var.run();
                    break;
                }
            }
        }
        int i3 = this.a;
        yv7.f(i3).k(yv7.E5, new Object[0]);
        gj7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                qzc b2 = gj7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                xl7.b0(i3).r1(Collections.singletonList(b2), null, false, true);
                gj7.w1(i3).p4(b2, false, false);
            } else {
                tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                xl7.b0(i3).r1(null, Collections.singletonList(O0), false, true);
                gj7.w1(i3).h4(O0, false);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gj7.w1(i3).n1(j);
            tLMethod.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new ag1((byte) 2));
        }
    }

    public final boolean m(org.telegram.tgnet.TLRPC.TL_error r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.deb.m(org.telegram.tgnet.TLRPC$TL_error):boolean");
    }

    public final void m0(long j, boolean z, boolean z2) {
        TLMethod<?> tLMethod;
        int i = this.a;
        p5c n1 = gj7.w1(i).n1(j);
        if (n1 instanceof x5c) {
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
        yv7.f(i).k(yv7.d3, new Object[0]);
    }

    public final iz n() {
        int f;
        int size;
        ArrayList<TL_stories.StoryItem> arrayList;
        int i = this.a;
        if (b6f.h(i).p()) {
            f = gj7.w1(i).r4.M1.f();
        } else {
            f = gj7.w1(i).r4.L1.f();
        }
        ArrayList arrayList2 = (ArrayList) this.c.f(b6f.h(i).e());
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        nic x = x(b6f.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new iz(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(i).n1(b6f.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hdb(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = vs8.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        tg4.b(o.toString());
        wdb z = z(0, -1, j, false);
        wdb z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        sdb A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wdb z3 = z(0, ((xdb) obj).a, j, false);
                if (z3 != null) {
                    z3.A(list);
                }
            }
        }
    }

    public final void o(int i, long j) {
        String str = "239:" + j + ":" + i;
        HashSet hashSet = this.W;
        if (hashSet.contains(str) || this.t.contains(str)) {
            return;
        }
        hashSet.add(str);
        nae naeVar = new nae();
        int i2 = this.a;
        naeVar.peer = gj7.w1(i2).n1(j);
        naeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(naeVar, new yh(this, i, str, j, (byte) 7));
    }

    public final void o0(long j, List list, boolean z) {
        nic nicVar;
        boolean z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            rzc c2 = gj7.w1(i2).c2(j);
            if (c2 != null) {
                if (c2.stories == null) {
                    if (z) {
                        nic nicVar2 = new nic();
                        c2.stories = nicVar2;
                        nicVar2.peer = gj7.w1(i2).C1(j);
                        c2.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                nicVar = c2.stories;
            } else {
                return;
            }
        } else {
            vub P0 = gj7.w1(i2).P0(-j);
            if (P0 != null) {
                if (P0.stories == null) {
                    if (z) {
                        nic nicVar3 = new nic();
                        P0.stories = nicVar3;
                        nicVar3.peer = gj7.w1(i2).C1(j);
                        P0.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                nicVar = P0.stories;
            } else {
                return;
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) list.get(i3);
            int i4 = 0;
            while (true) {
                if (i4 < nicVar.stories.size()) {
                    if (nicVar.stories.get(i4).id == storyItem.id) {
                        boolean z3 = storyItem instanceof TL_stories.TL_storyItemDeleted;
                        ArrayList<TL_stories.StoryItem> arrayList = nicVar.stories;
                        z2 = true;
                        if (z3) {
                            arrayList.remove(i4);
                        } else {
                            TL_stories.StoryItem storyItem2 = arrayList.get(i4);
                            storyItem = e(storyItem2, storyItem);
                            nicVar.stories.set(i4, storyItem);
                            if (storyItem.attachPath == null) {
                                storyItem.attachPath = storyItem2.attachPath;
                            }
                            if (storyItem.firstFramePath == null) {
                                storyItem.firstFramePath = storyItem2.firstFramePath;
                            }
                            h50.q(storyItem.id, new StringBuilder("StoriesController update story for full peer storyId="));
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
                    h50.q(storyItem.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    h50.q(storyItem.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    nicVar.stories.add(storyItem);
                    nicVar.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        pu3 pu3Var = this.w;
        Objects.requireNonNull(pu3Var);
        nm.h3(new zya(pu3Var, (byte) 20));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new wxd((byte) 7), new hdb(this, (byte) 4));
    }

    public final void p0(long j, nic nicVar) {
        nic nicVar2;
        if (nicVar != null && (nicVar2 = (nic) this.i.f(j)) != null) {
            tg4.b("StoriesController update stories from full peer " + j);
            for (int i = 0; i < nicVar2.stories.size(); i++) {
                if (nicVar2.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = nicVar2.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= nicVar.stories.size()) {
                            break;
                        }
                        if (nicVar.stories.get(i3).id == i2 && (nicVar.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            nicVar2.stories.set(i, nicVar.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final void q(long j, String str, d8f d8fVar) {
        sdb A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        ?? tLMethod = new TLMethod();
        tLMethod.stories = new ArrayList<>();
        tLMethod.peer = gj7.w1(i).n1(A.b);
        tLMethod.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ata(A, d8fVar, (byte) 13));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = vs8.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        tg4.b(o.toString());
        wdb z2 = z(0, -1, j, false);
        wdb z3 = z(1, -1, j, false);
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
            ((rdb) obj).D(list, z);
        }
        sdb A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                wdb z4 = z(0, ((xdb) obj2).a, j, false);
                if (z4 != null) {
                    z4.D(list, z);
                }
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        vub P0;
        nic nicVar;
        rzc c2;
        dae daeVar = new dae();
        int i = this.a;
        daeVar.peer = gj7.w1(i).n1(j);
        xo6 xo6Var = this.i;
        nic nicVar2 = (nic) xo6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                if (nicVar2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= nicVar2.stories.size()) {
                            break;
                        } else if (nicVar2.stories.get(i3).id == storyItem.id) {
                            nicVar2.stories.remove(i3);
                            if (nicVar2.stories.isEmpty()) {
                                xo6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                daeVar.id.add(Integer.valueOf(storyItem.id));
            }
        }
        if (j < 0 ? !((P0 = gj7.w1(i).P0(-j)) == null || (nicVar = P0.stories) == null) : !((c2 = gj7.w1(i).c2(j)) == null || (nicVar = c2.stories) == null)) {
            nicVar2 = nicVar;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i4);
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && nicVar2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= nicVar2.stories.size()) {
                        break;
                    } else if (nicVar2.stories.get(i5).id == storyItem2.id) {
                        nicVar2.stories.remove(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(daeVar, new hdb(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = daeVar.id;
        peb pebVar = this.k;
        pebVar.b.a.b(new eoa(pebVar, arrayList2, j, (byte) 8));
        yv7.f(i).k(yv7.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, xw1 xw1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = new ArrayList<>();
        nic x = x(j);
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
        tg4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        tLMethod.pinned = z;
        int i3 = this.a;
        tLMethod.peer = gj7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new kpa(xw1Var, (byte) 6));
    }

    public final ceb s(long j, TL_stories.StoryItem storyItem) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            return (ceb) hashMap.get(Integer.valueOf(storyItem.id));
        }
        return null;
    }

    public final void s0(long j, TL_stories.StoryItem storyItem, boolean z) {
        String str;
        StringBuilder o = vs8.o(j, "StoriesController updateStoryItem ", " ");
        if (storyItem == null) {
            str = "null";
        } else {
            str = storyItem.id + "@" + storyItem.dialogId;
        }
        o.append(str);
        tg4.b(o.toString());
        q0(j, Collections.singletonList(storyItem), z);
        this.k.k(j, storyItem);
        o0(j, Collections.singletonList(storyItem), false);
    }

    public final TL_stories.StoryItem t(int i, long j) {
        nic nicVar = (nic) this.i.f(j);
        if (nicVar != null) {
            for (int i2 = 0; i2 < nicVar.stories.size(); i2++) {
                if (nicVar.stories.get(i2).id == i) {
                    return nicVar.stories.get(i2);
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
        qzc b2;
        int i = 0;
        while (i < arrayList.size()) {
            nic nicVar = (nic) arrayList.get(i);
            long n = fj3.n(nicVar.peer);
            if (n > 0 && (b2 = gj7.w1(this.a).b2(Long.valueOf(n))) != null && !N(b2)) {
                arrayList.remove(i);
                i--;
                z = true;
            } else {
                z = false;
            }
            int i2 = 0;
            while (i2 < nicVar.stories.size()) {
                if (nicVar.stories.get(i2) instanceof TL_stories.TL_storyItemDeleted) {
                    nicVar.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && nicVar.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        xdb b;
        sdb A = A(j, false);
        if (A != null && (b = A.b(i)) != null) {
            return b.b;
        }
        return null;
    }

    public final int w(long j) {
        nic x = x(j);
        if (x == null) {
            x = y(j);
        }
        if (x != null) {
            return Math.max(x.max_read_id, this.f.get(j, 0));
        }
        return this.f.get(j, 0);
    }

    public final nic x(long j) {
        return (nic) this.i.f(j);
    }

    public final nic y(long j) {
        nic nicVar;
        nic nicVar2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            rzc c2 = gj7.w1(i2).c2(j);
            if (c2 != null && (nicVar2 = c2.stories) != null && !nicVar2.checkedExpired) {
                k(nicVar2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        vub P0 = gj7.w1(i2).P0(-j);
        if (P0 != null && (nicVar = P0.stories) != null && !nicVar.checkedExpired) {
            k(nicVar);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final wdb z(int i, int i2, long j, boolean z) {
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            wdb wdbVar = (wdb) hashMap3.get(Integer.valueOf(i2));
            if (wdbVar == null && z) {
                wdb wdbVar2 = new wdb(this.a, j, i, i2, new idb(this, (byte) 0));
                hashMap3.put(Integer.valueOf(i2), wdbVar2);
                return wdbVar2;
            }
            return wdbVar;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        wdb wdbVar3 = (wdb) hashMapArr[i].get(Long.valueOf(j));
        if (wdbVar3 == null && z) {
            if (i == 4) {
                HashMap hashMap4 = hashMapArr[i];
                Long valueOf2 = Long.valueOf(j);
                qdb qdbVar = new qdb(this.a, j, null, new idb(this, (byte) 0));
                hashMap4.put(valueOf2, qdbVar);
                return qdbVar;
            }
            HashMap hashMap5 = hashMapArr[i];
            Long valueOf3 = Long.valueOf(j);
            wdb wdbVar4 = new wdb(this.a, j, i, i2, new idb(this, (byte) 0));
            hashMap5.put(valueOf3, wdbVar4);
            return wdbVar4;
        }
        return wdbVar3;
    }
}
