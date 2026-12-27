package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class qi7 implements pf2 {
    public final jt a;

    public qi7(jt jtVar) {
        this.a = jtVar;
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        ri7 ri7Var = (ri7) this.a.d;
        if (ri7Var.a == 2 && ri7Var.g0.d.w != characterStyle && wf2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            xi7 xi7Var = ri7Var.g0;
            zh7 zh7Var = xi7Var.d;
            zh7Var.w = uRLSpan;
            zh7Var.v = null;
            rx1 rx1Var = xi7Var.c;
            if (rx1Var != null && url != null) {
                rx1Var.Fb(url, true);
            }
            ri7Var.h(wf2Var);
        }
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        ri7 ri7Var = (ri7) this.a.d;
        if (ri7Var.a == 2) {
            zh7 zh7Var = ri7Var.g0.d;
            if (!zh7Var.n && !zh7Var.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        ri7 ri7Var = (ri7) this.a.d;
        if (ri7Var.a == 2) {
            zh7 zh7Var = ri7Var.g0.d;
            if (!zh7Var.n) {
                return zh7Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean d0() {
        return b();
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        ri7 ri7Var = (ri7) this.a.d;
        if (ri7Var.a == 2 && i == 1) {
            zh7 zh7Var = ri7Var.g0.d;
            if (!zh7Var.n) {
                TLRPC.WebPage webPage = zh7Var.v;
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
    public final rpd l2() {
        return ((ri7) this.a.d).e;
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
