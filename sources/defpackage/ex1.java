package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ex1 implements l13 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final dg2 c;
    public final gx1 d;

    public ex1(gx1 gx1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, dg2 dg2Var) {
        this.d = gx1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = dg2Var;
    }

    @Override
    public final qh7 B() {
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
    public final d76 N(ViewGroup viewGroup) {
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
        epa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        dg2 dg2Var = this.c;
        sendMessagesHelper.v0(dg2Var.getMessageObject(), arrayList, null);
        dg2Var.X(true);
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        wx1 wx1Var = this.d.a;
        if (inputStickerSet != null && wx1Var.getParentActivity() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            jnb jnbVar = new jnb(wx1Var.getParentActivity(), wx1Var, tL_inputStickerSetID, null, wx1Var.e0, wx1Var.Ma);
            boolean d8 = wx1Var.d8();
            jnbVar.j0 = d8;
            jnbVar.h = d8;
            jnbVar.b2 = z;
            wx1Var.showDialog(jnbVar);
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
    public final boolean Z() {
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
        epa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        dg2 dg2Var = this.c;
        sendMessagesHelper.v0(dg2Var.getMessageObject(), null, null);
        dg2Var.X(true);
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
    public final void O(xoa xoaVar) {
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
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }

    @Override
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
