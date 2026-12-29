package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class beb implements my2 {
    public final meb a;

    public beb(meb mebVar) {
        this.a = mebVar;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final void C(TLRPC.Document document) {
        meb mebVar = this.a;
        meb.C0(mebVar.E1, mebVar.L1, document);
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
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void X0(TLRPC.Document document) {
        meb mebVar = this.a;
        mebVar.L1.documents.remove(document);
        boolean isEmpty = mebVar.L1.documents.isEmpty();
        if (isEmpty) {
            mebVar.dismiss();
        }
        mebVar.m1.f();
        ze zeVar = new ze(3, mebVar.K0, mebVar.getContext());
        zeVar.r(350L);
        ?? tLMethod = new TLMethod();
        tLMethod.sticker = zz6.d0(document, "").document;
        ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod, new mk1(this, isEmpty, zeVar, (byte) 16));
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
        jeb jebVar = this.a.U1;
        if (jebVar != null && jebVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        jeb jebVar = this.a.U1;
        if (jebVar != null && jebVar.e()) {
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
    public final h16 l1(ViewGroup viewGroup) {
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
    public final boolean m0() {
        return true;
    }

    @Override
    public final boolean m2() {
        return false;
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
    public final void q1(hha hhaVar) {
        this.a.I0(hhaVar);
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
        meb mebVar = this.a;
        jeb jebVar = mebVar.U1;
        if (jebVar == null) {
            return;
        }
        jebVar.d(document, str, obj, null, mebVar.b2, z, i, 0);
        mebVar.dismiss();
    }

    @Override
    public final dc7 z0() {
        return null;
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void U1() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void f0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void t0(String str) {
    }

    @Override
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(oac oacVar, boolean z) {
    }

    @Override
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
