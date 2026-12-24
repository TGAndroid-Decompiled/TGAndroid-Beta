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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ti1 implements xf2 {
    public final xi1 a;

    public ti1(xi1 xi1Var) {
        this.a = xi1Var;
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
        fi7 fi7Var = eg2Var.getMessageObject().C;
        long E0 = fi7.E0(fi7Var.k);
        aj1 aj1Var = this.a.n;
        if (E0 == (-aj1Var.f.id)) {
            for (int i2 = 0; i2 < aj1Var.t0.size(); i2++) {
                fi7 fi7Var2 = (fi7) aj1Var.t0.get(i2);
                if (fi7Var2 != null && fi7Var2.U != fe2.b && fi7Var2.P1() == fi7Var.P1()) {
                    aj1Var.k1(fi7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", aj1Var.f.id);
        bundle.putInt("message_id", fi7Var.P1());
        aj1Var.presentFragment(new yx1(bundle));
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        aj1 aj1Var = this.a.n;
        if (characterStyle != null) {
            fi7 messageObject = eg2Var.getMessageObject();
            if (characterStyle instanceof ktc) {
                ((ktc) characterStyle).a();
                if (cn.G3()) {
                    Toast.makeText(aj1Var.getParentActivity(), xo6.M0(2131743640, null), 0).show();
                }
            } else if (characterStyle instanceof otc) {
                Long A = Utilities.A(((otc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) aj1Var).currentAccount;
                    TLRPC.User a2 = pq7.v1(i4).a2(A);
                    if (a2 != null) {
                        i5 = ((e) aj1Var).currentAccount;
                        pq7.v1(i5).N3(a2, null, aj1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) aj1Var).currentAccount;
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-longValue));
                if (N0 != null) {
                    i3 = ((e) aj1Var).currentAccount;
                    pq7.v1(i3).N3(null, N0, aj1Var, 0);
                }
            } else if (characterStyle instanceof ltc) {
                String url = ((ltc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) aj1Var).currentAccount;
                    pq7.v1(i).M3(url.substring(1), aj1Var, 0, null);
                } else if (url.startsWith("#")) {
                    gq3 gq3Var = new gq3(null);
                    gq3Var.s2 = url;
                    aj1Var.presentFragment(gq3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    i01 j = j19.j(aj1Var.getParentActivity(), false, 1, null);
                    j.R = url2;
                    j.S = false;
                    CharSequence[] charSequenceArr = {xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
                    jj jjVar = new jj(this, url2, (byte) 2);
                    j.O = charSequenceArr;
                    j.N = jjVar;
                    aj1Var.showDialog(j);
                } else if (characterStyle instanceof ntc) {
                    String url3 = ((ntc) characterStyle).getURL();
                    if (!m31.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aj1Var.getParentActivity());
                        String M0 = xo6.M0(2131747341, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.a0(null, null, 2131747344, url3);
                        alertDialog$Builder.j(xo6.M0(2131747379, null), new g31(aj1Var, url3, (byte) 6));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        aj1Var.showDialog(efVar);
                        return;
                    }
                    m31.q(aj1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((m31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.O1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.O1.P().k(messageObject) != null) {
                                return;
                            }
                            aj1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    m31.q(aj1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        fi7 messageObject = eg2Var.getMessageObject();
        aj1 aj1Var = this.a.n;
        if (aj1Var.u0.contains(Long.valueOf(messageObject.T))) {
            aj1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            aj1Var.u0.add(Long.valueOf(messageObject.T));
        }
        aj1Var.i1(true);
        aj1Var.W0();
        aj1Var.I.f();
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        aj1 aj1Var = this.a.n;
        if (chat != null && chat != aj1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            i2 = ((e) aj1Var).currentAccount;
            if (pq7.v1(i2).C(bundle, aj1Var, null, null)) {
                aj1Var.presentFragment(new yx1(bundle), true);
            }
        }
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        int i;
        int i2;
        se0 b;
        aj1 aj1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) aj1Var).currentAccount;
            if (j != hwc.h(i).e()) {
                ye0[] ye0VarArr = {ye0.d, ye0.h};
                TLRPC.UserFull b2 = aj1Var.getMessagesController().b2(user.id);
                if (b2 == null) {
                    i2 = ((e) aj1Var).classGuid;
                    b = se0.b(user, i2, ye0VarArr);
                } else {
                    b = se0.c(user, b2, ye0VarArr);
                }
                if (vq4.h(b)) {
                    vq4.q().G((ViewGroup) aj1Var.fragmentView, aj1Var.getResourceProvider(), b, new g31(this, eg2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != hwc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void X0(eg2 eg2Var) {
        boolean z;
        xi1 xi1Var = this.a;
        aj1 aj1Var = xi1Var.n;
        if (aj1Var.getParentActivity() == null) {
            return;
        }
        Context context = xi1Var.c;
        fi7 messageObject = eg2Var.getMessageObject();
        if (hh2.T(aj1Var.f) && !aj1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        aj1Var.showDialog(jxa.C0(context, messageObject, null, z, null));
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final void Z1(eg2 eg2Var, float f, float f2) {
        aj1 aj1Var = this.a.n;
        int i = aj1.U0;
        aj1Var.U0(eg2Var, 0.0f, 0.0f);
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        aj1 aj1Var = this.a.n;
        long j = user.id;
        int i = aj1.U0;
        aj1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        aj1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final boolean e1() {
        return false;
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
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        if (!fi7.d5(fi7Var.k) && !fi7Var.s4()) {
            if (!fi7Var.U3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, fi7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(fi7Var);
        MediaController.x().q0(null, false);
        return Q;
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override
    public final void j() {
        a.t();
        boolean z = g41.a;
        a.q();
        m31.u(this.a.n.getParentActivity(), g41.g);
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void n0(defpackage.eg2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti1.n0(eg2, float, float, boolean):void");
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        aj1 aj1Var = this.a.n;
        fi7 messageObject = eg2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -fi7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.P1());
            yx1 yx1Var = new yx1(bundle);
            if (hh2.c0(aj1Var.f)) {
                long E0 = fi7.E0(messageObject.k);
                i2 = ((e) aj1Var).currentAccount;
                px4.a(yx1Var, dt7.a(E0, fi7.i2(i2, messageObject.k, true, false)));
            }
            aj1Var.presentFragment(yx1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(messageObject) == null) {
                    aj1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User a2 = aj1Var.getMessagesController().a2(Long.valueOf(messageObject.k.media.user_id));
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
                aj1Var.showDialog(new mo8(aj1Var, null, a2, null, file, null, str2, str3, null));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                m31.u(aj1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        aj1 aj1Var = this.a.n;
        n24.E0(aj1Var, fi7Var, aj1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final void v(eg2 eg2Var, float f, float f2) {
        aj1 aj1Var = this.a.n;
        int i = aj1.U0;
        aj1Var.U0(eg2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
