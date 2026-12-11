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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class nx9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nx9(gma gmaVar, TLObject tLObject, Context context) {
        this.a = (byte) 25;
        this.b = gmaVar;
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
                tx9 tx9Var = (tx9) this.b;
                tx9Var.a0 = (String) this.c;
                tx9Var.N();
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                tx9 tx9Var2 = ((sx9) this.b).a;
                if (!tx9Var2.w) {
                    if (arrayList.isEmpty()) {
                        tx9Var2.C(true);
                        return;
                    } else if (tx9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        tx9Var2.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = li7.s1(tx9Var2.e).y1(tx9Var2.b);
                        tx9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                        }
                        tx9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = tx9Var2.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ay9 ay9Var = (ay9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!ay9Var.w && ay9Var.P) {
                    lf4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    ay9Var.K();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = (ArrayList) this.c;
                ay9 ay9Var2 = ((yx9) this.b).a;
                if (!ay9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        ay9Var2.C(true);
                        return;
                    }
                    ay9Var2.C(false);
                    if (ay9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        ay9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = li7.s1(ay9Var2.e).y1(ay9Var2.b);
                        ay9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                        }
                        ay9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = ay9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 4:
                b1a b1aVar = (b1a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((zk7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                am.f3(new z0a(b1aVar, (byte) 0));
                return;
            case 5:
                z2a z2aVar = (z2a) this.b;
                String str = (String) this.c;
                z2aVar.J = str;
                if (z2aVar.r) {
                    z2aVar.f.g(str, true, false, z2aVar.s, z2aVar.w, z2aVar.y, z2aVar.x, -1, 1);
                }
                int i5 = djc.t0;
                ArrayList arrayList3 = new ArrayList(px2.r(i5).f0);
                z2aVar.E = true;
                int i6 = z2aVar.G;
                z2aVar.G = i6 + 1;
                z2aVar.F = i6;
                z2aVar.f();
                Utilities.g.b(new q01(z2aVar, str, i6, arrayList3, i5, (byte) 8));
                return;
            case 6:
                ArrayList arrayList4 = (ArrayList) this.c;
                int i7 = ((g3a) this.b).m;
                try {
                    zk7.a0(i7).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = zk7.a0(i7).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i3 < arrayList4.size() && i3 != 100) {
                            e3a e3aVar = (e3a) arrayList4.get(i3);
                            executeFast2.requery();
                            executeFast2.bindString(1, e3aVar.a);
                            executeFast2.bindInteger(2, e3aVar.b);
                            executeFast2.step();
                            i3++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = zk7.a0(i7).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((e3a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    zk7.a0(i7).b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 7:
                v4a v4aVar = (v4a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = v4aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = v4aVar.K()) < v4aVar.b()) {
                    arrayList5.remove(indexOf);
                    v4aVar.r(K + 1 + indexOf);
                    int size3 = v4aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (v4aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        v4aVar.r(K);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((v4a) this.b).S();
                m41.b0((am3) this.c).c(jh6.M0(2131754481, null)).j();
                return;
            case 9:
                l5a l5aVar = (l5a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                l5aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                l5aVar.getSendMessagesHelper().c0(message2.id);
                l5aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 10:
                ((SecretMediaViewer) this.b).L = false;
                ((vk8) this.c).a.v0(false, true);
                return;
            case 11:
                ((SecretMediaViewer) ((bq4) this.b).c).i((File) this.c);
                return;
            case 12:
                ((j6a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 13:
                e9a e9aVar = (e9a) this.b;
                e9aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, e9aVar.M0));
                t8a t8aVar = e9aVar.V1;
                if (t8aVar != null) {
                    t8aVar.run();
                    return;
                }
                return;
            case 14:
                i9a i9aVar = (i9a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = i9aVar.T1;
                i9aVar.l2 = false;
                i9aVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    li7.s1(i9aVar.a).k4(messages_messages.users, false);
                    li7.s1(i9aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i8);
                        i8++;
                        arrayList6.add(new ca7(i9aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    i9aVar.j2 = z;
                    i9aVar.i2 = messages_messages.next_rate;
                } else {
                    i9aVar.j2 = false;
                    i9aVar.i2 = 0;
                }
                i9aVar.f2.O(true);
                return;
            case 15:
                i9a i9aVar2 = (i9a) this.b;
                i9aVar2.A2 = false;
                i9aVar2.S1.addAll((ArrayList) this.c);
                i9aVar2.f2.O(true);
                return;
            case 16:
                dba dbaVar = (dba) this.b;
                dbaVar.f = null;
                qba qbaVar = dbaVar.h;
                qbaVar.R = false;
                qbaVar.P.c = ((String) this.c).toLowerCase();
                qbaVar.e();
                return;
            case 17:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((ifa) this.b).getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 18:
                ifa ifaVar = (ifa) this.b;
                ca7 ca7Var = (ca7) this.c;
                if (ca7Var != null && (message = ca7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ifaVar.getNotificationCenter().k(52, Long.valueOf(ca7.B0(ca7Var.k)), ah4.t(ca7Var));
                        return;
                    }
                    return;
                }
                return;
            case 19:
                zea zeaVar = ((xea) this.b).b;
                HashSet hashSet = zeaVar.c;
                hashSet.remove((String) this.c);
                ifa ifaVar2 = zeaVar.q;
                ifaVar2.getNotificationCenter().k(113, Long.valueOf(zeaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = zeaVar.g;
                    tL_messages_startHistoryImport.import_id = zeaVar.k;
                    ifaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new yea(zeaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 20:
                dfa dfaVar = (dfa) this.b;
                HashMap hashMap = dfaVar.a;
                hashMap.remove((String) this.c);
                dfaVar.o.getNotificationCenter().k(114, dfaVar.e);
                if (hashMap.isEmpty()) {
                    dfaVar.b();
                    return;
                }
                return;
            case 21:
                sfa sfaVar = (sfa) this.b;
                hw1 hw1Var = (hw1) this.c;
                if (hw1Var != null) {
                    hw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    sfaVar.dismiss();
                    return;
                }
                return;
            case 22:
                ((WindowManager) this.c).removeView(((sfa) this.b).C);
                return;
            case 23:
                am.g((String) this.c);
                m41.b0((mja) this.b).k(false).j();
                return;
            case 24:
                ((mja) this.b).h0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 25:
                gma gmaVar = (gma) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    gmaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    gmaVar.Q0();
                    if (gmaVar.d2) {
                        gmaVar.A0();
                    }
                }
                gmaVar.c2 = false;
                return;
            case 26:
                ypa ypaVar = (ypa) this.b;
                dz8 dz8Var = (dz8) this.c;
                ypaVar.G = null;
                ypaVar.H = null;
                dz8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new w29(dz8Var, (byte) 20)).start();
                return;
            case 27:
                f5b f5bVar = (f5b) this.b;
                f5bVar.e = !f5bVar.e;
                ((Runnable[]) this.c)[0].run();
                f5bVar.k(true);
                return;
            case 28:
                geb gebVar = (geb) this.c;
                doa doaVar = ((era) this.b).c0;
                if (doaVar != null) {
                    int i9 = gebVar.a;
                    doaVar.b.f(i9, doaVar.d.i(i9));
                    return;
                }
                return;
            default:
                m41.b0(((ppa) this.b).f.y1).Q(2131623990, 36, jh6.a0(null, null, 2131742313, ((TLRPC.Chat) this.c).title)).k(true);
                return;
        }
    }

    public nx9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
