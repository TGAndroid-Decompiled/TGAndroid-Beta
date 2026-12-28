package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r14 implements ky2 {
    public final e24 a;

    public r14(e24 e24Var) {
        this.a = e24Var;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final void E0(TLRPC.Document document) {
        e24 e24Var = this.a;
        e eVar = e24Var.l1;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
        e24Var.C0();
        e24Var.dismiss();
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        if (b6f.h(b6f.w0).p() && xa7.S2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean e() {
        e eVar = this.a.l1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).f8();
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void g0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        qzc f = b6f.h(b6f.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        e24 e24Var = this.a;
        gj7.w1(e24Var.a).C5(emojiStatus, null);
        b04 b04Var = new b04(this, obj, (byte) 1);
        if (document == null) {
            f41 f41Var = new f41(e24Var.getContext(), e24Var.K0);
            f41Var.b.setText(ki6.M0(2131745851, null));
            f41Var.a.setImageResource(2131232377);
            l41 l41Var = new l41(e24Var.K0, e24Var.getContext(), true);
            l41Var.b = b04Var;
            f41Var.setButton(l41Var);
            n41.f((FrameLayout) e24Var.b, f41Var, 1500).j();
            return;
        }
        new u41((FrameLayout) e24Var.b, e24Var.K0).r(document, ki6.M0(2131745101, null), ki6.M0(2131743334, null), b04Var).j();
    }

    @Override
    public final void h1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            e24 e24Var = this.a;
            new u41((FrameLayout) e24Var.b, e24Var.K0).i(ki6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        qzc f;
        boolean z;
        if (!b6f.h(b6f.w0).p() || !xa7.S2(document) || (f = b6f.h(b6f.w0).f()) == null) {
            return null;
        }
        Long h = n6f.h(f);
        if (document != null && (h == null || h.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final boolean n0() {
        return true;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        e eVar = this.a.l1;
        if ((eVar instanceof yv1) && ((yv1) eVar).U4()) {
            if (!b6f.h(b6f.w0).p()) {
                if (((yv1) eVar).i() != null && n6f.D(((yv1) eVar).i())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final xa7 z0() {
        return null;
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void M(TLRPC.Document document) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void q1(ofa ofaVar) {
    }

    @Override
    public final void u0(String str) {
    }

    @Override
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(x7c x7cVar, boolean z) {
    }

    @Override
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    @Override
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
