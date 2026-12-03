package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rkb implements my2 {
    public final vkb a;

    public rkb(vkb vkbVar) {
        this.a = vkbVar;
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
        return xgc.h(xgc.t0).p();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        tkb tkbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s87.U(document));
        valueOf.setSpan(new om(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ol.g(valueOf) && (tkbVar = this.a.c) != null) {
            b41.b0(tkbVar.getParentFragment()).i(of6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final by5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !xgc.h(xgc.t0).p() || (f = xgc.h(xgc.t0).f()) == null) {
            return null;
        }
        Long i = lhc.i(f);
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
        tkb tkbVar = this.a.c;
        if (tkbVar != null) {
            e parentFragment = tkbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                return ((bw1) parentFragment).W7();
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
        tkb tkbVar = this.a.c;
        if (tkbVar != null) {
            e parentFragment = tkbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                bw1 bw1Var = (bw1) parentFragment;
                if (bw1Var.N4()) {
                    if (!xgc.h(xgc.t0).p()) {
                        if (bw1Var.i() != null && lhc.D(bw1Var.i())) {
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
        vkb vkbVar = this.a;
        rtb rtbVar = vkbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = xgc.h(xgc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        yg7.s1(vkbVar.a).u5(emojiStatus, null);
        heb hebVar = new heb(this, obj, (byte) 8);
        tkb tkbVar = vkbVar.c;
        if (tkbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = tkbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                l31 l31Var = new l31(vkbVar.getContext(), rtbVar);
                l31Var.b.setText(of6.M0(2131746001, null));
                l31Var.a.setImageResource(2131232370);
                r31 r31Var = new r31(rtbVar, vkbVar.getContext(), true);
                r31Var.b = hebVar;
                l31Var.setButton(r31Var);
                t31.g(parentFragment, l31Var, 1500).j();
                return;
            }
            b41.b0(parentFragment).r(document, of6.M0(2131745260, null), of6.M0(2131743526, null), hebVar).j();
        }
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final s87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        vkb vkbVar = this.a;
        tkb tkbVar = vkbVar.c;
        if (tkbVar != null) {
            e parentFragment = tkbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                ((bw1) parentFragment).yb(document);
                vkbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void K(vca vcaVar) {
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
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
