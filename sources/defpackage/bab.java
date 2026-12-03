package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bab implements my2 {
    public final mab a;

    public bab(mab mabVar) {
        this.a = mabVar;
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
    public final void C(TLRPC.Document document) {
        mab mabVar = this.a;
        mabVar.I1.documents.remove(document);
        boolean isEmpty = mabVar.I1.documents.isEmpty();
        if (isEmpty) {
            mabVar.dismiss();
        }
        mabVar.j1.f();
        pd pdVar = new pd(3, mabVar.H0, mabVar.getContext());
        pdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = gw6.c0(document, "").document;
        ConnectionsManager.getInstance(mabVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1(this, isEmpty, pdVar, (byte) 14));
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final by5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(vca vcaVar) {
        this.a.H0(vcaVar);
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
        if (eVar instanceof bw1) {
            return ((bw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        jab jabVar = this.a.R1;
        if (jabVar != null && jabVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        jab jabVar = this.a.R1;
        if (jabVar != null && jabVar.c()) {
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
        mab mabVar = this.a;
        jab jabVar = mabVar.R1;
        if (jabVar == null) {
            return;
        }
        jabVar.e(document, str, obj, null, mabVar.Y1, z, i, 0);
        mabVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        mab mabVar = this.a;
        mab.B0(mabVar.B1, mabVar.I1, document);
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
    public final s87 x() {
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
    public final void P() {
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
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
