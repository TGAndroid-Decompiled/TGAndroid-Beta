package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f9b implements tx2 {
    public final q9b a;

    public f9b(q9b q9bVar) {
        this.a = q9bVar;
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
        q9b q9bVar = this.a;
        q9bVar.I1.documents.remove(document);
        boolean isEmpty = q9bVar.I1.documents.isEmpty();
        if (isEmpty) {
            q9bVar.dismiss();
        }
        q9bVar.j1.f();
        hd hdVar = new hd(3, q9bVar.H0, q9bVar.getContext());
        hdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = nv6.c0(document, "").document;
        ConnectionsManager.getInstance(q9bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new jj1(this, isEmpty, hdVar, (byte) 14));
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
    public final hx5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(dca dcaVar) {
        this.a.H0(dcaVar);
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
        n9b n9bVar = this.a.R1;
        if (n9bVar != null && n9bVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        n9b n9bVar = this.a.R1;
        if (n9bVar != null && n9bVar.c()) {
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
        q9b q9bVar = this.a;
        n9b n9bVar = q9bVar.R1;
        if (n9bVar == null) {
            return;
        }
        n9bVar.e(document, str, obj, null, q9bVar.Y1, z, i, 0);
        q9bVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        q9b q9bVar = this.a;
        q9b.B0(q9bVar.B1, q9bVar.I1, document);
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
    public final z77 x() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void F(TLRPC.Document document) {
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
