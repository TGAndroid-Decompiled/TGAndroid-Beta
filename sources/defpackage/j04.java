package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j04 implements wy2 {
    public final y04 a;

    public j04(y04 y04Var) {
        this.a = y04Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        if (njc.h(njc.t0).p() && pa7.I2(document)) {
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
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            y04 y04Var = this.a;
            new m41((FrameLayout) y04Var.b, y04Var.H0).i(kh6.M0(2131751142, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final wz5 I(ViewGroup viewGroup) {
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
        if (!njc.h(njc.t0).p() || !pa7.I2(document) || (f = njc.h(njc.t0).f()) == null) {
            return null;
        }
        Long i = bkc.i(f);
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
        if (eVar instanceof kw1) {
            return ((kw1) eVar).W7();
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
        if ((eVar instanceof kw1) && ((kw1) eVar).N4()) {
            if (!njc.h(njc.t0).p()) {
                if (((kw1) eVar).i() != null && bkc.D(((kw1) eVar).i())) {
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
        TLRPC.User f = njc.h(njc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        y04 y04Var = this.a;
        xi7.s1(y04Var.a).w5(emojiStatus, null);
        i04 i04Var = new i04(this, obj, (byte) 0);
        if (document == null) {
            w31 w31Var = new w31(y04Var.getContext(), y04Var.H0);
            w31Var.b.setText(kh6.M0(2131745953, null));
            w31Var.a.setImageResource(2131232372);
            c41 c41Var = new c41(y04Var.H0, y04Var.getContext(), true);
            c41Var.b = i04Var;
            w31Var.setButton(c41Var);
            e41.f((FrameLayout) y04Var.b, w31Var, 1500).j();
            return;
        }
        new m41((FrameLayout) y04Var.b, y04Var.H0).r(document, kh6.M0(2131745209, null), kh6.M0(2131743473, null), i04Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final pa7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        y04 y04Var = this.a;
        e eVar = y04Var.i1;
        if (eVar instanceof kw1) {
            ((kw1) eVar).yb(document);
        }
        y04Var.B0();
        y04Var.dismiss();
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void J(jfa jfaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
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
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
