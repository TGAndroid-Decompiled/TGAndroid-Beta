package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nmb implements ry2 {
    public final rmb a;

    public nmb(rmb rmbVar) {
        this.a = rmbVar;
    }

    @Override
    public final boolean A(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return uic.h(uic.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        pmb pmbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(k97.U(document));
        valueOf.setSpan(new um(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ul.g(valueOf) && (pmbVar = this.a.c) != null) {
            h41.b0(pmbVar.getParentFragment()).i(fg6.M0(2131751142, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final sy5 I(ViewGroup viewGroup) {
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
        if (this.a.F || !uic.h(uic.t0).p() || (f = uic.h(uic.t0).f()) == null) {
            return null;
        }
        Long i = ijc.i(f);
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
        pmb pmbVar = this.a.c;
        if (pmbVar != null) {
            e parentFragment = pmbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                return ((gw1) parentFragment).W7();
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
        pmb pmbVar = this.a.c;
        if (pmbVar != null) {
            e parentFragment = pmbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                gw1 gw1Var = (gw1) parentFragment;
                if (gw1Var.N4()) {
                    if (!uic.h(uic.t0).p()) {
                        if (gw1Var.i() != null && ijc.D(gw1Var.i())) {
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
        rmb rmbVar = this.a;
        nvb nvbVar = rmbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = uic.h(uic.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        qh7.s1(rmbVar.a).w5(emojiStatus, null);
        geb gebVar = new geb(this, obj, (byte) 19);
        pmb pmbVar = rmbVar.c;
        if (pmbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = pmbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                r31 r31Var = new r31(rmbVar.getContext(), nvbVar);
                r31Var.b.setText(fg6.M0(2131745962, null));
                r31Var.a.setImageResource(2131232370);
                x31 x31Var = new x31(nvbVar, rmbVar.getContext(), true);
                x31Var.b = gebVar;
                r31Var.setButton(x31Var);
                z31.g(parentFragment, r31Var, 1500).j();
                return;
            }
            h41.b0(parentFragment).r(document, fg6.M0(2131745218, null), fg6.M0(2131743482, null), gebVar).j();
        }
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final k97 w() {
        return null;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(TLRPC.Document document) {
        rmb rmbVar = this.a;
        pmb pmbVar = rmbVar.c;
        if (pmbVar != null) {
            e parentFragment = pmbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).yb(document);
                rmbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void B(TLRPC.Document document) {
    }

    @Override
    public final void J(oea oeaVar) {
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
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
