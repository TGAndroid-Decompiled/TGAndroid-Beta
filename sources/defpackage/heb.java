package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class heb implements gz2 {
    public final seb a;

    public heb(seb sebVar) {
        this.a = sebVar;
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
        seb sebVar = this.a;
        sebVar.I1.documents.remove(document);
        boolean isEmpty = sebVar.I1.documents.isEmpty();
        if (isEmpty) {
            sebVar.dismiss();
        }
        sebVar.j1.f();
        de deVar = new de(3, sebVar.H0, sebVar.getContext());
        deVar.r(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = sy6.c0(document, "").document;
        ConnectionsManager.getInstance(sebVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ik1(this, isEmpty, deVar, (byte) 15));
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
    public final v06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void J(mga mgaVar) {
        this.a.H0(mgaVar);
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
        peb pebVar = this.a.R1;
        if (pebVar != null && pebVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        peb pebVar = this.a.R1;
        if (pebVar != null && pebVar.c()) {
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        if (this.a.R1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        seb sebVar = this.a;
        peb pebVar = sebVar.R1;
        if (pebVar == null) {
            return;
        }
        pebVar.e(document, str, obj, null, sebVar.Y1, z, i, 0);
        sebVar.dismiss();
    }

    @Override
    public final void n(TLRPC.Document document) {
        seb sebVar = this.a;
        seb.B0(sebVar.B1, sebVar.I1, document);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final db7 x() {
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
    public final void m(String str) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s(TLRPC.Document document) {
    }

    @Override
    public final void w(String str) {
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
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
