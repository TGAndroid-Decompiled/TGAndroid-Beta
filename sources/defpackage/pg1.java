package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import android.widget.Toast;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class pg1 implements fd2 {
    public final ug1 a;

    public pg1(ug1 ug1Var) {
        this.a = ug1Var;
    }

    @Override
    public final boolean A1(om omVar) {
        return false;
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
        t87 t87Var = ld2Var.getMessageObject().C;
        long B0 = t87.B0(t87Var.k);
        xg1 xg1Var = this.a.n;
        if (B0 == (-xg1Var.f.id)) {
            for (int i2 = 0; i2 < xg1Var.q0.size(); i2++) {
                t87 t87Var2 = (t87) xg1Var.q0.get(i2);
                if (t87Var2 != null && t87Var2.U != 1 && t87Var2.L1() == t87Var.L1()) {
                    xg1Var.c1(t87Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", xg1Var.f.id);
        bundle.putInt("message_id", t87Var.L1());
        xg1Var.presentFragment(new bw1(bundle));
    }

    @Override
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        t87 messageObject = ld2Var.getMessageObject();
        xg1 xg1Var = this.a.n;
        if (xg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            xg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            xg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        xg1Var.a1(true);
        xg1Var.O0();
        xg1Var.F.f();
    }

    @Override
    public final ij8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        xg1 xg1Var = this.a.n;
        if (characterStyle != null) {
            t87 messageObject = ld2Var.getMessageObject();
            if (characterStyle instanceof fec) {
                ((fec) characterStyle).a();
                if (ol.D3()) {
                    Toast.makeText(xg1Var.getParentActivity(), pf6.M0(2131743833, null), 0).show();
                }
            } else if (characterStyle instanceof jec) {
                Long A = Utilities.A(((jec) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User X1 = zg7.s1(xg1.g0(xg1Var)).X1(A);
                    if (X1 != null) {
                        zg7.s1(xg1.h0(xg1Var)).H3(X1, null, xg1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = zg7.s1(xg1.i0(xg1Var)).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    zg7.s1(xg1.j0(xg1Var)).H3(null, M0, xg1Var, 0);
                }
            } else if (characterStyle instanceof gec) {
                String url = ((gec) characterStyle).getURL();
                if (url.startsWith("@")) {
                    zg7.s1(xg1.l0(xg1Var)).G3(url.substring(1), xg1Var, 0, null);
                } else if (url.startsWith("#")) {
                    rl3 rl3Var = new rl3(null);
                    rl3Var.p2 = url;
                    xg1Var.presentFragment(rl3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    ky0 i = op8.i(xg1Var.getParentActivity(), false, 1, null);
                    i.O = url2;
                    i.P = false;
                    CharSequence[] charSequenceArr = {pf6.M0(2131747531, null), pf6.M0(2131751724, null)};
                    vh vhVar = new vh(this, url2, (byte) 2);
                    i.L = charSequenceArr;
                    i.K = vhVar;
                    xg1Var.showDialog(i);
                } else if (characterStyle instanceof iec) {
                    String url3 = ((iec) characterStyle).getURL();
                    if (!k11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        String M02 = pf6.M0(2131747493, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M02;
                        pdVar.U = pf6.a0(null, null, 2131747496, url3);
                        alertDialog$Builder.j(pf6.M0(2131747531, null), new f11(xg1Var, url3, (byte) 6));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        xg1Var.showDialog(pdVar);
                        return;
                    }
                    k11.q(xg1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((k11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().k(messageObject) != null) {
                                return;
                            }
                            xg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    k11.q(xg1Var.getParentActivity(), url2, true);
                }
            }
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
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override
    public final kw1 S() {
        return null;
    }

    @Override
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        xg1 xg1Var = this.a.n;
        if (chat != null && chat != xg1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (zg7.s1(xg1.c0(xg1Var)).C(bundle, xg1Var, null, null)) {
                xg1Var.presentFragment(new bw1(bundle), true);
            }
        }
    }

    @Override
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        vc0 b;
        xg1 xg1Var = this.a.n;
        if (user != null && user.id != ygc.h(xg1.e0(xg1Var)).e()) {
            bd0[] bd0VarArr = {bd0.d, bd0.h};
            TLRPC.UserFull Y1 = xg1Var.getMessagesController().Y1(user.id);
            if (Y1 != null) {
                b = vc0.c(user, Y1, bd0VarArr);
            } else {
                b = vc0.b(user, xg1.f0(xg1Var), bd0VarArr);
            }
            if (qk4.i(b)) {
                qk4.t().J((ViewGroup) xg1Var.fragmentView, xg1Var.getResourceProvider(), b, new f11(this, ld2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != ygc.h(xg1.d0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void Z0(ld2 ld2Var) {
        boolean z;
        ug1 ug1Var = this.a;
        xg1 xg1Var = ug1Var.n;
        if (xg1Var.getParentActivity() == null) {
            return;
        }
        Context context = ug1Var.c;
        t87 messageObject = ld2Var.getMessageObject();
        if (ne2.T(xg1Var.f) && !xg1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        xg1Var.showDialog(zja.B0(context, messageObject, null, z, null));
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        xg1 xg1Var = this.a.n;
        long j = user.id;
        int i = xg1.R0;
        xg1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.y3(0);
        xg1Var.presentFragment(profileActivity);
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final void a2(ld2 ld2Var, float f, float f2) {
        xg1 xg1Var = this.a.n;
        int i = xg1.R0;
        xg1Var.M0(ld2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c0() {
        return true;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h() {
        a.t();
        boolean z = d21.a;
        a.q();
        k11.u(this.a.n.getParentActivity(), d21.g);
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
    public final boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        if (!t87.Q4(t87Var.k) && !t87Var.g4()) {
            if (!t87Var.I3()) {
                return false;
            }
            return MediaController.y().p0(this.a.n.q0, t87Var, 0L, true, null, 0L);
        }
        boolean U = MediaController.y().U(t87Var);
        MediaController.y().t0(null, false);
        return U;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override
    public final asb l2() {
        return null;
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void q0(defpackage.ld2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg1.q0(ld2, float, float, boolean):void");
    }

    @Override
    public final void q1(ld2 ld2Var, int i) {
        TLRPC.WebPage webPage;
        xg1 xg1Var = this.a.n;
        t87 messageObject = ld2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -t87.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            bw1 bw1Var = new bw1(bundle);
            if (ne2.c0(xg1Var.f)) {
                kr4.a(bw1Var, oj7.a(t87.B0(messageObject.k), t87.b2(xg1.m0(xg1Var), messageObject.k, true, false)));
            }
            xg1Var.presentFragment(bw1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    xg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = xg1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File g1 = ol.g1();
                g1.mkdirs();
                File file = new File(g1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                xg1Var.showDialog(new rc8(xg1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                k11.u(xg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
        xg1 xg1Var = this.a.n;
        lx3.D0(xg1Var, t87Var, xg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override
    public final void v(ld2 ld2Var, float f, float f2) {
        xg1 xg1Var = this.a.n;
        int i = xg1.R0;
        xg1Var.M0(ld2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean w0(ld2 ld2Var) {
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
    public final void A(ld2 ld2Var) {
    }

    @Override
    public final void C0(ld2 ld2Var) {
    }

    @Override
    public final void G(ld2 ld2Var) {
    }

    @Override
    public final void G1(ld2 ld2Var) {
    }

    @Override
    public final void I1(ld2 ld2Var) {
    }

    @Override
    public final void J0(ld2 ld2Var) {
    }

    @Override
    public final void N0(ld2 ld2Var) {
    }

    @Override
    public final void N1(ld2 ld2Var) {
    }

    @Override
    public final void O(ld2 ld2Var) {
    }

    @Override
    public final void Q(ld2 ld2Var) {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void T(t87 t87Var) {
    }

    @Override
    public final void T0(ld2 ld2Var) {
    }

    @Override
    public final void X0(ld2 ld2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d0(t87 t87Var) {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e2(ld2 ld2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ld2 ld2Var) {
    }

    @Override
    public final void j0(ld2 ld2Var) {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void l(ld2 ld2Var) {
    }

    @Override
    public final void m2(ld2 ld2Var) {
    }

    @Override
    public final void n1(q87 q87Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void v1(ld2 ld2Var) {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ld2 ld2Var, float f, float f2) {
    }

    @Override
    public final void f1(ld2 ld2Var, float f, float f2) {
    }

    @Override
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
