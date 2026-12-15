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
public final class tg5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public tg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        vd8 vd8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                yg5 yg5Var = (yg5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                yg5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 1:
                ((fh5) obj).f(false);
                return;
            case 2:
                ih5 ih5Var = (ih5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ih5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ih5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 3:
                ue5 ue5Var = (ue5) obj;
                ue5Var.z0(ue5Var.m1);
                ue5Var.dismiss();
                return;
            case 4:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                oj7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 5:
                mi5 mi5Var = (mi5) obj;
                mi5Var.d(mi5Var);
                return;
            case 6:
                ((oi5) obj).b.b1(19);
                return;
            case 7:
                ej5 ej5Var = ((cj5) obj).J;
                ej5Var.Y = null;
                ej5Var.a0.b();
                ej5Var.h.b();
                ej5Var.n0();
                ej5Var.x0();
                return;
            case 8:
                jj5 jj5Var = (jj5) obj;
                lu5 lu5Var = jj5Var.M;
                if (jj5Var.x == null) {
                    z = false;
                }
                lu5Var.n(z, new ra5(jj5Var, (byte) 11), new o1(jj5Var, (byte) 24), 0);
                jj5Var.Q.I(0);
                jj5Var.Q.L(43);
                jj5Var.f.d();
                return;
            case 9:
                ((xj5) obj).d.j0(null);
                return;
            case 10:
                ((jk5) obj).dismiss();
                return;
            case 11:
                gl5 gl5Var = (gl5) obj;
                gl5Var.b0(!gl5Var.E, true);
                rj7 rj7Var = gl5Var.r;
                boolean z2 = gl5Var.E;
                ValueAnimator valueAnimator = rj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = rj7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                rj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(rj7Var, (byte) 9));
                rj7Var.f.addListener(new gj4((byte) 15, rj7Var, z2));
                rj7Var.f.setDuration(320L);
                rj7Var.f.setInterpolator(f73.h);
                rj7Var.f.start();
                return;
            case 12:
                ((qv5) obj).dismiss();
                return;
            case 13:
                ((vy5) obj).g0();
                return;
            case 14:
                ((a06) obj).performClick();
                return;
            case 15:
                q26 q26Var = (q26) obj;
                q26Var.u1 = oj7.s1(q26Var.a).j1(db7.C1(q26Var.s1));
                q26Var.v1 = true;
                q26Var.dismiss();
                return;
            case 16:
                s26 s26Var = (s26) obj;
                s26Var.h1 = true;
                s26Var.dismiss();
                return;
            case 17:
                ((y26) obj).dismiss();
                return;
            case 18:
                ((yc5) obj).run();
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
                ((id6) obj).performClick();
                return;
            case 21:
                pc6 pc6Var = (pc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pc6Var.getParentActivity());
                String M0 = ki6.M0(2131745665, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = ki6.M0(2131745662, null);
                alertDialog$Builder.j(ki6.M0(2131745663, null), new fc6(pc6Var, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                pc6Var.showDialog(deVar);
                return;
            case 22:
                ((vd8) obj).p(!vd8Var.g0, true);
                return;
            case 23:
                ((rj6) obj).J();
                return;
            case 24:
                final tm6 tm6Var = (tm6) obj;
                no6 no6Var = tm6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(no6Var.getParentActivity());
                String M02 = ki6.M0(2131745710, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = ki6.M0(2131745714, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(ki6.M0(2131747473, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        tm6 tm6Var2 = tm6Var;
                        switch (b2) {
                            case 0:
                                tm6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                tm6Var2.E.Q1(tm6Var2.r, tm6Var2.s, tm6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ki6.M0(2131745756, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        tm6 tm6Var2 = tm6Var;
                        switch (b2) {
                            case 0:
                                tm6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                tm6Var2.E.Q1(tm6Var2.r, tm6Var2.s, tm6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = no6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 25:
                bn6 bn6Var = (bn6) obj;
                no6 no6Var2 = bn6Var.H;
                if (no6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(no6Var2.getParentActivity());
                    String M03 = ki6.M0(2131745738, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M03;
                    deVar3.U = ki6.M0(2131745736, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ki6.M0(2131745737, "ResetMyAccountWarningReset"), new c65(bn6Var, (byte) 28));
                    alertDialog$Builder3.g(ki6.M0(2131752564, "Cancel"), null);
                    no6Var2.showDialog(deVar3);
                    return;
                }
                return;
            case 26:
                dn6 dn6Var = (dn6) obj;
                uv7.e().a(new id0(dn6Var, (byte) 2), 311);
                Context context = dn6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                n7f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                qe4 a = lze.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new v64(dn6Var, a, (byte) 26));
                return;
            case 27:
                hq6 hq6Var = (hq6) obj;
                hq6Var.M.d(hq6Var, true);
                return;
            case 28:
                final vq6 vq6Var = (vq6) obj;
                yq6 yq6Var = vq6Var.L;
                if (vq6Var.n != null) {
                    View view2 = yq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        v06 I = v06.I((ViewGroup) view2, null, vq6Var);
                        if (vq6Var.n.revoked) {
                            I.b(2131232118, ki6.M0(2131751557, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final vq6 vq6Var2 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = vq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(vq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ki6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ki6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ki6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    vq6 vq6Var3 = vq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var3.L.k0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            vq6Var3.L.f0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            vq6 vq6Var3 = vq6Var;
                                            try {
                                                if (vq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", vq6Var3.n.link));
                                                    m41.j(vq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            vq6 vq6Var4 = vq6Var;
                                            yq6 yq6Var2 = vq6Var4.L;
                                            try {
                                                if (vq6Var4.n.link != null) {
                                                    Context context2 = vq6Var4.getContext();
                                                    String str3 = vq6Var4.n.link;
                                                    yq6Var2.showDialog(new uq6(vq6Var4, context2, str3, str3, yq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            vq6 vq6Var5 = vq6Var;
                                            yq6 yq6Var3 = vq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = vq6Var5.n;
                                            pc6 pc6Var2 = new pc6(1, yq6Var3.n);
                                            pc6Var2.T = yq6Var3.t0;
                                            pc6Var2.e0(tL_chatInviteExported2);
                                            yq6Var3.presentFragment(pc6Var2);
                                            return;
                                        default:
                                            final vq6 vq6Var6 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = vq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(vq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ki6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ki6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ki6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    vq6 vq6Var32 = vq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232113, ki6.M0(2131751721, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final vq6 vq6Var2 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = vq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(vq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ki6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ki6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ki6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    vq6 vq6Var32 = vq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            vq6 vq6Var3 = vq6Var;
                                            try {
                                                if (vq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", vq6Var3.n.link));
                                                    m41.j(vq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            vq6 vq6Var4 = vq6Var;
                                            yq6 yq6Var2 = vq6Var4.L;
                                            try {
                                                if (vq6Var4.n.link != null) {
                                                    Context context2 = vq6Var4.getContext();
                                                    String str3 = vq6Var4.n.link;
                                                    yq6Var2.showDialog(new uq6(vq6Var4, context2, str3, str3, yq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            vq6 vq6Var5 = vq6Var;
                                            yq6 yq6Var3 = vq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = vq6Var5.n;
                                            pc6 pc6Var2 = new pc6(1, yq6Var3.n);
                                            pc6Var2.T = yq6Var3.t0;
                                            pc6Var2.e0(tL_chatInviteExported2);
                                            yq6Var3.presentFragment(pc6Var2);
                                            return;
                                        default:
                                            final vq6 vq6Var6 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = vq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(vq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ki6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ki6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ki6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    vq6 vq6Var32 = vq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232373, ki6.M0(2131745092, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final vq6 vq6Var2 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = vq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(vq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ki6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ki6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ki6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    vq6 vq6Var32 = vq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            vq6 vq6Var3 = vq6Var;
                                            try {
                                                if (vq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", vq6Var3.n.link));
                                                    m41.j(vq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            vq6 vq6Var4 = vq6Var;
                                            yq6 yq6Var2 = vq6Var4.L;
                                            try {
                                                if (vq6Var4.n.link != null) {
                                                    Context context2 = vq6Var4.getContext();
                                                    String str3 = vq6Var4.n.link;
                                                    yq6Var2.showDialog(new uq6(vq6Var4, context2, str3, str3, yq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            vq6 vq6Var5 = vq6Var;
                                            yq6 yq6Var3 = vq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = vq6Var5.n;
                                            pc6 pc6Var2 = new pc6(1, yq6Var3.n);
                                            pc6Var2.T = yq6Var3.t0;
                                            pc6Var2.e0(tL_chatInviteExported2);
                                            yq6Var3.presentFragment(pc6Var2);
                                            return;
                                        default:
                                            final vq6 vq6Var6 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = vq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(vq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ki6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ki6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ki6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    vq6 vq6Var32 = vq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232126, ki6.M0(2131751236, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final vq6 vq6Var2 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = vq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(vq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ki6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ki6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ki6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    vq6 vq6Var32 = vq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            vq6 vq6Var3 = vq6Var;
                                            try {
                                                if (vq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", vq6Var3.n.link));
                                                    m41.j(vq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            vq6 vq6Var4 = vq6Var;
                                            yq6 yq6Var2 = vq6Var4.L;
                                            try {
                                                if (vq6Var4.n.link != null) {
                                                    Context context2 = vq6Var4.getContext();
                                                    String str3 = vq6Var4.n.link;
                                                    yq6Var2.showDialog(new uq6(vq6Var4, context2, str3, str3, yq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            vq6 vq6Var5 = vq6Var;
                                            yq6 yq6Var3 = vq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = vq6Var5.n;
                                            pc6 pc6Var2 = new pc6(1, yq6Var3.n);
                                            pc6Var2.T = yq6Var3.t0;
                                            pc6Var2.e0(tL_chatInviteExported2);
                                            yq6Var3.presentFragment(pc6Var2);
                                            return;
                                        default:
                                            final vq6 vq6Var6 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = vq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(vq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ki6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ki6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ki6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    vq6 vq6Var32 = vq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (vq6Var.n.permanent || !yq6Var.q0) ? false : false);
                            I.m(2131232118, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final vq6 vq6Var2 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = vq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(vq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ki6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = ki6.M0(2131751492, null);
                                            alertDialog$Builder4.j(ki6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    vq6 vq6Var32 = vq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            vq6 vq6Var3 = vq6Var;
                                            try {
                                                if (vq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", vq6Var3.n.link));
                                                    m41.j(vq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            vq6 vq6Var4 = vq6Var;
                                            yq6 yq6Var2 = vq6Var4.L;
                                            try {
                                                if (vq6Var4.n.link != null) {
                                                    Context context2 = vq6Var4.getContext();
                                                    String str3 = vq6Var4.n.link;
                                                    yq6Var2.showDialog(new uq6(vq6Var4, context2, str3, str3, yq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                cg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            vq6 vq6Var5 = vq6Var;
                                            yq6 yq6Var3 = vq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = vq6Var5.n;
                                            pc6 pc6Var2 = new pc6(1, yq6Var3.n);
                                            pc6Var2.T = yq6Var3.t0;
                                            pc6Var2.e0(tL_chatInviteExported2);
                                            yq6Var3.presentFragment(pc6Var2);
                                            return;
                                        default:
                                            final vq6 vq6Var6 = vq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = vq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(vq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ki6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = ki6.M0(2131745662, null);
                                            alertDialog$Builder5.j(ki6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    vq6 vq6Var32 = vq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            vq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            vq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ft8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, ki6.M0(2131745662, null), yq6Var.q0, true);
                        }
                        I.Z(yq6Var.b.b1(vq6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((w07) obj).dismiss();
                return;
        }
    }
}
