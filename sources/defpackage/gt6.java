package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gt6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public gt6(long j, jxb jxbVar, xje xjeVar, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = xjeVar;
        this.b = j;
        this.e = tLObject;
        this.f = jxbVar;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        cw6 cw6Var;
        boolean z;
        Runnable runnable;
        dbd z2;
        boolean z3;
        final boolean z4;
        int i;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        long j = this.b;
        int i2 = 0;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                cw6 cw6Var2 = (cw6) obj6;
                uze uzeVar = (uze) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                bm6 bm6Var = (bm6) obj2;
                Runnable runnable2 = (Runnable) obj;
                uze.a((tze) obj5);
                tze d = uze.d(uzeVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = cw6Var2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    ?? r6 = 0;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT m.data, m.mid, m.date, r.random_id FROM randoms_v2 as r INNER JOIN messages_v2 as m ON r.mid = m.mid AND r.uid = m.uid WHERE r.random_id IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                    while (true) {
                        boolean next = queryFinalized.next();
                        long j2 = this.b;
                        if (next) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != null) {
                                fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                kvd.b(TLdeserialize, byteBufferValue, cw6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) bm6Var.f(longValue);
                                bm6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    z77 z77Var = new z77(cw6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(z77Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        z77 z77Var2 = (z77) arrayList3.get(i3);
                                        z77Var2.C = z77Var;
                                        z77Var2.m();
                                        z77Var2.k.reply_to = new ihc();
                                        ihc ihcVar = z77Var2.k.reply_to;
                                        ihcVar.flags |= 16;
                                        ihcVar.reply_to_msg_id = z77Var.Q1();
                                    }
                                } else {
                                    z = false;
                                }
                            } else {
                                z = r6;
                                runnable = runnable2;
                            }
                            runnable2 = runnable;
                            r6 = z;
                        } else {
                            int i4 = r6;
                            Runnable runnable3 = runnable2;
                            queryFinalized.dispose();
                            if (bm6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < bm6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) bm6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        ihc ihcVar2 = ((z77) arrayList4.get(i6)).k.reply_to;
                                        if (ihcVar2 != null) {
                                            cw6Var = cw6Var2;
                                            ihcVar2.reply_to_random_id = 0L;
                                        } else {
                                            cw6Var = cw6Var2;
                                        }
                                        i6++;
                                        cw6Var2 = cw6Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            uze.a(d);
                            pm.h3(new dd7(cw6Var2, uze.d(uzeVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((xje) obj5, this.b, (TLObject) obj4, (jxb) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                qw5 qw5Var = (qw5) obj6;
                ((bf) obj5).b(400L);
                qw5.B0((Context) obj4, qw5Var.a, -j, ((kxb) obj3).subscription_pricing, (csb) obj2, (TLRPC.ChannelParticipant) obj, qw5Var.K0);
                return;
            case 3:
                wu1 wu1Var = (wu1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((jxb) obj6) == null) {
                    s8d b2 = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.getUserConfig().e()));
                    jsd jsdVar = (jsd) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = jsdVar.photo.sizes;
                    TLRPC.PhotoSize y = le4.y(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize y2 = le4.y(arrayList5, 800, false, null, false);
                    if (jsdVar.photo.video_sizes.isEmpty()) {
                        z2 = null;
                    } else {
                        z2 = le4.z(1000, jsdVar.photo.video_sizes);
                    }
                    ?? tLObject2 = new TLObject();
                    b2.photo = tLObject2;
                    tLObject2.photo_id = jsdVar.photo.id;
                    if (y != null) {
                        tLObject2.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tLObject2.photo_big = y2.location;
                    }
                    if (y != null && fileLocationArr[0] != null) {
                        le4.I(wu1Var.getCurrentAccount());
                        File M = le4.M(y, null, true, true);
                        le4.I(wu1Var.getCurrentAccount());
                        le4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String l = loa.l(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String l2 = loa.l(sb2, y.location.local_id, "@50_50");
                        z3 = true;
                        sq5.z().P(l, l2, tq5.m(wu1Var.getCurrentAccount(), 1, b2));
                    } else {
                        z3 = true;
                    }
                    if (z2 != null && str != null) {
                        le4.I(wu1Var.getCurrentAccount());
                        new File(str).renameTo(le4.M(z2, "mp4", z3, z3));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        le4.I(wu1Var.getCurrentAccount());
                        File M2 = le4.M(y2, null, true, true);
                        le4.I(wu1Var.getCurrentAccount());
                        le4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    wu1Var.getMessagesController().W0(b2.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(b2);
                    wu1Var.getMessagesStorage().s1(arrayList6, null, false, true);
                    t8d c2 = wu1Var.getMessagesController().c2(j);
                    c2.profile_photo = jsdVar.photo;
                    wu1Var.getMessagesStorage().r2(c2, false);
                    j41.b0(wu1Var).V(Collections.singletonList(b2), pm.X2(rf6.M0(2131754172, null)), pm.S2(rf6.M0(2131754173, null), -1, 0, new op0(j, wu1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                wue wueVar = (wue) obj4;
                bg9 bg9Var = new bg9(activity, wueVar, this.b, (byte[]) obj3);
                bg9Var.E0((nhd) obj6);
                bg9Var.t1 = new sca((wu1) obj2, activity, wueVar, (z77) obj, (byte) 16);
                bg9Var.show();
                return;
            case 5:
                r5f r5fVar = (r5f) obj6;
                lod lodVar = (lod) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                k50 k50Var = (k50) obj;
                r5fVar.getMessagesController().o4(lodVar.users, false);
                r5fVar.getMessagesController().h4(lodVar.chats, false);
                long j3 = this.b;
                r5fVar.v(j3, arrayList7, (bm6) obj2, false, 2, -1);
                long j4 = -j3;
                r5fVar.getMessagesStorage().I1(r5fVar.getConnectionsManager().getCurrentTime(), j4, (List) r5fVar.a.f(j3), true);
                r5fVar.getMessagesStorage().p1(lodVar.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(nth.n(((fyb) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    wi7 messagesStorage = r5fVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.b(new zg7(messagesStorage, j5, longValue2, (byte) 2));
                    r5fVar.t(j3, longValue2);
                }
                if (k50Var != null) {
                    k50Var.run();
                    return;
                }
                return;
            default:
                final z7f z7fVar = (z7f) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final wx5 wx5Var = (wx5) obj3;
                final s8d s8dVar = (s8d) obj2;
                final iqb iqbVar = (iqb) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c8Var.setVisibility(0);
                if (z4) {
                    i = 2131743325;
                } else {
                    i = 2131753680;
                }
                c8Var.setText(rf6.M0(i, null));
                final long j6 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        z7f z7fVar2 = z7f.this;
                        int i7 = z7fVar2.e;
                        wx5Var.v();
                        boolean z5 = z4;
                        s8d s8dVar2 = s8dVar;
                        if (!z5) {
                            gg7.w1(i7).f0(j6, s8dVar2, null, false, false);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.participant = gg7.q1(s8dVar2);
                        tLMethod.channel = gg7.k1(iqbVar);
                        tLMethod.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod, new oka(z7fVar2, (byte) 14));
                    }
                });
                return;
        }
    }

    public gt6(jxb jxbVar, wu1 wu1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = jxbVar;
        this.d = wu1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }

    public gt6(r5f r5fVar, lod lodVar, long j, ArrayList arrayList, bm6 bm6Var, HashSet hashSet, k50 k50Var) {
        this.a = (byte) 5;
        this.c = r5fVar;
        this.d = lodVar;
        this.b = j;
        this.f = arrayList;
        this.h = bm6Var;
        this.e = hashSet;
        this.n = k50Var;
    }

    public gt6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public gt6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }
}
