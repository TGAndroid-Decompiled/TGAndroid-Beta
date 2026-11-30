package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mhb implements yw2 {
    public final qhb a;

    public mhb(qhb qhbVar) {
        this.a = qhbVar;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return pdc.h(pdc.t0).p();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        ohb ohbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(y57.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf) && (ohbVar = this.a.c) != null) {
            e31.b0(ohbVar.getParentFragment()).i(sc6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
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
        if (this.a.F || !pdc.h(pdc.t0).p() || (f = pdc.h(pdc.t0).f()) == null) {
            return null;
        }
        Long i = cec.i(f);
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
        ohb ohbVar = this.a.c;
        if (ohbVar != null) {
            e parentFragment = ohbVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                return ((cv1) parentFragment).W7();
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
        ohb ohbVar = this.a.c;
        if (ohbVar != null) {
            e parentFragment = ohbVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                cv1 cv1Var = (cv1) parentFragment;
                if (cv1Var.M4()) {
                    if (!pdc.h(pdc.t0).p()) {
                        if (cv1Var.h() != null && cec.D(cv1Var.h())) {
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
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        qhb qhbVar = this.a;
        kqb kqbVar = qhbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = pdc.h(pdc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ce7.s1(qhbVar.a).v5(emojiStatus, null);
        pbb pbbVar = new pbb(this, obj, (byte) 6);
        ohb ohbVar = qhbVar.c;
        if (ohbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = ohbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                o21 o21Var = new o21(qhbVar.getContext(), kqbVar);
                o21Var.b.setText(sc6.M0(2131746006, null));
                o21Var.a.setImageResource(2131232370);
                u21 u21Var = new u21(kqbVar, qhbVar.getContext(), true);
                u21Var.b = pbbVar;
                o21Var.setButton(u21Var);
                w21.g(parentFragment, o21Var, 1500).j();
                return;
            }
            e31.b0(parentFragment).r(document, sc6.M0(2131745265, null), sc6.M0(2131743532, null), pbbVar).j();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final y57 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        qhb qhbVar = this.a;
        ohb ohbVar = qhbVar.c;
        if (ohbVar != null) {
            e parentFragment = ohbVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                ((cv1) parentFragment).xb(document);
                qhbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void K(w9a w9aVar) {
    }

    @Override
    public final void R(String str) {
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
    public final void w(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
