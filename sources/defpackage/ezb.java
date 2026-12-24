package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ezb implements n13 {
    public final izb a;

    public ezb(izb izbVar) {
        this.a = izbVar;
    }

    @Override
    public final fi7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
        izb izbVar = this.a;
        gzb gzbVar = izbVar.c;
        if (gzbVar != null) {
            e parentFragment = gzbVar.getParentFragment();
            if (parentFragment instanceof yx1) {
                ((yx1) parentFragment).Fb(document);
                izbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        if (this.a.H) {
            return false;
        }
        return hwc.h(hwc.w0).p();
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final void K(TLRPC.Document document) {
        gzb gzbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fi7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cn.g(valueOf) && (gzbVar = this.a.c) != null) {
            d61.b0(gzbVar.getParentFragment()).i(xo6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (this.a.I || !hwc.h(hwc.w0).p() || (f = hwc.h(hwc.w0).f()) == null) {
            return null;
        }
        Long i = uwc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean Y() {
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
        gzb gzbVar = this.a.c;
        if (gzbVar != null) {
            e parentFragment = gzbVar.getParentFragment();
            if (parentFragment instanceof yx1) {
                return ((yx1) parentFragment).b8();
            }
            return false;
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
    public final boolean h() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        gzb gzbVar = this.a.c;
        if (gzbVar != null) {
            e parentFragment = gzbVar.getParentFragment();
            if (parentFragment instanceof yx1) {
                yx1 yx1Var = (yx1) parentFragment;
                if (yx1Var.T4()) {
                    if (!hwc.h(hwc.w0).p()) {
                        if (yx1Var.j() != null && uwc.D(yx1Var.j())) {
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
    public final boolean s() {
        return false;
    }

    @Override
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        izb izbVar = this.a;
        h8c h8cVar = izbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = hwc.h(hwc.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        pq7.v1(izbVar.a).A5(emojiStatus, null);
        rpb rpbVar = new rpb(this, obj, (byte) 25);
        gzb gzbVar = izbVar.c;
        if (gzbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = gzbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                o51 o51Var = new o51(izbVar.getContext(), h8cVar);
                o51Var.b.setText(xo6.M0(2131745848, null));
                o51Var.a.setImageResource(2131232377);
                u51 u51Var = new u51(h8cVar, izbVar.getContext(), true);
                u51Var.b = rpbVar;
                o51Var.setButton(u51Var);
                w51.g(parentFragment, o51Var, 1500).j();
                return;
            }
            d61.b0(parentFragment).r(document, xo6.M0(2131745098, null), xo6.M0(2131743331, null), rpbVar).j();
        }
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void O(xpa xpaVar) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
