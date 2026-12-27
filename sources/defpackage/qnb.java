package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qnb implements f13 {
    public final bob a;

    public qnb(bob bobVar) {
        this.a = bobVar;
    }

    @Override
    public final vh7 D() {
        return null;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean G() {
        return true;
    }

    @Override
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void I(TLRPC.Document document) {
        bob bobVar = this.a;
        bobVar.L1.documents.remove(document);
        boolean isEmpty = bobVar.L1.documents.isEmpty();
        if (isEmpty) {
            bobVar.dismiss();
        }
        bobVar.m1.f();
        df dfVar = new df(3, bobVar.K0, bobVar.getContext());
        dfVar.r(350L);
        ?? tLMethod = new TLMethod();
        tLMethod.sticker = q57.d0(document, "").document;
        ConnectionsManager.getInstance(bobVar.a).sendRequest(tLMethod, new wl1(this, isEmpty, dfVar, (byte) 16));
    }

    @Override
    public final String J(boolean z) {
        return null;
    }

    @Override
    public final boolean L() {
        return true;
    }

    @Override
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void O(ppa ppaVar) {
        this.a.I0(ppaVar);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof rx1) {
            return ((rx1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        ynb ynbVar = this.a.U1;
        if (ynbVar != null && ynbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        ynb ynbVar = this.a.U1;
        if (ynbVar != null && ynbVar.d()) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean g() {
        if (this.a.Q1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override
    public final boolean k() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.emojis) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n(int i) {
        if (this.a.U1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        bob bobVar = this.a;
        ynb ynbVar = bobVar.U1;
        if (ynbVar == null) {
            return;
        }
        ynbVar.e(document, str, obj, null, bobVar.b2, z, i, 0);
        bobVar.dismiss();
    }

    @Override
    public final void r(TLRPC.Document document) {
        bob bobVar = this.a;
        bob.C0(bobVar.E1, bobVar.L1, document);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void W(String str) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void u(TLRPC.Document document) {
    }

    @Override
    public final void x(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
