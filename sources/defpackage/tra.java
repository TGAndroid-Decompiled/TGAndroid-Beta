package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tra implements gz2 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final yd2 c;
    public final yra d;

    public tra(yra yraVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, yd2 yd2Var) {
        this.d = yraVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = yd2Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final t06 G(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void M() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        rga.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        yra yraVar = this.d;
        asa asaVar = yraVar.c;
        if (inputStickerSet != null && asaVar.s.getContext() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            qeb qebVar = new qeb(asaVar.s.getContext(), asaVar.s.y1, tL_inputStickerSetID, null, null, yraVar.b);
            qebVar.g0 = true;
            qebVar.h = true;
            qebVar.Y1 = z;
            qebVar.show();
        }
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean T() {
        return true;
    }

    @Override
    public final long a() {
        return this.d.c.s.m1;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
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
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        return false;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void q() {
        rga.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final bb7 x() {
        return this.c.getMessageObject();
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void J(kga kgaVar) {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void R(String str) {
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
    public final void r() {
    }

    @Override
    public final void s(TLRPC.Document document) {
    }

    @Override
    public final void w(String str) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
