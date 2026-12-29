package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s14 implements my2 {
    public final f24 a;

    public s14(f24 f24Var) {
        this.a = f24Var;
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
        f24 f24Var = this.a;
        e eVar = f24Var.l1;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
        f24Var.C0();
        f24Var.dismiss();
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        if (t9f.h(t9f.w0).p() && dc7.T2(document)) {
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
    public final void f0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        k2d f = t9f.h(t9f.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        f24 f24Var = this.a;
        mk7.w1(f24Var.a).A5(emojiStatus, null);
        c04 c04Var = new c04(this, obj, (byte) 1);
        if (document == null) {
            g41 g41Var = new g41(f24Var.getContext(), f24Var.K0);
            g41Var.b.setText(fj6.M0(2131745818, null));
            g41Var.a.setImageResource(2131232377);
            m41 m41Var = new m41(f24Var.K0, f24Var.getContext(), true);
            m41Var.b = c04Var;
            g41Var.setButton(m41Var);
            o41.f((FrameLayout) f24Var.b, g41Var, 1500).j();
            return;
        }
        new v41((FrameLayout) f24Var.b, f24Var.K0).r(document, fj6.M0(2131745068, null), fj6.M0(2131743300, null), c04Var).j();
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void h1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dc7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            f24 f24Var = this.a;
            new v41((FrameLayout) f24Var.b, f24Var.K0).i(fj6.M0(2131751107, null)).j();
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
        k2d f;
        boolean z;
        if (!t9f.h(t9f.w0).p() || !dc7.T2(document) || (f = t9f.h(t9f.w0).f()) == null) {
            return null;
        }
        Long h = faf.h(f);
        if (document != null && (h == null || h.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m0() {
        return true;
    }

    @Override
    public final boolean m2() {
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
            if (!t9f.h(t9f.w0).p()) {
                if (((yv1) eVar).i() != null && faf.D(((yv1) eVar).i())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final dc7 z0() {
        return null;
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void U1() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void q1(hha hhaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(oac oacVar, boolean z) {
    }

    @Override
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
