package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fmb implements my2 {
    public final jmb a;

    public fmb(jmb jmbVar) {
        this.a = jmbVar;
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
        return nic.h(nic.t0).p();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void H(TLRPC.Document document) {
        hmb hmbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(e97.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pl.g(valueOf) && (hmbVar = this.a.c) != null) {
            c41.b0(hmbVar.getParentFragment()).i(ag6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final ny5 J(ViewGroup viewGroup) {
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
        if (this.a.F || !nic.h(nic.t0).p() || (f = nic.h(nic.t0).f()) == null) {
            return null;
        }
        Long i = bjc.i(f);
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
        hmb hmbVar = this.a.c;
        if (hmbVar != null) {
            e parentFragment = hmbVar.getParentFragment();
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
        hmb hmbVar = this.a.c;
        if (hmbVar != null) {
            e parentFragment = hmbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                bw1 bw1Var = (bw1) parentFragment;
                if (bw1Var.N4()) {
                    if (!nic.h(nic.t0).p()) {
                        if (bw1Var.h() != null && bjc.D(bw1Var.h())) {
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
        jmb jmbVar = this.a;
        hvb hvbVar = jmbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = nic.h(nic.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        kh7.s1(jmbVar.a).w5(emojiStatus, null);
        xdb xdbVar = new xdb(this, obj, (byte) 19);
        hmb hmbVar = jmbVar.c;
        if (hmbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = hmbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                m31 m31Var = new m31(jmbVar.getContext(), hvbVar);
                m31Var.b.setText(ag6.M0(2131745961, null));
                m31Var.a.setImageResource(2131232370);
                s31 s31Var = new s31(hvbVar, jmbVar.getContext(), true);
                s31Var.b = xdbVar;
                m31Var.setButton(s31Var);
                u31.g(parentFragment, m31Var, 1500).j();
                return;
            }
            c41.b0(parentFragment).r(document, ag6.M0(2131745217, null), ag6.M0(2131743481, null), xdbVar).j();
        }
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final e97 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        jmb jmbVar = this.a;
        hmb hmbVar = jmbVar.c;
        if (hmbVar != null) {
            e parentFragment = hmbVar.getParentFragment();
            if (parentFragment instanceof bw1) {
                ((bw1) parentFragment).yb(document);
                jmbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void K(dea deaVar) {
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
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
