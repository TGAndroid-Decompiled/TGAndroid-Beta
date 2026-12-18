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
public final class vh1 implements ve2 {
    public final zh1 a;

    public vh1(zh1 zh1Var) {
        this.a = zh1Var;
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
        ug7 ug7Var = bf2Var.getMessageObject().C;
        long B0 = ug7.B0(ug7Var.k);
        ci1 ci1Var = this.a.n;
        if (B0 == (-ci1Var.f.id)) {
            for (int i2 = 0; i2 < ci1Var.t0.size(); i2++) {
                ug7 ug7Var2 = (ug7) ci1Var.t0.get(i2);
                if (ug7Var2 != null && ug7Var2.U != ed2.b && ug7Var2.M1() == ug7Var.M1()) {
                    ci1Var.k1(ug7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", ci1Var.f.id);
        bundle.putInt("message_id", ug7Var.M1());
        ci1Var.presentFragment(new zw1(bundle));
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ug7 messageObject = bf2Var.getMessageObject();
        ci1 ci1Var = this.a.n;
        if (ci1Var.u0.contains(Long.valueOf(messageObject.T))) {
            ci1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            ci1Var.u0.add(Long.valueOf(messageObject.T));
        }
        ci1Var.i1(true);
        ci1Var.W0();
        ci1Var.I.f();
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ci1 ci1Var = this.a.n;
        if (characterStyle != null) {
            ug7 messageObject = bf2Var.getMessageObject();
            if (characterStyle instanceof crc) {
                ((crc) characterStyle).a();
                if (cm.F3()) {
                    Toast.makeText(ci1Var.getParentActivity(), on6.M0(2131743714, null), 0).show();
                }
            } else if (characterStyle instanceof grc) {
                Long A = Utilities.A(((grc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) ci1Var).currentAccount;
                    TLRPC.User X1 = ep7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) ci1Var).currentAccount;
                        ep7.s1(i5).J3(X1, null, ci1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) ci1Var).currentAccount;
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) ci1Var).currentAccount;
                    ep7.s1(i3).J3(null, M0, ci1Var, 0);
                }
            } else if (characterStyle instanceof drc) {
                String url = ((drc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) ci1Var).currentAccount;
                    ep7.s1(i).I3(url.substring(1), ci1Var, 0, null);
                } else if (url.startsWith("#")) {
                    bp3 bp3Var = new bp3(null);
                    bp3Var.s2 = url;
                    ci1Var.presentFragment(bp3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    jz0 i6 = wz8.i(ci1Var.getParentActivity(), false, 1, null);
                    i6.R = url2;
                    i6.S = false;
                    CharSequence[] charSequenceArr = {on6.M0(2131747423, null), on6.M0(2131751726, null)};
                    ji jiVar = new ji(this, url2, (byte) 2);
                    i6.O = charSequenceArr;
                    i6.N = jiVar;
                    ci1Var.showDialog(i6);
                } else if (characterStyle instanceof frc) {
                    String url3 = ((frc) characterStyle).getURL();
                    if (!l21.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        String M02 = on6.M0(2131747385, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M02;
                        eeVar.X = on6.a0(null, null, 2131747388, url3);
                        alertDialog$Builder.j(on6.M0(2131747423, null), new g21(ci1Var, url3, (byte) 6));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        ci1Var.showDialog(eeVar);
                        return;
                    }
                    l21.q(ci1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((l21.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.L1.O().k(messageObject) != null) {
                                return;
                            }
                            ci1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    l21.q(ci1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        ci1 ci1Var = this.a.n;
        if (chat != null && chat != ci1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            i2 = ((e) ci1Var).currentAccount;
            if (ep7.s1(i2).C(bundle, ci1Var, null, null)) {
                ci1Var.presentFragment(new zw1(bundle), true);
            }
        }
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        int i;
        int i2;
        sd0 b;
        ci1 ci1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) ci1Var).currentAccount;
            if (j != ztc.h(i).e()) {
                yd0[] yd0VarArr = {yd0.d, yd0.h};
                TLRPC.UserFull Y1 = ci1Var.getMessagesController().Y1(user.id);
                if (Y1 == null) {
                    i2 = ((e) ci1Var).classGuid;
                    b = sd0.b(user, i2, yd0VarArr);
                } else {
                    b = sd0.c(user, Y1, yd0VarArr);
                }
                if (pp4.h(b)) {
                    pp4.p().G((ViewGroup) ci1Var.fragmentView, ci1Var.getResourceProvider(), b, new g21(this, bf2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final void W1(bf2 bf2Var, float f, float f2) {
        ci1 ci1Var = this.a.n;
        int i = ci1.U0;
        ci1Var.U0(bf2Var, 0.0f, 0.0f);
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != ztc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override
    public final void Y0(bf2 bf2Var) {
        boolean z;
        zh1 zh1Var = this.a;
        ci1 ci1Var = zh1Var.n;
        if (ci1Var.getParentActivity() == null) {
            return;
        }
        Context context = zh1Var.c;
        ug7 messageObject = bf2Var.getMessageObject();
        if (dg2.T(ci1Var.f) && !ci1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        ci1Var.showDialog(tva.B0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        ci1 ci1Var = this.a.n;
        long j = user.id;
        int i = ci1.U0;
        ci1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.Q3(0);
        ci1Var.presentFragment(profileActivity);
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b2(int i) {
        return false;
    }

    @Override
    public final boolean c0() {
        return true;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        if (!ug7.W4(ug7Var.k) && !ug7Var.l4()) {
            if (!ug7Var.N3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, ug7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(ug7Var);
        MediaController.x().q0(null, false);
        return Q;
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override
    public final void k() {
        a.t();
        boolean z = g31.a;
        a.q();
        l21.u(this.a.n.getParentActivity(), g31.g);
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void o0(defpackage.bf2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh1.o0(bf2, float, float, boolean):void");
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        ci1 ci1Var = this.a.n;
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -ug7.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            zw1 zw1Var = new zw1(bundle);
            if (dg2.c0(ci1Var.f)) {
                long B0 = ug7.B0(messageObject.k);
                i2 = ((e) ci1Var).currentAccount;
                lw4.a(zw1Var, rr7.a(B0, ug7.e2(i2, messageObject.k, true, false)));
            }
            ci1Var.presentFragment(zw1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(messageObject) == null) {
                    ci1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = ci1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File i1 = cm.i1();
                i1.mkdirs();
                File file = new File(i1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                ci1Var.showDialog(new an8(ci1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                l21.u(ci1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ci1 ci1Var = this.a.n;
        f14.D0(ci1Var, ug7Var, ci1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final void v(bf2 bf2Var, float f, float f2) {
        ci1 ci1Var = this.a.n;
        int i = ci1.U0;
        ci1Var.U0(bf2Var, 0.0f, 0.0f);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
