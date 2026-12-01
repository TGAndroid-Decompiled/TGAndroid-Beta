package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dl3 implements shc {
    public final byte a;
    public final Object b;

    public dl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        int i;
        boolean z;
        TLRPC.User user;
        ysb ysbVar;
        ysb ysbVar2;
        String str;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        boolean z4 = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jl3) obj2).M((TLRPC.User) obj);
                return;
            case 1:
                fg7.s1(((ql3) obj2).Q).G3(null, (TLRPC.User) obj, null, 0, null, false, false);
                return;
            case 2:
                TLRPC.User user2 = (TLRPC.User) obj;
                b2a b2aVar = (b2a) ((ym3) obj2);
                fk3 fk3Var = b2aVar.L0;
                if (user2 != null) {
                    yk3 yk3Var = fk3Var.M0;
                    if (yk3Var != null) {
                        yk3Var.f3();
                    }
                    fg7.s1(fk3Var.K0).G3(null, user2, null, 0, null, false, false);
                    b2aVar.Q(user2.id, user2);
                    return;
                }
                return;
            case 3:
                io3 io3Var = (io3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (io3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(io3Var.B())) {
                            if (io3Var.J == null) {
                                io3Var.J = io3Var.B();
                            }
                            io3Var.G(false);
                            io3Var.y(charSequence2);
                            io3Var.w.setRevert(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                io3Var.getClass();
                return;
            case 4:
                kr3 kr3Var = (kr3) obj2;
                sjc sjcVar = (sjc) obj;
                a87 a87Var = kr3Var.c;
                if (a87Var != null) {
                    a87Var.r0 = sjcVar;
                    MediaController.z().j0(kr3Var.c, false, true, false);
                    return;
                }
                return;
            case 5:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((Runnable) obj2).run();
                return;
            case 6:
                px3 px3Var = (px3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (px3Var != null) {
                    px3Var.run();
                    return;
                }
                return;
            case 7:
                q44 q44Var = (q44) obj2;
                int intValue = ((Integer) obj).intValue();
                if (q44Var.e) {
                    i = 2;
                } else if (q44Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
                if (intValue != i) {
                    if (intValue == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q44Var.d = z;
                    if (intValue == 2) {
                        z2 = true;
                    }
                    q44Var.e = z2;
                    bp0 bp0Var = q44Var.h;
                    if (bp0Var != null) {
                        bp0Var.a(Boolean.valueOf(q44Var.c), Boolean.valueOf(q44Var.d), Boolean.valueOf(q44Var.e));
                    }
                    if (q44Var.d && q44Var.getParentLayout() != null) {
                        for (e eVar : q44Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof yk3) {
                                qj3 qj3Var = ((yk3) eVar).H3;
                                if (qj3Var.c()) {
                                    qj3Var.a();
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                Boolean bool = (Boolean) obj;
                ((jj4) obj2).e.f0(true);
                return;
            case 9:
                qm4 qm4Var = (qm4) obj2;
                qm4Var.h(-1.0f);
                gl.e3(new oh4(qm4Var, (Runnable) obj, (byte) 5), 80L);
                return;
            case 10:
                ((zv4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + gl.M(80.0f)).setDuration(250L).setInterpolator(gb.w).start();
                return;
            case 11:
                ((gy4) obj2).F((TLObject) obj);
                return;
            case 12:
                Boolean bool2 = (Boolean) obj;
                ((m05) obj2).a();
                return;
            case 13:
                ra raVar = (ra) obj2;
                if (((String) obj) == null) {
                    z4 = true;
                }
                raVar.a(Boolean.valueOf(z4));
                return;
            case 14:
                String str2 = (String) obj;
                y75.m("approve session", str2);
                ((m75) obj2).a(str2);
                return;
            case 15:
                p85 p85Var = (p85) obj2;
                p85Var.w = p85Var.d[((Integer) obj).intValue()];
                p85Var.Y(true);
                return;
            case 16:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                ((yb5) obj2).c();
                return;
            case 17:
                Object[] objArr = (Object[]) obj;
                ((fj5) obj2).c(true);
                return;
            case 18:
                oj5 oj5Var = (oj5) obj2;
                oj5Var.f = (ArrayList) obj;
                va vaVar = oj5Var.a;
                if (vaVar.H) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
            case 19:
                bt5 bt5Var = (bt5) obj2;
                qha qhaVar = (qha) obj;
                if9 if9Var = bt5Var.a;
                if (qhaVar != null) {
                    float currentWeight = if9Var.getCurrentWeight();
                    qhaVar.f = currentWeight;
                    double d = bt5Var.p;
                    if (d > 0.0d) {
                        qhaVar.f = (float) ((d / bt5Var.q) * currentWeight);
                    }
                    if (qhaVar.a.n() == 4) {
                        qhaVar.k *= qhaVar.f;
                    }
                }
                v18 painting = if9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new r18(painting, qhaVar, (byte) 1));
                    return;
                }
                return;
            case 20:
                Boolean bool3 = (Boolean) obj;
                String str3 = LaunchActivity.C1;
                ((z36) obj2).run();
                return;
            case 21:
                ((p76) obj2).k1((HashMap) obj);
                return;
            case 22:
                i96 i96Var = (i96) obj2;
                Long l = (Long) obj;
                int i3 = i96Var.b;
                i96Var.c();
                if (l != null && l.longValue() > 0) {
                    user = fg7.s1(i3).X1(l);
                } else {
                    user = null;
                }
                if (user != null && user.bot) {
                    vq0.a(LaunchActivity.S(), i3, user);
                    return;
                } else {
                    nsb.y(null, 2131747857, i96.d(), null);
                    return;
                }
            case 23:
                Boolean bool4 = (Boolean) obj;
                ((ub6) obj2).c0();
                return;
            case 24:
                gk6 gk6Var = (gk6) obj2;
                String str4 = (String) obj;
                ae4.b("LoginBilling purchased done " + str4);
                if ("CANCELLED".equalsIgnoreCase(str4)) {
                    gk6Var.b.setLoading(false);
                    return;
                }
                return;
            case 25:
                xk6 xk6Var = (xk6) obj2;
                List list = (List) obj;
                if (xk6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        Context context = xk6Var.getContext();
                        wh0 a = cl4.a(context, (zic) list.get(0));
                        yk6 yk6Var = xk6Var.h0;
                        ysbVar = ((e) yk6Var).resourceProvider;
                        kob kobVar = new kob(context, ysbVar);
                        if (a.b != null) {
                            kobVar.g(ve6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            kobVar.g(ve6.M0(2131750477, null), ve6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            String M0 = ve6.M0(2131750478, null);
                            if (a.c.startsWith("+")) {
                                str = ob8.f().e(a.c);
                            } else {
                                str = a.c;
                            }
                            kobVar.g(M0, str, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(kobVar, uxe.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        ysbVar2 = ((e) yk6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar2, context);
                        String M02 = ve6.M0(2131750474, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M02;
                        hdVar.U = ve6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(ve6.M0(2131750479, null), new d54(xk6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new bf(xk6Var, hdVar, zArr, (byte) 6));
                        xk6Var.d0 = hdVar;
                        hdVar.show();
                        return;
                    }
                    xk6Var.t(false);
                    return;
                }
                return;
            case 26:
                c18 c18Var = (c18) obj2;
                TextureView textureView = (TextureView) obj;
                c18Var.y0 = textureView;
                if (textureView != null) {
                    c18Var.s0.addView(textureView, 0);
                    return;
                }
                return;
            case 27:
                c97 c97Var = (c97) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList2 = c97Var.e.a;
                h87 h87Var = c97Var.f;
                if (((z87) arrayList2.get(h87Var.getCurrentPosition())).a != num.intValue()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList2.size()) {
                            if (((z87) arrayList2.get(i4)).a == num.intValue()) {
                                i2 = i4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (h87Var.getCurrentPosition() != i2) {
                        h87Var.E(i2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                w87 w87Var = (w87) obj2;
                w87Var.n.y(w87Var.f.U((View) obj));
                return;
            default:
                aa7 aa7Var = (aa7) obj2;
                Integer num2 = (Integer) obj;
                aa7Var.getClass();
                if (num2.intValue() - aa7Var.d.d > gl.M(20.0f)) {
                    z3 = true;
                }
                aa7Var.b0 = z3;
                float f = aa7Var.c0;
                if (z3) {
                    f = Math.min(f, (aa7Var.F.getHeight() - num2.intValue()) - aa7Var.d0.getMeasuredHeight());
                }
                aa7Var.d0.animate().translationY(f - aa7Var.d0.getTop()).setDuration(250L).setInterpolator(gb.w).start();
                return;
        }
    }
}
