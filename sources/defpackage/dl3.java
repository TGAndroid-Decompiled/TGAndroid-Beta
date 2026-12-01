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
public final class dl3 implements vhc {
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
        atb atbVar;
        atb atbVar2;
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
                c2a c2aVar = (c2a) ((xm3) obj2);
                fk3 fk3Var = c2aVar.L0;
                if (user2 != null) {
                    yk3 yk3Var = fk3Var.M0;
                    if (yk3Var != null) {
                        yk3Var.g3();
                    }
                    fg7.s1(fk3Var.K0).G3(null, user2, null, 0, null, false, false);
                    c2aVar.Q(user2.id, user2);
                    return;
                }
                return;
            case 3:
                ho3 ho3Var = (ho3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (ho3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(ho3Var.B())) {
                            if (ho3Var.J == null) {
                                ho3Var.J = ho3Var.B();
                            }
                            ho3Var.G(false);
                            ho3Var.y(charSequence2);
                            ho3Var.w.setRevert(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ho3Var.getClass();
                return;
            case 4:
                jr3 jr3Var = (jr3) obj2;
                vjc vjcVar = (vjc) obj;
                z77 z77Var = jr3Var.c;
                if (z77Var != null) {
                    z77Var.r0 = vjcVar;
                    MediaController.z().j0(jr3Var.c, false, true, false);
                    return;
                }
                return;
            case 5:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((Runnable) obj2).run();
                return;
            case 6:
                zw3 zw3Var = (zw3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zw3Var != null) {
                    zw3Var.run();
                    return;
                }
                return;
            case 7:
                p44 p44Var = (p44) obj2;
                int intValue = ((Integer) obj).intValue();
                if (p44Var.e) {
                    i = 2;
                } else if (p44Var.d) {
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
                    p44Var.d = z;
                    if (intValue == 2) {
                        z2 = true;
                    }
                    p44Var.e = z2;
                    bp0 bp0Var = p44Var.h;
                    if (bp0Var != null) {
                        bp0Var.a(Boolean.valueOf(p44Var.c), Boolean.valueOf(p44Var.d), Boolean.valueOf(p44Var.e));
                    }
                    if (p44Var.d && p44Var.getParentLayout() != null) {
                        for (e eVar : p44Var.getParentLayout().getFragmentStack()) {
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
                ((ij4) obj2).e.g0(true);
                return;
            case 9:
                pm4 pm4Var = (pm4) obj2;
                pm4Var.h(-1.0f);
                gl.e3(new nh4(pm4Var, (Runnable) obj, (byte) 5), 80L);
                return;
            case 10:
                ((yv4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + gl.M(80.0f)).setDuration(250L).setInterpolator(gb.w).start();
                return;
            case 11:
                ((fy4) obj2).F((TLObject) obj);
                return;
            case 12:
                Boolean bool2 = (Boolean) obj;
                ((l05) obj2).a();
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
                x75.m("approve session", str2);
                ((l75) obj2).a(str2);
                return;
            case 15:
                o85 o85Var = (o85) obj2;
                o85Var.w = o85Var.d[((Integer) obj).intValue()];
                o85Var.Z(true);
                return;
            case 16:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                ((yb5) obj2).c();
                return;
            case 17:
                Object[] objArr = (Object[]) obj;
                ((ej5) obj2).c(true);
                return;
            case 18:
                nj5 nj5Var = (nj5) obj2;
                nj5Var.f = (ArrayList) obj;
                va vaVar = nj5Var.a;
                if (vaVar.H) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
            case 19:
                at5 at5Var = (at5) obj2;
                rha rhaVar = (rha) obj;
                jf9 jf9Var = at5Var.a;
                if (rhaVar != null) {
                    float currentWeight = jf9Var.getCurrentWeight();
                    rhaVar.f = currentWeight;
                    double d = at5Var.p;
                    if (d > 0.0d) {
                        rhaVar.f = (float) ((d / at5Var.q) * currentWeight);
                    }
                    if (rhaVar.a.n() == 4) {
                        rhaVar.k *= rhaVar.f;
                    }
                }
                w18 painting = jf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new s18(painting, rhaVar, (byte) 1));
                    return;
                }
                return;
            case 20:
                Boolean bool3 = (Boolean) obj;
                String str3 = LaunchActivity.C1;
                ((y36) obj2).run();
                return;
            case 21:
                ((o76) obj2).k1((HashMap) obj);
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
                    psb.y(null, 2131747855, i96.d(), null);
                    return;
                }
            case 23:
                Boolean bool4 = (Boolean) obj;
                ((ub6) obj2).d0();
                return;
            case 24:
                fk6 fk6Var = (fk6) obj2;
                String str4 = (String) obj;
                zd4.b("LoginBilling purchased done " + str4);
                if ("CANCELLED".equalsIgnoreCase(str4)) {
                    fk6Var.b.setLoading(false);
                    return;
                }
                return;
            case 25:
                wk6 wk6Var = (wk6) obj2;
                List list = (List) obj;
                if (wk6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        Context context = wk6Var.getContext();
                        wh0 a = cl4.a(context, (cjc) list.get(0));
                        xk6 xk6Var = wk6Var.h0;
                        atbVar = ((e) xk6Var).resourceProvider;
                        lob lobVar = new lob(context, atbVar);
                        if (a.b != null) {
                            lobVar.g(ue6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            lobVar.g(ue6.M0(2131750477, null), ue6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            String M0 = ue6.M0(2131750478, null);
                            if (a.c.startsWith("+")) {
                                str = pb8.f().e(a.c);
                            } else {
                                str = a.c;
                            }
                            lobVar.g(M0, str, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(lobVar, vxe.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        atbVar2 = ((e) xk6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, context);
                        String M02 = ue6.M0(2131750474, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M02;
                        hdVar.U = ue6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(ue6.M0(2131750479, null), new c54(wk6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new bf(wk6Var, hdVar, zArr, (byte) 6));
                        wk6Var.d0 = hdVar;
                        hdVar.show();
                        return;
                    }
                    wk6Var.t(false);
                    return;
                }
                return;
            case 26:
                d18 d18Var = (d18) obj2;
                TextureView textureView = (TextureView) obj;
                d18Var.y0 = textureView;
                if (textureView != null) {
                    d18Var.s0.addView(textureView, 0);
                    return;
                }
                return;
            case 27:
                b97 b97Var = (b97) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList2 = b97Var.e.a;
                g87 g87Var = b97Var.f;
                if (((y87) arrayList2.get(g87Var.getCurrentPosition())).a != num.intValue()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList2.size()) {
                            if (((y87) arrayList2.get(i4)).a == num.intValue()) {
                                i2 = i4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (g87Var.getCurrentPosition() != i2) {
                        g87Var.E(i2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                v87 v87Var = (v87) obj2;
                v87Var.n.y(v87Var.f.U((View) obj));
                return;
            default:
                z97 z97Var = (z97) obj2;
                Integer num2 = (Integer) obj;
                z97Var.getClass();
                if (num2.intValue() - z97Var.d.d > gl.M(20.0f)) {
                    z3 = true;
                }
                z97Var.b0 = z3;
                float f = z97Var.c0;
                if (z3) {
                    f = Math.min(f, (z97Var.F.getHeight() - num2.intValue()) - z97Var.d0.getMeasuredHeight());
                }
                z97Var.d0.animate().translationY(f - z97Var.d0.getTop()).setDuration(250L).setInterpolator(gb.w).start();
                return;
        }
    }
}
