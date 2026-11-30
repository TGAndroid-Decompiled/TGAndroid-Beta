package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class tib implements ax2 {
    public final xib a;

    public tib(xib xibVar) {
        this.a = xibVar;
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
        return wec.h(wec.t0).p();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        vib vibVar;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a77.U(document));
        valueOf.setSpan(new hm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hl.g(valueOf) && (vibVar = this.a.c) != null) {
            e31.b0(vibVar.getParentFragment()).i(xd6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (this.a.F || !wec.h(wec.t0).p() || (f = wec.h(wec.t0).f()) == null) {
            return null;
        }
        Long i = jfc.i(f);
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
        vib vibVar = this.a.c;
        if (vibVar != null) {
            e parentFragment = vibVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                return ((cv1) parentFragment).V7();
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
        vib vibVar = this.a.c;
        if (vibVar != null) {
            e parentFragment = vibVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                cv1 cv1Var = (cv1) parentFragment;
                if (cv1Var.M4()) {
                    if (!wec.h(wec.t0).p()) {
                        if (cv1Var.i() != null && jfc.D(cv1Var.i())) {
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
        xib xibVar = this.a;
        trb trbVar = xibVar.b;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = wec.h(wec.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ef7.s1(xibVar.a).v5(emojiStatus, null);
        pcb pcbVar = new pcb(this, obj, (byte) 7);
        vib vibVar = xibVar.c;
        if (vibVar == null) {
            parentFragment = null;
        } else {
            parentFragment = vibVar.getParentFragment();
        }
        if (parentFragment != null) {
            if (document == null) {
                o21 o21Var = new o21(xibVar.getContext(), trbVar);
                o21Var.b.setText(xd6.M0(2131746006, null));
                o21Var.a.setImageResource(2131232370);
                u21 u21Var = new u21(trbVar, xibVar.getContext(), true);
                u21Var.b = pcbVar;
                o21Var.setButton(u21Var);
                w21.g(parentFragment, o21Var, 1500).j();
                return;
            }
            e31.b0(parentFragment).r(document, xd6.M0(2131745265, null), xd6.M0(2131743532, null), pcbVar).j();
        }
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final a77 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        xib xibVar = this.a;
        vib vibVar = xibVar.c;
        if (vibVar != null) {
            e parentFragment = vibVar.getParentFragment();
            if (parentFragment instanceof cv1) {
                ((cv1) parentFragment).xb(document);
                xibVar.c.setFieldText("");
            }
        }
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void K(dba dbaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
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
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
