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
public final class rg5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public rg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        td8 td8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                wg5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 1:
                ((dh5) obj).f(false);
                return;
            case 2:
                gh5 gh5Var = (gh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(gh5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    gh5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 3:
                se5 se5Var = (se5) obj;
                se5Var.z0(se5Var.m1);
                se5Var.dismiss();
                return;
            case 4:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                mj7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 5:
                ki5 ki5Var = (ki5) obj;
                ki5Var.d(ki5Var);
                return;
            case 6:
                ((mi5) obj).b.b1(19);
                return;
            case 7:
                cj5 cj5Var = ((aj5) obj).J;
                cj5Var.Y = null;
                cj5Var.a0.b();
                cj5Var.h.b();
                cj5Var.n0();
                cj5Var.x0();
                return;
            case 8:
                hj5 hj5Var = (hj5) obj;
                ju5 ju5Var = hj5Var.M;
                if (hj5Var.x == null) {
                    z = false;
                }
                ju5Var.n(z, new xb5(hj5Var, (byte) 10), new o1(hj5Var, (byte) 24), 0);
                hj5Var.Q.I(0);
                hj5Var.Q.L(43);
                hj5Var.f.d();
                return;
            case 9:
                ((vj5) obj).d.j0(null);
                return;
            case 10:
                ((hk5) obj).dismiss();
                return;
            case 11:
                el5 el5Var = (el5) obj;
                el5Var.b0(!el5Var.E, true);
                pj7 pj7Var = el5Var.r;
                boolean z2 = el5Var.E;
                ValueAnimator valueAnimator = pj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = pj7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                pj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(pj7Var, (byte) 9));
                pj7Var.f.addListener(new gj4((byte) 15, pj7Var, z2));
                pj7Var.f.setDuration(320L);
                pj7Var.f.setInterpolator(f73.h);
                pj7Var.f.start();
                return;
            case 12:
                ((ov5) obj).dismiss();
                return;
            case 13:
                ((ty5) obj).g0();
                return;
            case 14:
                ((yz5) obj).performClick();
                return;
            case 15:
                o26 o26Var = (o26) obj;
                o26Var.u1 = mj7.s1(o26Var.a).j1(bb7.C1(o26Var.s1));
                o26Var.v1 = true;
                o26Var.dismiss();
                return;
            case 16:
                q26 q26Var = (q26) obj;
                q26Var.h1 = true;
                q26Var.dismiss();
                return;
            case 17:
                ((w26) obj).dismiss();
                return;
            case 18:
                ((wc5) obj).run();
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
                ((gd6) obj).performClick();
                return;
            case 21:
                nc6 nc6Var = (nc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nc6Var.getParentActivity());
                String M0 = ii6.M0(2131745665, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = ii6.M0(2131745662, null);
                alertDialog$Builder.j(ii6.M0(2131745663, null), new dc6(nc6Var, (byte) 1));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                nc6Var.showDialog(deVar);
                return;
            case 22:
                ((td8) obj).p(!td8Var.g0, true);
                return;
            case 23:
                ((pj6) obj).J();
                return;
            case 24:
                final rm6 rm6Var = (rm6) obj;
                lo6 lo6Var = rm6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lo6Var.getParentActivity());
                String M02 = ii6.M0(2131745710, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = ii6.M0(2131745714, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(ii6.M0(2131747473, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        rm6 rm6Var2 = rm6Var;
                        switch (b2) {
                            case 0:
                                rm6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                rm6Var2.E.Q1(rm6Var2.r, rm6Var2.s, rm6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ii6.M0(2131745756, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        rm6 rm6Var2 = rm6Var;
                        switch (b2) {
                            case 0:
                                rm6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                rm6Var2.E.Q1(rm6Var2.r, rm6Var2.s, rm6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = lo6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 25:
                zm6 zm6Var = (zm6) obj;
                lo6 lo6Var2 = zm6Var.H;
                if (lo6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(lo6Var2.getParentActivity());
                    String M03 = ii6.M0(2131745738, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M03;
                    deVar3.U = ii6.M0(2131745736, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ii6.M0(2131745737, "ResetMyAccountWarningReset"), new a65(zm6Var, (byte) 28));
                    alertDialog$Builder3.g(ii6.M0(2131752564, "Cancel"), null);
                    lo6Var2.showDialog(deVar3);
                    return;
                }
                return;
            case 26:
                bn6 bn6Var = (bn6) obj;
                sv7.e().a(new id0(bn6Var, (byte) 2), 311);
                Context context = bn6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                l7f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                qe4 a = jze.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new v64(bn6Var, a, (byte) 26));
                return;
            case 27:
                fq6 fq6Var = (fq6) obj;
                fq6Var.M.d(fq6Var, true);
                return;
            case 28:
                final tq6 tq6Var = (tq6) obj;
                wq6 wq6Var = tq6Var.L;
                if (tq6Var.n != null) {
                    View view2 = wq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        t06 I = t06.I((ViewGroup) view2, null, tq6Var);
                        if (tq6Var.n.revoked) {
                            I.b(2131232118, ii6.M0(2131751557, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    tq6 tq6Var3 = tq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var3.L.k0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            tq6Var3.L.f0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            return;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232113, ii6.M0(2131751721, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            return;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232373, ii6.M0(2131745092, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            return;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232126, ii6.M0(2131751236, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            return;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (tq6Var.n.permanent || !wq6Var.q0) ? false : false);
                            I.m(2131232118, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final tq6 tq6Var2 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = tq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(tq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ii6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ii6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    tq6 tq6Var32 = tq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            tq6 tq6Var3 = tq6Var;
                                            try {
                                                if (tq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tq6Var3.n.link));
                                                    m41.j(tq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            tq6 tq6Var4 = tq6Var;
                                            wq6 wq6Var2 = tq6Var4.L;
                                            try {
                                                if (tq6Var4.n.link != null) {
                                                    Context context2 = tq6Var4.getContext();
                                                    String str3 = tq6Var4.n.link;
                                                    wq6Var2.showDialog(new sq6(tq6Var4, context2, str3, str3, wq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            tq6 tq6Var5 = tq6Var;
                                            wq6 wq6Var3 = tq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tq6Var5.n;
                                            nc6 nc6Var2 = new nc6(1, wq6Var3.n);
                                            nc6Var2.T = wq6Var3.t0;
                                            nc6Var2.e0(tL_chatInviteExported2);
                                            wq6Var3.presentFragment(nc6Var2);
                                            return;
                                        default:
                                            final tq6 tq6Var6 = tq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = tq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(tq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ii6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ii6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ii6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    tq6 tq6Var32 = tq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            tq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            tq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            dt8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, ii6.M0(2131745662, null), wq6Var.q0, true);
                        }
                        I.Z(wq6Var.b.b1(tq6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((u07) obj).dismiss();
                return;
        }
    }
}
