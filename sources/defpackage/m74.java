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
import org.telegram.tlgen.TLMethod_stickers_removeStickerFromSet;
import org.telegram.ui.ActionBar.e;
public final class m74 implements n13 {
    public final p94 a;

    public m74(p94 p94Var) {
        this.a = p94Var;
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
        e eVar = this.a.c2;
        if (eVar instanceof yx1) {
            ((yx1) eVar).Fb(document);
        }
    }

    @Override
    public final boolean F() {
        return true;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void H(TLRPC.Document document) {
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = x57.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tLMethod_stickers_removeStickerFromSet, new ug(this, (byte) 23));
    }

    @Override
    public final String I(boolean z) {
        p94 p94Var = this.a;
        if (z) {
            zo9 adapter = p94Var.l0.getAdapter();
            u84 u84Var = p94Var.n0;
            if (adapter == u84Var) {
                return u84Var.x;
            }
            return null;
        }
        zo9 adapter2 = p94Var.T.getAdapter();
        p84 p84Var = p94Var.W;
        if (adapter2 == p84Var) {
            return p84Var.w;
        }
        return null;
    }

    @Override
    public final void K(TLRPC.Document document) {
        d61 d61Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fi7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cn.g(valueOf)) {
            p94 p94Var = this.a;
            e eVar = p94Var.c2;
            if (eVar != null) {
                d61Var = d61.b0(eVar);
            } else {
                d61Var = new d61(p94Var.r, p94Var.d2);
            }
            d61Var.i(xo6.M0(2131751107, null)).j();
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
    public final void P(Object obj, Object obj2) {
        p94 p94Var = this.a;
        u64 u64Var = p94Var.l0;
        if (u64Var.getAdapter() != p94Var.r0 && u64Var.getAdapter() != p94Var.n0) {
            return;
        }
        p94Var.x1.e(obj, obj2);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void S() {
        this.a.W();
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet == null) {
            return;
        }
        this.a.x1.c(null, inputStickerSet, false);
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = u24.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!hwc.h(hwc.w0).p() || (f = hwc.h(hwc.w0).f()) == null) {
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
        return this.a.x1.a();
    }

    @Override
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override
    public final boolean d() {
        return this.a.x1.d();
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return this.a.x1.k();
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
        p94 p94Var = this.a;
        if (p94Var.c2 == null && p94Var.y0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        e eVar = this.a.c2;
        if (i == 2) {
            if ((eVar instanceof yx1) && ((yx1) eVar).T4()) {
                if (!hwc.h(hwc.w0).p()) {
                    if (((yx1) eVar).j() == null || !uwc.D(((yx1) eVar).j())) {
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
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.x(null, document, str, obj, null, z, i);
    }

    @Override
    public final void r(TLRPC.Document document) {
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
        p94 p94Var = this.a;
        iob.C0(p94Var.c2, x57.e0(p94Var.g1).o0(inputStickerSet, true), document);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = u24.h;
            hashMap.remove(str);
            ArrayList arrayList = u24.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                u24.a(u24.o[0]);
            }
            a84 a84Var = this.a.V;
            if (a84Var != null) {
                a84Var.F(false);
            }
        }
    }

    @Override
    public final void v() {
        c84 c84Var = this.a.T;
        if (c84Var != null && c84Var.j3 != null) {
            while (c84Var.j3.size() > 0) {
                b84 b84Var = (b84) c84Var.j3.valueAt(0);
                c84Var.j3.removeAt(0);
                if (b84Var != null) {
                    if (b84Var.d.getBackground() instanceof RippleDrawable) {
                        b84Var.d.getBackground().setState(new int[0]);
                    }
                    b84Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        d61 d61Var;
        p94 p94Var = this.a;
        FrameLayout frameLayout = p94Var.r;
        e eVar = p94Var.c2;
        h8c h8cVar = p94Var.d2;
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
        pq7.v1(p94Var.g1).A5(emojiStatus, null);
        j34 j34Var = new j34(this, obj, (byte) 2);
        if (document == null) {
            o51 o51Var = new o51(p94Var.getContext(), h8cVar);
            o51Var.b.setText(xo6.M0(2131745848, null));
            ImageView imageView = o51Var.a;
            imageView.setImageResource(2131232377);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            n9c.s(imageView, l8c.t9, h8cVar, PorterDuff.Mode.MULTIPLY);
            u51 u51Var = new u51(h8cVar, p94Var.getContext(), true);
            u51Var.b = j34Var;
            o51Var.setButton(u51Var);
            if (eVar != null) {
                w51.g(eVar, o51Var, 1500).j();
                return;
            } else {
                w51.f(frameLayout, o51Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            d61Var = d61.b0(eVar);
        } else {
            d61Var = new d61(frameLayout, h8cVar);
        }
        d61Var.r(document, xo6.M0(2131745098, null), xo6.M0(2131743331, null), j34Var).j();
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
        p94 p94Var = this.a;
        u64 u64Var = p94Var.l0;
        if (u64Var.getAdapter() == p94Var.r0) {
            p94Var.x1.u(null, obj, null, obj2, z, i, i2);
        } else if (u64Var.getAdapter() == p94Var.n0) {
            p94Var.x1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void A(String str) {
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
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }
}
