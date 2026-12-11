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
public final class lqa implements nd2 {
    public final int a;
    public final ewb b;
    public final nqa c;

    public lqa(nqa nqaVar, int i, ewb ewbVar) {
        this.c = nqaVar;
        this.a = i;
        this.b = ewbVar;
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
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
        ifa.B(this.a).v0(td2Var.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        TLRPC.Document document;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        era eraVar = this.c.s;
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ca7.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            ewb ewbVar = this.b;
            int i4 = this.a;
            int i5 = 0;
            if (geoPoint != null) {
                if (am.K1(eraVar.y1)) {
                    pi6 pi6Var = new pi6(3);
                    pi6Var.setResourceProvider(ewbVar);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = li7.s1(i4).y1(eraVar.m1);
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
                    pi6Var.V0 = false;
                    pi6Var.H0(new ca7(djc.t0, tL_message, false, false));
                    eraVar.y1.presentFragment(pi6Var);
                }
            } else if (ca7.O2(messageMedia.document)) {
                vy2.e().m(eraVar.y1.getParentActivity());
                vy2.e().l(new gqa(this, tL_messageMediaPoll, pollAnswer, td2Var));
                vy2 e = vy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (ca7.I2(document4)) {
                    i5 = 2;
                }
                e.j(document4, null, "", null, null, i5, false, td2Var.getMessageObject(), this.b, 200);
            } else {
                TLRPC.Message message2 = messageObject.k;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ca7.K4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message a = a(message2);
                    a.media = messageMedia3;
                    arrayList2.add(new ca7(i4, a, false, true));
                    arrayList.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ca7.K4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList2.size();
                    }
                    TLRPC.TL_message a2 = a(message2);
                    a2.media = messageMedia2;
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    a2.message = pollResults2.solution;
                    a2.entities = pollResults2.solution_entities;
                    arrayList2.add(new ca7(i4, a2, false, true));
                    arrayList.add(-3);
                }
                int i6 = i4;
                j1c.b(tL_messageMediaPoll.poll, djc.h(i4).e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList3 = poll.shuffled_answers;
                if (arrayList3 == null) {
                    arrayList3 = poll.answers;
                }
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList3.get(i7);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ca7.K4(document))) {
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
                        arrayList2.add(new ca7(i3, a3, false, true));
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
                    PhotoViewer.r0().T1(null, eraVar.y1, ewbVar);
                    PhotoViewer.r0().n1(arrayList2, i2, eraVar.m1, 0L, 0L, new kqa(this));
                }
            }
        }
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final void u1(td2 td2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.y1;
            ca7 messageObject = td2Var.getMessageObject();
            on onVar = mq8.H1;
            if (eVar != null && eVar.getParentActivity() != null) {
                eVar.showDialog(new mq8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
            }
        }
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
