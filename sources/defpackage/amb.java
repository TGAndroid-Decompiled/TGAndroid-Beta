package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class amb implements l03 {
    public final lmb a;

    public amb(lmb lmbVar) {
        this.a = lmbVar;
    }

    @Override
    public final ug7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean F() {
        return true;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void H(TLRPC.Document document) {
        lmb lmbVar = this.a;
        lmbVar.L1.documents.remove(document);
        boolean isEmpty = lmbVar.L1.documents.isEmpty();
        if (isEmpty) {
            lmbVar.dismiss();
        }
        lmbVar.m1.f();
        ee eeVar = new ee(3, lmbVar.K0, lmbVar.getContext());
        eeVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = l47.c0(document, "").document;
        ConnectionsManager.getInstance(lmbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new el1(this, isEmpty, eeVar, (byte) 15));
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void O(goa goaVar) {
        this.a.H0(goaVar);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean W(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof zw1) {
            return ((zw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        imb imbVar = this.a.U1;
        if (imbVar != null && imbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        imb imbVar = this.a.U1;
        if (imbVar != null && imbVar.d()) {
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
    public final boolean h() {
        if (this.a.Q1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override
    public final boolean l() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.emojis) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        if (this.a.U1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        lmb lmbVar = this.a;
        imb imbVar = lmbVar.U1;
        if (imbVar == null) {
            return;
        }
        imbVar.e(document, str, obj, null, lmbVar.b2, z, i, 0);
        lmbVar.dismiss();
    }

    @Override
    public final void r(TLRPC.Document document) {
        lmb lmbVar = this.a;
        lmb.B0(lmbVar.E1, lmbVar.L1, document);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void J(TLRPC.Document document) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void w(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
