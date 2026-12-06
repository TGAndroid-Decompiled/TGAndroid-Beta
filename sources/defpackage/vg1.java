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
public final class vg1 implements kd2 {
    public final ah1 a;

    public vg1(ah1 ah1Var) {
        this.a = ah1Var;
    }

    @Override
    public final boolean C1(um umVar) {
        return false;
    }

    @Override
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
        k97 k97Var = qd2Var.getMessageObject().C;
        long B0 = k97.B0(k97Var.k);
        dh1 dh1Var = this.a.n;
        if (B0 == (-dh1Var.f.id)) {
            for (int i2 = 0; i2 < dh1Var.q0.size(); i2++) {
                k97 k97Var2 = (k97) dh1Var.q0.get(i2);
                if (k97Var2 != null && k97Var2.U != 1 && k97Var2.M1() == k97Var.M1()) {
                    dh1Var.c1(k97Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", dh1Var.f.id);
        bundle.putInt("message_id", k97Var.M1());
        dh1Var.presentFragment(new gw1(bundle));
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        k97 messageObject = qd2Var.getMessageObject();
        dh1 dh1Var = this.a.n;
        if (dh1Var.r0.contains(Long.valueOf(messageObject.T))) {
            dh1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            dh1Var.r0.add(Long.valueOf(messageObject.T));
        }
        dh1Var.a1(true);
        dh1Var.O0();
        dh1Var.F.f();
    }

    @Override
    public final xk8 I1() {
        return null;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        dh1 dh1Var = this.a.n;
        if (characterStyle != null) {
            k97 messageObject = qd2Var.getMessageObject();
            if (characterStyle instanceof bgc) {
                ((bgc) characterStyle).a();
                if (ul.E3()) {
                    Toast.makeText(dh1Var.getParentActivity(), fg6.M0(2131743789, null), 0).show();
                }
            } else if (characterStyle instanceof fgc) {
                Long A = Utilities.A(((fgc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) dh1Var).currentAccount;
                    TLRPC.User X1 = qh7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) dh1Var).currentAccount;
                        qh7.s1(i5).J3(X1, null, dh1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) dh1Var).currentAccount;
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) dh1Var).currentAccount;
                    qh7.s1(i3).J3(null, M0, dh1Var, 0);
                }
            } else if (characterStyle instanceof cgc) {
                String url = ((cgc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) dh1Var).currentAccount;
                    qh7.s1(i).I3(url.substring(1), dh1Var, 0, null);
                } else if (url.startsWith("#")) {
                    xl3 xl3Var = new xl3(null);
                    xl3Var.p2 = url;
                    dh1Var.presentFragment(xl3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    qy0 i6 = er8.i(dh1Var.getParentActivity(), false, 1, null);
                    i6.O = url2;
                    i6.P = false;
                    CharSequence[] charSequenceArr = {fg6.M0(2131747492, null), fg6.M0(2131751725, null)};
                    ci ciVar = new ci(this, url2, (byte) 2);
                    i6.L = charSequenceArr;
                    i6.K = ciVar;
                    dh1Var.showDialog(i6);
                } else if (characterStyle instanceof egc) {
                    String url3 = ((egc) characterStyle).getURL();
                    if (!q11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        String M02 = fg6.M0(2131747454, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M02;
                        wdVar.U = fg6.a0(null, null, 2131747457, url3);
                        alertDialog$Builder.j(fg6.M0(2131747492, null), new l11(dh1Var, url3, (byte) 6));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        dh1Var.showDialog(wdVar);
                        return;
                    }
                    q11.q(dh1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((q11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().k(messageObject) != null) {
                                return;
                            }
                            dh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    q11.q(dh1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override
    public final pw1 R() {
        return null;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        dh1 dh1Var = this.a.n;
        if (chat != null && chat != dh1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            i2 = ((e) dh1Var).currentAccount;
            if (qh7.s1(i2).C(bundle, dh1Var, null, null)) {
                dh1Var.presentFragment(new gw1(bundle), true);
            }
        }
    }

    @Override
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        int i;
        int i2;
        bd0 b;
        dh1 dh1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) dh1Var).currentAccount;
            if (j != uic.h(i).e()) {
                hd0[] hd0VarArr = {hd0.d, hd0.h};
                TLRPC.UserFull Y1 = dh1Var.getMessagesController().Y1(user.id);
                if (Y1 == null) {
                    i2 = ((e) dh1Var).classGuid;
                    b = bd0.b(user, i2, hd0VarArr);
                } else {
                    b = bd0.c(user, Y1, hd0VarArr);
                }
                if (dl4.i(b)) {
                    dl4.t().J((ViewGroup) dh1Var.fragmentView, dh1Var.getResourceProvider(), b, new l11(this, qd2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != uic.h(i).e()) {
                a(user);
            }
        }
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override
    public final void Z1(qd2 qd2Var, float f, float f2) {
        dh1 dh1Var = this.a.n;
        int i = dh1.R0;
        dh1Var.M0(qd2Var, 0.0f, 0.0f);
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        dh1 dh1Var = this.a.n;
        long j = user.id;
        int i = dh1.R0;
        dh1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.I3(0);
        dh1Var.presentFragment(profileActivity);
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
    public final void c1(qd2 qd2Var) {
        boolean z;
        ah1 ah1Var = this.a;
        dh1 dh1Var = ah1Var.n;
        if (dh1Var.getParentActivity() == null) {
            return;
        }
        Context context = ah1Var.c;
        k97 messageObject = qd2Var.getMessageObject();
        if (se2.T(dh1Var.f) && !dh1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        dh1Var.showDialog(qla.B0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void g() {
        a.t();
        boolean z = j21.a;
        a.q();
        q11.u(this.a.n.getParentActivity(), j21.g);
    }

    @Override
    public final boolean h2(int i) {
        return false;
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        if (!k97.R4(k97Var.k) && !k97Var.h4()) {
            if (!k97Var.J3()) {
                return false;
            }
            return MediaController.z().q0(this.a.n.q0, k97Var, 0L, true, null, 0L);
        }
        boolean V = MediaController.z().V(k97Var);
        MediaController.z().u0(null, false);
        return V;
    }

    @Override
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override
    public final utb k2() {
        return null;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override
    public final void p0(defpackage.qd2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.p0(qd2, float, float, boolean):void");
    }

    @Override
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        dh1 dh1Var = this.a.n;
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -k97.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            gw1 gw1Var = new gw1(bundle);
            if (se2.c0(dh1Var.f)) {
                long B0 = k97.B0(messageObject.k);
                i2 = ((e) dh1Var).currentAccount;
                vr4.a(gw1Var, fk7.a(B0, k97.c2(i2, messageObject.k, true, false)));
            }
            dh1Var.presentFragment(gw1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    dh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = dh1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File h1 = ul.h1();
                h1.mkdirs();
                File file = new File(h1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                dh1Var.showDialog(new ge8(dh1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                if4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                q11.u(dh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final void u(qd2 qd2Var, float f, float f2) {
        dh1 dh1Var = this.a.n;
        int i = dh1.R0;
        dh1Var.M0(qd2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        dh1 dh1Var = this.a.n;
        rx3.D0(dh1Var, k97Var, dh1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void A(qd2 qd2Var) {
    }

    @Override
    public final void B0(qd2 qd2Var) {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void F1(qd2 qd2Var) {
    }

    @Override
    public final void G(qd2 qd2Var) {
    }

    @Override
    public final void H1(qd2 qd2Var) {
    }

    @Override
    public final void J0(qd2 qd2Var) {
    }

    @Override
    public final void M1(qd2 qd2Var) {
    }

    @Override
    public final void N(qd2 qd2Var) {
    }

    @Override
    public final void O0(qd2 qd2Var) {
    }

    @Override
    public final void P(qd2 qd2Var) {
    }

    @Override
    public final void S(k97 k97Var) {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void W0(qd2 qd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a1(qd2 qd2Var) {
    }

    @Override
    public final void c0(k97 k97Var) {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void d2(qd2 qd2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(qd2 qd2Var) {
    }

    @Override
    public final void j1(qd2 qd2Var) {
    }

    @Override
    public final void j2() {
    }

    @Override
    public final void k(qd2 qd2Var) {
    }

    @Override
    public final void l2(qd2 qd2Var) {
    }

    @Override
    public final void p1(h97 h97Var) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void x1(qd2 qd2Var) {
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
