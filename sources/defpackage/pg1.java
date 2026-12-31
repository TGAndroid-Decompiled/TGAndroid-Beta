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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class pg1 implements ac2 {
    public final tg1 a;

    public pg1(tg1 tg1Var) {
        this.a = tg1Var;
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
        z77 z77Var = hc2Var.getMessageObject().C;
        long E0 = z77.E0(z77Var.k);
        vg1 vg1Var = this.a.n;
        if (E0 == (-vg1Var.f.id)) {
            for (int i2 = 0; i2 < vg1Var.t0.size(); i2++) {
                z77 z77Var2 = (z77) vg1Var.t0.get(i2);
                if (z77Var2 != null && z77Var2.U != na2.b && z77Var2.Q1() == z77Var.Q1()) {
                    vg1Var.k1(z77Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", vg1Var.f.id);
        bundle.putInt("message_id", z77Var.Q1());
        vg1Var.presentFragment(new wu1(bundle));
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        ud0 b;
        vg1 vg1Var = this.a.n;
        if (s8dVar != null && s8dVar.id != zhf.h(vg1.l0(vg1Var)).e()) {
            zd0[] zd0VarArr = {zd0.d, zd0.h};
            t8d c2 = vg1Var.getMessagesController().c2(s8dVar.id);
            if (c2 != null) {
                b = ud0.c(s8dVar, c2, zd0VarArr);
            } else {
                b = ud0.b(s8dVar, vg1.m0(vg1Var), zd0VarArr);
            }
            if (gk4.j(b)) {
                gk4.u().X((ViewGroup) vg1Var.fragmentView, vg1Var.getResourceProvider(), b, new o11(this, hc2Var, s8dVar));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
        tcd tcdVar;
        vg1 vg1Var = this.a.n;
        if (characterStyle != null) {
            z77 messageObject = hc2Var.getMessageObject();
            if (characterStyle instanceof dff) {
                ((dff) characterStyle).a();
                if (pm.H3()) {
                    Toast.makeText(vg1Var.getParentActivity(), rf6.M0(2131743607, null), 0).show();
                }
            } else if (characterStyle instanceof hff) {
                Long B = Utilities.B(((hff) characterStyle).getURL());
                long longValue = B.longValue();
                if (longValue > 0) {
                    s8d b2 = gg7.w1(vg1.n0(vg1Var)).b2(B);
                    if (b2 != null) {
                        gg7.w1(vg1.o0(vg1Var)).N3(b2, null, vg1Var, 0);
                        return;
                    }
                    return;
                }
                iqb O0 = gg7.w1(vg1.p0(vg1Var)).O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    gg7.w1(vg1.q0(vg1Var)).N3(null, O0, vg1Var, 0);
                }
            } else if (characterStyle instanceof eff) {
                String url = ((eff) characterStyle).getURL();
                if (url.startsWith("@")) {
                    gg7.w1(vg1.s0(vg1Var)).M3(url.substring(1), vg1Var, 0, null);
                } else if (url.startsWith("#")) {
                    jl3 jl3Var = new jl3(null);
                    jl3Var.s2 = url;
                    vg1Var.presentFragment(jl3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    sy0 j = qp8.j(vg1Var.getParentActivity(), false, 1, null);
                    j.R = url2;
                    j.S = false;
                    CharSequence[] charSequenceArr = {rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
                    cj cjVar = new cj(this, url2, (byte) 2);
                    j.O = charSequenceArr;
                    j.N = cjVar;
                    vg1Var.showDialog(j);
                } else if (characterStyle instanceof gff) {
                    String url3 = ((gff) characterStyle).getURL();
                    if (!j4h.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg1Var.getParentActivity());
                        String M0 = rf6.M0(2131747311, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.a0(null, null, 2131747314, url3);
                        alertDialog$Builder.j(rf6.M0(2131747349, null), new o11(vg1Var, url3, (byte) 6));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        vg1Var.showDialog(bfVar);
                        return;
                    }
                    j4h.q(vg1Var.getParentActivity(), url3, true);
                } else {
                    mfc mfcVar = messageObject.k.media;
                    if ((mfcVar instanceof ogc) && (tcdVar = mfcVar.webpage) != null && tcdVar.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((j4h.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().k(messageObject) != null) {
                                return;
                            }
                            vg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    j4h.q(vg1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        z77 messageObject = hc2Var.getMessageObject();
        vg1 vg1Var = this.a.n;
        if (vg1Var.u0.contains(Long.valueOf(messageObject.T))) {
            vg1Var.u0.remove(Long.valueOf(messageObject.T));
        } else {
            vg1Var.u0.add(Long.valueOf(messageObject.T));
        }
        vg1Var.i1(true);
        vg1Var.W0();
        vg1Var.I.f();
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
        if (s8dVar != null && s8dVar.id != zhf.h(vg1.k0(this.a.n)).e()) {
            a(s8dVar);
        }
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
        vg1 vg1Var = this.a.n;
        int i = vg1.U0;
        vg1Var.U0(hc2Var, 0.0f, 0.0f);
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final void Z0(hc2 hc2Var) {
        boolean z;
        tg1 tg1Var = this.a;
        vg1 vg1Var = tg1Var.n;
        if (vg1Var.getParentActivity() == null) {
            return;
        }
        Context context = tg1Var.c;
        z77 messageObject = hc2Var.getMessageObject();
        if (gd2.T(vg1Var.f) && !vg1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        vg1Var.showDialog(bia.B0(context, messageObject, null, z, null));
    }

    public final void a(s8d s8dVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", s8dVar.id);
        vg1 vg1Var = this.a.n;
        long j = s8dVar.id;
        int i = vg1.U0;
        vg1Var.R0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.V3(0);
        vg1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
        vg1 vg1Var = this.a.n;
        if (iqbVar != null && iqbVar != vg1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", iqbVar.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            if (gg7.w1(vg1.j0(vg1Var)).C(bundle, vg1Var, null, null)) {
                vg1Var.presentFragment(new wu1(bundle), true);
            }
        }
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        if (!z77.f5(z77Var.k) && !z77Var.u4()) {
            if (!z77Var.W3()) {
                return false;
            }
            return MediaController.x().m0(this.a.n.t0, z77Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.x().Q(z77Var);
        MediaController.x().q0(null, false);
        return Q;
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
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final void m() {
        a.t();
        boolean z = n21.a;
        a.q();
        j4h.u(this.a.n.getParentActivity(), n21.g);
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
        tcd tcdVar;
        vg1 vg1Var = this.a.n;
        z77 messageObject = hc2Var.getMessageObject();
        snb snbVar = messageObject.L1;
        if (snbVar != null && (snbVar.action instanceof qob)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -z77.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.Q1());
            wu1 wu1Var = new wu1(bundle);
            if (gd2.c0(vg1Var.f)) {
                xq4.a(wu1Var, vi7.a(z77.E0(messageObject.k), z77.j2(vg1.t0(vg1Var), messageObject.k, true, false)));
            }
            vg1Var.presentFragment(wu1Var);
        } else if (i == 0) {
            mfc mfcVar = messageObject.k.media;
            if (mfcVar != null && (tcdVar = mfcVar.webpage) != null && tcdVar.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                    vg1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            s8d b2 = vg1Var.getMessagesController().b2(Long.valueOf(messageObject.k.media.user_id));
            mfc mfcVar2 = messageObject.k.media;
            String str = mfcVar2.vcard;
            String str2 = mfcVar2.first_name;
            String str3 = mfcVar2.last_name;
            try {
                File j1 = pm.j1();
                j1.mkdirs();
                File file = new File(j1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                vg1Var.showDialog(new vc8(vg1Var, null, b2, null, file, null, str2, str3, null));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } else {
            mfc mfcVar3 = messageObject.k.media;
            if (mfcVar3 != null && mfcVar3.webpage != null) {
                j4h.u(vg1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final void r0(defpackage.hc2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg1.r0(hc2, float, float, boolean):void");
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        vg1 vg1Var = this.a.n;
        px3.D0(vg1Var, z77Var, vg1Var.G0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
        vg1 vg1Var = this.a.n;
        int i = vg1.U0;
        vg1Var.U0(hc2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }
}
