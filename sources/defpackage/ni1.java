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
public final class ni1 implements pf2 {
    public final ri1 a;

    public ni1(ri1 ri1Var) {
        this.a = ri1Var;
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
        vh7 vh7Var = wf2Var.getMessageObject().C;
        long E0 = vh7.E0(vh7Var.k);
        ui1 ui1Var = this.a.n;
        if (E0 == (-ui1Var.f.id)) {
            for (int i2 = 0; i2 < ui1Var.t0.size(); i2++) {
                vh7 vh7Var2 = (vh7) ui1Var.t0.get(i2);
                if (vh7Var2 != null && vh7Var2.U != xd2.b && vh7Var2.P1() == vh7Var.P1()) {
                    ui1Var.k1(vh7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", ui1Var.f.id);
        bundle.putInt("message_id", vh7Var.P1());
        ui1Var.presentFragment(new rx1(bundle));
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        vh7 messageObject = wf2Var.getMessageObject();
        ui1 ui1Var = this.a.n;
        if (ui1Var.u0.contains(Long.valueOf(messageObject.T))) {
            ui1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            ui1Var.u0.add(Long.valueOf(messageObject.T));
        }
        ui1Var.i1(true);
        ui1Var.W0();
        ui1Var.I.f();
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        ui1 ui1Var = this.a.n;
        if (characterStyle != null) {
            vh7 messageObject = wf2Var.getMessageObject();
            if (characterStyle instanceof oce) {
                ((oce) characterStyle).a();
                if (an.H3()) {
                    Toast.makeText(ui1Var.getParentActivity(), qo6.M0(2131743643, null), 0).show();
                }
            } else if (characterStyle instanceof sce) {
                Long A = Utilities.A(((sce) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User b2 = kq7.w1(ui1.o0(ui1Var)).b2(A);
                    if (b2 != null) {
                        kq7.w1(ui1.p0(ui1Var)).P3(b2, null, ui1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = kq7.w1(ui1.q0(ui1Var)).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    kq7.w1(ui1.r0(ui1Var)).P3(null, O0, ui1Var, 0);
                }
            } else if (characterStyle instanceof pce) {
                String url = ((pce) characterStyle).getURL();
                if (url.startsWith("@")) {
                    kq7.w1(ui1.t0(ui1Var)).O3(url.substring(1), ui1Var, 0, null);
                } else if (url.startsWith("#")) {
                    zp3 zp3Var = new zp3(null);
                    zp3Var.s2 = url;
                    ui1Var.presentFragment(zp3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    d01 j = g19.j(ui1Var.getParentActivity(), false, 1, null);
                    j.R = url2;
                    j.S = false;
                    CharSequence[] charSequenceArr = {qo6.M0(2131747382, null), qo6.M0(2131751690, null)};
                    ij ijVar = new ij(this, url2, (byte) 2);
                    j.O = charSequenceArr;
                    j.N = ijVar;
                    ui1Var.showDialog(j);
                } else if (characterStyle instanceof rce) {
                    String url3 = ((rce) characterStyle).getURL();
                    if (!g31.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        String M0 = qo6.M0(2131747344, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.a0(null, null, 2131747347, url3);
                        alertDialog$Builder.j(qo6.M0(2131747382, null), new a31(ui1Var, url3, (byte) 6));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        ui1Var.showDialog(dfVar);
                        return;
                    }
                    g31.q(ui1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((g31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().k(messageObject) != null) {
                                return;
                            }
                            ui1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    g31.q(ui1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        ui1 ui1Var = this.a.n;
        if (chat != null && chat != ui1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (kq7.w1(ui1.k0(ui1Var)).C(bundle, ui1Var, null, null)) {
                ui1Var.presentFragment(new rx1(bundle), true);
            }
        }
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        qe0 b;
        ui1 ui1Var = this.a.n;
        if (user != null && user.id != mfe.h(ui1.m0(ui1Var)).e()) {
            we0[] we0VarArr = {we0.d, we0.h};
            TLRPC.UserFull c2 = ui1Var.getMessagesController().c2(user.id);
            if (c2 != null) {
                b = qe0.c(user, c2, we0VarArr);
            } else {
                b = qe0.b(user, ui1.n0(ui1Var), we0VarArr);
            }
            if (mq4.h(b)) {
                mq4.p().H((ViewGroup) ui1Var.fragmentView, ui1Var.getResourceProvider(), b, new a31(this, wf2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != mfe.h(ui1.l0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final void Z0(wf2 wf2Var) {
        boolean z;
        ri1 ri1Var = this.a;
        ui1 ui1Var = ri1Var.n;
        if (ui1Var.getParentActivity() == null) {
            return;
        }
        Context context = ri1Var.c;
        vh7 messageObject = wf2Var.getMessageObject();
        if (yg2.T(ui1Var.f) && !ui1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        ui1Var.showDialog(bxa.C0(context, messageObject, null, z, null));
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        ui1 ui1Var = this.a.n;
        long j = user.id;
        int i = ui1.U0;
        ui1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        ui1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
        ui1 ui1Var = this.a.n;
        int i = ui1.U0;
        ui1Var.U0(wf2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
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
    public final void j() {
        a.t();
        boolean z = a41.a;
        a.q();
        g31.u(this.a.n.getParentActivity(), a41.g);
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
            if (!vh7Var.U3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, vh7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(vh7Var);
        MediaController.x().q0(null, false);
        return Q;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void p0(defpackage.wf2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni1.p0(wf2, float, float, boolean):void");
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
        TLRPC.WebPage webPage;
        ui1 ui1Var = this.a.n;
        vh7 messageObject = wf2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -vh7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.P1());
            rx1 rx1Var = new rx1(bundle);
            if (yg2.c0(ui1Var.f)) {
                jx4.a(rx1Var, zs7.a(vh7.E0(messageObject.k), vh7.i2(ui1.u0(ui1Var), messageObject.k, true, false)));
            }
            ui1Var.presentFragment(rx1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                    ui1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User b2 = ui1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File j1 = an.j1();
                j1.mkdirs();
                File file = new File(j1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                ui1Var.showDialog(new io8(ui1Var, null, b2, null, file, null, str2, str3, null));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                g31.u(ui1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ui1 ui1Var = this.a.n;
        i24.E0(ui1Var, vh7Var, ui1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
        ui1 ui1Var = this.a.n;
        int i = ui1.U0;
        ui1Var.U0(wf2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
