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
public final class ik3 implements gfc {
    public final byte a;
    public final Object b;

    public ik3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        int i;
        boolean z;
        TLRPC.User user;
        kqb kqbVar;
        kqb kqbVar2;
        String str;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        boolean z4 = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((pk3) obj2).M((TLRPC.User) obj);
                return;
            case 1:
                ce7.s1(((wk3) obj2).Q).G3(null, (TLRPC.User) obj, null, 0, null, false, false);
                return;
            case 2:
                TLRPC.User user2 = (TLRPC.User) obj;
                sz9 sz9Var = (sz9) ((dm3) obj2);
                kj3 kj3Var = sz9Var.L0;
                if (user2 != null) {
                    dk3 dk3Var = kj3Var.M0;
                    if (dk3Var != null) {
                        dk3Var.f3();
                    }
                    ce7.s1(kj3Var.K0).G3(null, user2, null, 0, null, false, false);
                    sz9Var.Q(user2.id, user2);
                    return;
                }
                return;
            case 3:
                ln3 ln3Var = (ln3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (ln3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(ln3Var.B())) {
                            if (ln3Var.J == null) {
                                ln3Var.J = ln3Var.B();
                            }
                            ln3Var.G(false);
                            ln3Var.y(charSequence2);
                            ln3Var.w.setRevert(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ln3Var.getClass();
                return;
            case 4:
                mq3 mq3Var = (mq3) obj2;
                fhc fhcVar = (fhc) obj;
                y57 y57Var = mq3Var.c;
                if (y57Var != null) {
                    y57Var.r0 = fhcVar;
                    MediaController.z().k0(mq3Var.c, false, true, false);
                    return;
                }
                return;
            case 5:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((Runnable) obj2).run();
                return;
            case 6:
                uw3 uw3Var = (uw3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (uw3Var != null) {
                    uw3Var.run();
                    return;
                }
                return;
            case 7:
                q34 q34Var = (q34) obj2;
                int intValue = ((Integer) obj).intValue();
                if (q34Var.e) {
                    i = 2;
                } else if (q34Var.d) {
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
                    q34Var.d = z;
                    if (intValue == 2) {
                        z2 = true;
                    }
                    q34Var.e = z2;
                    qo0 qo0Var = q34Var.h;
                    if (qo0Var != null) {
                        qo0Var.a(Boolean.valueOf(q34Var.c), Boolean.valueOf(q34Var.d), Boolean.valueOf(q34Var.e));
                    }
                    if (q34Var.d && q34Var.getParentLayout() != null) {
                        for (e eVar : q34Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof dk3) {
                                ui3 ui3Var = ((dk3) eVar).H3;
                                if (ui3Var.c()) {
                                    ui3Var.a();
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
                ((fi4) obj2).e.e0(true);
                return;
            case 9:
                nl4 nl4Var = (nl4) obj2;
                nl4Var.h(-1.0f);
                gl.e3(new pf4(nl4Var, (Runnable) obj, (byte) 6), 80L);
                return;
            case 10:
                ((tu4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + gl.M(80.0f)).setDuration(250L).setInterpolator(gb.w).start();
                return;
            case 11:
                ((ow4) obj2).F((TLObject) obj);
                return;
            case 12:
                Boolean bool2 = (Boolean) obj;
                ((uy4) obj2).a();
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
                x55.m("approve session", str2);
                ((l55) obj2).a(str2);
                return;
            case 15:
                o65 o65Var = (o65) obj2;
                o65Var.w = o65Var.d[((Integer) obj).intValue()];
                o65Var.X(true);
                return;
            case 16:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                ((w95) obj2).c();
                return;
            case 17:
                Object[] objArr = (Object[]) obj;
                ((dh5) obj2).c(true);
                return;
            case 18:
                mh5 mh5Var = (mh5) obj2;
                mh5Var.f = (ArrayList) obj;
                va vaVar = mh5Var.a;
                if (vaVar.H) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
            case 19:
                ar5 ar5Var = (ar5) obj2;
                gfa gfaVar = (gfa) obj;
                xc9 xc9Var = ar5Var.a;
                if (gfaVar != null) {
                    float currentWeight = xc9Var.getCurrentWeight();
                    gfaVar.f = currentWeight;
                    double d = ar5Var.p;
                    if (d > 0.0d) {
                        gfaVar.f = (float) ((d / ar5Var.q) * currentWeight);
                    }
                    if (gfaVar.a.n() == 4) {
                        gfaVar.k *= gfaVar.f;
                    }
                }
                kz7 painting = xc9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new gz7(painting, gfaVar, (byte) 1));
                    return;
                }
                return;
            case 20:
                Boolean bool3 = (Boolean) obj;
                String str3 = LaunchActivity.C1;
                ((y16) obj2).run();
                return;
            case 21:
                ((o56) obj2).q1((HashMap) obj);
                return;
            case 22:
                h76 h76Var = (h76) obj2;
                Long l = (Long) obj;
                int i3 = h76Var.b;
                h76Var.c();
                if (l != null && l.longValue() > 0) {
                    user = ce7.s1(i3).X1(l);
                } else {
                    user = null;
                }
                if (user != null && user.bot) {
                    kq0.a(LaunchActivity.S(), i3, user);
                    return;
                } else {
                    mqb.x(null, 2131747857, h76.d(), null);
                    return;
                }
            case 23:
                Boolean bool4 = (Boolean) obj;
                ((t96) obj2).b0();
                return;
            case 24:
                ei6 ei6Var = (ei6) obj2;
                String str4 = (String) obj;
                yc4.b("LoginBilling purchased done " + str4);
                if ("CANCELLED".equalsIgnoreCase(str4)) {
                    ei6Var.b.setLoading(false);
                    return;
                }
                return;
            case 25:
                ui6 ui6Var = (ui6) obj2;
                List list = (List) obj;
                if (ui6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        Context context = ui6Var.getContext();
                        mh0 a = ak4.a(context, (mgc) list.get(0));
                        vi6 vi6Var = ui6Var.h0;
                        kqbVar = ((e) vi6Var).resourceProvider;
                        xlb xlbVar = new xlb(context, kqbVar);
                        if (a.b != null) {
                            xlbVar.g(sc6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            xlbVar.g(sc6.M0(2131750477, null), sc6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            String M0 = sc6.M0(2131750478, null);
                            if (a.c.startsWith("+")) {
                                str = d98.f().e(a.c);
                            } else {
                                str = a.c;
                            }
                            xlbVar.g(M0, str, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(xlbVar, que.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        kqbVar2 = ((e) vi6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, context);
                        String M02 = sc6.M0(2131750474, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M02;
                        hdVar.U = sc6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(sc6.M0(2131750479, null), new d44(ui6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        hdVar.setOnDismissListener(new bf(ui6Var, hdVar, zArr, (byte) 6));
                        ui6Var.d0 = hdVar;
                        hdVar.show();
                        return;
                    }
                    ui6Var.t(false);
                    return;
                }
                return;
            case 26:
                ry7 ry7Var = (ry7) obj2;
                TextureView textureView = (TextureView) obj;
                ry7Var.y0 = textureView;
                if (textureView != null) {
                    ry7Var.s0.addView(textureView, 0);
                    return;
                }
                return;
            case 27:
                z67 z67Var = (z67) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList2 = z67Var.e.a;
                e67 e67Var = z67Var.f;
                if (((w67) arrayList2.get(e67Var.getCurrentPosition())).a != num.intValue()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList2.size()) {
                            if (((w67) arrayList2.get(i4)).a == num.intValue()) {
                                i2 = i4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (e67Var.getCurrentPosition() != i2) {
                        e67Var.F(i2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                t67 t67Var = (t67) obj2;
                t67Var.n.y(t67Var.f.U((View) obj));
                return;
            default:
                x77 x77Var = (x77) obj2;
                Integer num2 = (Integer) obj;
                x77Var.getClass();
                if (num2.intValue() - x77Var.d.d > gl.M(20.0f)) {
                    z3 = true;
                }
                x77Var.b0 = z3;
                float f = x77Var.c0;
                if (z3) {
                    f = Math.min(f, (x77Var.F.getHeight() - num2.intValue()) - x77Var.d0.getMeasuredHeight());
                }
                x77Var.d0.animate().translationY(f - x77Var.d0.getTop()).setDuration(250L).setInterpolator(gb.w).start();
                return;
        }
    }
}
