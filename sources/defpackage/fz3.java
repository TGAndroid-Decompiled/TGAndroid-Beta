package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fz3 implements tx2 {
    public final uz3 a;

    public fz3(uz3 uz3Var) {
        this.a = uz3Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        if (bgc.h(bgc.t0).p() && a87.H2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void F(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a87.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            uz3 uz3Var = this.a;
            new p31((FrameLayout) uz3Var.b, uz3Var.H0).i(ve6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final ix5 J(ViewGroup viewGroup) {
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
        if (!bgc.h(bgc.t0).p() || !a87.H2(document) || (f = bgc.h(bgc.t0).f()) == null) {
            return null;
        }
        Long i = ogc.i(f);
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
        if (eVar instanceof ov1) {
            return ((ov1) eVar).V7();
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
        if ((eVar instanceof ov1) && ((ov1) eVar).M4()) {
            if (!bgc.h(bgc.t0).p()) {
                if (((ov1) eVar).i() != null && ogc.D(((ov1) eVar).i())) {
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
        TLRPC.User f = bgc.h(bgc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        uz3 uz3Var = this.a;
        fg7.s1(uz3Var.a).v5(emojiStatus, null);
        bi3 bi3Var = new bi3(this, obj, (byte) 29);
        if (document == null) {
            z21 z21Var = new z21(uz3Var.getContext(), uz3Var.H0);
            z21Var.b.setText(ve6.M0(2131746006, null));
            z21Var.a.setImageResource(2131232370);
            f31 f31Var = new f31(uz3Var.H0, uz3Var.getContext(), true);
            f31Var.b = bi3Var;
            z21Var.setButton(f31Var);
            h31.f((FrameLayout) uz3Var.b, z21Var, 1500).j();
            return;
        }
        new p31((FrameLayout) uz3Var.b, uz3Var.H0).r(document, ve6.M0(2131745265, null), ve6.M0(2131743532, null), bi3Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final a87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        uz3 uz3Var = this.a;
        e eVar = uz3Var.i1;
        if (eVar instanceof ov1) {
            ((ov1) eVar).xb(document);
        }
        uz3Var.B0();
        uz3Var.dismiss();
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void K(gca gcaVar) {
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
