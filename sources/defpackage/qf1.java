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
public final class qf1 implements yb2 {
    public final vf1 a;

    public qf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f, float f2, boolean z) {
        y57 y57Var = ec2Var.getMessageObject().C;
        long B0 = y57.B0(y57Var.k);
        yf1 yf1Var = this.a.n;
        if (B0 == (-yf1Var.f.id)) {
            for (int i2 = 0; i2 < yf1Var.q0.size(); i2++) {
                y57 y57Var2 = (y57) yf1Var.q0.get(i2);
                if (y57Var2 != null && y57Var2.U != 1 && y57Var2.L1() == y57Var.L1()) {
                    yf1Var.b1(y57Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yf1Var.f.id);
        bundle.putInt("message_id", y57Var.L1());
        yf1Var.presentFragment(new cv1(bundle));
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        y57 messageObject = ec2Var.getMessageObject();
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
    public final fg8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        yf1 yf1Var = this.a.n;
        if (characterStyle != null) {
            y57 messageObject = ec2Var.getMessageObject();
            if (characterStyle instanceof wac) {
                ((wac) characterStyle).a();
                if (gl.D3()) {
                    Toast.makeText(yf1Var.getParentActivity(), sc6.M0(2131743839, null), 0).show();
                }
            } else if (characterStyle instanceof abc) {
                Long A = Utilities.A(((abc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User X1 = ce7.s1(yf1.e0(yf1Var)).X1(A);
                    if (X1 != null) {
                        ce7.s1(yf1.f0(yf1Var)).I3(X1, null, yf1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = ce7.s1(yf1.g0(yf1Var)).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    ce7.s1(yf1.h0(yf1Var)).I3(null, M0, yf1Var, 0);
                }
            } else if (characterStyle instanceof xac) {
                String url = ((xac) characterStyle).getURL();
                if (url.startsWith("@")) {
                    ce7.s1(yf1.j0(yf1Var)).H3(url.substring(1), yf1Var, 0, null);
                } else if (url.startsWith("#")) {
                    dk3 dk3Var = new dk3(null);
                    dk3Var.p2 = url;
                    yf1Var.presentFragment(dk3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    nx0 i = km8.i(yf1Var.getParentActivity(), false, 1, null);
                    i.P = url2;
                    i.Q = false;
                    CharSequence[] charSequenceArr = {sc6.M0(2131747536, null), sc6.M0(2131751724, null)};
                    nh nhVar = new nh(this, url2, (byte) 2);
                    i.M = charSequenceArr;
                    i.L = nhVar;
                    yf1Var.showDialog(i);
                } else if (characterStyle instanceof zac) {
                    String url3 = ((zac) characterStyle).getURL();
                    if (!n01.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        String M02 = sc6.M0(2131747498, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M02;
                        hdVar.U = sc6.a0(null, null, 2131747501, url3);
                        alertDialog$Builder.j(sc6.M0(2131747536, null), new i01(yf1Var, url3, (byte) 6));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        yf1Var.showDialog(hdVar);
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
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        yf1 yf1Var = this.a.n;
        if (chat != null && chat != yf1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (ce7.s1(yf1.a0(yf1Var)).C(bundle, yf1Var, null, null)) {
                yf1Var.presentFragment(new cv1(bundle), true);
            }
        }
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        yb0 b;
        yf1 yf1Var = this.a.n;
        if (user != null && user.id != pdc.h(yf1.c0(yf1Var)).e()) {
            ec0[] ec0VarArr = {ec0.d, ec0.h};
            TLRPC.UserFull Y1 = yf1Var.getMessagesController().Y1(user.id);
            if (Y1 != null) {
                b = yb0.c(user, Y1, ec0VarArr);
            } else {
                b = yb0.b(user, yf1.d0(yf1Var), ec0VarArr);
            }
            if (si4.i(b)) {
                si4.r().J((ViewGroup) yf1Var.fragmentView, yf1Var.getResourceProvider(), b, new i01(this, ec2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != pdc.h(yf1.b0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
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
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final void a1(ec2 ec2Var) {
        boolean z;
        vf1 vf1Var = this.a;
        yf1 yf1Var = vf1Var.n;
        if (yf1Var.getParentActivity() == null) {
            return;
        }
        Context context = vf1Var.c;
        y57 messageObject = ec2Var.getMessageObject();
        if (fd2.T(yf1Var.f) && !yf1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        yf1Var.showDialog(xga.H0(context, messageObject, null, z, null));
    }

    @Override
    public final void a2(ec2 ec2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(ec2Var, 0.0f, 0.0f);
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
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
            if (!y57Var.I3()) {
                return false;
            }
            return MediaController.z().r0(this.a.n.q0, y57Var, 0L, true, null, 0L);
        }
        boolean W = MediaController.z().W(y57Var);
        MediaController.z().v0(null, false);
        return W;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override
    public final rob l2() {
        return null;
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void q0(defpackage.ec2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf1.q0(ec2, float, float, boolean):void");
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
        TLRPC.WebPage webPage;
        yf1 yf1Var = this.a.n;
        y57 messageObject = ec2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -y57.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            cv1 cv1Var = new cv1(bundle);
            if (fd2.c0(yf1Var.f)) {
                pp4.a(cv1Var, qg7.a(y57.B0(messageObject.k), y57.b2(yf1.k0(yf1Var), messageObject.k, true, false)));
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
                File g1 = gl.g1();
                g1.mkdirs();
                File file = new File(g1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                yf1Var.showDialog(new p98(yf1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                n01.u(yf1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        yf1 yf1Var = this.a.n;
        rv3.J0(yf1Var, y57Var, yf1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final void v(ec2 ec2Var, float f, float f2) {
        yf1 yf1Var = this.a.n;
        int i = yf1.R0;
        yf1Var.L0(ec2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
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
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f, float f2) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
