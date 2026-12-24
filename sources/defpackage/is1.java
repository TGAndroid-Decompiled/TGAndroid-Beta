package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class is1 implements dz2 {
    public final zv1 a;

    public is1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final g16 I(ViewGroup viewGroup) {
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
                ngb ngbVar = new ngb(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.b0, zv1Var.Ia);
                boolean V7 = zv1Var.V7();
                ngbVar.g0 = V7;
                ngbVar.h = V7;
                ngbVar.Y1 = z;
                zv1Var.showDialog(ngbVar);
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
        return this.a.m6;
    }

    @Override
    public final boolean b() {
        return this.a.L4();
    }

    @Override
    public final boolean c() {
        if (this.a.h4 == 1) {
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        return true;
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.b0.e(document, str, obj, null, true, z, i, i2);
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
    public final fc7 y() {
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
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void K(iia iiaVar) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void m(String str) {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void s(TLRPC.Document document) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, nx1 nx1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
