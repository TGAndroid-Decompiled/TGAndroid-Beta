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
public final class t04 implements yw2 {
    public final x24 a;

    public t04(x24 x24Var) {
        this.a = x24Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void D(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = ot6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new xe(this, (byte) 23));
    }

    @Override
    public final String E(boolean z) {
        x24 x24Var = this.a;
        if (z) {
            r99 adapter = x24Var.i0.getAdapter();
            c24 c24Var = x24Var.k0;
            if (adapter == c24Var) {
                return c24Var.x;
            }
            return null;
        }
        r99 adapter2 = x24Var.Q.getAdapter();
        x14 x14Var = x24Var.T;
        if (adapter2 == x14Var) {
            return x14Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        e31 e31Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(y57.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            x24 x24Var = this.a;
            e eVar = x24Var.Z1;
            if (eVar != null) {
                e31Var = e31.b0(eVar);
            } else {
                e31Var = new e31(x24Var.r, x24Var.a2);
            }
            e31Var.i(sc6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        x24 x24Var = this.a;
        a04 a04Var = x24Var.i0;
        if (a04Var.getAdapter() != x24Var.o0 && a04Var.getAdapter() != x24Var.k0) {
            return;
        }
        x24Var.u1.e(obj, obj2);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void O() {
        this.a.W();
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
            ArrayList arrayList = yv3.i;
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
        if (!pdc.h(pdc.t0).p() || (f = pdc.h(pdc.t0).f()) == null) {
            return null;
        }
        Long i = cec.i(f);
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
        x24 x24Var = this.a;
        if (x24Var.Z1 == null && x24Var.v0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(int i) {
        e eVar = this.a.Z1;
        if (i == 2) {
            if ((eVar instanceof cv1) && ((cv1) eVar).M4()) {
                if (!pdc.h(pdc.t0).p()) {
                    if (((cv1) eVar).h() == null || !cec.D(((cv1) eVar).h())) {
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
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.u1.x(null, document, str, obj, null, z, i);
    }

    @Override
    public final void m(TLRPC.Document document) {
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
        x24 x24Var = this.a;
        i7b.H0(x24Var.Z1, ot6.d0(x24Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = yv3.h;
            hashMap.remove(str);
            ArrayList arrayList = yv3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                yv3.a(yv3.o[0]);
            }
            h14 h14Var = this.a.S;
            if (h14Var != null) {
                h14Var.F(false);
            }
        }
    }

    @Override
    public final void r() {
        k14 k14Var = this.a.Q;
        if (k14Var != null && k14Var.m3 != null) {
            while (k14Var.m3.size() > 0) {
                j14 j14Var = (j14) k14Var.m3.valueAt(0);
                k14Var.m3.removeAt(0);
                if (j14Var != null) {
                    if (j14Var.d.getBackground() instanceof RippleDrawable) {
                        j14Var.d.getBackground().setState(new int[0]);
                    }
                    j14Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        e31 e31Var;
        x24 x24Var = this.a;
        FrameLayout frameLayout = x24Var.r;
        e eVar = x24Var.Z1;
        kqb kqbVar = x24Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = pdc.h(pdc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ce7.s1(x24Var.d1).v5(emojiStatus, null);
        ey3 ey3Var = new ey3(this, obj, (byte) 1);
        if (document == null) {
            o21 o21Var = new o21(x24Var.getContext(), kqbVar);
            o21Var.b.setText(sc6.M0(2131746006, null));
            ImageView imageView = o21Var.a;
            imageView.setImageResource(2131232370);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            nrb.s(imageView, pqb.z9, kqbVar, PorterDuff.Mode.MULTIPLY);
            u21 u21Var = new u21(kqbVar, x24Var.getContext(), true);
            u21Var.b = ey3Var;
            o21Var.setButton(u21Var);
            if (eVar != null) {
                w21.g(eVar, o21Var, 1500).j();
                return;
            } else {
                w21.f(frameLayout, o21Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            e31Var = e31.b0(eVar);
        } else {
            e31Var = new e31(frameLayout, kqbVar);
        }
        e31Var.r(document, sc6.M0(2131745265, null), sc6.M0(2131743532, null), ey3Var).j();
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        x24 x24Var = this.a;
        a04 a04Var = x24Var.i0;
        if (a04Var.getAdapter() == x24Var.o0) {
            x24Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (a04Var.getAdapter() == x24Var.k0) {
            x24Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final y57 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).xb(document);
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void K(w9a w9aVar) {
    }

    @Override
    public final void R(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }
}
