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
public final class ty9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ty9(qna qnaVar, TLObject tLObject, Context context) {
        this.a = (byte) 25;
        this.b = qnaVar;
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
                yy9 yy9Var = (yy9) this.b;
                yy9Var.a0 = (String) this.c;
                yy9Var.N();
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                yy9 yy9Var2 = ((xy9) this.b).a;
                if (!yy9Var2.w) {
                    if (arrayList.isEmpty()) {
                        yy9Var2.C(true);
                        return;
                    } else if (yy9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        yy9Var2.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = ij7.s1(yy9Var2.e).y1(yy9Var2.b);
                        yy9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                        }
                        yy9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = yy9Var2.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                fz9 fz9Var = (fz9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!fz9Var.w && fz9Var.P) {
                    zf4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    fz9Var.K();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = (ArrayList) this.c;
                fz9 fz9Var2 = ((dz9) this.b).a;
                if (!fz9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        fz9Var2.C(true);
                        return;
                    }
                    fz9Var2.C(false);
                    if (fz9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        fz9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = ij7.s1(fz9Var2.e).y1(fz9Var2.b);
                        fz9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                        }
                        fz9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = fz9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 4:
                h2a h2aVar = (h2a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((wl7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.f3(new f2a(h2aVar, (byte) 0));
                return;
            case 5:
                f4a f4aVar = (f4a) this.b;
                String str = (String) this.c;
                f4aVar.J = str;
                if (f4aVar.r) {
                    f4aVar.f.g(str, true, false, f4aVar.s, f4aVar.w, f4aVar.y, f4aVar.x, -1, 1);
                }
                int i5 = wkc.t0;
                ArrayList arrayList3 = new ArrayList(by2.r(i5).f0);
                f4aVar.E = true;
                int i6 = f4aVar.G;
                f4aVar.G = i6 + 1;
                f4aVar.F = i6;
                f4aVar.f();
                Utilities.g.b(new q01(f4aVar, str, i6, arrayList3, i5, (byte) 8));
                return;
            case 6:
                ArrayList arrayList4 = (ArrayList) this.c;
                int i7 = ((m4a) this.b).m;
                try {
                    wl7.a0(i7).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = wl7.a0(i7).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i3 < arrayList4.size() && i3 != 100) {
                            k4a k4aVar = (k4a) arrayList4.get(i3);
                            executeFast2.requery();
                            executeFast2.bindString(1, k4aVar.a);
                            executeFast2.bindInteger(2, k4aVar.b);
                            executeFast2.step();
                            i3++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = wl7.a0(i7).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((k4a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    wl7.a0(i7).b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 7:
                z5a z5aVar = (z5a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = z5aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = z5aVar.K()) < z5aVar.b()) {
                    arrayList5.remove(indexOf);
                    z5aVar.s(K + 1 + indexOf);
                    int size3 = z5aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (z5aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        z5aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((z5a) this.b).S();
                m41.b0((nm3) this.c).c(fi6.M0(2131754481, null)).j();
                return;
            case 9:
                p6a p6aVar = (p6a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                p6aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                p6aVar.getSendMessagesHelper().c0(message2.id);
                p6aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 10:
                ((SecretMediaViewer) this.b).L = false;
                ((vl8) this.c).a.v0(false, true);
                return;
            case 11:
                ((SecretMediaViewer) ((oq4) this.b).c).i((File) this.c);
                return;
            case 12:
                ((n7a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 13:
                jaa jaaVar = (jaa) this.b;
                jaaVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, jaaVar.M0));
                x9a x9aVar = jaaVar.V1;
                if (x9aVar != null) {
                    x9aVar.run();
                    return;
                }
                return;
            case 14:
                naa naaVar = (naa) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = naaVar.T1;
                naaVar.l2 = false;
                naaVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ij7.s1(naaVar.a).k4(messages_messages.users, false);
                    ij7.s1(naaVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i8);
                        i8++;
                        arrayList6.add(new xa7(naaVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    naaVar.j2 = z;
                    naaVar.i2 = messages_messages.next_rate;
                } else {
                    naaVar.j2 = false;
                    naaVar.i2 = 0;
                }
                naaVar.f2.O(true);
                return;
            case 15:
                naa naaVar2 = (naa) this.b;
                naaVar2.A2 = false;
                naaVar2.S1.addAll((ArrayList) this.c);
                naaVar2.f2.O(true);
                return;
            case 16:
                hca hcaVar = (hca) this.b;
                hcaVar.f = null;
                uca ucaVar = hcaVar.h;
                ucaVar.R = false;
                ucaVar.P.c = ((String) this.c).toLowerCase();
                ucaVar.e();
                return;
            case 17:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((nga) this.b).getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 18:
                nga ngaVar = (nga) this.b;
                xa7 xa7Var = (xa7) this.c;
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ngaVar.getNotificationCenter().k(52, Long.valueOf(xa7.B0(xa7Var.k)), go4.t(xa7Var));
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ega egaVar = ((cga) this.b).b;
                HashSet hashSet = egaVar.c;
                hashSet.remove((String) this.c);
                nga ngaVar2 = egaVar.q;
                ngaVar2.getNotificationCenter().k(113, Long.valueOf(egaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = egaVar.g;
                    tL_messages_startHistoryImport.import_id = egaVar.k;
                    ngaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new dga(egaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 20:
                iga igaVar = (iga) this.b;
                HashMap hashMap = igaVar.a;
                hashMap.remove((String) this.c);
                igaVar.o.getNotificationCenter().k(114, igaVar.e);
                if (hashMap.isEmpty()) {
                    igaVar.b();
                    return;
                }
                return;
            case 21:
                xga xgaVar = (xga) this.b;
                gw1 gw1Var = (gw1) this.c;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    xgaVar.dismiss();
                    return;
                }
                return;
            case 22:
                ((WindowManager) this.c).removeView(((xga) this.b).C);
                return;
            case 23:
                bm.g((String) this.c);
                m41.b0((wka) this.b).k(false).j();
                return;
            case 24:
                ((wka) this.b).h0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 25:
                qna qnaVar = (qna) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    qnaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    qnaVar.Q0();
                    if (qnaVar.d2) {
                        qnaVar.A0();
                    }
                }
                qnaVar.c2 = false;
                return;
            case 26:
                gra graVar = (gra) this.b;
                e09 e09Var = (e09) this.c;
                graVar.G = null;
                graVar.H = null;
                e09Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new w09(e09Var, (byte) 21)).start();
                return;
            case 27:
                r6b r6bVar = (r6b) this.b;
                r6bVar.e = !r6bVar.e;
                ((Runnable[]) this.c)[0].run();
                r6bVar.k(true);
                return;
            case 28:
                sfb sfbVar = (sfb) this.c;
                mpa mpaVar = ((nsa) this.b).c0;
                if (mpaVar != null) {
                    int i9 = sfbVar.a;
                    mpaVar.b.f(i9, mpaVar.d.i(i9));
                    return;
                }
                return;
            default:
                m41.b0(((xqa) this.b).f.y1).Q(2131623990, 36, fi6.a0(null, null, 2131742293, ((TLRPC.Chat) this.c).title)).k(true);
                return;
        }
    }

    public ty9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
