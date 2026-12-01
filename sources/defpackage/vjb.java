package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vjb implements tx2 {
    public final zjb a;

    public vjb(zjb zjbVar) {
        this.a = zjbVar;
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
        return yfc.h(yfc.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void F(TLRPC.Document document) {
        xjb xjbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf) && (xjbVar = this.a.c) != null) {
            p31.b0(xjbVar.getParentFragment()).i(ue6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final hx5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !yfc.h(yfc.t0).p() || (f = yfc.h(yfc.t0).f()) == null) {
            return null;
        }
        Long i = lgc.i(f);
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
        xjb xjbVar = this.a.c;
        if (xjbVar != null) {
            e parentFragment = xjbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                return ((ov1) parentFragment).V7();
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
        xjb xjbVar = this.a.c;
        if (xjbVar != null) {
            e parentFragment = xjbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ov1 ov1Var = (ov1) parentFragment;
                if (ov1Var.M4()) {
                    if (!yfc.h(yfc.t0).p()) {
                        if (ov1Var.i() != null && lgc.D(ov1Var.i())) {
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
        zjb zjbVar = this.a;
        vsb vsbVar = zjbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = yfc.h(yfc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        fg7.s1(zjbVar.a).v5(emojiStatus, null);
        pdb pdbVar = new pdb(this, obj, (byte) 7);
        xjb xjbVar = zjbVar.c;
        if (xjbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = xjbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                z21 z21Var = new z21(zjbVar.getContext(), vsbVar);
                z21Var.b.setText(ue6.M0(2131746006, null));
                z21Var.a.setImageResource(2131232370);
                f31 f31Var = new f31(vsbVar, zjbVar.getContext(), true);
                f31Var.b = pdbVar;
                z21Var.setButton(f31Var);
                h31.g(parentFragment, z21Var, 1500).j();
                return;
            }
            p31.b0(parentFragment).r(document, ue6.M0(2131745265, null), ue6.M0(2131743532, null), pdbVar).j();
        }
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final z77 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        zjb zjbVar = this.a;
        xjb xjbVar = zjbVar.c;
        if (xjbVar != null) {
            e parentFragment = xjbVar.getParentFragment();
            if (parentFragment instanceof ov1) {
                ((ov1) parentFragment).xb(document);
                zjbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void K(dca dcaVar) {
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
    public final void w(String str) {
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
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
