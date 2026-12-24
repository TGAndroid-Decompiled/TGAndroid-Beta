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
public final class k34 implements dz2 {
    public final n54 a;

    public k34(n54 n54Var) {
        this.a = n54Var;
    }

    @Override
    public final void A(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).xb(document);
        }
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void D(TLRPC.Document document) {
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = uz6.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tLMethod_stickers_removeStickerFromSet, new tf(this, (byte) 23));
    }

    @Override
    public final String E(boolean z) {
        n54 n54Var = this.a;
        if (z) {
            gi9 adapter = n54Var.i0.getAdapter();
            s44 s44Var = n54Var.k0;
            if (adapter == s44Var) {
                return s44Var.x;
            }
            return null;
        }
        gi9 adapter2 = n54Var.Q.getAdapter();
        n44 n44Var = n54Var.T;
        if (adapter2 == n44Var) {
            return n44Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        j41 j41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fc7.V(document));
        valueOf.setSpan(new bn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (bm.g(valueOf)) {
            n54 n54Var = this.a;
            e eVar = n54Var.Z1;
            if (eVar != null) {
                j41Var = j41.b0(eVar);
            } else {
                j41Var = new j41(n54Var.r, n54Var.a2);
            }
            j41Var.i(wi6.M0(2131751140, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final g16 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        n54 n54Var = this.a;
        r24 r24Var = n54Var.i0;
        if (r24Var.getAdapter() != n54Var.o0 && r24Var.getAdapter() != n54Var.k0) {
            return;
        }
        n54Var.u1.e(obj, obj2);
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
            ArrayList arrayList = sy3.i;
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
        if (!znc.h(znc.t0).p() || (f = znc.h(znc.t0).f()) == null) {
            return null;
        }
        Long i = moc.i(f);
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
        n54 n54Var = this.a;
        if (n54Var.Z1 == null && n54Var.v0) {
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
            if ((eVar instanceof zv1) && ((zv1) eVar).M4()) {
                if (!znc.h(znc.t0).p()) {
                    if (((zv1) eVar).i() == null || !moc.D(((zv1) eVar).i())) {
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
        n54 n54Var = this.a;
        ngb.C0(n54Var.Z1, uz6.e0(n54Var.d1).o0(inputStickerSet, true), document);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = sy3.h;
            hashMap.remove(str);
            ArrayList arrayList = sy3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                sy3.a(sy3.o[0]);
            }
            y34 y34Var = this.a.S;
            if (y34Var != null) {
                y34Var.F(false);
            }
        }
    }

    @Override
    public final void r() {
        a44 a44Var = this.a.Q;
        if (a44Var != null && a44Var.g3 != null) {
            while (a44Var.g3.size() > 0) {
                z34 z34Var = (z34) a44Var.g3.valueAt(0);
                a44Var.g3.removeAt(0);
                if (z34Var != null) {
                    if (z34Var.d.getBackground() instanceof RippleDrawable) {
                        z34Var.d.getBackground().setState(new int[0]);
                    }
                    z34Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void s(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        j41 j41Var;
        n54 n54Var = this.a;
        FrameLayout frameLayout = n54Var.r;
        e eVar = n54Var.Z1;
        k0c k0cVar = n54Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = znc.h(znc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        pk7.u1(n54Var.d1).y5(emojiStatus, null);
        uj3 uj3Var = new uj3(this, obj, (byte) 29);
        if (document == null) {
            t31 t31Var = new t31(n54Var.getContext(), k0cVar);
            t31Var.b.setText(wi6.M0(2131745879, null));
            ImageView imageView = t31Var.a;
            imageView.setImageResource(2131232376);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            r1c.s(imageView, p0c.t9, k0cVar, PorterDuff.Mode.MULTIPLY);
            z31 z31Var = new z31(k0cVar, n54Var.getContext(), true);
            z31Var.b = uj3Var;
            t31Var.setButton(z31Var);
            if (eVar != null) {
                b41.g(eVar, t31Var, 1500).j();
                return;
            } else {
                b41.f(frameLayout, t31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            j41Var = j41.b0(eVar);
        } else {
            j41Var = new j41(frameLayout, k0cVar);
        }
        j41Var.r(document, wi6.M0(2131745129, null), wi6.M0(2131743362, null), uj3Var).j();
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
        n54 n54Var = this.a;
        r24 r24Var = n54Var.i0;
        if (r24Var.getAdapter() == n54Var.o0) {
            n54Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (r24Var.getAdapter() == n54Var.k0) {
            n54Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final fc7 y() {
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
    public final void K(iia iiaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }
}
