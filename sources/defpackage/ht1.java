package defpackage;

import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class ht1 implements l03 {
    public final zw1 a;

    public ht1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final ug7 B() {
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String I(boolean z) {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final y56 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        if (inputStickerSet != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.getParentActivity() != null) {
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
                tL_inputStickerSetID.id = inputStickerSet.id;
                lmb lmbVar = new lmb(zw1Var.getParentActivity(), zw1Var, tL_inputStickerSetID, null, zw1Var.d0, zw1Var.Ka);
                boolean b8 = zw1Var.b8();
                lmbVar.j0 = b8;
                lmbVar.h = b8;
                lmbVar.b2 = z;
                zw1Var.showDialog(lmbVar);
            }
        }
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean W(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final long a() {
        return this.a.o6;
    }

    @Override
    public final boolean b() {
        return this.a.S4();
    }

    @Override
    public final boolean d() {
        if (this.a.j4 == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final boolean o(int i) {
        return true;
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        this.a.d0.e(document, str, obj, null, true, z, i, i2);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void A(String str) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void H(TLRPC.Document document) {
    }

    @Override
    public final void J(TLRPC.Document document) {
    }

    @Override
    public final void O(goa goaVar) {
    }

    @Override
    public final void V(String str) {
    }

    @Override
    public final void q(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void t(TLRPC.Document document) {
    }

    @Override
    public final void w(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void m(CharSequence charSequence, String str, py1 py1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
