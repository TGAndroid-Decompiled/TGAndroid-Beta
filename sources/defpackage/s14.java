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
public final class s14 implements tx2 {
    public final w34 a;

    public s14(w34 w34Var) {
        this.a = w34Var;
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
        tL_stickers_removeStickerFromSet.sticker = nv6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new xe(this, (byte) 23));
    }

    @Override
    public final String D(boolean z) {
        w34 w34Var = this.a;
        if (z) {
            cc9 adapter = w34Var.i0.getAdapter();
            b34 b34Var = w34Var.k0;
            if (adapter == b34Var) {
                return b34Var.x;
            }
            return null;
        }
        cc9 adapter2 = w34Var.Q.getAdapter();
        w24 w24Var = w34Var.T;
        if (adapter2 == w24Var) {
            return w24Var.w;
        }
        return null;
    }

    @Override
    public final void F(TLRPC.Document document) {
        p31 p31Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.U(document));
        valueOf.setSpan(new gm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (gl.g(valueOf)) {
            w34 w34Var = this.a;
            e eVar = w34Var.Z1;
            if (eVar != null) {
                p31Var = p31.b0(eVar);
            } else {
                p31Var = new p31(w34Var.r, w34Var.a2);
            }
            p31Var.i(ue6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final hx5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        w34 w34Var = this.a;
        z04 z04Var = w34Var.i0;
        if (z04Var.getAdapter() != w34Var.o0 && z04Var.getAdapter() != w34Var.k0) {
            return;
        }
        w34Var.u1.e(obj, obj2);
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
            ArrayList arrayList = yw3.i;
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
        if (!dgc.h(dgc.t0).p() || (f = dgc.h(dgc.t0).f()) == null) {
            return null;
        }
        Long i = rgc.i(f);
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
        w34 w34Var = this.a;
        if (w34Var.Z1 == null && w34Var.v0) {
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
            if ((eVar instanceof ov1) && ((ov1) eVar).N4()) {
                if (!dgc.h(dgc.t0).p()) {
                    if (((ov1) eVar).i() == null || !rgc.D(((ov1) eVar).i())) {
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
        w34 w34Var = this.a;
        u9b.B0(w34Var.Z1, nv6.d0(w34Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = yw3.h;
            hashMap.remove(str);
            ArrayList arrayList = yw3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                yw3.a(yw3.o[0]);
            }
            g24 g24Var = this.a.S;
            if (g24Var != null) {
                g24Var.F(false);
            }
        }
    }

    @Override
    public final void q() {
        j24 j24Var = this.a.Q;
        if (j24Var != null && j24Var.m3 != null) {
            while (j24Var.m3.size() > 0) {
                i24 i24Var = (i24) j24Var.m3.valueAt(0);
                j24Var.m3.removeAt(0);
                if (i24Var != null) {
                    if (i24Var.d.getBackground() instanceof RippleDrawable) {
                        i24Var.d.getBackground().setState(new int[0]);
                    }
                    i24Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        p31 p31Var;
        w34 w34Var = this.a;
        FrameLayout frameLayout = w34Var.r;
        e eVar = w34Var.Z1;
        atb atbVar = w34Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = dgc.h(dgc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        fg7.s1(w34Var.d1).v5(emojiStatus, null);
        h14 h14Var = new h14(this, obj, (byte) 0);
        if (document == null) {
            z21 z21Var = new z21(w34Var.getContext(), atbVar);
            z21Var.b.setText(ue6.M0(2131746004, null));
            ImageView imageView = z21Var.a;
            imageView.setImageResource(2131232370);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            cub.s(imageView, etb.z9, atbVar, PorterDuff.Mode.MULTIPLY);
            f31 f31Var = new f31(atbVar, w34Var.getContext(), true);
            f31Var.b = h14Var;
            z21Var.setButton(f31Var);
            if (eVar != null) {
                h31.g(eVar, z21Var, 1500).j();
                return;
            } else {
                h31.f(frameLayout, z21Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            p31Var = p31.b0(eVar);
        } else {
            p31Var = new p31(frameLayout, atbVar);
        }
        p31Var.r(document, ue6.M0(2131745263, null), ue6.M0(2131743530, null), h14Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        w34 w34Var = this.a;
        z04 z04Var = w34Var.i0;
        if (z04Var.getAdapter() == w34Var.o0) {
            w34Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (z04Var.getAdapter() == w34Var.k0) {
            w34Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final z77 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof ov1) {
            ((ov1) eVar).yb(document);
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void K(hca hcaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }
}
