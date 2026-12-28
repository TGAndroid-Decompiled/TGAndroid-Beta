package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iv1 implements ky2 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final od2 c;
    public final kv1 d;

    public iv1(kv1 kv1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, od2 od2Var) {
        this.d = kv1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = od2Var;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final void H1() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        vfa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        od2 od2Var = this.c;
        sendMessagesHelper.v0(od2Var.getMessageObject(), arrayList, null);
        od2Var.Z(true);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void S() {
        vfa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        od2 od2Var = this.c;
        sendMessagesHelper.v0(od2Var.getMessageObject(), null, null);
        od2Var.Z(true);
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final long a() {
        return this.d.a.q6;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean e() {
        if (this.d.a.k4 == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return this.a;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final boolean n0() {
        return true;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return this.b;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final void y(x7c x7cVar, boolean z) {
        yv1 yv1Var = this.d.a;
        if (x7cVar != null && yv1Var.getParentActivity() != null) {
            ?? tLObject = new TLObject();
            tLObject.access_hash = x7cVar.access_hash;
            tLObject.id = x7cVar.id;
            tcb tcbVar = new tcb(yv1Var.getParentActivity(), yv1Var, tLObject, null, yv1Var.e0, yv1Var.Na);
            boolean g8 = yv1Var.g8();
            tcbVar.j0 = g8;
            tcbVar.h = g8;
            tcbVar.b2 = z;
            yv1Var.showDialog(tcbVar);
        }
    }

    @Override
    public final xa7 z0() {
        return this.c.getMessageObject();
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void M(TLRPC.Document document) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void q1(ofa ofaVar) {
    }

    @Override
    public final void u0(String str) {
    }

    @Override
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    @Override
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
