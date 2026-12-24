package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public interface rd2 {
    boolean A0(yd2 yd2Var);

    void A1(yd2 yd2Var, int i);

    void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str);

    int B0();

    void B1(yd2 yd2Var, boolean z, boolean z2);

    void C(yd2 yd2Var);

    void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2);

    void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z);

    boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem);

    void E1(yd2 yd2Var);

    boolean F1();

    void G(yd2 yd2Var, TLRPC.Document document, RectF rectF);

    boolean G0(long j);

    void G1(yd2 yd2Var, pr0 pr0Var);

    void H(yd2 yd2Var);

    void J0(yd2 yd2Var, boolean z);

    void J1();

    boolean K1(bn bnVar);

    void L(yd2 yd2Var, int i, float f, float f2, boolean z);

    void L0(yd2 yd2Var);

    boolean N();

    void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z);

    boolean P();

    boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z);

    void Q1(yd2 yd2Var, TLObject tLObject, boolean z);

    void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto);

    void S1(yd2 yd2Var);

    int U();

    void U0(yd2 yd2Var);

    void U1(yd2 yd2Var);

    void V(yd2 yd2Var);

    void V0(yd2 yd2Var, float f, float f2);

    qo8 V1();

    int W(yd2 yd2Var);

    void W1(String str, String str2);

    void X(yd2 yd2Var);

    String X0(yd2 yd2Var);

    boolean X1(long j);

    jw1 Y();

    void Y0(yd2 yd2Var);

    void Z(fc7 fc7Var);

    boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock);

    void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia);

    void a1();

    void a2(yd2 yd2Var);

    boolean b();

    void b0(yd2 yd2Var, n68 n68Var);

    void b1(yd2 yd2Var);

    void c0(yd2 yd2Var, TLRPC.User user, float f, float f2);

    void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2);

    void d0(int i);

    boolean e0();

    void e1(yd2 yd2Var);

    boolean e2(fc7 fc7Var);

    CharacterStyle f0(yd2 yd2Var);

    void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z);

    void g1(yd2 yd2Var);

    void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton);

    boolean h0();

    boolean h2(yd2 yd2Var, TLRPC.User user);

    boolean i();

    void i0(fc7 fc7Var);

    void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3);

    boolean j2(yd2 yd2Var);

    void k();

    void k0(String str);

    void l0(yd2 yd2Var, int i);

    void n0(yd2 yd2Var);

    void o(yd2 yd2Var);

    void o1(yd2 yd2Var, float f, float f2);

    boolean p0(yd2 yd2Var, boolean z);

    void p1(yd2 yd2Var);

    void p2(yd2 yd2Var, float f, float f2);

    void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto);

    boolean q1();

    void q2();

    void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i);

    boolean r1(fc7 fc7Var);

    void r2(yd2 yd2Var);

    void s0(yd2 yd2Var, int i, int i2);

    boolean s1(yd2 yd2Var, int i);

    void t();

    boolean t0(yd2 yd2Var, TLRPC.Chat chat);

    void t1(yd2 yd2Var, boolean z);

    void t2(yd2 yd2Var, boolean z, boolean z2);

    boolean u2(int i);

    void v0(yd2 yd2Var, float f, float f2, boolean z);

    void v1(cc7 cc7Var);

    boolean v2(yd2 yd2Var, fc7 fc7Var);

    String w(long j);

    void w0();

    void w2();

    boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer);

    ryb x2();

    void y2(yd2 yd2Var);

    void z(yd2 yd2Var, float f, float f2);

    void z0(yd2 yd2Var, long j);
}
