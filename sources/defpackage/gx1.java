package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gx1 implements n13 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final eg2 c;
    public final ix1 d;

    public gx1(ix1 ix1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, eg2 eg2Var) {
        this.d = ix1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = eg2Var;
    }

    @Override
    public final fi7 B() {
        return this.c.getMessageObject();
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
    public final boolean M() {
        return false;
    }

    @Override
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        eqa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        eg2 eg2Var = this.c;
        sendMessagesHelper.v0(eg2Var.getMessageObject(), arrayList, null);
        eg2Var.X(true);
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        yx1 yx1Var = this.d.a;
        if (inputStickerSet != null && yx1Var.getParentActivity() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            iob iobVar = new iob(yx1Var.getParentActivity(), yx1Var, tL_inputStickerSetID, null, yx1Var.e0, yx1Var.Ma);
            boolean c8 = yx1Var.c8();
            iobVar.j0 = c8;
            iobVar.h = c8;
            iobVar.b2 = z;
            yx1Var.showDialog(iobVar);
        }
    }

    @Override
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean Y() {
        return true;
    }

    @Override
    public final long a() {
        return this.d.a.p6;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean d() {
        if (this.d.a.k4 == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll e() {
        return this.a;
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
        return this.b;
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
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void u() {
        eqa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        eg2 eg2Var = this.c;
        sendMessagesHelper.v0(eg2Var.getMessageObject(), null, null);
        eg2Var.X(true);
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void S() {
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
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void O(xpa xpaVar) {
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
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
