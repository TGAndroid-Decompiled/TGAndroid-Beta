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
public final class p14 implements vx2 {
    public final t34 a;

    public p14(t34 t34Var) {
        this.a = t34Var;
    }

    @Override
    public final void A(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).yb(document);
        }
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean D(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void E(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = iu6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new zf(this, (byte) 23));
    }

    @Override
    public final String F(boolean z) {
        t34 t34Var = this.a;
        if (z) {
            aa9 adapter = t34Var.i0.getAdapter();
            y24 y24Var = t34Var.k0;
            if (adapter == y24Var) {
                return y24Var.x;
            }
            return null;
        }
        aa9 adapter2 = t34Var.Q.getAdapter();
        t24 t24Var = t34Var.T;
        if (adapter2 == t24Var) {
            return t24Var.w;
        }
        return null;
    }

    @Override
    public final void H(TLRPC.Document document) {
        d41 d41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s67.U(document));
        valueOf.setSpan(new hn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (hm.g(valueOf)) {
            t34 t34Var = this.a;
            e eVar = t34Var.Z1;
            if (eVar != null) {
                d41Var = d41.b0(eVar);
            } else {
                d41Var = new d41(t34Var.r, t34Var.a2);
            }
            d41Var.i(nd6.M0(2131751117, null)).j();
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        t34 t34Var = this.a;
        w04 w04Var = t34Var.i0;
        if (w04Var.getAdapter() != t34Var.o0 && w04Var.getAdapter() != t34Var.k0) {
            return;
        }
        t34Var.u1.e(obj, obj2);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void P() {
        this.a.W();
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.u1.d(null, inputStickerSet, false);
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = uw3.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!aec.h(aec.t0).p() || (f = aec.h(aec.t0).f()) == null) {
            return null;
        }
        Long i = nec.i(f);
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
        t34 t34Var = this.a;
        if (t34Var.Z1 == null && t34Var.v0) {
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
            if ((eVar instanceof zv1) && ((zv1) eVar).N4()) {
                if (!aec.h(aec.t0).p()) {
                    if (((zv1) eVar).i() == null || !nec.D(((zv1) eVar).i())) {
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
        t34 t34Var = this.a;
        p7b.H0(t34Var.Z1, iu6.d0(t34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = uw3.h;
            hashMap.remove(str);
            ArrayList arrayList = uw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                uw3.a(uw3.o[0]);
            }
            d24 d24Var = this.a.S;
            if (d24Var != null) {
                d24Var.F(false);
            }
        }
    }

    @Override
    public final void r() {
        g24 g24Var = this.a.Q;
        if (g24Var != null && g24Var.m3 != null) {
            while (g24Var.m3.size() > 0) {
                f24 f24Var = (f24) g24Var.m3.valueAt(0);
                g24Var.m3.removeAt(0);
                if (f24Var != null) {
                    if (f24Var.d.getBackground() instanceof RippleDrawable) {
                        f24Var.d.getBackground().setState(new int[0]);
                    }
                    f24Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void t(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        d41 d41Var;
        t34 t34Var = this.a;
        FrameLayout frameLayout = t34Var.r;
        e eVar = t34Var.Z1;
        wqb wqbVar = t34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = aec.h(aec.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ye7.t1(t34Var.d1).w5(emojiStatus, null);
        lx3 lx3Var = new lx3(this, obj, (byte) 2);
        if (document == null) {
            n31 n31Var = new n31(t34Var.getContext(), wqbVar);
            n31Var.b.setText(nd6.M0(2131745982, null));
            ImageView imageView = n31Var.a;
            imageView.setImageResource(2131232368);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            asb.s(imageView, brb.z9, wqbVar, PorterDuff.Mode.MULTIPLY);
            t31 t31Var = new t31(wqbVar, t34Var.getContext(), true);
            t31Var.b = lx3Var;
            n31Var.setButton(t31Var);
            if (eVar != null) {
                v31.g(eVar, n31Var, 1500).j();
                return;
            } else {
                v31.f(frameLayout, n31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            d41Var = d41.b0(eVar);
        } else {
            d41Var = new d41(frameLayout, wqbVar);
        }
        d41Var.r(document, nd6.M0(2131745241, null), nd6.M0(2131743508, null), lx3Var).j();
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
        t34 t34Var = this.a;
        w04 w04Var = t34Var.i0;
        if (w04Var.getAdapter() == t34Var.o0) {
            t34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (w04Var.getAdapter() == t34Var.k0) {
            t34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final s67 y() {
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
    public final void q() {
    }

    @Override
    public final void K(caa caaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void x(String str) {
    }

    @Override
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }
}
