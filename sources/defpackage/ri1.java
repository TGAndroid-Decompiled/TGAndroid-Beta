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
public final class ri1 implements wf2 {
    public final vi1 a;

    public ri1(vi1 vi1Var) {
        this.a = vi1Var;
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f, float f2, boolean z) {
        qh7 qh7Var = dg2Var.getMessageObject().C;
        long E0 = qh7.E0(qh7Var.k);
        yi1 yi1Var = this.a.n;
        if (E0 == (-yi1Var.f.id)) {
            for (int i2 = 0; i2 < yi1Var.t0.size(); i2++) {
                qh7 qh7Var2 = (qh7) yi1Var.t0.get(i2);
                if (qh7Var2 != null && qh7Var2.U != ee2.b && qh7Var2.P1() == qh7Var.P1()) {
                    yi1Var.k1(qh7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", yi1Var.f.id);
        bundle.putInt("message_id", qh7Var.P1());
        yi1Var.presentFragment(new wx1(bundle));
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        yi1 yi1Var = this.a.n;
        if (characterStyle != null) {
            qh7 messageObject = dg2Var.getMessageObject();
            if (characterStyle instanceof bsc) {
                ((bsc) characterStyle).a();
                if (cn.G3()) {
                    Toast.makeText(yi1Var.getParentActivity(), uo6.M0(2131743643, null), 0).show();
                }
            } else if (characterStyle instanceof fsc) {
                Long A = Utilities.A(((fsc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User b2 = cq7.w1(yi1.n0(yi1Var)).b2(A);
                    if (b2 != null) {
                        cq7.w1(yi1.o0(yi1Var)).O3(b2, null, yi1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = cq7.w1(yi1.p0(yi1Var)).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    cq7.w1(yi1.q0(yi1Var)).O3(null, O0, yi1Var, 0);
                }
            } else if (characterStyle instanceof csc) {
                String url = ((csc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    cq7.w1(yi1.s0(yi1Var)).N3(url.substring(1), yi1Var, 0, null);
                } else if (url.startsWith("#")) {
                    eq3 eq3Var = new eq3(null);
                    eq3Var.s2 = url;
                    yi1Var.presentFragment(eq3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    h01 j = k09.j(yi1Var.getParentActivity(), false, 1, null);
                    j.R = url2;
                    j.S = false;
                    CharSequence[] charSequenceArr = {uo6.M0(2131747382, null), uo6.M0(2131751690, null)};
                    jj jjVar = new jj(this, url2, (byte) 2);
                    j.O = charSequenceArr;
                    j.N = jjVar;
                    yi1Var.showDialog(j);
                } else if (characterStyle instanceof esc) {
                    String url3 = ((esc) characterStyle).getURL();
                    if (!k31.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        String M0 = uo6.M0(2131747344, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.a0(null, null, 2131747347, url3);
                        alertDialog$Builder.j(uo6.M0(2131747382, null), new e31(yi1Var, url3, (byte) 6));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        yi1Var.showDialog(efVar);
                        return;
                    }
                    k31.q(yi1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((k31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().k(messageObject) != null) {
                                return;
                            }
                            yi1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    k31.q(yi1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        qh7 messageObject = dg2Var.getMessageObject();
        yi1 yi1Var = this.a.n;
        if (yi1Var.u0.contains(Long.valueOf(messageObject.T))) {
            yi1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            yi1Var.u0.add(Long.valueOf(messageObject.T));
        }
        yi1Var.i1(true);
        yi1Var.W0();
        yi1Var.I.f();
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
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        yi1 yi1Var = this.a.n;
        if (chat != null && chat != yi1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (cq7.w1(yi1.j0(yi1Var)).C(bundle, yi1Var, null, null)) {
                yi1Var.presentFragment(new wx1(bundle), true);
            }
        }
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        se0 b;
        yi1 yi1Var = this.a.n;
        if (user != null && user.id != yuc.h(yi1.l0(yi1Var)).e()) {
            ye0[] ye0VarArr = {ye0.d, ye0.h};
            TLRPC.UserFull c2 = yi1Var.getMessagesController().c2(user.id);
            if (c2 != null) {
                b = se0.c(user, c2, ye0VarArr);
            } else {
                b = se0.b(user, yi1.m0(yi1Var), ye0VarArr);
            }
            if (tq4.h(b)) {
                tq4.q().G((ViewGroup) yi1Var.fragmentView, yi1Var.getResourceProvider(), b, new e31(this, dg2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != yuc.h(yi1.k0(this.a.n)).e()) {
            a(user);
        }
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
    public final void W0(dg2 dg2Var) {
        boolean z;
        vi1 vi1Var = this.a;
        yi1 yi1Var = vi1Var.n;
        if (yi1Var.getParentActivity() == null) {
            return;
        }
        Context context = vi1Var.c;
        qh7 messageObject = dg2Var.getMessageObject();
        if (fh2.T(yi1Var.f) && !yi1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        yi1Var.showDialog(jwa.C0(context, messageObject, null, z, null));
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final void Z1(dg2 dg2Var, float f, float f2) {
        yi1 yi1Var = this.a.n;
        int i = yi1.U0;
        yi1Var.U0(dg2Var, 0.0f, 0.0f);
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        yi1 yi1Var = this.a.n;
        long j = user.id;
        int i = yi1.U0;
        yi1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        yi1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final boolean b() {
        return true;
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
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        if (!qh7.d5(qh7Var.k) && !qh7Var.s4()) {
            if (!qh7Var.U3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, qh7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(qh7Var);
        MediaController.x().q0(null, false);
        return Q;
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final void j() {
        a.t();
        boolean z = e41.a;
        a.q();
        k31.u(this.a.n.getParentActivity(), e41.g);
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void m0(defpackage.dg2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri1.m0(dg2, float, float, boolean):void");
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
        TLRPC.WebPage webPage;
        yi1 yi1Var = this.a.n;
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -qh7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.P1());
            wx1 wx1Var = new wx1(bundle);
            if (fh2.c0(yi1Var.f)) {
                nx4.a(wx1Var, ps7.a(qh7.E0(messageObject.k), qh7.i2(yi1.t0(yi1Var), messageObject.k, true, false)));
            }
            yi1Var.presentFragment(wx1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                    yi1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User b2 = yi1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File j1 = cn.j1();
                j1.mkdirs();
                File file = new File(j1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                yi1Var.showDialog(new mn8(yi1Var, null, b2, null, file, null, str2, str3, null));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                k31.u(yi1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        yi1 yi1Var = this.a.n;
        l24.E0(yi1Var, qh7Var, yi1Var.G0, str2, str3, str4, str, i, i2, -1, false);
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
    public final void v(dg2 dg2Var, float f, float f2) {
        yi1 yi1Var = this.a.n;
        int i = yi1.U0;
        yi1Var.U0(dg2Var, 0.0f, 0.0f);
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
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
