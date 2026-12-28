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
public final class dh1 implements hd2 {
    public final hh1 a;

    public dh1(hh1 hh1Var) {
        this.a = hh1Var;
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        jh1 jh1Var = this.a.n;
        gz3.E0(jh1Var, xa7Var, jh1Var.G0, str2, str3, str4, str, i, i2, -1, false);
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
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
        xa7 xa7Var = od2Var.getMessageObject().C;
        long E0 = xa7.E0(xa7Var.k);
        jh1 jh1Var = this.a.n;
        if (E0 == (-jh1Var.f.id)) {
            for (int i2 = 0; i2 < jh1Var.t0.size(); i2++) {
                xa7 xa7Var2 = (xa7) jh1Var.t0.get(i2);
                if (xa7Var2 != null && xa7Var2.U != ub2.b && xa7Var2.Q1() == xa7Var.Q1()) {
                    jh1Var.k1(xa7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jh1Var.f.id);
        bundle.putInt("message_id", xa7Var.Q1());
        jh1Var.presentFragment(new yv1(bundle));
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        j2d j2dVar;
        jh1 jh1Var = this.a.n;
        if (characterStyle != null) {
            xa7 messageObject = od2Var.getMessageObject();
            if (characterStyle instanceof g3f) {
                ((g3f) characterStyle).a();
                if (nm.H3()) {
                    Toast.makeText(jh1Var.getParentActivity(), ki6.M0(2131743643, null), 0).show();
                }
            } else if (characterStyle instanceof k3f) {
                Long B = Utilities.B(((k3f) characterStyle).getURL());
                long longValue = B.longValue();
                if (longValue > 0) {
                    qzc b2 = gj7.w1(jh1.o0(jh1Var)).b2(B);
                    if (b2 != null) {
                        gj7.w1(jh1.p0(jh1Var)).P3(b2, null, jh1Var, 0);
                        return;
                    }
                    return;
                }
                tub O0 = gj7.w1(jh1.q0(jh1Var)).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    gj7.w1(jh1.r0(jh1Var)).P3(null, O0, jh1Var, 0);
                }
            } else if (characterStyle instanceof h3f) {
                String url = ((h3f) characterStyle).getURL();
                if (url.startsWith("@")) {
                    gj7.w1(jh1.t0(jh1Var)).O3(url.substring(1), jh1Var, 0, null);
                } else if (url.startsWith("#")) {
                    zm3 zm3Var = new zm3(null);
                    zm3Var.s2 = url;
                    jh1Var.presentFragment(zm3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    dz0 j = vs8.j(jh1Var.getParentActivity(), false, 1, null);
                    j.R = url2;
                    j.S = false;
                    CharSequence[] charSequenceArr = {ki6.M0(2131747382, null), ki6.M0(2131751690, null)};
                    zi ziVar = new zi(this, url2, (byte) 2);
                    j.O = charSequenceArr;
                    j.N = ziVar;
                    jh1Var.showDialog(j);
                } else if (characterStyle instanceof j3f) {
                    String url3 = ((j3f) characterStyle).getURL();
                    if (!e21.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jh1Var.getParentActivity());
                        String M0 = ki6.M0(2131747344, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.a0(null, null, 2131747347, url3);
                        alertDialog$Builder.j(ki6.M0(2131747382, null), new y11(jh1Var, url3, (byte) 6));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        jh1Var.showDialog(zeVar);
                        return;
                    }
                    e21.q(jh1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (j2dVar = messageMedia.webpage) != null && j2dVar.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((e21.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().k(messageObject) != null) {
                                return;
                            }
                            jh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    e21.q(jh1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        zd0 b;
        jh1 jh1Var = this.a.n;
        if (qzcVar != null && qzcVar.id != b6f.h(jh1.m0(jh1Var)).e()) {
            ee0[] ee0VarArr = {ee0.d, ee0.h};
            rzc c2 = jh1Var.getMessagesController().c2(qzcVar.id);
            if (c2 != null) {
                b = zd0.c(qzcVar, c2, ee0VarArr);
            } else {
                b = zd0.b(qzcVar, jh1.n0(jh1Var), ee0VarArr);
            }
            if (sm4.k(b)) {
                sm4.t().P((ViewGroup) jh1Var.fragmentView, jh1Var.getResourceProvider(), b, new y11(this, od2Var, qzcVar));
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
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        xa7 messageObject = od2Var.getMessageObject();
        jh1 jh1Var = this.a.n;
        if (jh1Var.u0.contains(Long.valueOf(messageObject.T))) {
            jh1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            jh1Var.u0.add(Long.valueOf(messageObject.T));
        }
        jh1Var.i1(true);
        jh1Var.W0();
        jh1Var.I.f();
    }

    @Override
    public final om8 Q1() {
        return null;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
        if (qzcVar != null && qzcVar.id != b6f.h(jh1.l0(this.a.n)).e()) {
            a(qzcVar);
        }
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    public final void a(qzc qzcVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", qzcVar.id);
        jh1 jh1Var = this.a.n;
        long j = qzcVar.id;
        int i = jh1.U0;
        jh1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        jh1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void b2(od2 od2Var, float f, float f2) {
        jh1 jh1Var = this.a.n;
        int i = jh1.U0;
        jh1Var.U0(od2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
        jh1 jh1Var = this.a.n;
        if (tubVar != null && tubVar != jh1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", tubVar.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (gj7.w1(jh1.k0(jh1Var)).C(bundle, jh1Var, null, null)) {
                jh1Var.presentFragment(new yv1(bundle), true);
            }
        }
    }

    @Override
    public final void f1(od2 od2Var) {
        boolean z;
        hh1 hh1Var = this.a;
        jh1 jh1Var = hh1Var.n;
        if (jh1Var.getParentActivity() == null) {
            return;
        }
        Context context = hh1Var.c;
        xa7 messageObject = od2Var.getMessageObject();
        if (pe2.T(jh1Var.f) && !jh1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        jh1Var.showDialog(rma.C0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
            if (!xa7Var.V3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, xa7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(xa7Var);
        MediaController.x().q0(null, false);
        return Q;
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override
    public final void n() {
        a.t();
        boolean z = y21.a;
        a.q();
        e21.u(this.a.n.getParentActivity(), y21.g);
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override
    public final void s0(defpackage.od2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.s0(od2, float, float, boolean):void");
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override
    public final void x1(od2 od2Var, int i) {
        j2d j2dVar;
        jh1 jh1Var = this.a.n;
        xa7 messageObject = od2Var.getMessageObject();
        dsb dsbVar = messageObject.L1;
        if (dsbVar != null && (dsbVar.action instanceof btb)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -xa7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.Q1());
            yv1 yv1Var = new yv1(bundle);
            if (pe2.c0(jh1Var.f)) {
                kt4.a(yv1Var, wl7.a(xa7.E0(messageObject.k), xa7.j2(jh1.u0(jh1Var), messageObject.k, true, false)));
            }
            jh1Var.presentFragment(yv1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (j2dVar = messageMedia.webpage) != null && j2dVar.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                    jh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            qzc b2 = jh1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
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
                jh1Var.showDialog(new zf8(jh1Var, null, b2, null, file, null, str2, str3, null));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                e21.u(jh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z(od2 od2Var, float f, float f2) {
        jh1 jh1Var = this.a.n;
        int i = jh1.U0;
        jh1Var.U0(od2Var, 0.0f, 0.0f);
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void I1() {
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
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
