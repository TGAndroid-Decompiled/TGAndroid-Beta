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
public final class uy9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public uy9(una unaVar, TLObject tLObject, Context context) {
        this.a = (byte) 26;
        this.b = unaVar;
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
                cz9 cz9Var = (cz9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!cz9Var.w && cz9Var.P == nativeInstance) {
                    cg4.b("[LivePlayer] broadcast asks to rejoin");
                    cz9Var.Z = true;
                    cz9Var.P.resetGroupInstance(true, false);
                    return;
                }
                return;
            case 1:
                cz9 cz9Var2 = (cz9) this.b;
                cz9Var2.a0 = (String) this.c;
                cz9Var2.N();
                return;
            case 2:
                ArrayList arrayList = (ArrayList) this.c;
                cz9 cz9Var3 = ((bz9) this.b).a;
                if (!cz9Var3.w) {
                    if (arrayList.isEmpty()) {
                        cz9Var3.C(true);
                        return;
                    } else if (cz9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        cz9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = mj7.s1(cz9Var3.e).y1(cz9Var3.b);
                        cz9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                        }
                        cz9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = cz9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                jz9 jz9Var = (jz9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!jz9Var.w && jz9Var.P) {
                    cg4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    jz9Var.K();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                jz9 jz9Var2 = ((hz9) this.b).a;
                if (!jz9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        jz9Var2.C(true);
                        return;
                    }
                    jz9Var2.C(false);
                    if (jz9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        jz9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = mj7.s1(jz9Var2.e).y1(jz9Var2.b);
                        jz9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                        }
                        jz9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = jz9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 5:
                l2a l2aVar = (l2a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((am7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new j2a(l2aVar, (byte) 0));
                return;
            case 6:
                j4a j4aVar = (j4a) this.b;
                String str = (String) this.c;
                j4aVar.J = str;
                if (j4aVar.r) {
                    j4aVar.f.g(str, true, false, j4aVar.s, j4aVar.w, j4aVar.y, j4aVar.x, -1, 1);
                }
                int i5 = glc.t0;
                ArrayList arrayList3 = new ArrayList(by2.r(i5).f0);
                j4aVar.E = true;
                int i6 = j4aVar.G;
                j4aVar.G = i6 + 1;
                j4aVar.F = i6;
                j4aVar.f();
                Utilities.g.b(new q01(j4aVar, str, i6, arrayList3, i5, (byte) 8));
                return;
            case 7:
                ArrayList arrayList4 = (ArrayList) this.c;
                int i7 = ((q4a) this.b).m;
                try {
                    am7.a0(i7).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = am7.a0(i7).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i3 < arrayList4.size() && i3 != 100) {
                            o4a o4aVar = (o4a) arrayList4.get(i3);
                            executeFast2.requery();
                            executeFast2.bindString(1, o4aVar.a);
                            executeFast2.bindInteger(2, o4aVar.b);
                            executeFast2.step();
                            i3++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = am7.a0(i7).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((o4a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    am7.a0(i7).b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 8:
                d6a d6aVar = (d6a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = d6aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = d6aVar.K()) < d6aVar.b()) {
                    arrayList5.remove(indexOf);
                    d6aVar.s(K + 1 + indexOf);
                    int size3 = d6aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (d6aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        d6aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ((d6a) this.b).S();
                m41.b0((om3) this.c).c(ii6.M0(2131754481, null)).j();
                return;
            case 10:
                t6a t6aVar = (t6a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                t6aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                t6aVar.getSendMessagesHelper().c0(message2.id);
                t6aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 11:
                ((SecretMediaViewer) this.b).L = false;
                ((zl8) this.c).a.v0(false, true);
                return;
            case 12:
                ((SecretMediaViewer) ((rq4) this.b).c).i((File) this.c);
                return;
            case 13:
                ((r7a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 14:
                naa naaVar = (naa) this.b;
                naaVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, naaVar.M0));
                baa baaVar = naaVar.V1;
                if (baaVar != null) {
                    baaVar.run();
                    return;
                }
                return;
            case 15:
                raa raaVar = (raa) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = raaVar.T1;
                raaVar.l2 = false;
                raaVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    mj7.s1(raaVar.a).k4(messages_messages.users, false);
                    mj7.s1(raaVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i8);
                        i8++;
                        arrayList6.add(new bb7(raaVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    raaVar.j2 = z;
                    raaVar.i2 = messages_messages.next_rate;
                } else {
                    raaVar.j2 = false;
                    raaVar.i2 = 0;
                }
                raaVar.f2.O(true);
                return;
            case 16:
                raa raaVar2 = (raa) this.b;
                raaVar2.A2 = false;
                raaVar2.S1.addAll((ArrayList) this.c);
                raaVar2.f2.O(true);
                return;
            case 17:
                lca lcaVar = (lca) this.b;
                lcaVar.f = null;
                yca ycaVar = lcaVar.h;
                ycaVar.R = false;
                ycaVar.P.c = ((String) this.c).toLowerCase();
                ycaVar.e();
                return;
            case 18:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((rga) this.b).getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 19:
                rga rgaVar = (rga) this.b;
                bb7 bb7Var = (bb7) this.c;
                if (bb7Var != null && (message = bb7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        rgaVar.getNotificationCenter().k(52, Long.valueOf(bb7.B0(bb7Var.k)), jo4.t(bb7Var));
                        return;
                    }
                    return;
                }
                return;
            case 20:
                iga igaVar = ((gga) this.b).b;
                HashSet hashSet = igaVar.c;
                hashSet.remove((String) this.c);
                rga rgaVar2 = igaVar.q;
                rgaVar2.getNotificationCenter().k(113, Long.valueOf(igaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = igaVar.g;
                    tL_messages_startHistoryImport.import_id = igaVar.k;
                    rgaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new hga(igaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 21:
                mga mgaVar = (mga) this.b;
                HashMap hashMap = mgaVar.a;
                hashMap.remove((String) this.c);
                mgaVar.o.getNotificationCenter().k(114, mgaVar.e);
                if (hashMap.isEmpty()) {
                    mgaVar.b();
                    return;
                }
                return;
            case 22:
                bha bhaVar = (bha) this.b;
                gw1 gw1Var = (gw1) this.c;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    bhaVar.dismiss();
                    return;
                }
                return;
            case 23:
                ((WindowManager) this.c).removeView(((bha) this.b).C);
                return;
            case 24:
                bm.g((String) this.c);
                m41.b0((ala) this.b).k(false).j();
                return;
            case 25:
                ((ala) this.b).h0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 26:
                una unaVar = (una) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    unaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    unaVar.Q0();
                    if (unaVar.d2) {
                        unaVar.A0();
                    }
                }
                unaVar.c2 = false;
                return;
            case 27:
                lra lraVar = (lra) this.b;
                k09 k09Var = (k09) this.c;
                lraVar.G = null;
                lraVar.H = null;
                k09Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new a19(k09Var, (byte) 21)).start();
                return;
            case 28:
                v6b v6bVar = (v6b) this.b;
                v6bVar.e = !v6bVar.e;
                ((Runnable[]) this.c)[0].run();
                v6bVar.k(true);
                return;
            default:
                wfb wfbVar = (wfb) this.c;
                qpa qpaVar = ((rsa) this.b).c0;
                if (qpaVar != null) {
                    int i9 = wfbVar.a;
                    qpaVar.b.f(i9, qpaVar.d.i(i9));
                    return;
                }
                return;
        }
    }

    public uy9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
