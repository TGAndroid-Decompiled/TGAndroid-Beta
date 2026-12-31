package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b04 implements xw2 {
    public final l04 a;

    public b04(l04 l04Var) {
        this.a = l04Var;
    }

    @Override
    public final void C0(TLRPC.Document document) {
        l04 l04Var = this.a;
        e eVar = l04Var.l1;
        if (eVar instanceof wu1) {
            ((wu1) eVar).Jb(document);
        }
        l04Var.B0();
        l04Var.dismiss();
    }

    @Override
    public final boolean D0() {
        return false;
    }

    @Override
    public final boolean H0(TLRPC.Document document) {
        if (zhf.h(zhf.w0).p() && z77.T2(document)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final String V0(boolean z) {
        return null;
    }

    @Override
    public final boolean V1(TLRPC.Document document) {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void b1(TLRPC.Document document) {
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.V(document));
        valueOf.setSpan(new pn(document, (Paint.FontMetricsInt) null), 0, valueOf.length(), 33);
        if (pm.g(valueOf)) {
            l04 l04Var = this.a;
            new j41((FrameLayout) l04Var.b, l04Var.K0).i(rf6.M0(2131751107, null)).j();
        }
    }

    @Override
    public final Boolean b2(TLRPC.Document document) {
        s8d f;
        boolean z;
        if (!zhf.h(zhf.w0).p() || !z77.T2(document) || (f = zhf.h(zhf.w0).f()) == null) {
            return null;
        }
        Long i = iif.i(f);
        if (document != null && (i == null || i.longValue() != document.id)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final boolean e() {
        e eVar = this.a.l1;
        if (eVar instanceof wu1) {
            return ((wu1) eVar).f8();
        }
        return false;
    }

    @Override
    public final boolean e2() {
        return true;
    }

    @Override
    public final hgc f() {
        return null;
    }

    @Override
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void g0(TLRPC.Document document) {
        rwb rwbVar;
        Object obj;
        if (document == null) {
            rwbVar = new TLObject();
        } else {
            ?? tLObject = new TLObject();
            tLObject.document_id = document.id;
            rwbVar = tLObject;
        }
        s8d f = zhf.h(zhf.w0).f();
        if (f == null) {
            obj = new TLObject();
        } else {
            obj = f.emoji_status;
        }
        l04 l04Var = this.a;
        gg7.w1(l04Var.a).A5(rwbVar, null);
        ly3 ly3Var = new ly3(this, obj, (byte) 1);
        if (document == null) {
            u31 u31Var = new u31(l04Var.getContext(), l04Var.K0);
            u31Var.b.setText(rf6.M0(2131745818, null));
            u31Var.a.setImageResource(2131232377);
            a41 a41Var = new a41(l04Var.K0, l04Var.getContext(), true);
            a41Var.b = ly3Var;
            u31Var.setButton(a41Var);
            c41.f((FrameLayout) l04Var.b, u31Var, 1500).j();
            return;
        }
        new j41((FrameLayout) l04Var.b, l04Var.K0).r(document, rf6.M0(2131745068, null), rf6.M0(2131743298, null), ly3Var).j();
    }

    @Override
    public final boolean h0() {
        return true;
    }

    @Override
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final toc n() {
        return null;
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean p1() {
        return false;
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        e eVar = this.a.l1;
        if ((eVar instanceof wu1) && ((wu1) eVar).U4()) {
            if (!zhf.h(zhf.w0).p()) {
                if (((wu1) eVar).h() != null && iif.D(((wu1) eVar).h())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final z77 y0() {
        return null;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void E(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void L(TLRPC.Document document) {
    }

    @Override
    public final void T0(TLRPC.Document document) {
    }

    @Override
    public final void W1(String str) {
    }

    @Override
    public final void k1(bba bbaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void J0(rzc rzcVar, String str) {
    }

    @Override
    public final void o1(Object obj, Object obj2) {
    }

    @Override
    public final void z(q6c q6cVar, boolean z) {
    }

    @Override
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    @Override
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
