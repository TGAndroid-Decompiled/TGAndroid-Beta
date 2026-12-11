package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fnb implements ty2 {
    public final jnb a;

    public fnb(jnb jnbVar) {
        this.a = jnbVar;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return djc.h(djc.t0).p();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        hnb hnbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ca7.U(document));
        valueOf.setSpan(new an(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (am.g(valueOf) && (hnbVar = this.a.c) != null) {
            m41.b0(hnbVar.getParentFragment()).i(jh6.M0(2131751143, null)).j();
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
        if (this.a.F || !djc.h(djc.t0).p() || (f = djc.h(djc.t0).f()) == null) {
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
        hnb hnbVar = this.a.c;
        if (hnbVar != null) {
            e parentFragment = hnbVar.getParentFragment();
            if (parentFragment instanceof hw1) {
                return ((hw1) parentFragment).X7();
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
        hnb hnbVar = this.a.c;
        if (hnbVar != null) {
            e parentFragment = hnbVar.getParentFragment();
            if (parentFragment instanceof hw1) {
                hw1 hw1Var = (hw1) parentFragment;
                if (hw1Var.O4()) {
                    if (!djc.h(djc.t0).p()) {
                        if (hw1Var.i() != null && rjc.D(hw1Var.i())) {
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
        jnb jnbVar = this.a;
        ewb ewbVar = jnbVar.b;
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
        li7.s1(jnbVar.a).w5(emojiStatus, null);
        sdb sdbVar = new sdb(this, obj, (byte) 29);
        hnb hnbVar = jnbVar.c;
        if (hnbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = hnbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                w31 w31Var = new w31(jnbVar.getContext(), ewbVar);
                w31Var.b.setText(jh6.M0(2131745945, null));
                w31Var.a.setImageResource(2131232372);
                c41 c41Var = new c41(ewbVar, jnbVar.getContext(), true);
                c41Var.b = sdbVar;
                w31Var.setButton(c41Var);
                e41.g(parentFragment, w31Var, 1500).j();
                return;
            }
            m41.b0(parentFragment).r(document, jh6.M0(2131745195, null), jh6.M0(2131743459, null), sdbVar).j();
        }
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
        jnb jnbVar = this.a;
        hnb hnbVar = jnbVar.c;
        if (hnbVar != null) {
            e parentFragment = hnbVar.getParentFragment();
            if (parentFragment instanceof hw1) {
                ((hw1) parentFragment).zb(document);
                jnbVar.c.setFieldText("");
            }
        }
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
