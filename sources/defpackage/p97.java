package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class p97 implements gd2 {
    public final wr a;

    public p97(wr wrVar) {
        this.a = wrVar;
    }

    @Override
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final ij8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
        q97 q97Var = (q97) this.a.d;
        if (q97Var.a == 2 && q97Var.d0.d.w != characterStyle && md2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            w97 w97Var = q97Var.d0;
            y87 y87Var = w97Var.d;
            y87Var.w = uRLSpan;
            y87Var.v = null;
            cw1 cw1Var = w97Var.c;
            if (cw1Var != null && url != null) {
                cw1Var.ub(url, true);
            }
            q97Var.h(md2Var);
        }
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override
    public final lw1 S() {
        return null;
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        q97 q97Var = (q97) this.a.d;
        if (q97Var.a == 2) {
            y87 y87Var = q97Var.d0.d;
            if (!y87Var.n) {
                return y87Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean b() {
        q97 q97Var = (q97) this.a.d;
        if (q97Var.a == 2) {
            y87 y87Var = q97Var.d0.d;
            if (!y87Var.n && !y87Var.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c0() {
        return b();
    }

    @Override
    public final boolean g() {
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
    public final boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        q97 q97Var = (q97) this.a.d;
        if (q97Var.a == 2 && i == 1) {
            y87 y87Var = q97Var.d0.d;
            if (!y87Var.n) {
                TLRPC.WebPage webPage = y87Var.v;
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
    public final asb l2() {
        return ((q97) this.a.d).e;
    }

    @Override
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final boolean w0(md2 md2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A(md2 md2Var) {
    }

    @Override
    public final void C0(md2 md2Var) {
    }

    @Override
    public final void G(md2 md2Var) {
    }

    @Override
    public final void G1(md2 md2Var) {
    }

    @Override
    public final void I1(md2 md2Var) {
    }

    @Override
    public final void J0(md2 md2Var) {
    }

    @Override
    public final void N0(md2 md2Var) {
    }

    @Override
    public final void N1(md2 md2Var) {
    }

    @Override
    public final void O(md2 md2Var) {
    }

    @Override
    public final void Q(md2 md2Var) {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void T(u87 u87Var) {
    }

    @Override
    public final void T0(md2 md2Var) {
    }

    @Override
    public final void X0(md2 md2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(md2 md2Var) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d0(u87 u87Var) {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e2(md2 md2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void h1(md2 md2Var) {
    }

    @Override
    public final void j0(md2 md2Var) {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void l(md2 md2Var) {
    }

    @Override
    public final void m2(md2 md2Var) {
    }

    @Override
    public final void n1(r87 r87Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void v1(md2 md2Var) {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(md2 md2Var, int i) {
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override
    public final void q1(md2 md2Var, int i) {
    }

    @Override
    public final void u0(md2 md2Var, long j) {
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void a2(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void f1(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(md2 md2Var, float f, float f2) {
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(md2 md2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(md2 md2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
