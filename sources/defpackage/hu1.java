package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hu1 implements xw2 {
    public final hgc a;
    public final toc b;
    public final hc2 c;
    public final iu1 d;

    public hu1(iu1 iu1Var, hgc hgcVar, toc tocVar, hc2 hc2Var) {
        this.d = iu1Var;
        this.a = hgcVar;
        this.b = tocVar;
        this.c = hc2Var;
    }

    @Override
    public final void C1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        hba sendMessagesHelper = this.d.a.getSendMessagesHelper();
        hc2 hc2Var = this.c;
        sendMessagesHelper.v0(hc2Var.getMessageObject(), arrayList, null);
        hc2Var.Y(true);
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
        hba sendMessagesHelper = this.d.a.getSendMessagesHelper();
        hc2 hc2Var = this.c;
        sendMessagesHelper.v0(hc2Var.getMessageObject(), null, null);
        hc2Var.Y(true);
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
        return this.d.a.q6;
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
        if (this.d.a.k4 == 1) {
            return true;
        }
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
        wu1 wu1Var = this.d.a;
        if (q6cVar != null && wu1Var.getParentActivity() != null) {
            ?? tLObject = new TLObject();
            tLObject.access_hash = q6cVar.access_hash;
            tLObject.id = q6cVar.id;
            l7b l7bVar = new l7b(wu1Var.getParentActivity(), wu1Var, tLObject, null, wu1Var.e0, wu1Var.Na);
            boolean g8 = wu1Var.g8();
            l7bVar.j0 = g8;
            l7bVar.h = g8;
            l7bVar.b2 = z;
            wu1Var.showDialog(l7bVar);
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
