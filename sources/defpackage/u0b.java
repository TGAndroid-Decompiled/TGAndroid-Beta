package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u0b implements f13 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.PollAnswer b;
    public final wf2 c;
    public final z0b d;

    public u0b(z0b z0bVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, wf2 wf2Var) {
        this.d = z0bVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = wf2Var;
    }

    @Override
    public final vh7 D() {
        return this.c.getMessageObject();
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String J(boolean z) {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final y66 N(ViewGroup viewGroup) {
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
        wpa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        z0b z0bVar = this.d;
        b1b b1bVar = z0bVar.c;
        if (inputStickerSet != null && b1bVar.s.getContext() != null) {
            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
            tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
            tL_inputStickerSetID.id = inputStickerSet.id;
            bob bobVar = new bob(b1bVar.s.getContext(), b1bVar.s.k1, tL_inputStickerSetID, null, null, z0bVar.b);
            bobVar.j0 = true;
            bobVar.h = true;
            bobVar.b2 = z;
            bobVar.show();
        }
    }

    @Override
    public final boolean V(TLRPC.Document document) {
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
        return this.d.c.s.c1;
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
    public final boolean g() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer h() {
        return this.b;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean n(int i) {
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void v() {
        wpa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void K(TLRPC.Document document) {
    }

    @Override
    public final void O(ppa ppaVar) {
    }

    @Override
    public final void W(String str) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void r(TLRPC.Document document) {
    }

    @Override
    public final void u(TLRPC.Document document) {
    }

    @Override
    public final void x(TLRPC.Document document) {
    }

    @Override
    public final void P(Object obj, Object obj2) {
    }

    @Override
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
