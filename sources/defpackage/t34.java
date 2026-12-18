package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t34 implements l03 {
    public final h44 a;

    public t34(h44 h44Var) {
        this.a = h44Var;
    }

    @Override
    public final ug7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
        h44 h44Var = this.a;
        e eVar = h44Var.l1;
        if (eVar instanceof zw1) {
            ((zw1) eVar).Cb(document);
        }
        h44Var.B0();
        h44Var.dismiss();
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        if (ztc.h(ztc.w0).p() && ug7.M2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final void J(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ug7.U(document));
        valueOf.setSpan(new cn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cm.g(valueOf)) {
            h44 h44Var = this.a;
            new d51((FrameLayout) h44Var.b, h44Var.K0).i(on6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean W(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!ztc.h(ztc.w0).p() || !ug7.M2(document) || (f = ztc.h(ztc.w0).f()) == null) {
            return null;
        }
        Long i = muc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean X() {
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
    public final boolean d() {
        e eVar = this.a.l1;
        if (eVar instanceof zw1) {
            return ((zw1) eVar).a8();
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        e eVar = this.a.l1;
        if ((eVar instanceof zw1) && ((zw1) eVar).T4()) {
            if (!ztc.h(ztc.w0).p()) {
                if (((zw1) eVar).j() != null && muc.D(((zw1) eVar).j())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ztc.h(ztc.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        h44 h44Var = this.a;
        ep7.s1(h44Var.a).w5(emojiStatus, null);
        s34 s34Var = new s34(this, obj, (byte) 0);
        if (document == null) {
            o41 o41Var = new o41(h44Var.getContext(), h44Var.K0);
            o41Var.b.setText(on6.M0(2131745893, null));
            o41Var.a.setImageResource(2131232376);
            u41 u41Var = new u41(h44Var.K0, h44Var.getContext(), true);
            u41Var.b = s34Var;
            o41Var.setButton(u41Var);
            w41.f((FrameLayout) h44Var.b, o41Var, 1500).j();
            return;
        }
        new d51((FrameLayout) h44Var.b, h44Var.K0).r(document, on6.M0(2131745143, null), on6.M0(2131743407, null), s34Var).j();
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void O(goa goaVar) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
