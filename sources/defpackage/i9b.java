package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i9b implements tx2 {
    public final t9b a;

    public i9b(t9b t9bVar) {
        this.a = t9bVar;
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
        t9b t9bVar = this.a;
        t9bVar.I1.documents.remove(document);
        boolean isEmpty = t9bVar.I1.documents.isEmpty();
        if (isEmpty) {
            t9bVar.dismiss();
        }
        t9bVar.j1.f();
        hd hdVar = new hd(3, t9bVar.H0, t9bVar.getContext());
        hdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = ov6.c0(document, "").document;
        ConnectionsManager.getInstance(t9bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new jj1(this, isEmpty, hdVar, (byte) 14));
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
    public final ix5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(gca gcaVar) {
        this.a.H0(gcaVar);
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
        if (eVar instanceof ov1) {
            return ((ov1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        q9b q9bVar = this.a.R1;
        if (q9bVar != null && q9bVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        q9b q9bVar = this.a.R1;
        if (q9bVar != null && q9bVar.c()) {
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
        t9b t9bVar = this.a;
        q9b q9bVar = t9bVar.R1;
        if (q9bVar == null) {
            return;
        }
        q9bVar.e(document, str, obj, null, t9bVar.Y1, z, i, 0);
        t9bVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        t9b t9bVar = this.a;
        t9b.B0(t9bVar.B1, t9bVar.I1, document);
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
    public final a87 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void F(TLRPC.Document document) {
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
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
