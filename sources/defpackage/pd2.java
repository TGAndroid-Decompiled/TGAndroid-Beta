package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public interface pd2 {
    void A1(vd2 vd2Var, qr0 qr0Var);

    void B0(vd2 vd2Var, boolean z);

    void B1();

    boolean C1(bn bnVar);

    boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem);

    void D0(vd2 vd2Var);

    void E(vd2 vd2Var, TLRPC.Document document, RectF rectF);

    void F(vd2 vd2Var);

    void G(vd2 vd2Var, int i, float f, float f2, boolean z);

    void G1(vd2 vd2Var, TLObject tLObject, boolean z);

    boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z);

    void H1(vd2 vd2Var);

    boolean J();

    void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto);

    void J1(vd2 vd2Var);

    void K0(vd2 vd2Var);

    em8 K1();

    void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z);

    void L1(String str, String str2);

    boolean M();

    void M0(vd2 vd2Var, float f, float f2);

    boolean M1(long j);

    int N();

    String N0(vd2 vd2Var);

    void N1(vd2 vd2Var, lb8 lb8Var);

    void O(vd2 vd2Var);

    void O0(vd2 vd2Var);

    void O1(vd2 vd2Var);

    int P(vd2 vd2Var);

    void Q(vd2 vd2Var);

    tw1 R();

    boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock);

    void S(pa7 pa7Var);

    void S0();

    boolean S1(pa7 pa7Var);

    void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia);

    void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z);

    void V(vd2 vd2Var, TLRPC.User user, float f, float f2);

    void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton);

    void W0(vd2 vd2Var);

    boolean W1(vd2 vd2Var, TLRPC.User user);

    void X(int i);

    void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2);

    boolean X1(vd2 vd2Var);

    boolean Y();

    CharacterStyle Z(vd2 vd2Var);

    void a1(vd2 vd2Var);

    boolean b();

    void b2(vd2 vd2Var, float f, float f2);

    boolean c0();

    void c1(vd2 vd2Var);

    void d0(pa7 pa7Var);

    void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3);

    void e2();

    boolean f();

    void f2(vd2 vd2Var);

    void g();

    void g0(String str);

    void h0(vd2 vd2Var, int i);

    void i1(vd2 vd2Var, float f, float f2);

    void i2(vd2 vd2Var, boolean z, boolean z2);

    void j0(vd2 vd2Var);

    void j1(vd2 vd2Var);

    boolean j2(int i);

    void k(vd2 vd2Var);

    boolean k0(vd2 vd2Var, boolean z);

    boolean k2(vd2 vd2Var, pa7 pa7Var);

    void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto);

    boolean l1();

    void l2();

    void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i);

    boolean m1(pa7 pa7Var);

    qub m2();

    void n0(vd2 vd2Var, int i, int i2);

    boolean n1(vd2 vd2Var, int i);

    void n2(vd2 vd2Var);

    boolean o0(vd2 vd2Var, TLRPC.Chat chat);

    void o1(vd2 vd2Var, boolean z);

    void p1(ma7 ma7Var);

    void q();

    void q0(vd2 vd2Var, float f, float f2, boolean z);

    void r0();

    boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer);

    String t(long j);

    void t1(vd2 vd2Var, int i);

    void u(vd2 vd2Var, float f, float f2);

    void u0(vd2 vd2Var, long j);

    void u1(vd2 vd2Var, boolean z, boolean z2);

    void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2);

    boolean w0(vd2 vd2Var);

    void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z);

    void x1(vd2 vd2Var);

    void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str);

    boolean y0(long j);

    boolean y1();

    void z(vd2 vd2Var);
}
