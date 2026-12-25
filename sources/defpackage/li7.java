package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class li7 implements wf2 {
    public final lt a;

    public li7(lt ltVar) {
        this.a = ltVar;
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return true;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        mi7 mi7Var = (mi7) this.a.d;
        if (mi7Var.a == 2 && mi7Var.g0.d.w != characterStyle && dg2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            si7 si7Var = mi7Var.g0;
            uh7 uh7Var = si7Var.d;
            uh7Var.w = uRLSpan;
            uh7Var.v = null;
            wx1 wx1Var = si7Var.c;
            if (wx1Var != null && url != null) {
                wx1Var.Cb(url, true);
            }
            mi7Var.h(dg2Var);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        mi7 mi7Var = (mi7) this.a.d;
        if (mi7Var.a == 2) {
            uh7 uh7Var = mi7Var.g0.d;
            if (!uh7Var.n) {
                return uh7Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean a0() {
        return b();
    }

    @Override
    public final boolean b() {
        mi7 mi7Var = (mi7) this.a.d;
        if (mi7Var.a == 2) {
            uh7 uh7Var = mi7Var.g0.d;
            if (!uh7Var.n && !uh7Var.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        mi7 mi7Var = (mi7) this.a.d;
        if (mi7Var.a == 2 && i == 1) {
            uh7 uh7Var = mi7Var.g0.d;
            if (!uh7Var.n) {
                TLRPC.WebPage webPage = uh7Var.v;
                if (webPage == null || (webPage instanceof TLRPC.TL_webPagePending)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return ((mi7) this.a.d).e;
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f, float f2) {
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
