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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class qr6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qr6(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = getgroupcallchainblocks;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        iu6 iu6Var;
        boolean z;
        Runnable runnable;
        TLRPC.VideoSize x;
        boolean z2;
        final boolean z3;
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
                iu6 iu6Var2 = (iu6) obj6;
                svb svbVar = (svb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                zj6 zj6Var = (zj6) obj2;
                Runnable runnable2 = (Runnable) obj;
                svb.a((rvb) obj5);
                rvb d = svb.d(svbVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = iu6Var2.getMessagesStorage().b;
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
                                TLdeserialize.readAttachPath(byteBufferValue, iu6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) zj6Var.f(longValue);
                                zj6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    s67 s67Var = new s67(iu6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(s67Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        s67 s67Var2 = (s67) arrayList3.get(i3);
                                        s67Var2.C = s67Var;
                                        s67Var2.m();
                                        s67Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = s67Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = s67Var.L1();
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
                            if (zj6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < zj6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) zj6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((s67) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            iu6Var = iu6Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            iu6Var = iu6Var2;
                                        }
                                        i6++;
                                        iu6Var2 = iu6Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            svb.a(d);
                            hm.c3(new gc7(iu6Var2, svb.d(svbVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TL_phone.getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                wu5 wu5Var = (wu5) obj6;
                ((ie) obj5).b(400L);
                wu5.H0((Context) obj4, wu5Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, wu5Var.J0);
                return;
            case 3:
                zv1 zv1Var = (zv1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize w = ad4.w(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize w2 = ad4.w(arrayList5, 800, false, null, false);
                    if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                        x = null;
                    } else {
                        x = ad4.x(1000, tL_photos_photo.photo.video_sizes);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    Y1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (w != null) {
                        tL_userProfilePhoto.photo_small = w.location;
                    }
                    if (w2 != null) {
                        tL_userProfilePhoto.photo_big = w2.location;
                    }
                    if (w != null && fileLocationArr[0] != null) {
                        ad4.G(zv1Var.getCurrentAccount());
                        File J = ad4.J(w, null, true, true);
                        ad4.G(zv1Var.getCurrentAccount());
                        ad4.J(fileLocationArr[0], null, true, true).renameTo(J);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String l = mk9.l(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(w.location.volume_id);
                        sb2.append("_");
                        String l2 = mk9.l(sb2, w.location.local_id, "@50_50");
                        z2 = true;
                        dp5.z().O(l, l2, ep5.m(zv1Var.getCurrentAccount(), 1, Y1));
                    } else {
                        z2 = true;
                    }
                    if (x != null && str != null) {
                        ad4.G(zv1Var.getCurrentAccount());
                        new File(str).renameTo(ad4.J(x, "mp4", z2, z2));
                    } else if (w2 != null && fileLocationArr2[0] != null) {
                        ad4.G(zv1Var.getCurrentAccount());
                        File J2 = ad4.J(w2, null, true, true);
                        ad4.G(zv1Var.getCurrentAccount());
                        ad4.J(fileLocationArr2[0], null, true, true).renameTo(J2);
                    }
                    zv1Var.getMessagesController().V0(Y1.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(Y1);
                    zv1Var.getMessagesStorage().n1(arrayList6, null, false, true);
                    TLRPC.UserFull Z1 = zv1Var.getMessagesController().Z1(j);
                    Z1.profile_photo = tL_photos_photo.photo;
                    zv1Var.getMessagesStorage().l2(Z1, false);
                    d41.b0(zv1Var).V(Collections.singletonList(Y1), hm.S2(nd6.M0(2131754180, null)), hm.N2(nd6.M0(2131754181, null), -1, 0, new xo0(j, zv1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                wqb wqbVar = (wqb) obj4;
                he9 he9Var = new he9(activity, wqbVar, this.b, (byte[]) obj3);
                he9Var.J0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                he9Var.u1 = new t1d((zv1) obj2, activity, wqbVar, (s67) obj, (byte) 13);
                he9Var.show();
                return;
            case 5:
                s1c s1cVar = (s1c) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                n40 n40Var = (n40) obj;
                s1cVar.getMessagesController().k4(tL_messages_savedDialogs.users, false);
                s1cVar.getMessagesController().d4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                s1cVar.u(j3, arrayList7, (zj6) obj2, false, 2, -1);
                long j4 = -j3;
                s1cVar.getMessagesStorage().D1(s1cVar.getConnectionsManager().getCurrentTime(), j4, (List) s1cVar.a.f(j3), true);
                s1cVar.getMessagesStorage().k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(fh3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    nh7 messagesStorage = s1cVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.c(new cg7(messagesStorage, j5, longValue2, (byte) 2));
                    s1cVar.s(j3, longValue2);
                }
                if (n40Var != null) {
                    n40Var.run();
                    return;
                }
                return;
            default:
                final m4c m4cVar = (m4c) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                a8 a8Var = (a8) obj4;
                final bw5 bw5Var = (bw5) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a8Var.setVisibility(0);
                if (z3) {
                    i = 2131743535;
                } else {
                    i = 2131753687;
                }
                a8Var.setText(nd6.M0(i, null));
                final long j6 = this.b;
                a8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        m4c m4cVar2 = m4c.this;
                        int i7 = m4cVar2.e;
                        bw5Var.u();
                        boolean z4 = z3;
                        TLRPC.User user2 = user;
                        if (!z4) {
                            ye7.t1(i7).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                        tL_channels_editBanned.participant = ye7.o1(user2);
                        tL_channels_editBanned.channel = ye7.j1(chat);
                        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tL_channels_editBanned, new qs9(m4cVar2, (byte) 16));
                    }
                });
                return;
        }
    }

    public qr6(s1c s1cVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, zj6 zj6Var, HashSet hashSet, n40 n40Var) {
        this.a = (byte) 5;
        this.c = s1cVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = zj6Var;
        this.e = hashSet;
        this.n = n40Var;
    }

    public qr6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public qr6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public qr6(TLRPC.TL_error tL_error, zv1 zv1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = zv1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
