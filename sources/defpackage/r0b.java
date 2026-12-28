package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
public final class r0b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public r0b(o5b o5bVar, boolean[] zArr, w7f w7fVar) {
        this.a = (byte) 11;
        this.b = zArr;
        this.c = w7fVar;
    }

    @Override
    public final void run() {
        u41 b0;
        int i;
        int i2;
        xa7 messageObject;
        qfc qfcVar;
        boolean z;
        qfc qfcVar2;
        boolean z2;
        Uri build;
        byte b = this.a;
        int i3 = 4;
        ArrayList<tfc> arrayList = null;
        r7 = null;
        String str = null;
        arrayList = null;
        arrayList = null;
        arrayList = null;
        boolean z3 = true;
        int i4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Boolean bool = Boolean.FALSE;
                ((vq2) obj2).a(bool);
                ((bg7) obj).a(bool);
                return;
            case 1:
                ((c3b) obj2).i().g0((TLRPC.TL_error) obj, false);
                return;
            case 2:
                gj7.w1(((c3b) obj2).a).f4((ezc) ((TLObject) obj), false);
                return;
            case 3:
                c3b c3bVar = (c3b) obj2;
                u41.b0((yv1) obj).L(2131624048, ki6.M0(2131744549, null), nm.X2(ki6.a0(null, null, 2131744547, fj3.s(c3bVar.R1))), ki6.M0(2131744548, null), new w0b(c3bVar, (byte) 3)).k(true);
                return;
            case 4:
                c3b c3bVar2 = (c3b) obj2;
                ((boolean[]) obj)[0] = true;
                c3bVar2.e2.setLoading(false);
                c3bVar2.k1();
                return;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                h50.w(ki6.a0(null, null, 2131749307, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), ((c3b) obj2).i(), 2131624068, 36);
                return;
            case 6:
                ((c3b) obj2).v2((CharSequence) obj);
                return;
            case 7:
                ((c3b) obj2).J1((jgd) obj);
                return;
            case 8:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((ze) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error != null && "STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        b0 = u41.b0(T);
                        i = 2131624021;
                        i2 = 2131743329;
                    } else {
                        b0 = u41.b0(T);
                        i = 2131624012;
                        i2 = 2131743330;
                    }
                    du2.v(null, i2, b0, i, 36);
                    return;
                }
                return;
            case 9:
                q3b q3bVar = (q3b) obj2;
                yv1 yv1Var = (yv1) obj;
                hh0 hh0Var = q3bVar.b;
                if (hh0Var != null) {
                    try {
                        hh0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    q3bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    hh0 hh0Var2 = q3bVar.b;
                    if (hh0Var2 instanceof od2) {
                        messageObject = ((od2) hh0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (qfcVar2 = message.reactions) != null) {
                                arrayList = qfcVar2.top_reactors;
                            }
                        } else {
                            return;
                        }
                    } else if ((hh0Var2 instanceof om1) && (messageObject = ((om1) hh0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (qfcVar = message2.reactions) != null) {
                            arrayList = qfcVar.top_reactors;
                        }
                    } else {
                        return;
                    }
                    ArrayList<tfc> arrayList2 = arrayList;
                    m5b m5bVar = o5b.v(messageObject.K1, false).B;
                    if (m5bVar != null) {
                        m5bVar.b();
                    }
                    vub vubVar = yv1Var.y8;
                    Context context = q3bVar.getContext();
                    int currentAccount = yv1Var.getCurrentAccount();
                    long a = yv1Var.a();
                    if (vubVar != null && !vubVar.paid_reactions_available) {
                        z = false;
                    } else {
                        z = true;
                    }
                    xa7 xa7Var = messageObject;
                    j8b j8bVar = new j8b(context, currentAccount, a, yv1Var, xa7Var, arrayList2, z, false, 0L, yv1Var.getResourceProvider());
                    xa7Var.j1();
                    hh0 hh0Var3 = q3bVar.b;
                    j8bVar.O1 = yv1Var;
                    j8bVar.P1 = hh0Var3;
                    j8bVar.show();
                    return;
                }
                return;
            case 10:
                TLObject tLObject = (TLObject) obj2;
                mo9 mo9Var = (mo9) obj;
                if (tLObject instanceof agd) {
                    mo9Var.a((agd) tLObject);
                    return;
                } else {
                    mo9Var.a(null);
                    return;
                }
            case 11:
                boolean[] zArr = (boolean[]) obj2;
                w7f w7fVar = (w7f) obj;
                if (!zArr[0]) {
                    w7fVar.a("cancelled", 0L);
                    zArr[0] = true;
                    return;
                }
                return;
            case 12:
                f5b f5bVar = (f5b) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList3 = f5bVar.l;
                int i5 = f5bVar.a;
                if (tLObject2 instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject2;
                    gj7.w1(i5).q4(ifdVar.users, false);
                    gj7.w1(i5).j4(ifdVar.chats, false);
                    if (ifdVar.gifts.size() > 0) {
                        dmc dmcVar = ifdVar.gifts.get(0);
                        int i6 = 0;
                        while (i6 < arrayList3.size() && ((dmc) arrayList3.get(i6)).pinned_to_top) {
                            i6++;
                        }
                        arrayList3.add(i6, dmcVar);
                        yv7.f(i5).k(237, Long.valueOf(f5bVar.b), f5bVar);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                new u41(((dz0[]) obj2)[0].H, (wie) obj).Q(2131623994, 36, ki6.M0(2131744400, null)).k(false);
                return;
            case 14:
                j8b j8bVar2 = (j8b) obj2;
                j8bVar2.M1 = true;
                j8bVar2.A0(new k5b((m5b) obj, (byte) 2));
                nm.i3(new t7b(j8bVar2, (byte) 1), 240L);
                return;
            case 15:
                jab jabVar = (jab) obj;
                yd3 yd3Var = (yd3) ((cx5) ((q19) obj2).b).f;
                yd3Var.getClass();
                hn5 hn5Var = (hn5) yd3Var.b;
                evh.q(hn5Var.k);
                dv5 dv5Var = jabVar.e;
                HashSet hashSet = hn5Var.h;
                xr4 listIterator = dv5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    hab habVar = (hab) listIterator.next();
                    Object obj3 = habVar.a;
                    iab iabVar = habVar.c;
                    String str2 = habVar.b;
                    if (hashSet.contains(obj3) && !hashSet.contains(str2)) {
                        ?? wu5Var = new wu5(i3);
                        ?? wu5Var2 = new wu5(i3);
                        dv5 dv5Var2 = hn5Var.d;
                        hv5 hv5Var = iabVar.c;
                        int size = dv5Var2.size();
                        int i7 = i4;
                        while (i7 < size) {
                            Object obj4 = dv5Var2.get(i7);
                            i7++;
                            int i8 = i4;
                            do5 do5Var = (do5) obj4;
                            Uri uri = (Uri) do5Var.b.get(obj3);
                            String str3 = do5Var.a.b;
                            uri.getClass();
                            if (hv5Var.containsKey(str3)) {
                                build = (Uri) hv5Var.get(str3);
                                build.getClass();
                            } else {
                                build = hn5.b(uri, iabVar).build();
                            }
                            if (build != null) {
                                wu5Var.c(build);
                                wu5Var2.c(uri);
                            }
                            i4 = i8;
                        }
                        int i9 = i4;
                        hn5.d(habVar, hn5Var.e, wu5Var, wu5Var2);
                        hn5.d(habVar, hn5Var.f, wu5Var, wu5Var2);
                        hn5.d(habVar, hn5Var.g, wu5Var, wu5Var2);
                        hashSet.add(str2);
                        ae3 ae3Var = hn5Var.b;
                        oh9 g = wu5Var.g();
                        oh9 g2 = wu5Var2.g();
                        HashMap hashMap = ((ee3) ae3Var.b).d;
                        if (g.d == g2.d) {
                            z2 = 1;
                        } else {
                            z2 = i9;
                        }
                        evh.q(z2);
                        for (int i10 = i9; i10 < g.d; i10++) {
                            de3 de3Var = (de3) hashMap.get(g2.get(i10));
                            de3Var.getClass();
                            Uri uri2 = (Uri) g.get(i10);
                            de3Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = de3Var.b;
                            ce3 ce3Var = (ce3) hashMap2.get(uri2);
                            if (ce3Var == null) {
                                hashMap2.put(uri2, new ce3(de3Var.d, uri2, str2));
                            } else {
                                ce3Var.b.add(str2);
                            }
                            hashMap.put(uri2, de3Var);
                        }
                        i4 = i9;
                        i3 = 4;
                    }
                }
                hn5Var.m = jabVar.d;
                hn5Var.e(-9223372036854775807L);
                return;
            case 16:
                mbb mbbVar = (mbb) obj2;
                mbbVar.K = false;
                jbb[] jbbVarArr = (jbb[]) ((ArrayList) obj).toArray(new jbb[0]);
                mbbVar.L = jbbVarArr;
                if (jbbVarArr.length > 0) {
                    mbbVar.f0.setScaleX(0.3f);
                    mbbVar.f0.setScaleY(0.3f);
                    mbbVar.f0.setAlpha(0.0f);
                    mbbVar.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(h63.f).start();
                    return;
                }
                return;
            case 17:
                rbb rbbVar = (rbb) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (rbbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = rbbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        rbbVar.d(rbbVar.r, rbbVar.f, rbbVar.s);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((StickersActivity) obj2).z0((rbb) obj);
                return;
            case 19:
                yv7 f = yv7.f(b6f.w0);
                Boolean bool2 = Boolean.FALSE;
                f.m(222, bool2, (TLObject) obj2, (TLRPC.Document) obj, null, bool2);
                return;
            case 20:
                xw1 xw1Var = (xw1) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (xw1Var != null) {
                    if (tL_error2 != null) {
                        z3 = false;
                    }
                    xw1Var.a(Boolean.valueOf(z3));
                    return;
                }
                return;
            case 21:
                rdb rdbVar = (rdb) obj2;
                TLObject tLObject3 = (TLObject) obj;
                tdb tdbVar = rdbVar.q;
                int i11 = rdbVar.c;
                ArrayList arrayList4 = rdbVar.i;
                rdbVar.I = 0;
                if (tLObject3 instanceof shd) {
                    shd shdVar = (shd) tLObject3;
                    gj7.w1(i11).q4(shdVar.users, false);
                    gj7.w1(i11).j4(shdVar.chats, false);
                    ArrayList<r0c> arrayList5 = shdVar.stories;
                    int size2 = arrayList5.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        r0c r0cVar = arrayList5.get(i12);
                        i12++;
                        r0c r0cVar2 = r0cVar;
                        r0cVar2.storyItem.dialogId = fj3.n(r0cVar2.peer);
                        r0cVar2.storyItem.messageId = arrayList4.size();
                        xa7 xa7Var2 = new xa7(i11, r0cVar2.storyItem);
                        xa7Var2.s0(false);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(arrayList4.size()));
                        rdbVar.F.add(arrayList6);
                        arrayList4.add(xa7Var2);
                    }
                    rdbVar.J = Math.max(arrayList4.size(), shdVar.count);
                    if (shdVar.stories.isEmpty()) {
                        rdbVar.J = arrayList4.size();
                    }
                    if (arrayList4.size() < shdVar.count && !shdVar.stories.isEmpty()) {
                        str = shdVar.next_offset;
                    }
                    rdbVar.H = str;
                    rdbVar.G = false;
                    nm.r(tdbVar);
                    nm.h3(tdbVar);
                    return;
                }
                return;
            case 22:
                sdb sdbVar = (sdb) obj2;
                ArrayList arrayList7 = sdbVar.h;
                arrayList7.clear();
                arrayList7.addAll((List) obj);
                sdbVar.d = true;
                sdbVar.e = false;
                sdbVar.d();
                yv7.f(sdbVar.a).k(212, Long.valueOf(sdbVar.b), sdbVar);
                return;
            case 23:
                sdb sdbVar2 = (sdb) obj2;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = sdbVar2.g;
                ArrayList arrayList9 = sdbVar2.h;
                if (tLObject4 instanceof mhd) {
                    mhd mhdVar = (mhd) tLObject4;
                    ArrayList arrayList10 = new ArrayList(mhdVar.albums.size());
                    ArrayList<xrc> arrayList11 = mhdVar.albums;
                    int size3 = arrayList11.size();
                    int i13 = 0;
                    while (i13 < size3) {
                        xrc xrcVar = arrayList11.get(i13);
                        i13++;
                        arrayList10.add(xdb.a(xrcVar));
                    }
                    arrayList9.clear();
                    arrayList9.addAll(arrayList10);
                    arrayList8.clear();
                    arrayList8.addAll(arrayList10);
                    sdbVar2.f = true;
                    sdbVar2.e = false;
                    sdbVar2.g(true);
                    return;
                } else if (tLObject4 instanceof nhd) {
                    arrayList9.clear();
                    arrayList9.addAll(arrayList8);
                    sdbVar2.f = true;
                    sdbVar2.e = false;
                    yv7.f(sdbVar2.a).k(212, Long.valueOf(sdbVar2.b), sdbVar2);
                    return;
                } else {
                    return;
                }
            case 24:
                ((d8f) obj).a((wdb) obj2);
                return;
            case 25:
                gj7.w1(((ceb) obj2).Q.a).S1().b0((lyc) obj);
                return;
            case 26:
                ceb cebVar = (ceb) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                kgb kgbVar = cebVar.c;
                kgbVar.w = true;
                deb debVar = cebVar.Q;
                if (debVar.m(tL_error3)) {
                    kgbVar.x = null;
                } else {
                    kgbVar.x = tL_error3;
                }
                cebVar.d = true;
                cebVar.M = true;
                cebVar.L = true;
                debVar.w.d(kgbVar);
                return;
            case 27:
                ceb cebVar2 = (ceb) obj2;
                cebVar2.c.c((File) obj);
                nm.h3(new aeb(cebVar2, (byte) 0));
                return;
            case 28:
                ((peb) obj2).j((ArrayList) obj);
                return;
            default:
                idb idbVar = (idb) obj;
                xl7 xl7Var = ((peb) obj2).b;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                try {
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
                    while (queryFinalized.next()) {
                        longSparseIntArray.put(queryFinalized.longValue(0), queryFinalized.intValue(1));
                    }
                } catch (Exception e) {
                    xl7Var.p(e, true);
                }
                nm.h3(new oeb(idbVar, longSparseIntArray, (byte) 0));
                return;
        }
    }

    public r0b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
