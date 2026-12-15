package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class ty9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ty9(tna tnaVar, TLObject tLObject, Context context) {
        this.a = (byte) 26;
        this.b = tnaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        int i;
        int indexOf;
        int K;
        TLRPC.Message message;
        int i2 = 0;
        r8 = false;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                bz9 bz9Var = (bz9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!bz9Var.w && bz9Var.P == nativeInstance) {
                    bg4.b("[LivePlayer] broadcast asks to rejoin");
                    bz9Var.Z = true;
                    bz9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 1:
                bz9 bz9Var2 = (bz9) this.b;
                bz9Var2.a0 = (String) this.c;
                bz9Var2.N();
                return;
            case 2:
                ArrayList arrayList = (ArrayList) this.c;
                bz9 bz9Var3 = ((az9) this.b).a;
                if (!bz9Var3.w) {
                    if (arrayList.isEmpty()) {
                        bz9Var3.C(true);
                        return;
                    } else if (bz9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        bz9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = lj7.s1(bz9Var3.e).y1(bz9Var3.b);
                        bz9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                        }
                        bz9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = bz9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                iz9 iz9Var = (iz9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!iz9Var.w && iz9Var.P) {
                    bg4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    iz9Var.K();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                iz9 iz9Var2 = ((gz9) this.b).a;
                if (!iz9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        iz9Var2.C(true);
                        return;
                    }
                    iz9Var2.C(false);
                    if (iz9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        iz9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = lj7.s1(iz9Var2.e).y1(iz9Var2.b);
                        iz9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                        }
                        iz9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = iz9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 5:
                k2a k2aVar = (k2a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((zl7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                bm.f3(new i2a(k2aVar, (byte) 0));
                return;
            case 6:
                i4a i4aVar = (i4a) this.b;
                String str = (String) this.c;
                i4aVar.J = str;
                if (i4aVar.r) {
                    i4aVar.f.g(str, true, false, i4aVar.s, i4aVar.w, i4aVar.y, i4aVar.x, -1, 1);
                }
                int i5 = dlc.t0;
                ArrayList arrayList3 = new ArrayList(by2.r(i5).f0);
                i4aVar.E = true;
                int i6 = i4aVar.G;
                i4aVar.G = i6 + 1;
                i4aVar.F = i6;
                i4aVar.f();
                Utilities.g.b(new q01(i4aVar, str, i6, arrayList3, i5, (byte) 8));
                return;
            case 7:
                ArrayList arrayList4 = (ArrayList) this.c;
                int i7 = ((p4a) this.b).m;
                try {
                    zl7.a0(i7).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = zl7.a0(i7).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i3 < arrayList4.size() && i3 != 100) {
                            n4a n4aVar = (n4a) arrayList4.get(i3);
                            executeFast2.requery();
                            executeFast2.bindString(1, n4aVar.a);
                            executeFast2.bindInteger(2, n4aVar.b);
                            executeFast2.step();
                            i3++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = zl7.a0(i7).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((n4a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    zl7.a0(i7).b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 8:
                c6a c6aVar = (c6a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = c6aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = c6aVar.K()) < c6aVar.b()) {
                    arrayList5.remove(indexOf);
                    c6aVar.s(K + 1 + indexOf);
                    int size3 = c6aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (c6aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        c6aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ((c6a) this.b).S();
                m41.b0((om3) this.c).c(hi6.M0(2131754481, null)).j();
                return;
            case 10:
                s6a s6aVar = (s6a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                s6aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                s6aVar.getSendMessagesHelper().c0(message2.id);
                s6aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 11:
                ((SecretMediaViewer) this.b).L = false;
                ((yl8) this.c).a.v0(false, true);
                return;
            case 12:
                ((SecretMediaViewer) ((qq4) this.b).c).i((File) this.c);
                return;
            case 13:
                ((q7a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 14:
                maa maaVar = (maa) this.b;
                maaVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, maaVar.M0));
                aaa aaaVar = maaVar.V1;
                if (aaaVar != null) {
                    aaaVar.run();
                    return;
                }
                return;
            case 15:
                qaa qaaVar = (qaa) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = qaaVar.T1;
                qaaVar.l2 = false;
                qaaVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    lj7.s1(qaaVar.a).k4(messages_messages.users, false);
                    lj7.s1(qaaVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i8);
                        i8++;
                        arrayList6.add(new ab7(qaaVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    qaaVar.j2 = z;
                    qaaVar.i2 = messages_messages.next_rate;
                } else {
                    qaaVar.j2 = false;
                    qaaVar.i2 = 0;
                }
                qaaVar.f2.O(true);
                return;
            case 16:
                qaa qaaVar2 = (qaa) this.b;
                qaaVar2.A2 = false;
                qaaVar2.S1.addAll((ArrayList) this.c);
                qaaVar2.f2.O(true);
                return;
            case 17:
                kca kcaVar = (kca) this.b;
                kcaVar.f = null;
                xca xcaVar = kcaVar.h;
                xcaVar.R = false;
                xcaVar.P.c = ((String) this.c).toLowerCase();
                xcaVar.e();
                return;
            case 18:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((qga) this.b).getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 19:
                qga qgaVar = (qga) this.b;
                ab7 ab7Var = (ab7) this.c;
                if (ab7Var != null && (message = ab7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        qgaVar.getNotificationCenter().k(52, Long.valueOf(ab7.B0(ab7Var.k)), io4.t(ab7Var));
                        return;
                    }
                    return;
                }
                return;
            case 20:
                hga hgaVar = ((fga) this.b).b;
                HashSet hashSet = hgaVar.c;
                hashSet.remove((String) this.c);
                qga qgaVar2 = hgaVar.q;
                qgaVar2.getNotificationCenter().k(113, Long.valueOf(hgaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = hgaVar.g;
                    tL_messages_startHistoryImport.import_id = hgaVar.k;
                    qgaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new gga(hgaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 21:
                lga lgaVar = (lga) this.b;
                HashMap hashMap = lgaVar.a;
                hashMap.remove((String) this.c);
                lgaVar.o.getNotificationCenter().k(114, lgaVar.e);
                if (hashMap.isEmpty()) {
                    lgaVar.b();
                    return;
                }
                return;
            case 22:
                aha ahaVar = (aha) this.b;
                gw1 gw1Var = (gw1) this.c;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ahaVar.dismiss();
                    return;
                }
                return;
            case 23:
                ((WindowManager) this.c).removeView(((aha) this.b).C);
                return;
            case 24:
                bm.g((String) this.c);
                m41.b0((zka) this.b).k(false).j();
                return;
            case 25:
                ((zka) this.b).h0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 26:
                tna tnaVar = (tna) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    tnaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    tnaVar.Q0();
                    if (tnaVar.d2) {
                        tnaVar.A0();
                    }
                }
                tnaVar.c2 = false;
                return;
            case 27:
                kra kraVar = (kra) this.b;
                j09 j09Var = (j09) this.c;
                kraVar.G = null;
                kraVar.H = null;
                j09Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new z09(j09Var, (byte) 21)).start();
                return;
            case 28:
                u6b u6bVar = (u6b) this.b;
                u6bVar.e = !u6bVar.e;
                ((Runnable[]) this.c)[0].run();
                u6bVar.k(true);
                return;
            default:
                vfb vfbVar = (vfb) this.c;
                ppa ppaVar = ((qsa) this.b).c0;
                if (ppaVar != null) {
                    int i9 = vfbVar.a;
                    ppaVar.b.f(i9, ppaVar.d.i(i9));
                    return;
                }
                return;
        }
    }

    public ty9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
