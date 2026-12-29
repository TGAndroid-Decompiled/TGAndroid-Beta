package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jpb implements my2 {
    public final mpb a;

    public jpb(mpb mpbVar) {
        this.a = mpbVar;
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
        mpb mpbVar = this.a;
        kpb kpbVar = mpbVar.c;
        if (kpbVar != null) {
            e parentFragment = kpbVar.getParentFragment();
            if (parentFragment instanceof yv1) {
                ((yv1) parentFragment).Jb(document);
                mpbVar.c.setFieldText("");
            }
        }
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
        if (this.a.H) {
            return false;
        }
        return t9f.h(t9f.w0).p();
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
        kpb kpbVar = this.a.c;
        if (kpbVar != null) {
            e parentFragment = kpbVar.getParentFragment();
            if (parentFragment instanceof yv1) {
                return ((yv1) parentFragment).f8();
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        mpb mpbVar = this.a;
        ule uleVar = mpbVar.b;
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
        mk7.w1(mpbVar.a).A5(emojiStatus, null);
        ufb ufbVar = new ufb(this, obj, (byte) 25);
        kpb kpbVar = mpbVar.c;
        if (kpbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = kpbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                g41 g41Var = new g41(mpbVar.getContext(), uleVar);
                g41Var.b.setText(fj6.M0(2131745818, null));
                g41Var.a.setImageResource(2131232377);
                m41 m41Var = new m41(uleVar, mpbVar.getContext(), true);
                m41Var.b = ufbVar;
                g41Var.setButton(m41Var);
                o41.g(parentFragment, g41Var, 1500).j();
                return;
            }
            v41.b0(parentFragment).r(document, fj6.M0(2131745068, null), fj6.M0(2131743300, null), ufbVar).j();
        }
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void h1(TLRPC.Document document) {
        kpb kpbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(dc7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf) && (kpbVar = this.a.c) != null) {
            v41.b0(kpbVar.getParentFragment()).i(fj6.M0(2131751107, null)).j();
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
        if (this.a.I || !t9f.h(t9f.w0).p() || (f = t9f.h(t9f.w0).f()) == null) {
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
        kpb kpbVar = this.a.c;
        if (kpbVar != null) {
            e parentFragment = kpbVar.getParentFragment();
            if (parentFragment instanceof yv1) {
                yv1 yv1Var = (yv1) parentFragment;
                if (yv1Var.U4()) {
                    if (!t9f.h(t9f.w0).p()) {
                        if (yv1Var.i() != null && faf.D(yv1Var.i())) {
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
