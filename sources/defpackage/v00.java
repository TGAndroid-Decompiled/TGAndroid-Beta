package defpackage;

import android.content.Context;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class v00 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v00(xm9 xm9Var, int i, TLObject tLObject, String str, long j) {
        this.a = (byte) 10;
        this.d = xm9Var;
        this.c = i;
        this.e = tLObject;
        this.f = str;
        this.b = j;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        boolean z2;
        cn7 cn7Var = (cn7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        sp6 sp6Var = cn7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                cn7Var.b.beginTransaction();
                executeFast = cn7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (arrayList != null) {
                int size = arrayList.size();
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    h3c h3cVar = (h3c) arrayList.get(i2);
                    long n = gj3.n(h3cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, h3cVar.folder_id);
                    if (h3cVar.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    sp6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z2 = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    s6c s6cVar = (s6c) arrayList2.get(i3);
                    long m = gj3.m(s6cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, s6cVar.folder_id);
                    if (s6cVar.folder_id == 1) {
                        z2 = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    sp6Var.l(m);
                }
            } else {
                executeFast.requery();
                executeFast.bindInteger(1, i);
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                executeFast.bindInteger(2, 0);
                executeFast.bindLong(3, j);
                executeFast.step();
                z2 = z;
            }
            executeFast.dispose();
            cn7Var.b.commitTransaction();
            if (!z2) {
                cn7Var.m(1);
            }
            cn7Var.z1(false);
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            cn7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        boolean z;
        boolean z2;
        boolean z3;
        xm9 xm9Var = (xm9) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        HashMap hashMap = xm9Var.p;
        HashMap hashMap2 = xm9Var.r;
        HashMap hashMap3 = xm9Var.q;
        ubf ubfVar = xm9Var.d;
        int i = xm9Var.a;
        ArrayList arrayList = xm9Var.e;
        if (this.c == xm9Var.D) {
            xm9Var.C = -1;
            boolean z4 = true;
            if (!(tLObject instanceof TL_stars.resaleStarGifts)) {
                xm9Var.A = false;
                xm9Var.B = true;
                if (ubfVar != null) {
                    ubfVar.a(Boolean.valueOf(TextUtils.isEmpty(str)));
                    return;
                }
                return;
            }
            TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject;
            mk7.w1(i).o4(resalestargifts.users, false);
            mk7.w1(i).h4(resalestargifts.chats, false);
            if (TextUtils.isEmpty(str)) {
                arrayList.clear();
                xm9Var.g = 0;
                xm9Var.x = 0;
                z = true;
            } else {
                z = false;
            }
            ArrayList<TL_stars.StarGift> arrayList2 = resalestargifts.gifts;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stars.StarGift starGift = arrayList2.get(i2);
                i2++;
                boolean z5 = z4;
                TL_stars.StarGift starGift2 = starGift;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                    if (!v4b.D1(i, tL_starGiftUnique) && (!xm9Var.y || !v38.p(tL_starGiftUnique))) {
                        arrayList.add(tL_starGiftUnique);
                    } else {
                        xm9Var.x++;
                    }
                }
                z4 = z5;
            }
            boolean z6 = z4;
            xm9Var.f = Math.max(arrayList.size(), resalestargifts.count - xm9Var.x);
            if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                xm9Var.g = resalestargifts.unlisted_count;
            }
            if (arrayList.size() < xm9Var.f && !TextUtils.isEmpty(resalestargifts.next_offset)) {
                z2 = false;
            } else {
                z2 = z6;
            }
            xm9Var.B = z2;
            xm9Var.t = resalestargifts.next_offset;
            xm9Var.A = false;
            ArrayList<xrc> arrayList3 = resalestargifts.attributes;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList<xrc> arrayList4 = resalestargifts.attributes;
                long j = resalestargifts.attributes_hash;
                HashMap l = xm9.l(i);
                z3 = z;
                long j2 = this.b;
                l.put(Long.valueOf(j2), new vm9(arrayList4, j));
                cn7 c0 = cn7.c0(i);
                c0.a.b(new p50(arrayList4, c0, j2, j, (byte) 13));
                xm9Var.z();
            } else {
                z3 = z;
            }
            if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str)) {
                hashMap3.clear();
                hashMap2.clear();
                hashMap.clear();
                ArrayList<yrc> arrayList5 = resalestargifts.counters;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    yrc yrcVar = arrayList5.get(i3);
                    i3++;
                    yrc yrcVar2 = yrcVar;
                    zrc zrcVar = yrcVar2.attribute;
                    if (zrcVar instanceof asc) {
                        hashMap3.put(Integer.valueOf(zrcVar.backdrop_id), Integer.valueOf(yrcVar2.count));
                    } else if (zrcVar instanceof csc) {
                        hashMap2.put(Long.valueOf(zrcVar.document_id), Integer.valueOf(yrcVar2.count));
                    } else if (zrcVar instanceof bsc) {
                        hashMap.put(Long.valueOf(zrcVar.document_id), Integer.valueOf(yrcVar2.count));
                    }
                }
            }
            if (ubfVar != null) {
                ubfVar.a(Boolean.valueOf(z3));
            }
        }
    }

    private final void c() {
        TL_stories.StoryItem storyItem;
        xfb xfbVar = (xfb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = xfbVar.a;
        HashSet hashSet = xfbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            okd okdVar = (okd) tLObject;
            mk7.w1(i).o4(okdVar.users, false);
            mk7.w1(i).h4(okdVar.chats, false);
            for (int i3 = 0; i3 < okdVar.stories.size(); i3++) {
                if (okdVar.stories.get(i3).id == i2) {
                    storyItem = okdVar.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        xfbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            ?? tLObject2 = new TLObject();
            tLObject2.peer = mk7.w1(i).C1(j);
            tLObject2.story = storyItem;
            xfbVar.b0(tLObject2);
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2.endsWith(":" + j + ":" + i2)) {
                hashSet.remove(str2);
                break;
            }
        }
        hashSet.add(str);
        xfbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void d() {
        String str;
        String str2;
        zhe zheVar = (zhe) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        sp6 sp6Var = zheVar.l;
        sp6 sp6Var2 = zheVar.k;
        sp6 sp6Var3 = zheVar.j;
        if (this.c == zheVar.c) {
            long j = this.b;
            sp6Var3.k(j, arrayList);
            sp6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) sp6Var.f(j);
            sp6Var.l(j);
            if (j == zheVar.d) {
                d57 d57Var = zheVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) sp6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) sp6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        d57Var.l0(arrayList5);
                        q47 q47Var = (q47) d57Var.b;
                        if (gj3.D(j)) {
                            k2d k2dVar = (k2d) zheVar.h.f(j);
                            if (k2dVar != null) {
                                str2 = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                            } else {
                                str2 = "DELETED USER";
                            }
                            q47Var.a.setQueueTitle(str2);
                        } else {
                            bxb bxbVar = (bxb) zheVar.i.f(-j);
                            if (bxbVar != null) {
                                str = bxbVar.title;
                            } else {
                                str = "DELETED CHAT";
                            }
                            q47Var.a.setQueueTitle(str);
                        }
                        dc7 dc7Var = (dc7) arrayList4.get(0);
                        d17 d17Var = new d17();
                        d17Var.i((long) (dc7Var.P0() * 1000.0d));
                        d17Var.j("android.media.metadata.ARTIST", dc7Var.B1(true));
                        d17Var.j("android.media.metadata.TITLE", dc7Var.D1(true));
                        d57Var.j0(new MediaMetadataCompat(d17Var.a));
                    }
                }
            }
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ((Runnable) arrayList3.get(i)).run();
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v00.run():void");
    }

    public v00(sr0 sr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = sr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public v00(oha ohaVar, dc7 dc7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 11;
        this.d = ohaVar;
        this.e = dc7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    public v00(Context context, int i, d15 d15Var, long j, c45 c45Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = d15Var;
        this.b = j;
        this.f = c45Var;
    }

    public v00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public v00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public v00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public v00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
