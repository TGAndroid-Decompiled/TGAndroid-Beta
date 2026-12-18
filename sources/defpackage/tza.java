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
public final class tza implements ve2 {
    public final int a;
    public final f6c b;
    public final vza c;

    public tza(vza vzaVar, int i, f6c f6cVar) {
        this.c = vzaVar;
        this.a = i;
        this.b = f6cVar;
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
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        noa.B(this.a).v0(bf2Var.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b2(int i) {
        return false;
    }

    @Override
    public final boolean c0() {
        return true;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        TLRPC.Document document;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        m0b m0bVar = this.c.s;
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ug7.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            f6c f6cVar = this.b;
            int i4 = this.a;
            int i5 = 0;
            if (geoPoint != null) {
                if (cm.K1(m0bVar.i1)) {
                    vo6 vo6Var = new vo6(3);
                    vo6Var.setResourceProvider(f6cVar);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = ep7.s1(i4).y1(m0bVar.a1);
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
                    vo6Var.Y0 = false;
                    vo6Var.O0(new ug7(ztc.w0, tL_message, false, false));
                    m0bVar.i1.presentFragment(vo6Var);
                }
            } else if (ug7.S2(messageMedia.document)) {
                n03.e().m(m0bVar.i1.getParentActivity());
                n03.e().l(new oza(this, tL_messageMediaPoll, pollAnswer, bf2Var));
                n03 e = n03.e();
                TLRPC.Document document4 = messageMedia.document;
                if (ug7.M2(document4)) {
                    i5 = 2;
                }
                e.j(document4, null, "", null, null, i5, false, bf2Var.getMessageObject(), this.b, 200);
            } else {
                TLRPC.Message message2 = messageObject.k;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ug7.P4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message a = a(message2);
                    a.media = messageMedia3;
                    arrayList2.add(new ug7(i4, a, false, true));
                    arrayList.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ug7.P4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList2.size();
                    }
                    TLRPC.TL_message a2 = a(message2);
                    a2.media = messageMedia2;
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    a2.message = pollResults2.solution;
                    a2.entities = pollResults2.solution_entities;
                    arrayList2.add(new ug7(i4, a2, false, true));
                    arrayList.add(-3);
                }
                int i6 = i4;
                vbc.b(tL_messageMediaPoll.poll, ztc.h(i4).e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList3 = poll.shuffled_answers;
                if (arrayList3 == null) {
                    arrayList3 = poll.answers;
                }
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList3.get(i7);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ug7.P4(document))) {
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
                        arrayList2.add(new ug7(i3, a3, false, true));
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
                    PhotoViewer.q0().T1(null, m0bVar.i1, f6cVar);
                    PhotoViewer.q0().n1(arrayList2, i2, m0bVar.a1, 0L, 0L, new sza(this));
                }
            }
        }
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.i1;
            ug7 messageObject = bf2Var.getMessageObject();
            qn qnVar = jy8.K1;
            if (eVar != null && eVar.getParentActivity() != null) {
                eVar.showDialog(new jy8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
            }
        }
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
