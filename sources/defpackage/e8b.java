package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e8b implements ax2 {
    public final p8b a;

    public e8b(p8b p8bVar) {
        this.a = p8bVar;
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
        p8b p8bVar = this.a;
        p8bVar.M1.documents.remove(document);
        boolean isEmpty = p8bVar.M1.documents.isEmpty();
        if (isEmpty) {
            p8bVar.dismiss();
        }
        p8bVar.n1.f();
        id idVar = new id(3, p8bVar.J0, p8bVar.getContext());
        idVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = qu6.c0(document, "").document;
        ConnectionsManager.getInstance(p8bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new xi1(this, isEmpty, idVar, (byte) 14));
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
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void K(dba dbaVar) {
        this.a.N0(dbaVar);
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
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
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final boolean b() {
        m8b m8bVar = this.a.V1;
        if (m8bVar != null && m8bVar.b()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        m8b m8bVar = this.a.V1;
        if (m8bVar != null && m8bVar.c()) {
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
        p8b p8bVar = this.a;
        m8b m8bVar = p8bVar.V1;
        if (m8bVar == null) {
            return;
        }
        m8bVar.e(document, str, obj, null, p8bVar.c2, z, i, 0);
        p8bVar.dismiss();
    }

    @Override
    public final void m(TLRPC.Document document) {
        p8b p8bVar = this.a;
        p8b.H0(p8bVar.F1, p8bVar.M1, document);
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final a77 x() {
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
    public final void w(String str) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
