package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h04 implements ty2 {
    public final w04 a;

    public h04(w04 w04Var) {
        this.a = w04Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        if (djc.h(djc.t0).p() && ca7.I2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ca7.U(document));
        valueOf.setSpan(new an(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (am.g(valueOf)) {
            w04 w04Var = this.a;
            new m41((FrameLayout) w04Var.b, w04Var.H0).i(jh6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!djc.h(djc.t0).p() || !ca7.I2(document) || (f = djc.h(djc.t0).f()) == null) {
            return null;
        }
        Long i = rjc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        e eVar = this.a.i1;
        if (eVar instanceof hw1) {
            return ((hw1) eVar).X7();
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(int i) {
        e eVar = this.a.i1;
        if ((eVar instanceof hw1) && ((hw1) eVar).O4()) {
            if (!djc.h(djc.t0).p()) {
                if (((hw1) eVar).i() != null && rjc.D(((hw1) eVar).i())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = djc.h(djc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        w04 w04Var = this.a;
        li7.s1(w04Var.a).w5(emojiStatus, null);
        g04 g04Var = new g04(this, obj, (byte) 0);
        if (document == null) {
            w31 w31Var = new w31(w04Var.getContext(), w04Var.H0);
            w31Var.b.setText(jh6.M0(2131745945, null));
            w31Var.a.setImageResource(2131232372);
            c41 c41Var = new c41(w04Var.H0, w04Var.getContext(), true);
            c41Var.b = g04Var;
            w31Var.setButton(c41Var);
            e41.f((FrameLayout) w04Var.b, w31Var, 1500).j();
            return;
        }
        new m41((FrameLayout) w04Var.b, w04Var.H0).r(document, jh6.M0(2131745195, null), jh6.M0(2131743459, null), g04Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final ca7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        w04 w04Var = this.a;
        e eVar = w04Var.i1;
        if (eVar instanceof hw1) {
            ((hw1) eVar).zb(document);
        }
        w04Var.B0();
        w04Var.dismiss();
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void J(bfa bfaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
