package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dpb implements gz2 {
    public final hpb a;

    public dpb(hpb hpbVar) {
        this.a = hpbVar;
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
        return ilc.h(ilc.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void E(TLRPC.Document document) {
        fpb fpbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(db7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf) && (fpbVar = this.a.c) != null) {
            m41.b0(fpbVar.getParentFragment()).i(ki6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final v06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (this.a.F || !ilc.h(ilc.t0).p() || (f = ilc.h(ilc.t0).f()) == null) {
            return null;
        }
        Long i = wlc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean T() {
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
        fpb fpbVar = this.a.c;
        if (fpbVar != null) {
            e parentFragment = fpbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                return ((gw1) parentFragment).T7();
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        fpb fpbVar = this.a.c;
        if (fpbVar != null) {
            e parentFragment = fpbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                gw1 gw1Var = (gw1) parentFragment;
                if (gw1Var.M4()) {
                    if (!ilc.h(ilc.t0).p()) {
                        if (gw1Var.h() != null && wlc.D(gw1Var.h())) {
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
    public final boolean o() {
        return false;
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        hpb hpbVar = this.a;
        cyb cybVar = hpbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ilc.h(ilc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        oj7.s1(hpbVar.a).w5(emojiStatus, null);
        cpb cpbVar = new cpb(this, obj, (byte) 0);
        fpb fpbVar = hpbVar.c;
        if (fpbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = fpbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                w31 w31Var = new w31(hpbVar.getContext(), cybVar);
                w31Var.b.setText(ki6.M0(2131745929, null));
                w31Var.a.setImageResource(2131232372);
                c41 c41Var = new c41(cybVar, hpbVar.getContext(), true);
                c41Var.b = cpbVar;
                w31Var.setButton(c41Var);
                e41.g(parentFragment, w31Var, 1500).j();
                return;
            }
            m41.b0(parentFragment).r(document, ki6.M0(2131745179, null), ki6.M0(2131743443, null), cpbVar).j();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final db7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        hpb hpbVar = this.a;
        fpb fpbVar = hpbVar.c;
        if (fpbVar != null) {
            e parentFragment = fpbVar.getParentFragment();
            if (parentFragment instanceof gw1) {
                ((gw1) parentFragment).vb(document);
                hpbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void J(mga mgaVar) {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void R(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
