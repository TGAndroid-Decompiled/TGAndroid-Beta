package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a04 implements ny2 {
    public final p04 a;

    public a04(p04 p04Var) {
        this.a = p04Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        if (ygc.h(ygc.t0).p() && u87.I2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(u87.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pl.g(valueOf)) {
            p04 p04Var = this.a;
            new c41((FrameLayout) p04Var.b, p04Var.H0).i(qf6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final dy5 J(ViewGroup viewGroup) {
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
        if (!ygc.h(ygc.t0).p() || !u87.I2(document) || (f = ygc.h(ygc.t0).f()) == null) {
            return null;
        }
        Long i = mhc.i(f);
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
        if (eVar instanceof cw1) {
            return ((cw1) eVar).W7();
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
        if ((eVar instanceof cw1) && ((cw1) eVar).N4()) {
            if (!ygc.h(ygc.t0).p()) {
                if (((cw1) eVar).i() != null && mhc.D(((cw1) eVar).i())) {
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
        TLRPC.User f = ygc.h(ygc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        p04 p04Var = this.a;
        ah7.s1(p04Var.a).w5(emojiStatus, null);
        vi3 vi3Var = new vi3(this, obj, (byte) 29);
        if (document == null) {
            m31 m31Var = new m31(p04Var.getContext(), p04Var.H0);
            m31Var.b.setText(qf6.M0(2131746001, null));
            m31Var.a.setImageResource(2131232370);
            s31 s31Var = new s31(p04Var.H0, p04Var.getContext(), true);
            s31Var.b = vi3Var;
            m31Var.setButton(s31Var);
            u31.f((FrameLayout) p04Var.b, m31Var, 1500).j();
            return;
        }
        new c41((FrameLayout) p04Var.b, p04Var.H0).r(document, qf6.M0(2131745257, null), qf6.M0(2131743523, null), vi3Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final u87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        p04 p04Var = this.a;
        e eVar = p04Var.i1;
        if (eVar instanceof cw1) {
            ((cw1) eVar).yb(document);
        }
        p04Var.B0();
        p04Var.dismiss();
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void K(wca wcaVar) {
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
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
