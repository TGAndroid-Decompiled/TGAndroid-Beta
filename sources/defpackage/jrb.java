package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jrb implements dz2 {
    public final nrb a;

    public jrb(nrb nrbVar) {
        this.a = nrbVar;
    }

    @Override
    public final void A(TLRPC.Document document) {
        nrb nrbVar = this.a;
        lrb lrbVar = nrbVar.c;
        if (lrbVar != null) {
            e parentFragment = lrbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                ((zv1) parentFragment).xb(document);
                nrbVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        if (this.a.E) {
            return false;
        }
        return znc.h(znc.t0).p();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        lrb lrbVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fc7.V(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf) && (lrbVar = this.a.c) != null) {
            j41.b0(lrbVar.getParentFragment()).i(wi6.M0(2131751140, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final g16 I(ViewGroup viewGroup) {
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
        if (this.a.F || !znc.h(znc.t0).p() || (f = znc.h(znc.t0).f()) == null) {
            return null;
        }
        Long i = moc.i(f);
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
        lrb lrbVar = this.a.c;
        if (lrbVar != null) {
            e parentFragment = lrbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                return ((zv1) parentFragment).U7();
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        lrb lrbVar = this.a.c;
        if (lrbVar != null) {
            e parentFragment = lrbVar.getParentFragment();
            if (parentFragment instanceof zv1) {
                zv1 zv1Var = (zv1) parentFragment;
                if (zv1Var.M4()) {
                    if (!znc.h(znc.t0).p()) {
                        if (zv1Var.i() != null && moc.D(zv1Var.i())) {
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
    public final boolean o() {
        return false;
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e parentFragment;
        nrb nrbVar = this.a;
        k0c k0cVar = nrbVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = znc.h(znc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        pk7.u1(nrbVar.a).y5(emojiStatus, null);
        ijb ijbVar = new ijb(this, obj, (byte) 11);
        lrb lrbVar = nrbVar.c;
        if (lrbVar == null) {
            parentFragment = null;
        } else {
            parentFragment = lrbVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                t31 t31Var = new t31(nrbVar.getContext(), k0cVar);
                t31Var.b.setText(wi6.M0(2131745879, null));
                t31Var.a.setImageResource(2131232376);
                z31 z31Var = new z31(k0cVar, nrbVar.getContext(), true);
                z31Var.b = ijbVar;
                t31Var.setButton(z31Var);
                b41.g(parentFragment, t31Var, 1500).j();
                return;
            }
            j41.b0(parentFragment).r(document, wi6.M0(2131745129, null), wi6.M0(2131743362, null), ijbVar).j();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final fc7 y() {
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
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void K(iia iiaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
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
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
