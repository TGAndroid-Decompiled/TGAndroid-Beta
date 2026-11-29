package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e7b implements vx2 {
    public final p7b a;

    public e7b(p7b p7bVar) {
        this.a = p7bVar;
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean D(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void E(TLRPC.Document document) {
        p7b p7bVar = this.a;
        p7bVar.M1.documents.remove(document);
        boolean isEmpty = p7bVar.M1.documents.isEmpty();
        if (isEmpty) {
            p7bVar.dismiss();
        }
        p7bVar.n1.f();
        ie ieVar = new ie(3, p7bVar.J0, p7bVar.getContext());
        ieVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = iu6.c0(document, "").document;
        ConnectionsManager.getInstance(p7bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new wj1(this, isEmpty, ieVar, (byte) 13));
    }

    @Override
    public final String F(boolean z) {
        return null;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(caa caaVar) {
        this.a.N0(caaVar);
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
        e eVar = this.a.F1;
        if (eVar instanceof zv1) {
            return ((zv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        m7b m7bVar = this.a.V1;
        if (m7bVar != null && m7bVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        m7b m7bVar = this.a.V1;
        if (m7bVar != null && m7bVar.c()) {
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
        if (this.a.R1 != null) {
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
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.M1;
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
        if (this.a.V1 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        p7b p7bVar = this.a;
        m7b m7bVar = p7bVar.V1;
        if (m7bVar == null) {
            return;
        }
        m7bVar.e(document, str, obj, null, p7bVar.c2, z, i, 0);
        p7bVar.dismiss();
    }

    @Override
    public final void n(TLRPC.Document document) {
        p7b p7bVar = this.a;
        p7b.H0(p7bVar.F1, p7bVar.M1, document);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final s67 y() {
        return null;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void A(TLRPC.Document document) {
    }

    @Override
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void x(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
