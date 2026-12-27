package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u44 implements f13 {
    public final i54 a;

    public u44(i54 i54Var) {
        this.a = i54Var;
    }

    @Override
    public final vh7 D() {
        return null;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void F(TLRPC.Document document) {
        i54 i54Var = this.a;
        e eVar = i54Var.l1;
        if (eVar instanceof rx1) {
            ((rx1) eVar).Jb(document);
        }
        i54Var.C0();
        i54Var.dismiss();
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean H(TLRPC.Document document) {
        if (mfe.h(mfe.w0).p() && vh7.R2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String J(boolean z) {
        return null;
    }

    @Override
    public final void K(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(vh7.V(document));
        valueOf.setSpan(new ao(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (an.g(valueOf)) {
            i54 i54Var = this.a;
            new x51((FrameLayout) i54Var.b, i54Var.K0).i(qo6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!mfe.h(mfe.w0).p() || !vh7.R2(document) || (f = mfe.h(mfe.w0).f()) == null) {
            return null;
        }
        Long i = zfe.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean Z() {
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
    public final boolean d() {
        e eVar = this.a.l1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).f8();
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n(int i) {
        e eVar = this.a.l1;
        if ((eVar instanceof rx1) && ((rx1) eVar).U4()) {
            if (!mfe.h(mfe.w0).p()) {
                if (((rx1) eVar).j() != null && zfe.D(((rx1) eVar).j())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void x(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = mfe.h(mfe.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        i54 i54Var = this.a;
        kq7.w1(i54Var.a).C5(emojiStatus, null);
        e34 e34Var = new e34(this, obj, (byte) 1);
        if (document == null) {
            i51 i51Var = new i51(i54Var.getContext(), i54Var.K0);
            i51Var.b.setText(qo6.M0(2131745851, null));
            i51Var.a.setImageResource(2131232377);
            o51 o51Var = new o51(i54Var.K0, i54Var.getContext(), true);
            o51Var.b = e34Var;
            i51Var.setButton(o51Var);
            q51.f((FrameLayout) i54Var.b, i51Var, 1500).j();
            return;
        }
        new x51((FrameLayout) i54Var.b, i54Var.K0).r(document, qo6.M0(2131745101, null), qo6.M0(2131743334, null), e34Var).j();
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void O(ppa ppaVar) {
    }

    @Override
    public final void W(String str) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void u(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
