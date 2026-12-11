package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pcb implements ty2 {
    public final adb a;

    public pcb(adb adbVar) {
        this.a = adbVar;
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void D(TLRPC.Document document) {
        adb adbVar = this.a;
        adbVar.I1.documents.remove(document);
        boolean isEmpty = adbVar.I1.documents.isEmpty();
        if (isEmpty) {
            adbVar.dismiss();
        }
        adbVar.j1.f();
        ce ceVar = new ce(3, adbVar.H0, adbVar.getContext());
        ceVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = rx6.c0(document, "").document;
        ConnectionsManager.getInstance(adbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new fk1(this, isEmpty, ceVar, (byte) 15));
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
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void J(bfa bfaVar) {
        this.a.H0(bfaVar);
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
        if (eVar instanceof hw1) {
            return ((hw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        xcb xcbVar = this.a.R1;
        if (xcbVar != null && xcbVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        xcb xcbVar = this.a.R1;
        if (xcbVar != null && xcbVar.c()) {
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
        adb adbVar = this.a;
        xcb xcbVar = adbVar.R1;
        if (xcbVar == null) {
            return;
        }
        xcbVar.e(document, str, obj, null, adbVar.Y1, z, i, 0);
        adbVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        adb adbVar = this.a;
        adb.B0(adbVar.B1, adbVar.I1, document);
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
    public final ca7 x() {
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
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
