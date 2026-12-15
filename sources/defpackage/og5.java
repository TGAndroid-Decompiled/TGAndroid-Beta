package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class og5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public og5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        pd8 pd8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                tg5 tg5Var = (tg5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                tg5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 1:
                ((ah5) obj).f(false);
                return;
            case 2:
                dh5 dh5Var = (dh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(dh5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    dh5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 3:
                pe5 pe5Var = (pe5) obj;
                pe5Var.z0(pe5Var.m1);
                pe5Var.dismiss();
                return;
            case 4:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                ij7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 5:
                hi5 hi5Var = (hi5) obj;
                hi5Var.d(hi5Var);
                return;
            case 6:
                ((ji5) obj).b.b1(19);
                return;
            case 7:
                zi5 zi5Var = ((xi5) obj).J;
                zi5Var.Y = null;
                zi5Var.a0.b();
                zi5Var.h.b();
                zi5Var.n0();
                zi5Var.x0();
                return;
            case 8:
                ej5 ej5Var = (ej5) obj;
                gu5 gu5Var = ej5Var.M;
                if (ej5Var.x == null) {
                    z = false;
                }
                gu5Var.n(z, new ub5(ej5Var, (byte) 10), new o1(ej5Var, (byte) 24), 0);
                ej5Var.Q.I(0);
                ej5Var.Q.L(43);
                ej5Var.f.d();
                return;
            case 9:
                ((sj5) obj).d.j0(null);
                return;
            case 10:
                ((ek5) obj).dismiss();
                return;
            case 11:
                bl5 bl5Var = (bl5) obj;
                bl5Var.b0(!bl5Var.E, true);
                lj7 lj7Var = bl5Var.r;
                boolean z2 = bl5Var.E;
                ValueAnimator valueAnimator = lj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = lj7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                lj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(lj7Var, (byte) 9));
                lj7Var.f.addListener(new dj4((byte) 15, lj7Var, z2));
                lj7Var.f.setDuration(320L);
                lj7Var.f.setInterpolator(f73.h);
                lj7Var.f.start();
                return;
            case 12:
                ((lv5) obj).dismiss();
                return;
            case 13:
                ((qy5) obj).g0();
                return;
            case 14:
                ((vz5) obj).performClick();
                return;
            case 15:
                l26 l26Var = (l26) obj;
                l26Var.u1 = ij7.s1(l26Var.a).j1(xa7.C1(l26Var.s1));
                l26Var.v1 = true;
                l26Var.dismiss();
                return;
            case 16:
                n26 n26Var = (n26) obj;
                n26Var.h1 = true;
                n26Var.dismiss();
                return;
            case 17:
                ((t26) obj).dismiss();
                return;
            case 18:
                ((tc5) obj).run();
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.D0;
                launchActivity.G0 = null;
                launchActivity.t0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                return;
            case 20:
                ((dd6) obj).performClick();
                return;
            case 21:
                kc6 kc6Var = (kc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kc6Var.getParentActivity());
                String M0 = fi6.M0(2131745665, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = fi6.M0(2131745662, null);
                alertDialog$Builder.j(fi6.M0(2131745663, null), new ac6(kc6Var, (byte) 1));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                kc6Var.showDialog(deVar);
                return;
            case 22:
                ((pd8) obj).p(!pd8Var.g0, true);
                return;
            case 23:
                ((mj6) obj).J();
                return;
            case 24:
                final om6 om6Var = (om6) obj;
                io6 io6Var = om6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(io6Var.getParentActivity());
                String M02 = fi6.M0(2131745710, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = fi6.M0(2131745714, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(fi6.M0(2131747473, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        om6 om6Var2 = om6Var;
                        switch (b2) {
                            case 0:
                                om6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                om6Var2.E.Q1(om6Var2.r, om6Var2.s, om6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(fi6.M0(2131745756, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        om6 om6Var2 = om6Var;
                        switch (b2) {
                            case 0:
                                om6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                om6Var2.E.Q1(om6Var2.r, om6Var2.s, om6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = io6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 25:
                wm6 wm6Var = (wm6) obj;
                io6 io6Var2 = wm6Var.H;
                if (io6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(io6Var2.getParentActivity());
                    String M03 = fi6.M0(2131745738, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M03;
                    deVar3.U = fi6.M0(2131745736, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(fi6.M0(2131745737, "ResetMyAccountWarningReset"), new x55(wm6Var, (byte) 28));
                    alertDialog$Builder3.g(fi6.M0(2131752564, "Cancel"), null);
                    io6Var2.showDialog(deVar3);
                    return;
                }
                return;
            case 26:
                ym6 ym6Var = (ym6) obj;
                ov7.e().a(new id0(ym6Var, (byte) 2), 311);
                Context context = ym6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                z6f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                ne4 a = xye.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new s64(ym6Var, a, (byte) 26));
                return;
            case 27:
                cq6 cq6Var = (cq6) obj;
                cq6Var.M.d(cq6Var, true);
                return;
            case 28:
                final qq6 qq6Var = (qq6) obj;
                tq6 tq6Var = qq6Var.L;
                if (qq6Var.n != null) {
                    View view2 = tq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        q06 I = q06.I((ViewGroup) view2, null, qq6Var);
                        if (qq6Var.n.revoked) {
                            I.b(2131232118, fi6.M0(2131751557, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qq6 qq6Var2 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = fi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(fi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    qq6 qq6Var3 = qq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var3.L.k0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            qq6Var3.L.f0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qq6 qq6Var3 = qq6Var;
                                            try {
                                                if (qq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qq6Var3.n.link));
                                                    m41.j(qq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qq6 qq6Var4 = qq6Var;
                                            tq6 tq6Var2 = qq6Var4.L;
                                            try {
                                                if (qq6Var4.n.link != null) {
                                                    Context context2 = qq6Var4.getContext();
                                                    String str3 = qq6Var4.n.link;
                                                    tq6Var2.showDialog(new pq6(qq6Var4, context2, str3, str3, tq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qq6 qq6Var5 = qq6Var;
                                            tq6 tq6Var3 = qq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qq6Var5.n;
                                            kc6 kc6Var2 = new kc6(1, tq6Var3.n);
                                            kc6Var2.T = tq6Var3.t0;
                                            kc6Var2.e0(tL_chatInviteExported2);
                                            tq6Var3.presentFragment(kc6Var2);
                                            return;
                                        default:
                                            final qq6 qq6Var6 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = fi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(fi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qq6 qq6Var32 = qq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232113, fi6.M0(2131751721, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qq6 qq6Var2 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = fi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(fi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qq6 qq6Var32 = qq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qq6 qq6Var3 = qq6Var;
                                            try {
                                                if (qq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qq6Var3.n.link));
                                                    m41.j(qq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qq6 qq6Var4 = qq6Var;
                                            tq6 tq6Var2 = qq6Var4.L;
                                            try {
                                                if (qq6Var4.n.link != null) {
                                                    Context context2 = qq6Var4.getContext();
                                                    String str3 = qq6Var4.n.link;
                                                    tq6Var2.showDialog(new pq6(qq6Var4, context2, str3, str3, tq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qq6 qq6Var5 = qq6Var;
                                            tq6 tq6Var3 = qq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qq6Var5.n;
                                            kc6 kc6Var2 = new kc6(1, tq6Var3.n);
                                            kc6Var2.T = tq6Var3.t0;
                                            kc6Var2.e0(tL_chatInviteExported2);
                                            tq6Var3.presentFragment(kc6Var2);
                                            return;
                                        default:
                                            final qq6 qq6Var6 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = fi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(fi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qq6 qq6Var32 = qq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232373, fi6.M0(2131745092, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qq6 qq6Var2 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = fi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(fi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qq6 qq6Var32 = qq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qq6 qq6Var3 = qq6Var;
                                            try {
                                                if (qq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qq6Var3.n.link));
                                                    m41.j(qq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qq6 qq6Var4 = qq6Var;
                                            tq6 tq6Var2 = qq6Var4.L;
                                            try {
                                                if (qq6Var4.n.link != null) {
                                                    Context context2 = qq6Var4.getContext();
                                                    String str3 = qq6Var4.n.link;
                                                    tq6Var2.showDialog(new pq6(qq6Var4, context2, str3, str3, tq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qq6 qq6Var5 = qq6Var;
                                            tq6 tq6Var3 = qq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qq6Var5.n;
                                            kc6 kc6Var2 = new kc6(1, tq6Var3.n);
                                            kc6Var2.T = tq6Var3.t0;
                                            kc6Var2.e0(tL_chatInviteExported2);
                                            tq6Var3.presentFragment(kc6Var2);
                                            return;
                                        default:
                                            final qq6 qq6Var6 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = fi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(fi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qq6 qq6Var32 = qq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232126, fi6.M0(2131751236, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qq6 qq6Var2 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = fi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(fi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qq6 qq6Var32 = qq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qq6 qq6Var3 = qq6Var;
                                            try {
                                                if (qq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qq6Var3.n.link));
                                                    m41.j(qq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qq6 qq6Var4 = qq6Var;
                                            tq6 tq6Var2 = qq6Var4.L;
                                            try {
                                                if (qq6Var4.n.link != null) {
                                                    Context context2 = qq6Var4.getContext();
                                                    String str3 = qq6Var4.n.link;
                                                    tq6Var2.showDialog(new pq6(qq6Var4, context2, str3, str3, tq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qq6 qq6Var5 = qq6Var;
                                            tq6 tq6Var3 = qq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qq6Var5.n;
                                            kc6 kc6Var2 = new kc6(1, tq6Var3.n);
                                            kc6Var2.T = tq6Var3.t0;
                                            kc6Var2.e0(tL_chatInviteExported2);
                                            tq6Var3.presentFragment(kc6Var2);
                                            return;
                                        default:
                                            final qq6 qq6Var6 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = fi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(fi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qq6 qq6Var32 = qq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (qq6Var.n.permanent || !tq6Var.q0) ? false : false);
                            I.m(2131232118, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qq6 qq6Var2 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = fi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(fi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qq6 qq6Var32 = qq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qq6 qq6Var3 = qq6Var;
                                            try {
                                                if (qq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qq6Var3.n.link));
                                                    m41.j(qq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qq6 qq6Var4 = qq6Var;
                                            tq6 tq6Var2 = qq6Var4.L;
                                            try {
                                                if (qq6Var4.n.link != null) {
                                                    Context context2 = qq6Var4.getContext();
                                                    String str3 = qq6Var4.n.link;
                                                    tq6Var2.showDialog(new pq6(qq6Var4, context2, str3, str3, tq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qq6 qq6Var5 = qq6Var;
                                            tq6 tq6Var3 = qq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qq6Var5.n;
                                            kc6 kc6Var2 = new kc6(1, tq6Var3.n);
                                            kc6Var2.T = tq6Var3.t0;
                                            kc6Var2.e0(tL_chatInviteExported2);
                                            tq6Var3.presentFragment(kc6Var2);
                                            return;
                                        default:
                                            final qq6 qq6Var6 = qq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = fi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(fi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qq6 qq6Var32 = qq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zs8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, fi6.M0(2131745662, null), tq6Var.q0, true);
                        }
                        I.Z(tq6Var.b.b1(qq6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((q07) obj).dismiss();
                return;
        }
    }
}
