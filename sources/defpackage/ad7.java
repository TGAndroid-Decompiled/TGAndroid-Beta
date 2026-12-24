package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ad7 implements rd2 {
    public final js a;

    public ad7(js jsVar) {
        this.a = jsVar;
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F1() {
        return false;
    }

    @Override
    public final boolean G0(long j) {
        return false;
    }

    @Override
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        bd7 bd7Var = (bd7) this.a.d;
        if (bd7Var.a == 2 && bd7Var.d0.d.w != characterStyle && yd2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            hd7 hd7Var = bd7Var.d0;
            jc7 jc7Var = hd7Var.d;
            jc7Var.w = uRLSpan;
            jc7Var.v = null;
            zv1 zv1Var = hd7Var.c;
            if (zv1Var != null && url != null) {
                zv1Var.tb(url, true);
            }
            bd7Var.h(yd2Var);
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final qo8 V1() {
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean X1(long j) {
        return false;
    }

    @Override
    public final jw1 Y() {
        return null;
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean b() {
        bd7 bd7Var = (bd7) this.a.d;
        if (bd7Var.a == 2) {
            jc7 jc7Var = bd7Var.d0.d;
            if (!jc7Var.n && !jc7Var.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        bd7 bd7Var = (bd7) this.a.d;
        if (bd7Var.a == 2) {
            jc7 jc7Var = bd7Var.d0.d;
            if (!jc7Var.n) {
                return jc7Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean h0() {
        return b();
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean q1() {
        return false;
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        bd7 bd7Var = (bd7) this.a.d;
        if (bd7Var.a == 2 && i == 1) {
            jc7 jc7Var = bd7Var.d0.d;
            if (!jc7Var.n) {
                TLRPC.WebPage webPage = jc7Var.v;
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
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean u2(int i) {
        return false;
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final ryb x2() {
        return ((bd7) this.a.d).e;
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void q2() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void w2() {
    }

    @Override
    public final void C(yd2 yd2Var) {
    }

    @Override
    public final void E1(yd2 yd2Var) {
    }

    @Override
    public final void H(yd2 yd2Var) {
    }

    @Override
    public final void L0(yd2 yd2Var) {
    }

    @Override
    public final void S1(yd2 yd2Var) {
    }

    @Override
    public final void U0(yd2 yd2Var) {
    }

    @Override
    public final void U1(yd2 yd2Var) {
    }

    @Override
    public final void V(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void Y0(yd2 yd2Var) {
    }

    @Override
    public final void Z(fc7 fc7Var) {
    }

    @Override
    public final void a2(yd2 yd2Var) {
    }

    @Override
    public final void b1(yd2 yd2Var) {
    }

    @Override
    public final void d0(int i) {
    }

    @Override
    public final void e1(yd2 yd2Var) {
    }

    @Override
    public final void g1(yd2 yd2Var) {
    }

    @Override
    public final void i0(fc7 fc7Var) {
    }

    @Override
    public final void k0(String str) {
    }

    @Override
    public final void n0(yd2 yd2Var) {
    }

    @Override
    public final void o(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r2(yd2 yd2Var) {
    }

    @Override
    public final void v1(cc7 cc7Var) {
    }

    @Override
    public final void y2(yd2 yd2Var) {
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void W1(String str, String str2) {
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void V0(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void o1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void p2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void v0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
