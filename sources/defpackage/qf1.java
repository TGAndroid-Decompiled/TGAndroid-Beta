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
public final class qf1 implements zb2 {
    public final vf1 a;

    public qf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
        a77 a77Var = fc2Var.getMessageObject().C;
        long B0 = a77.B0(a77Var.k);
        yf1 yf1Var = this.a.n;
        if (B0 == (-yf1Var.f.id)) {
            for (int i2 = 0; i2 < yf1Var.q0.size(); i2++) {
                a77 a77Var2 = (a77) yf1Var.q0.get(i2);
                if (a77Var2 != null && a77Var2.U != 1 && a77Var2.L1() == a77Var.L1()) {
                    yf1Var.b1(a77Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yf1Var.f.id);
        bundle.putInt("message_id", a77Var.L1());
        yf1Var.presentFragment(new cv1(bundle));
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        a77 messageObject = fc2Var.getMessageObject();
        yf1 yf1Var = this.a.n;
        if (yf1Var.r0.contains(Long.valueOf(messageObject.T))) {
            yf1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            yf1Var.r0.add(Long.valueOf(messageObject.T));
        }
        yf1Var.Z0(true);
        yf1Var.N0();
        yf1Var.F.f();
    }

    @Override
    public final nh8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        yf1 yf1Var = this.a.n;
        if (characterStyle != null) {
            a77 messageObject = fc2Var.getMessageObject();
            if (characterStyle instanceof dcc) {
                ((dcc) characterStyle).a();
                if (hl.D3()) {
                    Toast.makeText(yf1Var.getParentActivity(), xd6.M0(2131743839, null), 0).show();
                }
            } else if (characterStyle instanceof hcc) {
                Long A = Utilities.A(((hcc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User X1 = ef7.s1(yf1.f0(yf1Var)).X1(A);
                    if (X1 != null) {
                        ef7.s1(yf1.g0(yf1Var)).I3(X1, null, yf1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = ef7.s1(yf1.h0(yf1Var)).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    ef7.s1(yf1.i0(yf1Var)).I3(null, M0, yf1Var, 0);
                }
            } else if (characterStyle instanceof ecc) {
                String url = ((ecc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    ef7.s1(yf1.k0(yf1Var)).H3(url.substring(1), yf1Var, 0, null);
                } else if (url.startsWith("#")) {
                    gk3 gk3Var = new gk3(null);
                    gk3Var.p2 = url;
                    yf1Var.presentFragment(gk3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    nx0 i = tn8.i(yf1Var.getParentActivity(), false, 1, null);
                    i.P = url2;
                    i.Q = false;
                    CharSequence[] charSequenceArr = {xd6.M0(2131747536, null), xd6.M0(2131751724, null)};
                    oh ohVar = new oh(this, url2, (byte) 2);
                    i.M = charSequenceArr;
                    i.L = ohVar;
                    yf1Var.showDialog(i);
                } else if (characterStyle instanceof gcc) {
                    String url3 = ((gcc) characterStyle).getURL();
                    if (!n01.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        String M02 = xd6.M0(2131747498, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M02;
                        idVar.U = xd6.a0(null, null, 2131747501, url3);
                        alertDialog$Builder.j(xd6.M0(2131747536, null), new i01(yf1Var, url3, (byte) 6));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        yf1Var.showDialog(idVar);
                        return;
                    }
                    n01.q(yf1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((n01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().k(messageObject) != null) {
                                return;
                            }
                            yf1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    n01.q(yf1Var.getParentActivity(), url2, true);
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
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        yf1 yf1Var = this.a.n;
        if (chat != null && chat != yf1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (ef7.s1(yf1.b0(yf1Var)).C(bundle, yf1Var, null, null)) {
                yf1Var.presentFragment(new cv1(bundle), true);
            }
        }
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        yb0 b;
        yf1 yf1Var = this.a.n;
        if (user != null && user.id != wec.h(yf1.d0(yf1Var)).e()) {
            ec0[] ec0VarArr = {ec0.d, ec0.h};
            TLRPC.UserFull Y1 = yf1Var.getMessagesController().Y1(user.id);
            if (Y1 != null) {
                b = yb0.c(user, Y1, ec0VarArr);
            } else {
                b = yb0.b(user, yf1.e0(yf1Var), ec0VarArr);
            }
            if (zi4.h(b)) {
                zi4.t().J((ViewGroup) yf1Var.fragmentView, yf1Var.getResourceProvider(), b, new i01(this, fc2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != wec.h(yf1.c0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        yf1 yf1Var = this.a.n;
        long j = user.id;
        int i = yf1.R0;
        yf1Var.I0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.x3(0);
        yf1Var.presentFragment(profileActivity);
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final void a1(fc2 fc2Var) {
        boolean z;
        vf1 vf1Var = this.a;
        yf1 yf1Var = vf1Var.n;
        if (yf1Var.getParentActivity() == null) {
            return;
        }
        Context context = vf1Var.c;
        a77 messageObject = fc2Var.getMessageObject();
        if (gd2.T(yf1Var.f) && !yf1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        yf1Var.showDialog(dia.H0(context, messageObject, null, z, null));
    }

    @Override
    public final void a2(fc2 fc2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(fc2Var, 0.0f, 0.0f);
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
    public final boolean h() {
        return true;
    }

    @Override
    public final void i() {
        a.t();
        boolean z = g11.a;
        a.q();
        n01.u(this.a.n.getParentActivity(), g11.g);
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
    public final boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        if (!a77.Q4(a77Var.k) && !a77Var.g4()) {
            if (!a77Var.I3()) {
                return false;
            }
            return MediaController.z().q0(this.a.n.q0, a77Var, 0L, true, null, 0L);
        }
        boolean V = MediaController.z().V(a77Var);
        MediaController.z().u0(null, false);
        return V;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override
    public final zpb l2() {
        return null;
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void q0(defpackage.fc2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf1.q0(fc2, float, float, boolean):void");
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
        TLRPC.WebPage webPage;
        yf1 yf1Var = this.a.n;
        a77 messageObject = fc2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -a77.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            cv1 cv1Var = new cv1(bundle);
            if (gd2.c0(yf1Var.f)) {
                up4.a(cv1Var, th7.a(a77.B0(messageObject.k), a77.b2(yf1.l0(yf1Var), messageObject.k, true, false)));
            }
            yf1Var.presentFragment(cv1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    yf1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = yf1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File g1 = hl.g1();
                g1.mkdirs();
                File file = new File(g1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                yf1Var.showDialog(new wa8(yf1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                n01.u(yf1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        yf1 yf1Var = this.a.n;
        uv3.J0(yf1Var, a77Var, yf1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void u(fc2 fc2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(fc2Var, 0.0f, 0.0f);
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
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
    public final void A(fc2 fc2Var) {
    }

    @Override
    public final void C0(fc2 fc2Var) {
    }

    @Override
    public final void G(fc2 fc2Var) {
    }

    @Override
    public final void G1(fc2 fc2Var) {
    }

    @Override
    public final void I1(fc2 fc2Var) {
    }

    @Override
    public final void J0(fc2 fc2Var) {
    }

    @Override
    public final void N0(fc2 fc2Var) {
    }

    @Override
    public final void N1(fc2 fc2Var) {
    }

    @Override
    public final void O(fc2 fc2Var) {
    }

    @Override
    public final void Q(fc2 fc2Var) {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void T(a77 a77Var) {
    }

    @Override
    public final void U0(fc2 fc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(fc2 fc2Var) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d0(a77 a77Var) {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e2(fc2 fc2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(fc2 fc2Var) {
    }

    @Override
    public final void j0(fc2 fc2Var) {
    }

    @Override
    public final void k(fc2 fc2Var) {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void m2(fc2 fc2Var) {
    }

    @Override
    public final void n1(x67 x67Var) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void v1(fc2 fc2Var) {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
