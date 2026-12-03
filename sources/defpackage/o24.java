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
public final class o24 implements ny2 {
    public final s44 a;

    public o24(s44 s44Var) {
        this.a = s44Var;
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
        tL_stickers_removeStickerFromSet.sticker = iw6.c0(document, "").document;
        ConnectionsManager.getInstance(this.a.d1).sendRequest(tL_stickers_removeStickerFromSet, new gf(this, (byte) 23));
    }

    @Override
    public final String D(boolean z) {
        s44 s44Var = this.a;
        if (z) {
            sc9 adapter = s44Var.i0.getAdapter();
            x34 x34Var = s44Var.k0;
            if (adapter == x34Var) {
                return x34Var.x;
            }
            return null;
        }
        sc9 adapter2 = s44Var.Q.getAdapter();
        s34 s34Var = s44Var.T;
        if (adapter2 == s34Var) {
            return s34Var.w;
        }
        return null;
    }

    @Override
    public final void G(TLRPC.Document document) {
        c41 c41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(u87.U(document));
        valueOf.setSpan(new pm(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pl.g(valueOf)) {
            s44 s44Var = this.a;
            e eVar = s44Var.Z1;
            if (eVar != null) {
                c41Var = c41.b0(eVar);
            } else {
                c41Var = new c41(s44Var.r, s44Var.a2);
            }
            c41Var.i(qf6.M0(2131751141, null)).j();
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final dy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void L(Object obj, Object obj2) {
        s44 s44Var = this.a;
        v14 v14Var = s44Var.i0;
        if (v14Var.getAdapter() != s44Var.o0 && v14Var.getAdapter() != s44Var.k0) {
            return;
        }
        s44Var.u1.e(obj, obj2);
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
            ArrayList arrayList = tx3.i;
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
        if (!ygc.h(ygc.t0).p() || (f = ygc.h(ygc.t0).f()) == null) {
            return null;
        }
        Long i = mhc.i(f);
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
        s44 s44Var = this.a;
        if (s44Var.Z1 == null && s44Var.v0) {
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
            if ((eVar instanceof cw1) && ((cw1) eVar).N4()) {
                if (!ygc.h(ygc.t0).p()) {
                    if (((cw1) eVar).i() == null || !mhc.D(((cw1) eVar).i())) {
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
        s44 s44Var = this.a;
        nab.B0(s44Var.Z1, iw6.d0(s44Var.d1).n0(inputStickerSet, true), document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void o(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = tx3.h;
            hashMap.remove(str);
            ArrayList arrayList = tx3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                tx3.a(tx3.o[0]);
            }
            c34 c34Var = this.a.S;
            if (c34Var != null) {
                c34Var.F(false);
            }
        }
    }

    @Override
    public final void q() {
        f34 f34Var = this.a.Q;
        if (f34Var != null && f34Var.m3 != null) {
            while (f34Var.m3.size() > 0) {
                e34 e34Var = (e34) f34Var.m3.valueAt(0);
                f34Var.m3.removeAt(0);
                if (e34Var != null) {
                    if (e34Var.d.getBackground() instanceof RippleDrawable) {
                        e34Var.d.getBackground().setState(new int[0]);
                    }
                    e34Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void r(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        c41 c41Var;
        s44 s44Var = this.a;
        FrameLayout frameLayout = s44Var.r;
        e eVar = s44Var.Z1;
        stb stbVar = s44Var.a2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        TLRPC.User f = ygc.h(ygc.t0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        ah7.s1(s44Var.d1).w5(emojiStatus, null);
        d24 d24Var = new d24(this, obj, (byte) 0);
        if (document == null) {
            m31 m31Var = new m31(s44Var.getContext(), stbVar);
            m31Var.b.setText(qf6.M0(2131746001, null));
            ImageView imageView = m31Var.a;
            imageView.setImageResource(2131232370);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            uub.s(imageView, wtb.z9, stbVar, PorterDuff.Mode.MULTIPLY);
            s31 s31Var = new s31(stbVar, s44Var.getContext(), true);
            s31Var.b = d24Var;
            m31Var.setButton(s31Var);
            if (eVar != null) {
                u31.g(eVar, m31Var, 1500).j();
                return;
            } else {
                u31.f(frameLayout, m31Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            c41Var = c41.b0(eVar);
        } else {
            c41Var = new c41(frameLayout, stbVar);
        }
        c41Var.r(document, qf6.M0(2131745257, null), qf6.M0(2131743523, null), d24Var).j();
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
        s44 s44Var = this.a;
        v14 v14Var = s44Var.i0;
        if (v14Var.getAdapter() == s44Var.o0) {
            s44Var.u1.u(null, obj, null, obj2, z, i, i2);
        } else if (v14Var.getAdapter() == s44Var.k0) {
            s44Var.u1.u(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final u87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void z(TLRPC.Document document) {
        e eVar = this.a.Z1;
        if (eVar instanceof cw1) {
            ((cw1) eVar).yb(document);
        }
    }

    @Override
    public final void K(wca wcaVar) {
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
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
    }
}
