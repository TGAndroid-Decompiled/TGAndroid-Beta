package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class dla implements ac2 {
    public final int a;
    public final wue b;
    public final ela c;

    public dla(ela elaVar, int i, wue wueVar) {
        this.c = elaVar;
        this.a = i;
        this.b = wueVar;
    }

    public static thc a(fac facVar) {
        ?? facVar2 = new fac();
        facVar2.id = facVar.id;
        facVar2.from_id = facVar.from_id;
        facVar2.from_boosts_applied = facVar.from_boosts_applied;
        facVar2.peer_id = facVar.peer_id;
        facVar2.saved_peer_id = facVar.saved_peer_id;
        facVar2.date = facVar.date;
        facVar2.expire_date = facVar.expire_date;
        facVar2.action = facVar.action;
        facVar2.message = facVar.message;
        facVar2.flags = facVar.flags;
        facVar2.flags2 = facVar.flags2;
        facVar2.mentioned = facVar.mentioned;
        facVar2.media_unread = facVar.media_unread;
        facVar2.out = facVar.out;
        facVar2.unread = facVar.unread;
        facVar2.entities = facVar.entities;
        facVar2.via_bot_name = facVar.via_bot_name;
        facVar2.reply_markup = facVar.reply_markup;
        facVar2.views = facVar.views;
        facVar2.forwards = facVar.forwards;
        facVar2.replies = facVar.replies;
        facVar2.edit_date = facVar.edit_date;
        facVar2.silent = facVar.silent;
        facVar2.post = facVar.post;
        facVar2.from_scheduled = facVar.from_scheduled;
        facVar2.legacy = facVar.legacy;
        facVar2.edit_hide = facVar.edit_hide;
        facVar2.pinned = facVar.pinned;
        facVar2.fwd_from = facVar.fwd_from;
        facVar2.via_bot_id = facVar.via_bot_id;
        facVar2.via_business_bot_id = facVar.via_business_bot_id;
        facVar2.reply_to = facVar.reply_to;
        facVar2.post_author = facVar.post_author;
        facVar2.grouped_id = facVar.grouped_id;
        facVar2.reactions = facVar.reactions;
        facVar2.restriction_reason = facVar.restriction_reason;
        facVar2.ttl_period = facVar.ttl_period;
        facVar2.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
        facVar2.effect = facVar.effect;
        facVar2.noforwards = facVar.noforwards;
        facVar2.invert_media = facVar.invert_media;
        facVar2.offline = facVar.offline;
        facVar2.factcheck = facVar.factcheck;
        facVar2.send_state = facVar.send_state;
        facVar2.fwd_msg_id = facVar.fwd_msg_id;
        facVar2.params = facVar.params;
        facVar2.random_id = facVar.random_id;
        facVar2.local_id = facVar.local_id;
        facVar2.dialog_id = facVar.dialog_id;
        facVar2.ttl = facVar.ttl;
        facVar2.destroyTime = facVar.destroyTime;
        facVar2.destroyTimeMillis = facVar.destroyTimeMillis;
        facVar2.layer = facVar.layer;
        facVar2.seq_in = facVar.seq_in;
        facVar2.seq_out = facVar.seq_out;
        facVar2.with_my_score = facVar.with_my_score;
        facVar2.replyMessage = facVar.replyMessage;
        facVar2.reqId = facVar.reqId;
        facVar2.realId = facVar.realId;
        facVar2.stickerVerified = facVar.stickerVerified;
        facVar2.isThreadMessage = facVar.isThreadMessage;
        facVar2.voiceTranscription = facVar.voiceTranscription;
        facVar2.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
        facVar2.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
        facVar2.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
        facVar2.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
        facVar2.voiceTranscriptionId = facVar.voiceTranscriptionId;
        facVar2.premiumEffectWasPlayed = facVar.premiumEffectWasPlayed;
        facVar2.originalLanguage = facVar.originalLanguage;
        facVar2.translatedToLanguage = facVar.translatedToLanguage;
        facVar2.translatedText = facVar.translatedText;
        facVar2.replyStory = facVar.replyStory;
        facVar2.quick_reply_shortcut = facVar.quick_reply_shortcut;
        return facVar2;
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
        int i2;
        TLRPC.Document document;
        apc apcVar;
        mfc mfcVar2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tla tlaVar = this.c.s;
        z77 messageObject = hc2Var.getMessageObject();
        mfc r1 = z77.r1(messageObject);
        if (mfcVar != null && messageObject != null && (r1 instanceof hgc)) {
            hgc hgcVar = (hgc) r1;
            lyb lybVar = mfcVar.geo;
            wue wueVar = this.b;
            int i3 = -1;
            int i4 = this.a;
            int i5 = 0;
            if (lybVar != null) {
                if (pm.L1(tlaVar.k1)) {
                    bw8 bw8Var = new bw8(3, (byte) 1);
                    bw8Var.setResourceProvider(wueVar);
                    fac facVar = new fac();
                    facVar.local_id = -1;
                    facVar.peer_id = gg7.w1(i4).C1(tlaVar.c1);
                    mfc mfcVar3 = new mfc();
                    mfcVar3.geo = mfcVar.geo;
                    String str = mfcVar.address;
                    if (str == null) {
                        if (tocVar != null && (tL_textWithEntities = tocVar.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    mfcVar3.address = str;
                    facVar.media = mfcVar3;
                    bw8Var.Y0 = false;
                    bw8Var.O0(new z77(zhf.w0, facVar, false, false));
                    tlaVar.k1.presentFragment(bw8Var);
                }
            } else if (z77.Z2(mfcVar.document)) {
                zw2.e().m(tlaVar.k1.getParentActivity());
                zw2.e().l(new bla(this, hgcVar, tocVar, hc2Var));
                zw2 e = zw2.e();
                TLRPC.Document document4 = mfcVar.document;
                if (z77.T2(document4)) {
                    i5 = 2;
                }
                e.j(document4, null, "", null, null, i5, false, hc2Var.getMessageObject(), this.b, 200);
            } else {
                fac facVar2 = messageObject.k;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                mfc mfcVar4 = hgcVar.attached_media;
                if (mfcVar4 != null && mfcVar4.geo == null && ((document3 = mfcVar4.document) == null || z77.Y4(document3))) {
                    if (mfcVar4 == mfcVar) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = -1;
                    }
                    thc a = a(facVar2);
                    a.media = mfcVar4;
                    arrayList2.add(new ps0(i4, (fac) a, false, true, (byte) 6));
                    arrayList.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (apcVar = hgcVar.results) != null && (mfcVar2 = apcVar.solution_media) != null && mfcVar2.geo == null && ((document2 = mfcVar2.document) == null || z77.Y4(document2))) {
                    if (mfcVar2 == mfcVar) {
                        i2 = arrayList2.size();
                    }
                    thc a2 = a(facVar2);
                    a2.media = mfcVar2;
                    apc apcVar2 = hgcVar.results;
                    a2.message = apcVar2.solution;
                    a2.entities = apcVar2.solution_entities;
                    arrayList2.add(new ps0(i4, (fac) a2, false, true, (byte) 7));
                    arrayList.add(-3);
                }
                d0f.b(hgcVar.poll, zhf.h(i4).e());
                soc socVar = hgcVar.poll;
                ArrayList<toc> arrayList3 = socVar.shuffled_answers;
                if (arrayList3 == null) {
                    arrayList3 = socVar.answers;
                }
                int i6 = i2;
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    toc tocVar2 = arrayList3.get(i7);
                    mfc mfcVar5 = tocVar2.media;
                    if (mfcVar5 != null && mfcVar5.geo == null && ((document = mfcVar5.document) == null || z77.Y4(document))) {
                        if (tocVar2.unshuffled_index == i) {
                            i6 = arrayList2.size();
                        }
                        int i8 = i6;
                        thc a3 = a(facVar2);
                        a3.media = mfcVar5;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tocVar2.text;
                        a3.message = tL_textWithEntities2.text;
                        a3.entities = tL_textWithEntities2.entities;
                        arrayList2.add(new ps0(i4, (fac) a3, false, true, (byte) 8));
                        arrayList.add(Integer.valueOf(tocVar2.unshuffled_index));
                        i6 = i8;
                    }
                    i7++;
                    i3 = -1;
                }
                if (i6 > i3 && !arrayList2.isEmpty()) {
                    messageObject.s0 = arrayList;
                    PhotoViewer.q0().U1(null, tlaVar.k1, wueVar);
                    PhotoViewer.q0().o1(arrayList2, i6, tlaVar.c1, 0L, 0L, new cla(this));
                }
            }
        }
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
        hba.B(this.a).v0(hc2Var.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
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
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.k1;
            z77 messageObject = hc2Var.getMessageObject();
            eo eoVar = do8.K1;
            if (eVar != null && eVar.getParentActivity() != null) {
                eVar.showDialog(new do8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
            }
        }
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
