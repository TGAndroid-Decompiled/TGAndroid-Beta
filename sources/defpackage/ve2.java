package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public interface ve2 {
    boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem);

    void B0(bf2 bf2Var, boolean z);

    void D(bf2 bf2Var, TLRPC.Document document, RectF rectF);

    void D0(bf2 bf2Var);

    void D1(bf2 bf2Var, TLObject tLObject, boolean z);

    void E(bf2 bf2Var);

    void E1(bf2 bf2Var);

    void G1(bf2 bf2Var);

    void H(bf2 bf2Var, int i, float f, float f2, boolean z);

    boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z);

    qt8 H1();

    boolean I();

    void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto);

    void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z);

    void J1(String str, String str2);

    boolean K();

    boolean K1(long j);

    void L0(bf2 bf2Var);

    void M0(bf2 bf2Var, float f, float f2);

    void M1(bf2 bf2Var);

    boolean O1(ug7 ug7Var);

    int P();

    String P0(bf2 bf2Var);

    void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z);

    void Q(bf2 bf2Var);

    void Q0(bf2 bf2Var);

    void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton);

    int R(bf2 bf2Var);

    boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock);

    boolean R1(bf2 bf2Var, TLRPC.User user);

    void S(bf2 bf2Var);

    void S0();

    jx1 T();

    void T0(bf2 bf2Var);

    void U(ug7 ug7Var);

    void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2);

    boolean U1(bf2 bf2Var);

    void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia);

    void W(bf2 bf2Var, lb8 lb8Var);

    void W0(bf2 bf2Var);

    void W1(bf2 bf2Var, float f, float f2);

    void X(bf2 bf2Var, TLRPC.User user, float f, float f2);

    void X1();

    void Y(int i);

    void Y0(bf2 bf2Var);

    void Y1(bf2 bf2Var);

    boolean Z();

    CharacterStyle a0(bf2 bf2Var);

    void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3);

    void a2(bf2 bf2Var, boolean z, boolean z2);

    boolean b();

    boolean b2(int i);

    boolean c0();

    boolean c2(bf2 bf2Var, ug7 ug7Var);

    void d0(ug7 ug7Var);

    void d2();

    void e0(String str);

    l4c e2();

    void f0(bf2 bf2Var, int i);

    void f1(bf2 bf2Var, float f, float f2);

    void f2(bf2 bf2Var);

    void g1(bf2 bf2Var);

    void h0(bf2 bf2Var);

    boolean h1();

    boolean i();

    boolean i1(ug7 ug7Var);

    boolean j0(bf2 bf2Var, boolean z);

    boolean j1(bf2 bf2Var, int i);

    void k();

    void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto);

    void k1(bf2 bf2Var, boolean z);

    void l0(bf2 bf2Var, int i, int i2);

    void l1(rg7 rg7Var);

    void m(bf2 bf2Var);

    boolean m0(bf2 bf2Var, TLRPC.Chat chat);

    void o0(bf2 bf2Var, float f, float f2, boolean z);

    void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i);

    void p0();

    void p1(bf2 bf2Var, int i);

    boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer);

    void q1(bf2 bf2Var, boolean z, boolean z2);

    void r();

    void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2);

    void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z);

    String t(long j);

    void t0(bf2 bf2Var, long j);

    void t1(bf2 bf2Var);

    boolean u0(bf2 bf2Var);

    boolean u1();

    void v(bf2 bf2Var, float f, float f2);

    int v0();

    void v1(bf2 bf2Var, hs0 hs0Var);

    void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str);

    boolean y0(long j);

    void y1();

    void z(bf2 bf2Var);

    boolean z1(cn cnVar);
}
