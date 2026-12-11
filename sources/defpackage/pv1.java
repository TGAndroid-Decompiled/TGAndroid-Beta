package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pv1 implements ty2 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final td2 c;
    public final rv1 d;

    public pv1(rv1 rv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, td2 td2Var) {
        this.d = rv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = td2Var;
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
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        ifa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        td2 td2Var = this.c;
        sendMessagesHelper.v0(td2Var.getMessageObject(), arrayList, null);
        td2Var.b0(true);
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        hw1 hw1Var = this.d.a;
        if (inputStickerSet != null && hw1Var.getParentActivity() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            adb adbVar = new adb(hw1Var.getParentActivity(), hw1Var, tL_inputStickerSetID, null, hw1Var.a0, hw1Var.Ha);
            boolean Y7 = hw1Var.Y7();
            adbVar.g0 = Y7;
            adbVar.h = Y7;
            adbVar.Y1 = z;
            hw1Var.showDialog(adbVar);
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
        return this.d.a.l6;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        if (this.d.a.g4 == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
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
        return this.b;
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
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void p() {
        ifa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        td2 td2Var = this.c;
        sendMessagesHelper.v0(td2Var.getMessageObject(), null, null);
        td2Var.b0(true);
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final ca7 x() {
        return this.c.getMessageObject();
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void J(bfa bfaVar) {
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
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void v(String str) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void L(Object obj, Object obj2) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
