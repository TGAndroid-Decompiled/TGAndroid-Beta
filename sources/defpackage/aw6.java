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
public final class aw6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public aw6(long j, z7e z7eVar, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = z7eVar;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        sy6 sy6Var;
        boolean z;
        Runnable runnable;
        TLRPC.VideoSize z2;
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
                sy6 sy6Var2 = (sy6) obj6;
                wne wneVar = (wne) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                xo6 xo6Var = (xo6) obj2;
                Runnable runnable2 = (Runnable) obj;
                wne.a((vne) obj5);
                vne d = wne.d(wneVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = sy6Var2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    ?? r6 = 0;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT m.data, m.mid, m.date, r.random_id FROM randoms_v2 as r INNER JOIN messages_v2 as m ON r.mid = m.mid AND r.uid = m.uid WHERE r.random_id IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                    while (true) {
                        boolean next = queryFinalized.next();
                        long j2 = this.b;
                        if (next) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                TLdeserialize.readAttachPath(byteBufferValue, sy6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) xo6Var.f(longValue);
                                xo6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    xa7 xa7Var = new xa7(sy6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(xa7Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        xa7 xa7Var2 = (xa7) arrayList3.get(i3);
                                        xa7Var2.C = xa7Var;
                                        xa7Var2.m();
                                        xa7Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = xa7Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = xa7Var.Q1();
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
                            if (xo6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < xo6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) xo6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((xa7) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            sy6Var = sy6Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            sy6Var = sy6Var2;
                                        }
                                        i6++;
                                        sy6Var2 = sy6Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            wne.a(d);
                            nm.h3(new kg7(sy6Var2, wne.d(wneVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((z7e) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                b06 b06Var = (b06) obj6;
                ((ze) obj5).b(400L);
                b06.C0((Context) obj4, b06Var.a, -j, ((xzb) obj3).subscription_pricing, (ewb) obj2, (TLRPC.ChannelParticipant) obj, b06Var.K0);
                return;
            case 3:
                yv1 yv1Var = (yv1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    qzc b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.getUserConfig().e()));
                    vgd vgdVar = (vgd) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = vgdVar.photo.sizes;
                    TLRPC.PhotoSize y = og4.y(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize y2 = og4.y(arrayList5, 800, false, null, false);
                    if (vgdVar.photo.video_sizes.isEmpty()) {
                        z2 = null;
                    } else {
                        z2 = og4.z(1000, vgdVar.photo.video_sizes);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b2.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = vgdVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && fileLocationArr[0] != null) {
                        og4.I(yv1Var.getCurrentAccount());
                        File M = og4.M(y, null, true, true);
                        og4.I(yv1Var.getCurrentAccount());
                        og4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String k = emb.k(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String k2 = emb.k(sb2, y.location.local_id, "@50_50");
                        z3 = true;
                        xt5.z().P(k, k2, yt5.m(yv1Var.getCurrentAccount(), 1, b2));
                    } else {
                        z3 = true;
                    }
                    if (z2 != null && str != null) {
                        og4.I(yv1Var.getCurrentAccount());
                        new File(str).renameTo(og4.M(z2, "mp4", z3, z3));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        og4.I(yv1Var.getCurrentAccount());
                        File M2 = og4.M(y2, null, true, true);
                        og4.I(yv1Var.getCurrentAccount());
                        og4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    yv1Var.getMessagesController().W0(b2.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(b2);
                    yv1Var.getMessagesStorage().r1(arrayList6, null, false, true);
                    rzc c2 = yv1Var.getMessagesController().c2(j);
                    c2.profile_photo = vgdVar.photo;
                    yv1Var.getMessagesStorage().q2(c2, false);
                    u41.b0(yv1Var).V(Collections.singletonList(b2), nm.X2(ki6.M0(2131754172, null)), nm.S2(ki6.M0(2131754173, null), -1, 0, new vp0(j, yv1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                wie wieVar = (wie) obj4;
                uj9 uj9Var = new uj9(activity, wieVar, this.b, (byte[]) obj3);
                uj9Var.F0((r6d) obj6);
                uj9Var.t1 = new ewf((yv1) obj2, activity, wieVar, (xa7) obj, false, (byte) 15);
                uj9Var.show();
                return;
            case 5:
                tte tteVar = (tte) obj6;
                idd iddVar = (idd) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                p50 p50Var = (p50) obj;
                tteVar.getMessagesController().q4(iddVar.users, false);
                tteVar.getMessagesController().j4(iddVar.chats, false);
                long j3 = this.b;
                tteVar.v(j3, arrayList7, (xo6) obj2, false, 2, -1);
                long j4 = -j3;
                tteVar.getMessagesStorage().H1(tteVar.getConnectionsManager().getCurrentTime(), j4, (List) tteVar.a.f(j3), true);
                tteVar.getMessagesStorage().o1(iddVar.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(fj3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    xl7 messagesStorage = tteVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.b(new xj7(messagesStorage, j5, longValue2, (byte) 2));
                    tteVar.t(j3, longValue2);
                }
                if (p50Var != null) {
                    p50Var.run();
                    return;
                }
                return;
            default:
                final nwe nweVar = (nwe) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                a8 a8Var = (a8) obj4;
                final g16 g16Var = (g16) obj3;
                final qzc qzcVar = (qzc) obj2;
                final tub tubVar = (tub) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                a8Var.setVisibility(0);
                if (z4) {
                    i = 2131743361;
                } else {
                    i = 2131753680;
                }
                a8Var.setText(ki6.M0(i, null));
                final long j6 = this.b;
                a8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        nwe nweVar2 = nwe.this;
                        int i7 = nweVar2.e;
                        g16Var.v();
                        boolean z5 = z4;
                        qzc qzcVar2 = qzcVar;
                        if (!z5) {
                            gj7.w1(i7).f0(j6, qzcVar2, null, false, false);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.participant = gj7.q1(qzcVar2);
                        tLMethod.channel = gj7.k1(tubVar);
                        tLMethod.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod, new kpa(nweVar2, (byte) 14));
                    }
                });
                return;
        }
    }

    public aw6(tte tteVar, idd iddVar, long j, ArrayList arrayList, xo6 xo6Var, HashSet hashSet, p50 p50Var) {
        this.a = (byte) 5;
        this.c = tteVar;
        this.d = iddVar;
        this.b = j;
        this.f = arrayList;
        this.h = xo6Var;
        this.e = hashSet;
        this.n = p50Var;
    }

    public aw6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public aw6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public aw6(TLRPC.TL_error tL_error, yv1 yv1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = yv1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
