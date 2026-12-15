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
public final class bh1 implements sd2 {
    public final fh1 a;

    public bh1(fh1 fh1Var) {
        this.a = fh1Var;
    }

    @Override
    public final boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override
    public final void B(yd2 yd2Var, float f, float f2) {
        ih1 ih1Var = this.a.n;
        int i = ih1.R0;
        ih1Var.N0(yd2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final kwb B2() {
        return null;
    }

    @Override
    public final void C0(defpackage.yd2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh1.C0(yd2, float, float, boolean):void");
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        TLRPC.WebPage webPage;
        ih1 ih1Var = this.a.n;
        db7 messageObject = yd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -db7.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            gw1 gw1Var = new gw1(bundle);
            if (bf2.c0(ih1Var.f)) {
                ps4.a(gw1Var, bm7.a(db7.B0(messageObject.k), db7.c2(ih1.n0(ih1Var), messageObject.k, true, false)));
            }
            ih1Var.presentFragment(gw1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(messageObject) == null) {
                    ih1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = ih1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File i1 = bm.i1();
                i1.mkdirs();
                File file = new File(i1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                ih1Var.showDialog(new kg8(ih1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                v11.u(ih1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ih1 ih1Var = this.a.n;
        ky3.D0(ih1Var, db7Var, ih1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
        db7 db7Var = yd2Var.getMessageObject().C;
        long B0 = db7.B0(db7Var.k);
        ih1 ih1Var = this.a.n;
        if (B0 == (-ih1Var.f.id)) {
            for (int i2 = 0; i2 < ih1Var.q0.size(); i2++) {
                db7 db7Var2 = (db7) ih1Var.q0.get(i2);
                if (db7Var2 != null && db7Var2.U != bc2.b && db7Var2.M1() == db7Var.M1()) {
                    ih1Var.d1(db7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", ih1Var.f.id);
        bundle.putInt("message_id", db7Var.M1());
        ih1Var.presentFragment(new gw1(bundle));
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        ih1 ih1Var = this.a.n;
        if (characterStyle != null) {
            db7 messageObject = yd2Var.getMessageObject();
            if (characterStyle instanceof nic) {
                ((nic) characterStyle).a();
                if (bm.F3()) {
                    Toast.makeText(ih1Var.getParentActivity(), ki6.M0(2131743750, null), 0).show();
                }
            } else if (characterStyle instanceof ric) {
                Long A = Utilities.A(((ric) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    TLRPC.User X1 = oj7.s1(ih1.h0(ih1Var)).X1(A);
                    if (X1 != null) {
                        oj7.s1(ih1.i0(ih1Var)).J3(X1, null, ih1Var, 0);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = oj7.s1(ih1.j0(ih1Var)).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    oj7.s1(ih1.k0(ih1Var)).J3(null, M0, ih1Var, 0);
                }
            } else if (characterStyle instanceof oic) {
                String url = ((oic) characterStyle).getURL();
                if (url.startsWith("@")) {
                    oj7.s1(ih1.m0(ih1Var)).I3(url.substring(1), ih1Var, 0, null);
                } else if (url.startsWith("#")) {
                    om3 om3Var = new om3(null);
                    om3Var.p2 = url;
                    ih1Var.presentFragment(om3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    vy0 i = ft8.i(ih1Var.getParentActivity(), false, 1, null);
                    i.O = url2;
                    i.P = false;
                    CharSequence[] charSequenceArr = {ki6.M0(2131747459, null), ki6.M0(2131751726, null)};
                    ii iiVar = new ii(this, url2, (byte) 2);
                    i.L = charSequenceArr;
                    i.K = iiVar;
                    ih1Var.showDialog(i);
                } else if (characterStyle instanceof qic) {
                    String url3 = ((qic) characterStyle).getURL();
                    if (!v11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        String M02 = ki6.M0(2131747421, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M02;
                        deVar.U = ki6.a0(null, null, 2131747424, url3);
                        alertDialog$Builder.j(ki6.M0(2131747459, null), new q11(ih1Var, url3, (byte) 6));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        ih1Var.showDialog(deVar);
                        return;
                    }
                    v11.q(ih1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((v11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().k(messageObject) != null) {
                                return;
                            }
                            ih1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    v11.q(ih1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final an8 Y1() {
        return null;
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        db7 messageObject = yd2Var.getMessageObject();
        ih1 ih1Var = this.a.n;
        if (ih1Var.r0.contains(Long.valueOf(messageObject.T))) {
            ih1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            ih1Var.r0.add(Long.valueOf(messageObject.T));
        }
        ih1Var.b1(true);
        ih1Var.P0();
        ih1Var.F.f();
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        ih1 ih1Var = this.a.n;
        long j = user.id;
        int i = ih1.R0;
        ih1Var.K0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.J3(0);
        ih1Var.presentFragment(profileActivity);
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b2(long j) {
        return false;
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
        if (user != null && user.id != ilc.h(ih1.e0(this.a.n)).e()) {
            a(user);
        }
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(db7 db7Var) {
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        ih1 ih1Var = this.a.n;
        if (chat != null && chat != ih1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (oj7.s1(ih1.d0(ih1Var)).C(bundle, ih1Var, null, null)) {
                ih1Var.presentFragment(new gw1(bundle), true);
            }
        }
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        hd0 b;
        ih1 ih1Var = this.a.n;
        if (user != null && user.id != ilc.h(ih1.f0(ih1Var)).e()) {
            nd0[] nd0VarArr = {nd0.d, nd0.h};
            TLRPC.UserFull Y1 = ih1Var.getMessagesController().Y1(user.id);
            if (Y1 != null) {
                b = hd0.c(user, Y1, nd0VarArr);
            } else {
                b = hd0.b(user, ih1.g0(ih1Var), nd0VarArr);
            }
            if (wl4.k(b)) {
                wl4.t().J((ViewGroup) ih1Var.fragmentView, ih1Var.getResourceProvider(), b, new q11(this, yd2Var, user));
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean k0() {
        return true;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void q() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(this.a.n.getParentActivity(), o21.g);
    }

    @Override
    public final void q2(yd2 yd2Var, float f, float f2) {
        ih1 ih1Var = this.a.n;
        int i = ih1.R0;
        ih1Var.N0(yd2Var, 0.0f, 0.0f);
    }

    @Override
    public final void s1(yd2 yd2Var) {
        boolean z;
        fh1 fh1Var = this.a;
        ih1 ih1Var = fh1Var.n;
        if (ih1Var.getParentActivity() == null) {
            return;
        }
        Context context = fh1Var.c;
        db7 messageObject = yd2Var.getMessageObject();
        if (bf2.T(ih1Var.f) && !ih1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        ih1Var.showDialog(wna.B0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        return null;
    }

    @Override
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
        if (!db7.T4(db7Var.k) && !db7Var.i4()) {
            if (!db7Var.K3()) {
                return false;
            }
            return MediaController.y().m0(this.a.n.q0, db7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.y().Q(db7Var);
        MediaController.y().q0(null, false);
        return Q;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(ab7 ab7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(db7 db7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l0(db7 db7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
