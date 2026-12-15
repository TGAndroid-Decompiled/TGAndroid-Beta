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
public final class l34 implements gz2 {
    public final p54 a;

    public l34(p54 p54Var) {
        this.a = p54Var;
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
        tL_stickers_removeStickerFromSet.sticker = qy6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override
    public final String D(boolean z) {
        p54 p54Var = this.a;
        if (z) {
            jg9 adapter = p54Var.i0.getAdapter();
            u44 u44Var = p54Var.k0;
            if (adapter == u44Var) {
                return u44Var.x;
            }
            return null;
        }
        jg9 adapter2 = p54Var.Q.getAdapter();
        p44 p44Var = p54Var.T;
        if (adapter2 == p44Var) {
            return p44Var.w;
        }
        return null;
    }

    @Override
    public final void E(TLRPC.Document document) {
        m41 m41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bb7.U(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            p54 p54Var = this.a;
            e eVar = p54Var.Z1;
            if (eVar != null) {
                m41Var = m41.b0(eVar);
            } else {
                m41Var = new m41(p54Var.r, p54Var.a2);
            }
            m41Var.i(ii6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final t06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(Object obj, Object obj2) {
        p54 p54Var = this.a;
        s24 s24Var = p54Var.i0;
        if (s24Var.getAdapter() != p54Var.o0 && s24Var.getAdapter() != p54Var.k0) {
            return;
        }
        p54Var.u1.e(obj, obj2);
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
            ArrayList arrayList = ry3.i;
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
        if (!glc.h(glc.t0).p() || (f = glc.h(glc.t0).f()) == null) {
            return null;
        }
        Long i = tlc.i(f);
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
        p54 p54Var = this.a;
        if (p54Var.Z1 == null && p54Var.v0) {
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
                if (!glc.h(glc.t0).p()) {
                    if (((gw1) eVar).h() == null || !tlc.D(((gw1) eVar).h())) {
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
        p54 p54Var = this.a;
        qeb.B0(p54Var.Z1, qy6.d0(p54Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = ry3.h;
            hashMap.remove(str);
            ArrayList arrayList = ry3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                ry3.a(ry3.o[0]);
            }
            z34 z34Var = this.a.S;
            if (z34Var != null) {
                z34Var.F(false);
            }
        }
    }

    @Override
    public final void r() {
        c44 c44Var = this.a.Q;
        if (c44Var != null && c44Var.n3 != null) {
            while (c44Var.n3.size() > 0) {
                b44 b44Var = (b44) c44Var.n3.valueAt(0);
                c44Var.n3.removeAt(0);
                if (b44Var != null) {
                    if (b44Var.d.getBackground() instanceof RippleDrawable) {
                        b44Var.d.getBackground().setState(new int[0]);
                    }
                    b44Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        m41 m41Var;
        p54 p54Var = this.a;
        FrameLayout frameLayout = p54Var.r;
        e eVar = p54Var.Z1;
        ayb aybVar = p54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = glc.h(glc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        mj7.s1(p54Var.d1).w5(emojiStatus, null);
        vj3 vj3Var = new vj3(this, obj, (byte) 29);
        if (document == null) {
            w31 w31Var = new w31(p54Var.getContext(), aybVar);
            w31Var.b.setText(ii6.M0(2131745929, null));
            ImageView imageView = w31Var.a;
            imageView.setImageResource(2131232372);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            gzb.s(imageView, eyb.t9, aybVar, PorterDuff.Mode.MULTIPLY);
            c41 c41Var = new c41(aybVar, p54Var.getContext(), true);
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
            m41Var = new m41(frameLayout, aybVar);
        }
        m41Var.r(document, ii6.M0(2131745179, null), ii6.M0(2131743443, null), vj3Var).j();
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        p54 p54Var = this.a;
        s24 s24Var = p54Var.i0;
        if (s24Var.getAdapter() == p54Var.o0) {
            p54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (s24Var.getAdapter() == p54Var.k0) {
            p54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final bb7 x() {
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
    public final void J(kga kgaVar) {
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
