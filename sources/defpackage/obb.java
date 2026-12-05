package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class obb implements my2 {
    public final zbb a;

    public obb(zbb zbbVar) {
        this.a = zbbVar;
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
        zbb zbbVar = this.a;
        zbbVar.I1.documents.remove(document);
        boolean isEmpty = zbbVar.I1.documents.isEmpty();
        if (isEmpty) {
            zbbVar.dismiss();
        }
        zbbVar.j1.f();
        qd qdVar = new qd(3, zbbVar.H0, zbbVar.getContext());
        qdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = sw6.c0(document, "").document;
        ConnectionsManager.getInstance(zbbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1(this, isEmpty, qdVar, (byte) 15));
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final ny5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(dea deaVar) {
        this.a.H0(deaVar);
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
        wbb wbbVar = this.a.R1;
        if (wbbVar != null && wbbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        wbb wbbVar = this.a.R1;
        if (wbbVar != null && wbbVar.c()) {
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
        zbb zbbVar = this.a;
        wbb wbbVar = zbbVar.R1;
        if (wbbVar == null) {
            return;
        }
        wbbVar.e(document, str, obj, null, zbbVar.Y1, z, i, 0);
        zbbVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        zbb zbbVar = this.a;
        zbb.B0(zbbVar.B1, zbbVar.I1, document);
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
    public final e97 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void H(TLRPC.Document document) {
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
    public final void w(String str) {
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
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
