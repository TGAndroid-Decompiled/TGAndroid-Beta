package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class h0b implements wf2 {
    public final int a;
    public final z6c b;
    public final j0b c;

    public h0b(j0b j0bVar, int i, z6c z6cVar) {
        this.c = j0bVar;
        this.a = i;
        this.b = z6cVar;
    }

    public static TLRPC.TL_message a(TLRPC.Message message) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = message.id;
        tL_message.from_id = message.from_id;
        tL_message.from_boosts_applied = message.from_boosts_applied;
        tL_message.peer_id = message.peer_id;
        tL_message.saved_peer_id = message.saved_peer_id;
        tL_message.date = message.date;
        tL_message.expire_date = message.expire_date;
        tL_message.action = message.action;
        tL_message.message = message.message;
        tL_message.flags = message.flags;
        tL_message.flags2 = message.flags2;
        tL_message.mentioned = message.mentioned;
        tL_message.media_unread = message.media_unread;
        tL_message.out = message.out;
        tL_message.unread = message.unread;
        tL_message.entities = message.entities;
        tL_message.via_bot_name = message.via_bot_name;
        tL_message.reply_markup = message.reply_markup;
        tL_message.views = message.views;
        tL_message.forwards = message.forwards;
        tL_message.replies = message.replies;
        tL_message.edit_date = message.edit_date;
        tL_message.silent = message.silent;
        tL_message.post = message.post;
        tL_message.from_scheduled = message.from_scheduled;
        tL_message.legacy = message.legacy;
        tL_message.edit_hide = message.edit_hide;
        tL_message.pinned = message.pinned;
        tL_message.fwd_from = message.fwd_from;
        tL_message.via_bot_id = message.via_bot_id;
        tL_message.via_business_bot_id = message.via_business_bot_id;
        tL_message.reply_to = message.reply_to;
        tL_message.post_author = message.post_author;
        tL_message.grouped_id = message.grouped_id;
        tL_message.reactions = message.reactions;
        tL_message.restriction_reason = message.restriction_reason;
        tL_message.ttl_period = message.ttl_period;
        tL_message.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
        tL_message.effect = message.effect;
        tL_message.noforwards = message.noforwards;
        tL_message.invert_media = message.invert_media;
        tL_message.offline = message.offline;
        tL_message.factcheck = message.factcheck;
        tL_message.send_state = message.send_state;
        tL_message.fwd_msg_id = message.fwd_msg_id;
        tL_message.params = message.params;
        tL_message.random_id = message.random_id;
        tL_message.local_id = message.local_id;
        tL_message.dialog_id = message.dialog_id;
        tL_message.ttl = message.ttl;
        tL_message.destroyTime = message.destroyTime;
        tL_message.destroyTimeMillis = message.destroyTimeMillis;
        tL_message.layer = message.layer;
        tL_message.seq_in = message.seq_in;
        tL_message.seq_out = message.seq_out;
        tL_message.with_my_score = message.with_my_score;
        tL_message.replyMessage = message.replyMessage;
        tL_message.reqId = message.reqId;
        tL_message.realId = message.realId;
        tL_message.stickerVerified = message.stickerVerified;
        tL_message.isThreadMessage = message.isThreadMessage;
        tL_message.voiceTranscription = message.voiceTranscription;
        tL_message.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        tL_message.voiceTranscriptionRated = message.voiceTranscriptionRated;
        tL_message.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        tL_message.voiceTranscriptionForce = message.voiceTranscriptionForce;
        tL_message.voiceTranscriptionId = message.voiceTranscriptionId;
        tL_message.premiumEffectWasPlayed = message.premiumEffectWasPlayed;
        tL_message.originalLanguage = message.originalLanguage;
        tL_message.translatedToLanguage = message.translatedToLanguage;
        tL_message.translatedText = message.translatedText;
        tL_message.replyStory = message.replyStory;
        tL_message.quick_reply_shortcut = message.quick_reply_shortcut;
        return tL_message;
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
        epa.B(this.a).v0(dg2Var.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.k1;
            qh7 messageObject = dg2Var.getMessageObject();
            ro roVar = xy8.K1;
            if (eVar != null && eVar.getParentActivity() != null) {
                eVar.showDialog(new xy8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
            }
        }
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        TLRPC.Document document;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        a1b a1bVar = this.c.s;
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.MessageMedia q1 = qh7.q1(messageObject);
        if (messageMedia != null && messageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            z6c z6cVar = this.b;
            int i4 = this.a;
            int i5 = 0;
            if (geoPoint != null) {
                if (cn.L1(a1bVar.k1)) {
                    bq6 bq6Var = new bq6(3);
                    bq6Var.setResourceProvider(z6cVar);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = cq7.w1(i4).C1(a1bVar.c1);
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = messageMedia.geo;
                    String str = messageMedia.address;
                    if (str == null) {
                        if (pollAnswer != null && (tL_textWithEntities = pollAnswer.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    tL_messageMediaGeo.address = str;
                    tL_message.media = tL_messageMediaGeo;
                    bq6Var.Y0 = false;
                    bq6Var.O0(new qh7(yuc.w0, tL_message, false, false));
                    a1bVar.k1.presentFragment(bq6Var);
                }
            } else if (qh7.X2(messageMedia.document)) {
                n13.e().m(a1bVar.k1.getParentActivity());
                n13.e().l(new c0b(this, tL_messageMediaPoll, pollAnswer, dg2Var));
                n13 e = n13.e();
                TLRPC.Document document4 = messageMedia.document;
                if (qh7.R2(document4)) {
                    i5 = 2;
                }
                e.j(document4, null, "", null, null, i5, false, dg2Var.getMessageObject(), this.b, 200);
            } else {
                TLRPC.Message message2 = messageObject.k;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || qh7.W4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message a = a(message2);
                    a.media = messageMedia3;
                    arrayList2.add(new qh7(i4, a, false, true));
                    arrayList.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || qh7.W4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList2.size();
                    }
                    TLRPC.TL_message a2 = a(message2);
                    a2.media = messageMedia2;
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    a2.message = pollResults2.solution;
                    a2.entities = pollResults2.solution_entities;
                    arrayList2.add(new qh7(i4, a2, false, true));
                    arrayList.add(-3);
                }
                int i6 = i4;
                qcc.b(tL_messageMediaPoll.poll, yuc.h(i4).e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList3 = poll.shuffled_answers;
                if (arrayList3 == null) {
                    arrayList3 = poll.answers;
                }
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList3.get(i7);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || qh7.W4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i2 = arrayList2.size();
                        }
                        TLRPC.TL_message a3 = a(message2);
                        a3.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        a3.message = tL_textWithEntities2.text;
                        a3.entities = tL_textWithEntities2.entities;
                        i3 = i6;
                        message = message2;
                        arrayList2.add(new qh7(i3, a3, false, true));
                        arrayList.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    } else {
                        int i8 = i6;
                        message = message2;
                        i3 = i8;
                    }
                    i7++;
                    message2 = message;
                    i6 = i3;
                }
                if (i2 > -1 && !arrayList2.isEmpty()) {
                    messageObject.s0 = arrayList;
                    PhotoViewer.r0().U1(null, a1bVar.k1, z6cVar);
                    PhotoViewer.r0().o1(arrayList2, i2, a1bVar.c1, 0L, 0L, new g0b(this));
                }
            }
        }
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
