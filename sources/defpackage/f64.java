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
public final class f64 implements l03 {
    public final i84 a;

    public f64(i84 i84Var) {
        this.a = i84Var;
    }

    @Override
    public final ug7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof zw1) {
            ((zw1) eVar).Cb(document);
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
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = l47.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tL_stickers_removeStickerFromSet, new uf(this, (byte) 23));
    }

    @Override
    public final String I(boolean z) {
        i84 i84Var = this.a;
        if (z) {
            gn9 adapter = i84Var.l0.getAdapter();
            n74 n74Var = i84Var.n0;
            if (adapter == n74Var) {
                return n74Var.x;
            }
            return null;
        }
        gn9 adapter2 = i84Var.T.getAdapter();
        i74 i74Var = i84Var.W;
        if (adapter2 == i74Var) {
            return i74Var.w;
        }
        return null;
    }

    @Override
    public final void J(TLRPC.Document document) {
        d51 d51Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ug7.U(document));
        valueOf.setSpan(new cn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cm.g(valueOf)) {
            i84 i84Var = this.a;
            e eVar = i84Var.c2;
            if (eVar != null) {
                d51Var = d51.b0(eVar);
            } else {
                d51Var = new d51(i84Var.r, i84Var.d2);
            }
            d51Var.i(on6.M0(2131751143, null)).j();
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void P(Object obj, Object obj2) {
        i84 i84Var = this.a;
        n54 n54Var = i84Var.l0;
        if (n54Var.getAdapter() != i84Var.r0 && n54Var.getAdapter() != i84Var.n0) {
            return;
        }
        i84Var.x1.e(obj, obj2);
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
            ArrayList arrayList = m14.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final Boolean W(TLRPC.Document document) {
        TLRPC.User f;
        boolean z;
        if (!ztc.h(ztc.w0).p() || (f = ztc.h(ztc.w0).f()) == null) {
            return null;
        }
        Long i = muc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean X() {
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
        i84 i84Var = this.a;
        if (i84Var.c2 == null && i84Var.y0) {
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
            if ((eVar instanceof zw1) && ((zw1) eVar).T4()) {
                if (!ztc.h(ztc.w0).p()) {
                    if (((zw1) eVar).j() == null || !muc.D(((zw1) eVar).j())) {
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
        i84 i84Var = this.a;
        lmb.B0(i84Var.c2, l47.d0(i84Var.g1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = m14.h;
            hashMap.remove(str);
            ArrayList arrayList = m14.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                m14.a(m14.o[0]);
            }
            t64 t64Var = this.a.V;
            if (t64Var != null) {
                t64Var.F(false);
            }
        }
    }

    @Override
    public final void v() {
        v64 v64Var = this.a.T;
        if (v64Var != null && v64Var.k3 != null) {
            while (v64Var.k3.size() > 0) {
                u64 u64Var = (u64) v64Var.k3.valueAt(0);
                v64Var.k3.removeAt(0);
                if (u64Var != null) {
                    if (u64Var.d.getBackground() instanceof RippleDrawable) {
                        u64Var.d.getBackground().setState(new int[0]);
                    }
                    u64Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        d51 d51Var;
        i84 i84Var = this.a;
        FrameLayout frameLayout = i84Var.r;
        e eVar = i84Var.c2;
        f6c f6cVar = i84Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ztc.h(ztc.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ep7.s1(i84Var.g1).w5(emojiStatus, null);
        s34 s34Var = new s34(this, obj, (byte) 1);
        if (document == null) {
            o41 o41Var = new o41(i84Var.getContext(), f6cVar);
            o41Var.b.setText(on6.M0(2131745893, null));
            ImageView imageView = o41Var.a;
            imageView.setImageResource(2131232376);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            m7c.s(imageView, j6c.t9, f6cVar, PorterDuff.Mode.MULTIPLY);
            u41 u41Var = new u41(f6cVar, i84Var.getContext(), true);
            u41Var.b = s34Var;
            o41Var.setButton(u41Var);
            if (eVar != null) {
                w41.g(eVar, o41Var, 1500).j();
                return;
            } else {
                w41.f(frameLayout, o41Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            d51Var = d51.b0(eVar);
        } else {
            d51Var = new d51(frameLayout, f6cVar);
        }
        d51Var.r(document, on6.M0(2131745143, null), on6.M0(2131743407, null), s34Var).j();
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
        i84 i84Var = this.a;
        n54 n54Var = i84Var.l0;
        if (n54Var.getAdapter() == i84Var.r0) {
            i84Var.x1.u(null, obj, null, obj2, z, i, i2);
        } else if (n54Var.getAdapter() == i84Var.n0) {
            i84Var.x1.u(null, obj, null, obj2, z, i, i2);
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
    public final void O(goa goaVar) {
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
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }
}
