package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class beb implements gz2 {
    public final meb a;

    public beb(meb mebVar) {
        this.a = mebVar;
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
        meb mebVar = this.a;
        mebVar.I1.documents.remove(document);
        boolean isEmpty = mebVar.I1.documents.isEmpty();
        if (isEmpty) {
            mebVar.dismiss();
        }
        mebVar.j1.f();
        de deVar = new de(3, mebVar.H0, mebVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = my6.c0(document, "").document;
        ConnectionsManager.getInstance(mebVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1(this, isEmpty, deVar, (byte) 15));
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean F() {
        return true;
    }

    @Override
    public final q06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void J(gga ggaVar) {
        this.a.H0(ggaVar);
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        jeb jebVar = this.a.R1;
        if (jebVar != null && jebVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        jeb jebVar = this.a.R1;
        if (jebVar != null && jebVar.c()) {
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
        meb mebVar = this.a;
        jeb jebVar = mebVar.R1;
        if (jebVar == null) {
            return;
        }
        jebVar.e(document, str, obj, null, mebVar.Y1, z, i, 0);
        mebVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        meb mebVar = this.a;
        meb.B0(mebVar.B1, mebVar.I1, document);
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
    public final xa7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void R(String str) {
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
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
