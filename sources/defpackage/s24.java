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
public final class s24 implements ry2 {
    public final w44 a;

    public s24(w44 w44Var) {
        this.a = w44Var;
    }

    @Override
    public final boolean A(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void B(TLRPC.Document document) {
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = yw6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new nf(this, (byte) 23));
    }

    @Override
    public final String D(boolean z) {
        w44 w44Var = this.a;
        if (z) {
            ie9 adapter = w44Var.i0.getAdapter();
            b44 b44Var = w44Var.k0;
            if (adapter == b44Var) {
                return b44Var.x;
            }
            return null;
        }
        ie9 adapter2 = w44Var.Q.getAdapter();
        w34 w34Var = w44Var.T;
        if (adapter2 == w34Var) {
            return w34Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        h41 h41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(k97.U(document));
        valueOf.setSpan(new um(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (ul.g(valueOf)) {
            w44 w44Var = this.a;
            e eVar = w44Var.Z1;
            if (eVar != null) {
                h41Var = h41.b0(eVar);
            } else {
                h41Var = new h41(w44Var.r, w44Var.a2);
            }
            h41Var.i(fg6.M0(2131751142, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(Object obj, Object obj2) {
        w44 w44Var = this.a;
        z14 z14Var = w44Var.i0;
        if (z14Var.getAdapter() != w44Var.o0 && z14Var.getAdapter() != w44Var.k0) {
            return;
        }
        w44Var.u1.e(obj, obj2);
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
            ArrayList arrayList = yx3.i;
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
        if (!uic.h(uic.t0).p() || (f = uic.h(uic.t0).f()) == null) {
            return null;
        }
        Long i = ijc.i(f);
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
        w44 w44Var = this.a;
        if (w44Var.Z1 == null && w44Var.v0) {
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
            if ((eVar instanceof gw1) && ((gw1) eVar).N4()) {
                if (!uic.h(uic.t0).p()) {
                    if (((gw1) eVar).i() == null || !ijc.D(((gw1) eVar).i())) {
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
        w44 w44Var = this.a;
        icb.B0(w44Var.Z1, yw6.d0(w44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = yx3.h;
            hashMap.remove(str);
            ArrayList arrayList = yx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                yx3.a(yx3.o[0]);
            }
            g34 g34Var = this.a.S;
            if (g34Var != null) {
                g34Var.F(false);
            }
        }
    }

    @Override
    public final void q() {
        j34 j34Var = this.a.Q;
        if (j34Var != null && j34Var.n3 != null) {
            while (j34Var.n3.size() > 0) {
                i34 i34Var = (i34) j34Var.n3.valueAt(0);
                j34Var.n3.removeAt(0);
                if (i34Var != null) {
                    if (i34Var.d.getBackground() instanceof RippleDrawable) {
                        i34Var.d.getBackground().setState(new int[0]);
                    }
                    i34Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        h41 h41Var;
        w44 w44Var = this.a;
        FrameLayout frameLayout = w44Var.r;
        e eVar = w44Var.Z1;
        nvb nvbVar = w44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = uic.h(uic.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        qh7.s1(w44Var.d1).w5(emojiStatus, null);
        h24 h24Var = new h24(this, obj, (byte) 0);
        if (document == null) {
            r31 r31Var = new r31(w44Var.getContext(), nvbVar);
            r31Var.b.setText(fg6.M0(2131745962, null));
            ImageView imageView = r31Var.a;
            imageView.setImageResource(2131232370);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            qwb.s(imageView, svb.z9, nvbVar, PorterDuff.Mode.MULTIPLY);
            x31 x31Var = new x31(nvbVar, w44Var.getContext(), true);
            x31Var.b = h24Var;
            r31Var.setButton(x31Var);
            if (eVar != null) {
                z31.g(eVar, r31Var, 1500).j();
                return;
            } else {
                z31.f(frameLayout, r31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            h41Var = h41.b0(eVar);
        } else {
            h41Var = new h41(frameLayout, nvbVar);
        }
        h41Var.r(document, fg6.M0(2131745218, null), fg6.M0(2131743482, null), h24Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        w44 w44Var = this.a;
        z14 z14Var = w44Var.i0;
        if (z14Var.getAdapter() == w44Var.o0) {
            w44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (z14Var.getAdapter() == w44Var.k0) {
            w44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final k97 w() {
        return null;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).yb(document);
        }
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void J(oea oeaVar) {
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
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }
}
