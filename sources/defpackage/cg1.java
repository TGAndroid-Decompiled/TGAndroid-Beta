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
public final class cg1 implements sc2 {
    public final hg1 a;

    public cg1(hg1 hg1Var) {
        this.a = hg1Var;
    }

    @Override
    public final boolean A0(long j) {
        return false;
    }

    @Override
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
        a87 a87Var = yc2Var.getMessageObject().C;
        long B0 = a87.B0(a87Var.k);
        kg1 kg1Var = this.a.n;
        if (B0 == (-kg1Var.f.id)) {
            for (int i2 = 0; i2 < kg1Var.q0.size(); i2++) {
                a87 a87Var2 = (a87) kg1Var.q0.get(i2);
                if (a87Var2 != null && a87Var2.U != 1 && a87Var2.L1() == a87Var.L1()) {
                    kg1Var.b1(a87Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", kg1Var.f.id);
        bundle.putInt("message_id", a87Var.L1());
        kg1Var.presentFragment(new ov1(bundle));
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        a87 messageObject = yc2Var.getMessageObject();
        kg1 kg1Var = this.a.n;
        if (kg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            kg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            kg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        kg1Var.Z0(true);
        kg1Var.N0();
        kg1Var.F.f();
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        kg1 kg1Var = this.a.n;
        if (characterStyle != null) {
            a87 messageObject = yc2Var.getMessageObject();
            if (characterStyle instanceof idc) {
                ((idc) characterStyle).a();
                if (gl.D3()) {
                    Toast.makeText(kg1Var.getParentActivity(), ve6.M0(2131743839, null), 0).show();
                }
            } else if (characterStyle instanceof mdc) {
                Long A = Utilities.A(((mdc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User X1 = fg7.s1(kg1.f0(kg1Var)).X1(A);
                    if (X1 != null) {
                        fg7.s1(kg1.g0(kg1Var)).I3(X1, null, kg1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = fg7.s1(kg1.h0(kg1Var)).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    fg7.s1(kg1.i0(kg1Var)).I3(null, M0, kg1Var, 0);
                }
            } else if (characterStyle instanceof jdc) {
                String url = ((jdc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    fg7.s1(kg1.k0(kg1Var)).H3(url.substring(1), kg1Var, 0, null);
                } else if (url.startsWith("#")) {
                    yk3 yk3Var = new yk3(null);
                    yk3Var.p2 = url;
                    kg1Var.presentFragment(yk3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    yx0 i = yo8.i(kg1Var.getParentActivity(), false, 1, null);
                    i.O = url2;
                    i.P = false;
                    CharSequence[] charSequenceArr = {ve6.M0(2131747536, null), ve6.M0(2131751724, null)};
                    nh nhVar = new nh(this, url2, (byte) 2);
                    i.L = charSequenceArr;
                    i.K = nhVar;
                    kg1Var.showDialog(i);
                } else if (characterStyle instanceof ldc) {
                    String url3 = ((ldc) characterStyle).getURL();
                    if (!y01.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        String M02 = ve6.M0(2131747498, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M02;
                        hdVar.U = ve6.a0(null, null, 2131747501, url3);
                        alertDialog$Builder.j(ve6.M0(2131747536, null), new t01(kg1Var, url3, (byte) 6));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        kg1Var.showDialog(hdVar);
                        return;
                    }
                    y01.q(kg1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((y01.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().k(messageObject) != null) {
                                return;
                            }
                            kg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    y01.q(kg1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final ri8 M1() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O1(long j) {
        return false;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override
    public final xv1 S() {
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U1(a87 a87Var) {
        return true;
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != bgc.h(kg1.c0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        kg1 kg1Var = this.a.n;
        if (chat != null && chat != kg1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (fg7.s1(kg1.b0(kg1Var)).C(bundle, kg1Var, null, null)) {
                kg1Var.presentFragment(new ov1(bundle), true);
            }
        }
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        ic0 b;
        kg1 kg1Var = this.a.n;
        if (user != null && user.id != bgc.h(kg1.d0(kg1Var)).e()) {
            oc0[] oc0VarArr = {oc0.d, oc0.h};
            TLRPC.UserFull Y1 = kg1Var.getMessagesController().Y1(user.id);
            if (Y1 != null) {
                b = ic0.c(user, Y1, oc0VarArr);
            } else {
                b = ic0.b(user, kg1.e0(kg1Var), oc0VarArr);
            }
            if (wj4.j(b)) {
                wj4.t().J((ViewGroup) kg1Var.fragmentView, kg1Var.getResourceProvider(), b, new t01(this, yc2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void Z0(yc2 yc2Var) {
        boolean z;
        hg1 hg1Var = this.a;
        kg1 kg1Var = hg1Var.n;
        if (kg1Var.getParentActivity() == null) {
            return;
        }
        Context context = hg1Var.c;
        a87 messageObject = yc2Var.getMessageObject();
        if (ae2.T(kg1Var.f) && !kg1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        kg1Var.showDialog(ija.B0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        kg1 kg1Var = this.a.n;
        long j = user.id;
        int i = kg1.R0;
        kg1Var.I0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.x3(0);
        kg1Var.presentFragment(profileActivity);
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final void d2(yc2 yc2Var, float f, float f2) {
        kg1 kg1Var = this.a.n;
        int i = kg1.R0;
        kg1Var.L0(yc2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h() {
        a.t();
        boolean z = r11.a;
        a.q();
        y01.u(this.a.n.getParentActivity(), r11.g);
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(a87 a87Var) {
        return pp1.a(a87Var);
    }

    @Override
    public final boolean m2(int i) {
        return false;
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        if (!a87.Q4(a87Var.k) && !a87Var.g4()) {
            if (!a87Var.I3()) {
                return false;
            }
            return MediaController.z().q0(this.a.n.q0, a87Var, 0L, true, null, 0L);
        }
        boolean V = MediaController.z().V(a87Var);
        MediaController.z().u0(null, false);
        return V;
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final frb p2() {
        return null;
    }

    @Override
    public final void r0(defpackage.yc2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg1.r0(yc2, float, float, boolean):void");
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
        TLRPC.WebPage webPage;
        kg1 kg1Var = this.a.n;
        a87 messageObject = yc2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -a87.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            ov1 ov1Var = new ov1(bundle);
            if (ae2.c0(kg1Var.f)) {
                rq4.a(ov1Var, ui7.a(a87.B0(messageObject.k), a87.b2(kg1.l0(kg1Var), messageObject.k, true, false)));
            }
            kg1Var.presentFragment(ov1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    kg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = kg1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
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
                kg1Var.showDialog(new ac8(kg1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                y01.u(kg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final void u(yc2 yc2Var, float f, float f2) {
        kg1 kg1Var = this.a.n;
        int i = kg1.R0;
        kg1Var.L0(yc2Var, 0.0f, 0.0f);
    }

    @Override
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
        kg1 kg1Var = this.a.n;
        sw3.D0(kg1Var, a87Var, kg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void A(yc2 yc2Var) {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void F0(yc2 yc2Var) {
    }

    @Override
    public final void G(yc2 yc2Var) {
    }

    @Override
    public final void J1(yc2 yc2Var) {
    }

    @Override
    public final void L1(yc2 yc2Var) {
    }

    @Override
    public final void M0(yc2 yc2Var) {
    }

    @Override
    public final void P(yc2 yc2Var) {
    }

    @Override
    public final void Q0(yc2 yc2Var) {
    }

    @Override
    public final void Q1(yc2 yc2Var) {
    }

    @Override
    public final void R(yc2 yc2Var) {
    }

    @Override
    public final void T(a87 a87Var) {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void U0(yc2 yc2Var) {
    }

    @Override
    public final void X0(yc2 yc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e0(a87 a87Var) {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h0(String str) {
    }

    @Override
    public final void i2(yc2 yc2Var) {
    }

    @Override
    public final void k0(yc2 yc2Var) {
    }

    @Override
    public final void k1(yc2 yc2Var) {
    }

    @Override
    public final void l(yc2 yc2Var) {
    }

    @Override
    public final void o2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q1(x77 x77Var) {
    }

    @Override
    public final void q2(yc2 yc2Var) {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void y1(yc2 yc2Var) {
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void N1(String str, String str2) {
    }

    @Override
    public final void P1(yc2 yc2Var, a88 a88Var) {
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
