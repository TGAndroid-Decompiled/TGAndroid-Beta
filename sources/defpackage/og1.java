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
public final class og1 implements vc2 {
    public final tg1 a;

    public og1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
        s67 s67Var = bd2Var.getMessageObject().C;
        long B0 = s67.B0(s67Var.k);
        wg1 wg1Var = this.a.n;
        if (B0 == (-wg1Var.f.id)) {
            for (int i2 = 0; i2 < wg1Var.q0.size(); i2++) {
                s67 s67Var2 = (s67) wg1Var.q0.get(i2);
                if (s67Var2 != null && s67Var2.U != 1 && s67Var2.L1() == s67Var.L1()) {
                    wg1Var.c1(s67Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", wg1Var.f.id);
        bundle.putInt("message_id", s67Var.L1());
        wg1Var.presentFragment(new zv1(bundle));
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        s67 messageObject = bd2Var.getMessageObject();
        wg1 wg1Var = this.a.n;
        if (wg1Var.r0.contains(Long.valueOf(messageObject.T))) {
            wg1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            wg1Var.r0.add(Long.valueOf(messageObject.T));
        }
        wg1Var.a1(true);
        wg1Var.O0();
        wg1Var.F.f();
    }

    @Override
    public final og8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        wg1 wg1Var = this.a.n;
        if (characterStyle != null) {
            s67 messageObject = bd2Var.getMessageObject();
            if (characterStyle instanceof hbc) {
                hbc hbcVar = (hbc) characterStyle;
                hm.g(hbcVar.a.subSequence(hbcVar.b, hbcVar.c).toString());
                if (hm.C3()) {
                    Toast.makeText(wg1Var.getParentActivity(), nd6.M0(2131743815, null), 0).show();
                }
            } else if (characterStyle instanceof lbc) {
                Long A = Utilities.A(((lbc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User Y1 = ye7.t1(wg1.g0(wg1Var)).Y1(A);
                    if (Y1 != null) {
                        ye7.t1(wg1.h0(wg1Var)).J3(Y1, null, wg1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = ye7.t1(wg1.i0(wg1Var)).N0(Long.valueOf(-longValue));
                if (N0 != null) {
                    ye7.t1(wg1.j0(wg1Var)).J3(null, N0, wg1Var, 0);
                }
            } else if (characterStyle instanceof ibc) {
                String url = ((ibc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    ye7.t1(wg1.l0(wg1Var)).I3(url.substring(1), wg1Var, 0, null);
                } else if (url.startsWith("#")) {
                    bl3 bl3Var = new bl3(null);
                    bl3Var.p2 = url;
                    wg1Var.presentFragment(bl3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    my0 i = um8.i(wg1Var.getParentActivity(), false, 1, null);
                    i.P = url2;
                    i.Q = false;
                    CharSequence[] charSequenceArr = {nd6.M0(2131747512, null), nd6.M0(2131751700, null)};
                    oi oiVar = new oi(this, url2, (byte) 2);
                    i.M = charSequenceArr;
                    i.L = oiVar;
                    wg1Var.showDialog(i);
                } else if (characterStyle instanceof kbc) {
                    String url3 = ((kbc) characterStyle).getURL();
                    if (!m11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        String M0 = nd6.M0(2131747474, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.a0(null, null, 2131747477, url3);
                        alertDialog$Builder.j(nd6.M0(2131747512, null), new h11(wg1Var, url3, (byte) 6));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        wg1Var.showDialog(ieVar);
                        return;
                    }
                    m11.q(wg1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((m11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().k(messageObject) != null) {
                                return;
                            }
                            wg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    m11.q(wg1Var.getParentActivity(), url2, true);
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
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override
    public final iw1 S() {
        return null;
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        wg1 wg1Var = this.a.n;
        if (chat != null && chat != wg1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (ye7.t1(wg1.c0(wg1Var)).C(bundle, wg1Var, null, null)) {
                wg1Var.presentFragment(new zv1(bundle), true);
            }
        }
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        yc0 b;
        wg1 wg1Var = this.a.n;
        if (user != null && user.id != aec.h(wg1.e0(wg1Var)).e()) {
            ed0[] ed0VarArr = {ed0.d, ed0.h};
            TLRPC.UserFull Z1 = wg1Var.getMessagesController().Z1(user.id);
            if (Z1 != null) {
                b = yc0.c(user, Z1, ed0VarArr);
            } else {
                b = yc0.b(user, wg1.f0(wg1Var), ed0VarArr);
            }
            if (bj4.h(b)) {
                bj4.t().J((ViewGroup) wg1Var.fragmentView, wg1Var.getResourceProvider(), b, new h11(this, bd2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != aec.h(wg1.d0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void Z0(bd2 bd2Var) {
        boolean z;
        tg1 tg1Var = this.a;
        wg1 wg1Var = tg1Var.n;
        if (wg1Var.getParentActivity() == null) {
            return;
        }
        Context context = tg1Var.c;
        s67 messageObject = bd2Var.getMessageObject();
        if (de2.T(wg1Var.f) && !wg1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        wg1Var.showDialog(dha.H0(context, messageObject, null, z, null));
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        wg1 wg1Var = this.a.n;
        long j = user.id;
        int i = wg1.R0;
        wg1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.B3(0);
        wg1Var.presentFragment(profileActivity);
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final void a2(bd2 bd2Var, float f, float f2) {
        wg1 wg1Var = this.a.n;
        int i = wg1.R0;
        wg1Var.M0(bd2Var, 0.0f, 0.0f);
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
        boolean z = f21.a;
        a.q();
        m11.u(this.a.n.getParentActivity(), f21.g);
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
    public final boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
            if (!s67Var.I3()) {
                return false;
            }
            return MediaController.z().q0(this.a.n.q0, s67Var, 0L, true, null, 0L);
        }
        boolean V = MediaController.z().V(s67Var);
        MediaController.z().u0(null, false);
        return V;
    }

    @Override
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override
    public final dpb l2() {
        return null;
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void q0(defpackage.bd2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og1.q0(bd2, float, float, boolean):void");
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
        TLRPC.WebPage webPage;
        wg1 wg1Var = this.a.n;
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -s67.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.L1());
            zv1 zv1Var = new zv1(bundle);
            if (de2.c0(wg1Var.f)) {
                up4.a(zv1Var, mh7.a(s67.B0(messageObject.k), s67.b2(wg1.m0(wg1Var), messageObject.k, true, false)));
            }
            wg1Var.presentFragment(zv1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    wg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User Y1 = wg1Var.getMessagesController().Y1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File f1 = hm.f1();
                f1.mkdirs();
                File file = new File(f1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                wg1Var.showDialog(new aa8(wg1Var, null, Y1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                m11.u(wg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        wg1 wg1Var = this.a.n;
        nw3.J0(wg1Var, s67Var, wg1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void u(bd2 bd2Var, float f, float f2) {
        wg1 wg1Var = this.a.n;
        int i = wg1.R0;
        wg1Var.M0(bd2Var, 0.0f, 0.0f);
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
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
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(bd2 bd2Var) {
    }

    @Override
    public final void C0(bd2 bd2Var) {
    }

    @Override
    public final void G(bd2 bd2Var) {
    }

    @Override
    public final void G1(bd2 bd2Var) {
    }

    @Override
    public final void I1(bd2 bd2Var) {
    }

    @Override
    public final void J0(bd2 bd2Var) {
    }

    @Override
    public final void N0(bd2 bd2Var) {
    }

    @Override
    public final void N1(bd2 bd2Var) {
    }

    @Override
    public final void O(bd2 bd2Var) {
    }

    @Override
    public final void Q(bd2 bd2Var) {
    }

    @Override
    public final void T(s67 s67Var) {
    }

    @Override
    public final void T0(bd2 bd2Var) {
    }

    @Override
    public final void X0(bd2 bd2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void d0(s67 s67Var) {
    }

    @Override
    public final void e2(bd2 bd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(bd2 bd2Var) {
    }

    @Override
    public final void j0(bd2 bd2Var) {
    }

    @Override
    public final void k(bd2 bd2Var) {
    }

    @Override
    public final void m2(bd2 bd2Var) {
    }

    @Override
    public final void n1(p67 p67Var) {
    }

    @Override
    public final void v1(bd2 bd2Var) {
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
