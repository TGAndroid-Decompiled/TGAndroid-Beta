package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ucb implements wy2 {
    public final fdb a;

    public ucb(fdb fdbVar) {
        this.a = fdbVar;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void D(TLRPC.Document document) {
        fdb fdbVar = this.a;
        fdbVar.I1.documents.remove(document);
        boolean isEmpty = fdbVar.I1.documents.isEmpty();
        if (isEmpty) {
            fdbVar.dismiss();
        }
        fdbVar.j1.f();
        de deVar = new de(3, fdbVar.H0, fdbVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = dy6.c0(document, "").document;
        ConnectionsManager.getInstance(fdbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1(this, isEmpty, deVar, (byte) 15));
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final wz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void J(jfa jfaVar) {
        this.a.H0(jfaVar);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof kw1) {
            return ((kw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        cdb cdbVar = this.a.R1;
        if (cdbVar != null && cdbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        cdb cdbVar = this.a.R1;
        if (cdbVar != null && cdbVar.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean f() {
        if (this.a.N1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.emojis) {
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
        if (this.a.R1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        fdb fdbVar = this.a;
        cdb cdbVar = fdbVar.R1;
        if (cdbVar == null) {
            return;
        }
        cdbVar.e(document, str, obj, null, fdbVar.Y1, z, i, 0);
        fdbVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        fdb fdbVar = this.a;
        fdb.B0(fdbVar.B1, fdbVar.I1, document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final pa7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
