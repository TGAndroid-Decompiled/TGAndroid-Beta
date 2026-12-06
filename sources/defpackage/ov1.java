package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ov1 implements ry2 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final qd2 c;
    public final qv1 d;

    public ov1(qv1 qv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, qd2 qd2Var) {
        this.d = qv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = qd2Var;
    }

    @Override
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final sy5 I(ViewGroup viewGroup) {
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
        vea sendMessagesHelper = this.d.a.getSendMessagesHelper();
        qd2 qd2Var = this.c;
        sendMessagesHelper.v0(qd2Var.getMessageObject(), arrayList, null);
        qd2Var.b0(true);
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        gw1 gw1Var = this.d.a;
        if (inputStickerSet != null && gw1Var.getParentActivity() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            icb icbVar = new icb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Da);
            boolean X7 = gw1Var.X7();
            icbVar.g0 = X7;
            icbVar.h = X7;
            icbVar.Y1 = z;
            gw1Var.showDialog(icbVar);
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
        vea sendMessagesHelper = this.d.a.getSendMessagesHelper();
        qd2 qd2Var = this.c;
        sendMessagesHelper.v0(qd2Var.getMessageObject(), null, null);
        qd2Var.b0(true);
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final k97 w() {
        return this.c.getMessageObject();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void B(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void J(oea oeaVar) {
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
    public final void y(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
