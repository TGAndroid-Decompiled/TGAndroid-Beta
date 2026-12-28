package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class icb implements ky2 {
    public final tcb a;

    public icb(tcb tcbVar) {
        this.a = tcbVar;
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
    public final boolean F0() {
        return true;
    }

    @Override
    public final void G(TLRPC.Document document) {
        tcb tcbVar = this.a;
        tcb.C0(tcbVar.E1, tcbVar.L1, document);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void X0(TLRPC.Document document) {
        tcb tcbVar = this.a;
        tcbVar.L1.documents.remove(document);
        boolean isEmpty = tcbVar.L1.documents.isEmpty();
        if (isEmpty) {
            tcbVar.dismiss();
        }
        tcbVar.m1.f();
        ze zeVar = new ze(3, tcbVar.K0, tcbVar.getContext());
        zeVar.r(350L);
        ?? tLMethod = new TLMethod();
        tLMethod.sticker = sy6.d0(document, "").document;
        ConnectionsManager.getInstance(tcbVar.a).sendRequest(tLMethod, new lk1(this, isEmpty, zeVar, (byte) 16));
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean b() {
        qcb qcbVar = this.a.U1;
        if (qcbVar != null && qcbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        qcb qcbVar = this.a.U1;
        if (qcbVar != null && qcbVar.e()) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean i1() {
        return true;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        if (this.a.Q1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean m2() {
        return false;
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
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.emojis) {
            return false;
        }
        return true;
    }

    @Override
    public final void q1(ofa ofaVar) {
        this.a.I0(ofaVar);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        if (this.a.U1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        tcb tcbVar = this.a;
        qcb qcbVar = tcbVar.U1;
        if (qcbVar == null) {
            return;
        }
        qcbVar.d(document, str, obj, null, tcbVar.b2, z, i, 0);
        tcbVar.dismiss();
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
    public final void T1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void M(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void u0(String str) {
    }

    @Override
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(x7c x7cVar, boolean z) {
    }

    @Override
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    @Override
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
