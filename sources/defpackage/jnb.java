package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jnb implements wy2 {
    public final nnb a;

    public jnb(nnb nnbVar) {
        this.a = nnbVar;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return njc.h(njc.t0).p();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        lnb lnbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pa7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf) && (lnbVar = this.a.c) != null) {
            m41.b0(lnbVar.getParentFragment()).i(kh6.M0(2131751142, null)).j();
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
        if (this.a.F || !njc.h(njc.t0).p() || (f = njc.h(njc.t0).f()) == null) {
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
        lnb lnbVar = this.a.c;
        if (lnbVar != null) {
            e parentFragment = lnbVar.getParentFragment();
            if (parentFragment instanceof kw1) {
                return ((kw1) parentFragment).W7();
            }
            return false;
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
        lnb lnbVar = this.a.c;
        if (lnbVar != null) {
            e parentFragment = lnbVar.getParentFragment();
            if (parentFragment instanceof kw1) {
                kw1 kw1Var = (kw1) parentFragment;
                if (kw1Var.N4()) {
                    if (!njc.h(njc.t0).p()) {
                        if (kw1Var.i() != null && bkc.D(kw1Var.i())) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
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
        e parentFragment;
        nnb nnbVar = this.a;
        iwb iwbVar = nnbVar.b;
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
        xi7.s1(nnbVar.a).w5(emojiStatus, null);
        xdb xdbVar = new xdb(this, obj, (byte) 29);
        lnb lnbVar = nnbVar.c;
        if (lnbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = lnbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                w31 w31Var = new w31(nnbVar.getContext(), iwbVar);
                w31Var.b.setText(kh6.M0(2131745953, null));
                w31Var.a.setImageResource(2131232372);
                c41 c41Var = new c41(iwbVar, nnbVar.getContext(), true);
                c41Var.b = xdbVar;
                w31Var.setButton(c41Var);
                e41.g(parentFragment, w31Var, 1500).j();
                return;
            }
            m41.b0(parentFragment).r(document, kh6.M0(2131745209, null), kh6.M0(2131743473, null), xdbVar).j();
        }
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
        nnb nnbVar = this.a;
        lnb lnbVar = nnbVar.c;
        if (lnbVar != null) {
            e parentFragment = lnbVar.getParentFragment();
            if (parentFragment instanceof kw1) {
                ((kw1) parentFragment).yb(document);
                nnbVar.c.setFieldText("");
            }
        }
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
