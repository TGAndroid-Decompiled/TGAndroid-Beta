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
public final class eh1 implements id2 {
    public final ih1 a;

    public eh1(ih1 ih1Var) {
        this.a = ih1Var;
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        kh1 kh1Var = this.a.n;
        hz3.E0(kh1Var, dc7Var, kh1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
        dc7 dc7Var = pd2Var.getMessageObject().C;
        long E0 = dc7.E0(dc7Var.k);
        kh1 kh1Var = this.a.n;
        if (E0 == (-kh1Var.f.id)) {
            for (int i2 = 0; i2 < kh1Var.t0.size(); i2++) {
                dc7 dc7Var2 = (dc7) kh1Var.t0.get(i2);
                if (dc7Var2 != null && dc7Var2.U != vb2.b && dc7Var2.Q1() == dc7Var.Q1()) {
                    kh1Var.k1(dc7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", kh1Var.f.id);
        bundle.putInt("message_id", dc7Var.Q1());
        kh1Var.presentFragment(new yv1(bundle));
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        d5d d5dVar;
        kh1 kh1Var = this.a.n;
        if (characterStyle != null) {
            dc7 messageObject = pd2Var.getMessageObject();
            if (characterStyle instanceof y6f) {
                ((y6f) characterStyle).a();
                if (nm.H3()) {
                    Toast.makeText(kh1Var.getParentActivity(), fj6.M0(2131743609, null), 0).show();
                }
            } else if (characterStyle instanceof c7f) {
                Long B = Utilities.B(((c7f) characterStyle).getURL());
                long longValue = B.longValue();
                if (longValue > 0) {
                    k2d b2 = mk7.w1(kh1.o0(kh1Var)).b2(B);
                    if (b2 != null) {
                        mk7.w1(kh1.p0(kh1Var)).N3(b2, null, kh1Var, 0);
                        return;
                    }
                    return;
                }
                bxb O0 = mk7.w1(kh1.q0(kh1Var)).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    mk7.w1(kh1.r0(kh1Var)).N3(null, O0, kh1Var, 0);
                }
            } else if (characterStyle instanceof z6f) {
                String url = ((z6f) characterStyle).getURL();
                if (url.startsWith("@")) {
                    mk7.w1(kh1.t0(kh1Var)).M3(url.substring(1), kh1Var, 0, null);
                } else if (url.startsWith("#")) {
                    an3 an3Var = new an3(null);
                    an3Var.s2 = url;
                    kh1Var.presentFragment(an3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    dz0 j = nu8.j(kh1Var.getParentActivity(), false, 1, null);
                    j.R = url2;
                    j.S = false;
                    CharSequence[] charSequenceArr = {fj6.M0(2131747349, null), fj6.M0(2131751690, null)};
                    zi ziVar = new zi(this, url2, (byte) 2);
                    j.O = charSequenceArr;
                    j.N = ziVar;
                    kh1Var.showDialog(j);
                } else if (characterStyle instanceof b7f) {
                    String url3 = ((b7f) characterStyle).getURL();
                    if (!f21.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        String M0 = fj6.M0(2131747311, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.a0(null, null, 2131747314, url3);
                        alertDialog$Builder.j(fj6.M0(2131747349, null), new z11(kh1Var, url3, (byte) 6));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        kh1Var.showDialog(zeVar);
                        return;
                    }
                    f21.q(kh1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (d5dVar = messageMedia.webpage) != null && d5dVar.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((f21.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().k(messageObject) != null) {
                                return;
                            }
                            kh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    f21.q(kh1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        zd0 b;
        kh1 kh1Var = this.a.n;
        if (k2dVar != null && k2dVar.id != t9f.h(kh1.m0(kh1Var)).e()) {
            ee0[] ee0VarArr = {ee0.d, ee0.h};
            l2d c2 = kh1Var.getMessagesController().c2(k2dVar.id);
            if (c2 != null) {
                b = zd0.c(k2dVar, c2, ee0VarArr);
            } else {
                b = zd0.b(k2dVar, kh1.n0(kh1Var), ee0VarArr);
            }
            if (tm4.k(b)) {
                tm4.t().P((ViewGroup) kh1Var.fragmentView, kh1Var.getResourceProvider(), b, new z11(this, pd2Var, k2dVar));
                return true;
            }
        }
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        dc7 messageObject = pd2Var.getMessageObject();
        kh1 kh1Var = this.a.n;
        if (kh1Var.u0.contains(Long.valueOf(messageObject.T))) {
            kh1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            kh1Var.u0.add(Long.valueOf(messageObject.T));
        }
        kh1Var.i1(true);
        kh1Var.W0();
        kh1Var.I.f();
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
        if (k2dVar != null && k2dVar.id != t9f.h(kh1.l0(this.a.n)).e()) {
            a(k2dVar);
        }
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    public final void a(k2d k2dVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", k2dVar.id);
        kh1 kh1Var = this.a.n;
        long j = k2dVar.id;
        int i = kh1.U0;
        kh1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        kh1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
        kh1 kh1Var = this.a.n;
        if (bxbVar != null && bxbVar != kh1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", bxbVar.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (mk7.w1(kh1.k0(kh1Var)).C(bundle, kh1Var, null, null)) {
                kh1Var.presentFragment(new yv1(bundle), true);
            }
        }
    }

    @Override
    public final void b2(pd2 pd2Var, float f, float f2) {
        kh1 kh1Var = this.a.n;
        int i = kh1.U0;
        kh1Var.U0(pd2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final void f1(pd2 pd2Var) {
        boolean z;
        ih1 ih1Var = this.a;
        kh1 kh1Var = ih1Var.n;
        if (kh1Var.getParentActivity() == null) {
            return;
        }
        Context context = ih1Var.c;
        dc7 messageObject = pd2Var.getMessageObject();
        if (qe2.T(kh1Var.f) && !kh1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        kh1Var.showDialog(noa.C0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        if (!dc7.f5(dc7Var.k) && !dc7Var.u4()) {
            if (!dc7Var.W3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, dc7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(dc7Var);
        MediaController.x().q0(null, false);
        return Q;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override
    public final void n() {
        a.t();
        boolean z = z21.a;
        a.q();
        f21.u(this.a.n.getParentActivity(), z21.g);
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final void r0(defpackage.pd2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh1.r0(pd2, float, float, boolean):void");
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
        d5d d5dVar;
        kh1 kh1Var = this.a.n;
        dc7 messageObject = pd2Var.getMessageObject();
        lub lubVar = messageObject.L1;
        if (lubVar != null && (lubVar.action instanceof jvb)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -dc7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.Q1());
            yv1 yv1Var = new yv1(bundle);
            if (qe2.c0(kh1Var.f)) {
                lt4.a(yv1Var, bn7.a(dc7.E0(messageObject.k), dc7.j2(kh1.u0(kh1Var), messageObject.k, true, false)));
            }
            kh1Var.presentFragment(yv1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (d5dVar = messageMedia.webpage) != null && d5dVar.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                    kh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            k2d b2 = kh1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File j1 = nm.j1();
                j1.mkdirs();
                File file = new File(j1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                kh1Var.showDialog(new rh8(kh1Var, null, b2, null, file, null, str2, str3, null));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                f21.u(kh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z(pd2 pd2Var, float f, float f2) {
        kh1 kh1Var = this.a.n;
        int i = kh1.U0;
        kh1Var.U0(pd2Var, 0.0f, 0.0f);
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
