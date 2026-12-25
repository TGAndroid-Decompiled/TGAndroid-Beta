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
public final class k74 implements l13 {
    public final n94 a;

    public k74(n94 n94Var) {
        this.a = n94Var;
    }

    @Override
    public final qh7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof wx1) {
            ((wx1) eVar).Gb(document);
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
        tLMethod_stickers_removeStickerFromSet.sticker = i57.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tLMethod_stickers_removeStickerFromSet, new ug(this, (byte) 23));
    }

    @Override
    public final String I(boolean z) {
        n94 n94Var = this.a;
        if (z) {
            zn9 adapter = n94Var.l0.getAdapter();
            s84 s84Var = n94Var.n0;
            if (adapter == s84Var) {
                return s84Var.x;
            }
            return null;
        }
        zn9 adapter2 = n94Var.T.getAdapter();
        n84 n84Var = n94Var.W;
        if (adapter2 == n84Var) {
            return n84Var.w;
        }
        return null;
    }

    @Override
    public final void K(TLRPC.Document document) {
        b61 b61Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(qh7.V(document));
        valueOf.setSpan(new co(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (cn.g(valueOf)) {
            n94 n94Var = this.a;
            e eVar = n94Var.c2;
            if (eVar != null) {
                b61Var = b61.b0(eVar);
            } else {
                b61Var = new b61(n94Var.r, n94Var.d2);
            }
            b61Var.i(uo6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final d76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void P(Object obj, Object obj2) {
        n94 n94Var = this.a;
        s64 s64Var = n94Var.l0;
        if (s64Var.getAdapter() != n94Var.r0 && s64Var.getAdapter() != n94Var.n0) {
            return;
        }
        n94Var.x1.e(obj, obj2);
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
            ArrayList arrayList = s24.i;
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
        if (!yuc.h(yuc.w0).p() || (f = yuc.h(yuc.w0).f()) == null) {
            return null;
        }
        Long i = lvc.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean Z() {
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
        n94 n94Var = this.a;
        if (n94Var.c2 == null && n94Var.y0) {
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
            if ((eVar instanceof wx1) && ((wx1) eVar).T4()) {
                if (!yuc.h(yuc.w0).p()) {
                    if (((wx1) eVar).j() == null || !lvc.D(((wx1) eVar).j())) {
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
        n94 n94Var = this.a;
        jnb.C0(n94Var.c2, i57.e0(n94Var.g1).o0(inputStickerSet, true), document);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = s24.h;
            hashMap.remove(str);
            ArrayList arrayList = s24.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                s24.a(s24.o[0]);
            }
            y74 y74Var = this.a.V;
            if (y74Var != null) {
                y74Var.F(false);
            }
        }
    }

    @Override
    public final void v() {
        a84 a84Var = this.a.T;
        if (a84Var != null && a84Var.j3 != null) {
            while (a84Var.j3.size() > 0) {
                z74 z74Var = (z74) a84Var.j3.valueAt(0);
                a84Var.j3.removeAt(0);
                if (z74Var != null) {
                    if (z74Var.d.getBackground() instanceof RippleDrawable) {
                        z74Var.d.getBackground().setState(new int[0]);
                    }
                    z74Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void w(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        b61 b61Var;
        n94 n94Var = this.a;
        FrameLayout frameLayout = n94Var.r;
        e eVar = n94Var.c2;
        z6c z6cVar = n94Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = yuc.h(yuc.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        cq7.w1(n94Var.g1).B5(emojiStatus, null);
        h34 h34Var = new h34(this, obj, (byte) 2);
        if (document == null) {
            m51 m51Var = new m51(n94Var.getContext(), z6cVar);
            m51Var.b.setText(uo6.M0(2131745851, null));
            ImageView imageView = m51Var.a;
            imageView.setImageResource(2131232377);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            f8c.s(imageView, d7c.t9, z6cVar, PorterDuff.Mode.MULTIPLY);
            s51 s51Var = new s51(z6cVar, n94Var.getContext(), true);
            s51Var.b = h34Var;
            m51Var.setButton(s51Var);
            if (eVar != null) {
                u51.g(eVar, m51Var, 1500).j();
                return;
            } else {
                u51.f(frameLayout, m51Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            b61Var = b61.b0(eVar);
        } else {
            b61Var = new b61(frameLayout, z6cVar);
        }
        b61Var.r(document, uo6.M0(2131745101, null), uo6.M0(2131743334, null), h34Var).j();
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
        n94 n94Var = this.a;
        s64 s64Var = n94Var.l0;
        if (s64Var.getAdapter() == n94Var.r0) {
            n94Var.x1.u(null, obj, null, obj2, z, i, i2);
        } else if (s64Var.getAdapter() == n94Var.n0) {
            n94Var.x1.u(null, obj, null, obj2, z, i, i2);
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
    public final void O(xoa xoaVar) {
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
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }
}
