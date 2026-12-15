package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k34 implements gz2 {
    public final o54 a;

    public k34(o54 o54Var) {
        this.a = o54Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void C(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = py6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override
    public final String D(boolean z) {
        o54 o54Var = this.a;
        if (z) {
            ig9 adapter = o54Var.i0.getAdapter();
            t44 t44Var = o54Var.k0;
            if (adapter == t44Var) {
                return t44Var.x;
            }
            return null;
        }
        ig9 adapter2 = o54Var.Q.getAdapter();
        o44 o44Var = o54Var.T;
        if (adapter2 == o44Var) {
            return o44Var.w;
        }
        return null;
    }

    @Override
    public final void E(TLRPC.Document document) {
        m41 m41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ab7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            o54 o54Var = this.a;
            e eVar = o54Var.Z1;
            if (eVar != null) {
                m41Var = m41.b0(eVar);
            } else {
                m41Var = new m41(o54Var.r, o54Var.a2);
            }
            m41Var.i(hi6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final s06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(Object obj, Object obj2) {
        o54 o54Var = this.a;
        r24 r24Var = o54Var.i0;
        if (r24Var.getAdapter() != o54Var.o0 && r24Var.getAdapter() != o54Var.k0) {
            return;
        }
        o54Var.u1.e(obj, obj2);
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void O() {
        this.a.X();
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = qy3.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!dlc.h(dlc.t0).p() || (f = dlc.h(dlc.t0).f()) == null) {
            return null;
        }
        Long i = rlc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean T() {
        return true;
    }

    @Override
    public final long a() {
        return this.a.u1.a();
    }

    @Override
    public final boolean b() {
        return this.a.u1.b();
    }

    @Override
    public final boolean c() {
        return this.a.u1.c();
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return this.a.u1.k();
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
        o54 o54Var = this.a;
        if (o54Var.Z1 == null && o54Var.v0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        e eVar = this.a.Z1;
        if (i == 2) {
            if ((eVar instanceof gw1) && ((gw1) eVar).M4()) {
                if (!dlc.h(dlc.t0).p()) {
                    if (((gw1) eVar).h() == null || !rlc.D(((gw1) eVar).h())) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override
    public final void n(TLRPC.Document document) {
        TLRPC.InputStickerSet inputStickerSet;
        int i = 0;
        while (true) {
            if (i < document.attributes.size()) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (inputStickerSet = documentAttribute.stickerset) != null) {
                    break;
                }
                i++;
            } else {
                inputStickerSet = null;
                break;
            }
        }
        o54 o54Var = this.a;
        peb.B0(o54Var.Z1, py6.d0(o54Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = qy3.h;
            hashMap.remove(str);
            ArrayList arrayList = qy3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                qy3.a(qy3.o[0]);
            }
            y34 y34Var = this.a.S;
            if (y34Var != null) {
                y34Var.F(false);
            }
        }
    }

    @Override
    public final void r() {
        b44 b44Var = this.a.Q;
        if (b44Var != null && b44Var.n3 != null) {
            while (b44Var.n3.size() > 0) {
                a44 a44Var = (a44) b44Var.n3.valueAt(0);
                b44Var.n3.removeAt(0);
                if (a44Var != null) {
                    if (a44Var.d.getBackground() instanceof RippleDrawable) {
                        a44Var.d.getBackground().setState(new int[0]);
                    }
                    a44Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        m41 m41Var;
        o54 o54Var = this.a;
        FrameLayout frameLayout = o54Var.r;
        e eVar = o54Var.Z1;
        yxb yxbVar = o54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dlc.h(dlc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        lj7.s1(o54Var.d1).w5(emojiStatus, null);
        vj3 vj3Var = new vj3(this, obj, (byte) 29);
        if (document == null) {
            w31 w31Var = new w31(o54Var.getContext(), yxbVar);
            w31Var.b.setText(hi6.M0(2131745929, null));
            ImageView imageView = w31Var.a;
            imageView.setImageResource(2131232372);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            ezb.s(imageView, cyb.t9, yxbVar, PorterDuff.Mode.MULTIPLY);
            c41 c41Var = new c41(yxbVar, o54Var.getContext(), true);
            c41Var.b = vj3Var;
            w31Var.setButton(c41Var);
            if (eVar != null) {
                e41.g(eVar, w31Var, 1500).j();
                return;
            } else {
                e41.f(frameLayout, w31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            m41Var = m41.b0(eVar);
        } else {
            m41Var = new m41(frameLayout, yxbVar);
        }
        m41Var.r(document, hi6.M0(2131745179, null), hi6.M0(2131743443, null), vj3Var).j();
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        o54 o54Var = this.a;
        r24 r24Var = o54Var.i0;
        if (r24Var.getAdapter() == o54Var.o0) {
            o54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (r24Var.getAdapter() == o54Var.k0) {
            o54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final ab7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).vb(document);
        }
    }

    @Override
    public final void J(jga jgaVar) {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void R(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }
}
