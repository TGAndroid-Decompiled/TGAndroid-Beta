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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v34 implements ky2 {
    public final t54 a;

    public v34(t54 t54Var) {
        this.a = t54Var;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final void E0(TLRPC.Document document) {
        e eVar = this.a.c2;
        if (eVar instanceof yv1) {
            ((yv1) eVar).Jb(document);
        }
    }

    @Override
    public final boolean F0() {
        return true;
    }

    @Override
    public final void G(TLRPC.Document document) {
        x7c x7cVar;
        int i = 0;
        while (true) {
            if (i < document.attributes.size()) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) && (x7cVar = documentAttribute.stickerset) != null) {
                    break;
                }
                i++;
            } else {
                x7cVar = null;
                break;
            }
        }
        t54 t54Var = this.a;
        tcb.C0(t54Var.c2, sy6.e0(t54Var.g1).o0(x7cVar, true), document);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return true;
    }

    @Override
    public final void M(TLRPC.Document document) {
        if (document != null) {
            String str = "animated_" + document.id;
            HashMap hashMap = nz3.h;
            hashMap.remove(str);
            ArrayList arrayList = nz3.i;
            arrayList.remove(str);
            if (hashMap.isEmpty() || arrayList.isEmpty()) {
                nz3.a(nz3.o[0]);
            }
            f44 f44Var = this.a.V;
            if (f44Var != null) {
                f44Var.F(false);
            }
        }
    }

    @Override
    public final void T1() {
        this.a.W();
    }

    @Override
    public final void V() {
        h44 h44Var = this.a.T;
        if (h44Var != null && h44Var.j3 != null) {
            while (h44Var.j3.size() > 0) {
                g44 g44Var = (g44) h44Var.j3.valueAt(0);
                h44Var.j3.removeAt(0);
                if (g44Var != null) {
                    if (g44Var.d.getBackground() instanceof RippleDrawable) {
                        g44Var.d.getBackground().setState(new int[0]);
                    }
                    g44Var.d.setPressed(false);
                }
            }
        }
    }

    @Override
    public final void X0(TLRPC.Document document) {
        ?? tLMethod = new TLMethod();
        tLMethod.sticker = sy6.d0(document, "").document;
        ConnectionsManager.getInstance(this.a.g1).sendRequest(tLMethod, new fg(this, (byte) 23));
    }

    @Override
    public final String Z0(boolean z) {
        t54 t54Var = this.a;
        if (z) {
            of9 adapter = t54Var.l0.getAdapter();
            z44 z44Var = t54Var.n0;
            if (adapter == z44Var) {
                return z44Var.x;
            }
            return null;
        }
        of9 adapter2 = t54Var.T.getAdapter();
        u44 u44Var = t54Var.W;
        if (adapter2 == u44Var) {
            return u44Var.w;
        }
        return null;
    }

    @Override
    public final long a() {
        return this.a.x1.a();
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        if (document != null) {
            ArrayList arrayList = nz3.i;
            if (arrayList.contains("animated_" + document.id)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return this.a.x1.b();
    }

    @Override
    public final boolean e() {
        return this.a.x1.e();
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void g0(TLRPC.Document document) {
        TLRPC.EmojiStatus emojiStatus;
        Object obj;
        u41 u41Var;
        t54 t54Var = this.a;
        FrameLayout frameLayout = t54Var.r;
        e eVar = t54Var.c2;
        wie wieVar = t54Var.d2;
        if (document == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = document.id;
            emojiStatus = tL_emojiStatus;
        }
        qzc f = b6f.h(b6f.w0).f();
        if (f == null) {
            obj = new TLRPC.TL_emojiStatusEmpty();
        } else {
            obj = f.emoji_status;
        }
        gj7.w1(t54Var.g1).C5(emojiStatus, null);
        b04 b04Var = new b04(this, obj, (byte) 2);
        if (document == null) {
            f41 f41Var = new f41(t54Var.getContext(), wieVar);
            f41Var.b.setText(ki6.M0(2131745851, null));
            ImageView imageView = f41Var.a;
            imageView.setImageResource(2131232377);
            imageView.setScaleX(0.8f);
            imageView.setScaleY(0.8f);
            cke.s(imageView, aje.t9, wieVar, PorterDuff.Mode.MULTIPLY);
            l41 l41Var = new l41(wieVar, t54Var.getContext(), true);
            l41Var.b = b04Var;
            f41Var.setButton(l41Var);
            if (eVar != null) {
                n41.g(eVar, f41Var, 1500).j();
                return;
            } else {
                n41.f(frameLayout, f41Var, 1500).j();
                return;
            }
        }
        if (eVar != null) {
            u41Var = u41.b0(eVar);
        } else {
            u41Var = new u41(frameLayout, wieVar);
        }
        u41Var.r(document, ki6.M0(2131745101, null), ki6.M0(2131743334, null), b04Var).j();
    }

    @Override
    public final void h1(TLRPC.Document document) {
        u41 u41Var;
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(xa7.V(document));
        valueOf.setSpan(new nn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (nm.g(valueOf)) {
            t54 t54Var = this.a;
            e eVar = t54Var.c2;
            if (eVar != null) {
                u41Var = u41.b0(eVar);
            } else {
                u41Var = new u41(t54Var.r, t54Var.d2);
            }
            u41Var.i(ki6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return this.a.x1.i();
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        qzc f;
        boolean z;
        if (!b6f.h(b6f.w0).p() || (f = b6f.h(b6f.w0).f()) == null) {
            return null;
        }
        Long h = n6f.h(f);
        if (document != null && (h == null || h.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final boolean n0() {
        return true;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override
    public final boolean q() {
        t54 t54Var = this.a;
        if (t54Var.c2 == null && t54Var.y0) {
            return false;
        }
        return true;
    }

    @Override
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
        t54 t54Var = this.a;
        j34 j34Var = t54Var.l0;
        if (j34Var.getAdapter() == t54Var.r0) {
            t54Var.x1.t(null, obj, null, obj2, z, i, i2);
        } else if (j34Var.getAdapter() == t54Var.n0) {
            t54Var.x1.t(null, obj, null, obj2, z, i, i2);
        }
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        e eVar = this.a.c2;
        if (i == 2) {
            if ((eVar instanceof yv1) && ((yv1) eVar).U4()) {
                if (!b6f.h(b6f.w0).p()) {
                    if (((yv1) eVar).i() == null || !n6f.D(((yv1) eVar).i())) {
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
    public final void w1(Object obj, Object obj2) {
        t54 t54Var = this.a;
        j34 j34Var = t54Var.l0;
        if (j34Var.getAdapter() != t54Var.r0 && j34Var.getAdapter() != t54Var.n0) {
            return;
        }
        t54Var.x1.c(obj, obj2);
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.x1.w(null, document, str, obj, null, z, i);
    }

    @Override
    public final void y(x7c x7cVar, boolean z) {
        if (x7cVar == null) {
            return;
        }
        this.a.x1.l(null, x7cVar, false);
    }

    @Override
    public final xa7 z0() {
        return null;
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void q1(ofa ofaVar) {
    }

    @Override
    public final void u0(String str) {
    }

    @Override
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }
}
