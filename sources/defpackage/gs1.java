package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class gs1 implements vx2 {
    public final zv1 a;

    public gs1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean D(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String F(boolean z) {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                p7b p7bVar = new p7b(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.a0, zv1Var.Ca);
                boolean Y7 = zv1Var.Y7();
                p7bVar.i0 = Y7;
                p7bVar.n = Y7;
                p7bVar.c2 = z;
                zv1Var.showDialog(p7bVar);
            }
        }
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
        return true;
    }

    @Override
    public final long a() {
        return this.a.l6;
    }

    @Override
    public final boolean b() {
        return this.a.M4();
    }

    @Override
    public final boolean c() {
        if (this.a.g4 == 1) {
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
        return false;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(int i) {
        return true;
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.a0.e(document, str, obj, null, true, z, i, i2);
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
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void K(caa caaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void l(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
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
    public final void u(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    @Override
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
