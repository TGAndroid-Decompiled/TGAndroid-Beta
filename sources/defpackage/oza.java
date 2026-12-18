package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class oza implements l03 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final bf2 c;
    public final tza d;

    public oza(tza tzaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, bf2 bf2Var) {
        this.d = tzaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = bf2Var;
    }

    @Override
    public final ug7 B() {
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
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        noa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        tza tzaVar = this.d;
        vza vzaVar = tzaVar.c;
        if (inputStickerSet != null && vzaVar.s.getContext() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            lmb lmbVar = new lmb(vzaVar.s.getContext(), vzaVar.s.i1, tL_inputStickerSetID, null, null, tzaVar.b);
            lmbVar.j0 = true;
            lmbVar.h = true;
            lmbVar.b2 = z;
            lmbVar.show();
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
        return this.d.c.s.a1;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean d() {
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
        noa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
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

    @Override
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
