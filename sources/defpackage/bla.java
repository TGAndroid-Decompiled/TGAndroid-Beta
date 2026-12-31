package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bla implements xw2 {
    public final hgc a;
    public final toc b;
    public final hc2 c;
    public final dla d;

    public bla(dla dlaVar, hgc hgcVar, toc tocVar, hc2 hc2Var) {
        this.d = dlaVar;
        this.a = hgcVar;
        this.b = tocVar;
        this.c = hc2Var;
    }

    @Override
    public final void C1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        hba.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean D0() {
        return false;
    }

    @Override
    public final boolean H0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void Q() {
        hba.B(this.d.a).v0(this.c.getMessageObject(), null, null);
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
        return this.d.c.s.c1;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final Boolean b2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean e2() {
        return true;
    }

    @Override
    public final hgc f() {
        return this.a;
    }

    @Override
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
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
        return this.b;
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
        return false;
    }

    @Override
    public final z77 y0() {
        return this.c.getMessageObject();
    }

    @Override
    public final void z(q6c q6cVar, boolean z) {
        dla dlaVar = this.d;
        ela elaVar = dlaVar.c;
        if (q6cVar != null && elaVar.s.getContext() != null) {
            ?? tLObject = new TLObject();
            tLObject.access_hash = q6cVar.access_hash;
            tLObject.id = q6cVar.id;
            l7b l7bVar = new l7b(elaVar.s.getContext(), elaVar.s.k1, tLObject, null, null, dlaVar.b);
            l7bVar.j0 = true;
            l7bVar.h = true;
            l7bVar.b2 = z;
            l7bVar.show();
        }
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void C0(TLRPC.Document document) {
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
    public final void b1(TLRPC.Document document) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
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
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
    }

    @Override
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
