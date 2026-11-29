package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bz3 implements vx2 {
    public final qz3 a;

    public bz3(qz3 qz3Var) {
        this.a = qz3Var;
    }

    @Override
    public final void A(TLRPC.Document document) {
        qz3 qz3Var = this.a;
        e eVar = qz3Var.m1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).yb(document);
        }
        qz3Var.H0();
        qz3Var.dismiss();
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D(TLRPC.Document document) {
        if (aec.h(aec.t0).p() && s67.H2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(boolean z) {
        return null;
    }

    @Override
    public final void H(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s67.U(document));
        valueOf.setSpan(new hn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hm.g(valueOf)) {
            qz3 qz3Var = this.a;
            new d41((FrameLayout) qz3Var.b, qz3Var.J0).i(nd6.M0(2131751117, null)).j();
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final bw5 J(ViewGroup viewGroup) {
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
        if (!aec.h(aec.t0).p() || !s67.H2(document) || (f = aec.h(aec.t0).f()) == null) {
            return null;
        }
        Long i = nec.i(f);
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
        e eVar = this.a.m1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).X7();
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
        e eVar = this.a.m1;
        if ((eVar instanceof zv1) && ((zv1) eVar).N4()) {
            if (!aec.h(aec.t0).p()) {
                if (((zv1) eVar).i() != null && nec.D(((zv1) eVar).i())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void t(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aec.h(aec.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        qz3 qz3Var = this.a;
        ye7.t1(qz3Var.a).w5(emojiStatus, null);
        lx3 lx3Var = new lx3(this, obj, (byte) 1);
        if (document == null) {
            n31 n31Var = new n31(qz3Var.getContext(), qz3Var.J0);
            n31Var.b.setText(nd6.M0(2131745982, null));
            n31Var.a.setImageResource(2131232368);
            t31 t31Var = new t31(qz3Var.J0, qz3Var.getContext(), true);
            t31Var.b = lx3Var;
            n31Var.setButton(t31Var);
            v31.f((FrameLayout) qz3Var.b, n31Var, 1500).j();
            return;
        }
        new d41((FrameLayout) qz3Var.b, qz3Var.J0).r(document, nd6.M0(2131745241, null), nd6.M0(2131743508, null), lx3Var).j();
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final s67 y() {
        return null;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void K(caa caaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void x(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
