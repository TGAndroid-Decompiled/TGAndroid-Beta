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
public final class n24 implements my2 {
    public final r44 a;

    public n24(r44 r44Var) {
        this.a = r44Var;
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
        tL_stickers_removeStickerFromSet.sticker = gw6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new ff(this, (byte) 23));
    }

    @Override
    public final String D(boolean z) {
        r44 r44Var = this.a;
        if (z) {
            rc9 adapter = r44Var.i0.getAdapter();
            w34 w34Var = r44Var.k0;
            if (adapter == w34Var) {
                return w34Var.x;
            }
            return null;
        }
        rc9 adapter2 = r44Var.Q.getAdapter();
        r34 r34Var = r44Var.T;
        if (adapter2 == r34Var) {
            return r34Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        b41 b41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(s87.U(document));
        valueOf.setSpan(new om(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ol.g(valueOf)) {
            r44 r44Var = this.a;
            e eVar = r44Var.Z1;
            if (eVar != null) {
                b41Var = b41.b0(eVar);
            } else {
                b41Var = new b41(r44Var.r, r44Var.a2);
            }
            b41Var.i(of6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final by5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        r44 r44Var = this.a;
        u14 u14Var = r44Var.i0;
        if (u14Var.getAdapter() != r44Var.o0 && u14Var.getAdapter() != r44Var.k0) {
            return;
        }
        r44Var.u1.e(obj, obj2);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void P() {
        this.a.X();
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
            ArrayList arrayList = sx3.i;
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
        if (!xgc.h(xgc.t0).p() || (f = xgc.h(xgc.t0).f()) == null) {
            return null;
        }
        Long i = lhc.i(f);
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
        r44 r44Var = this.a;
        if (r44Var.Z1 == null && r44Var.v0) {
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
            if ((eVar instanceof bw1) && ((bw1) eVar).N4()) {
                if (!xgc.h(xgc.t0).p()) {
                    if (((bw1) eVar).i() == null || !lhc.D(((bw1) eVar).i())) {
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
        r44 r44Var = this.a;
        mab.B0(r44Var.Z1, gw6.d0(r44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = sx3.h;
            hashMap.remove(str);
            ArrayList arrayList = sx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                sx3.a(sx3.o[0]);
            }
            b34 b34Var = this.a.S;
            if (b34Var != null) {
                b34Var.F(false);
            }
        }
    }

    @Override
    public final void q() {
        e34 e34Var = this.a.Q;
        if (e34Var != null && e34Var.m3 != null) {
            while (e34Var.m3.size() > 0) {
                d34 d34Var = (d34) e34Var.m3.valueAt(0);
                e34Var.m3.removeAt(0);
                if (d34Var != null) {
                    if (d34Var.d.getBackground() instanceof RippleDrawable) {
                        d34Var.d.getBackground().setState(new int[0]);
                    }
                    d34Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        b41 b41Var;
        r44 r44Var = this.a;
        FrameLayout frameLayout = r44Var.r;
        e eVar = r44Var.Z1;
        rtb rtbVar = r44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = xgc.h(xgc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        yg7.s1(r44Var.d1).u5(emojiStatus, null);
        c24 c24Var = new c24(this, obj, (byte) 0);
        if (document == null) {
            l31 l31Var = new l31(r44Var.getContext(), rtbVar);
            l31Var.b.setText(of6.M0(2131746001, null));
            ImageView imageView = l31Var.a;
            imageView.setImageResource(2131232370);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            uub.s(imageView, wtb.z9, rtbVar, PorterDuff.Mode.MULTIPLY);
            r31 r31Var = new r31(rtbVar, r44Var.getContext(), true);
            r31Var.b = c24Var;
            l31Var.setButton(r31Var);
            if (eVar != null) {
                t31.g(eVar, l31Var, 1500).j();
                return;
            } else {
                t31.f(frameLayout, l31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            b41Var = b41.b0(eVar);
        } else {
            b41Var = new b41(frameLayout, rtbVar);
        }
        b41Var.r(document, of6.M0(2131745260, null), of6.M0(2131743526, null), c24Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        r44 r44Var = this.a;
        u14 u14Var = r44Var.i0;
        if (u14Var.getAdapter() == r44Var.o0) {
            r44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (u14Var.getAdapter() == r44Var.k0) {
            r44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final s87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof bw1) {
            ((bw1) eVar).yb(document);
        }
    }

    @Override
    public final void K(vca vcaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }
}
