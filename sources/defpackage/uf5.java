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
public final class uf5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public uf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        kf8 kf8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wf5) obj).dismiss();
                return;
            case 1:
                jh5 jh5Var = (jh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                jh5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 2:
                ((qh5) obj).f(false);
                return;
            case 3:
                th5 th5Var = (th5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(th5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    th5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 4:
                ff5 ff5Var = (ff5) obj;
                ff5Var.A0(ff5Var.m1);
                ff5Var.dismiss();
                return;
            case 5:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                pk7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 6:
                xi5 xi5Var = (xi5) obj;
                xi5Var.d(xi5Var);
                return;
            case 7:
                ((zi5) obj).b.b1(19);
                return;
            case 8:
                pj5 pj5Var = ((nj5) obj).J;
                pj5Var.Y = null;
                pj5Var.a0.b();
                pj5Var.h.b();
                pj5Var.m0();
                pj5Var.x0();
                return;
            case 9:
                uj5 uj5Var = (uj5) obj;
                vu5 vu5Var = uj5Var.M;
                if (uj5Var.x == null) {
                    z = false;
                }
                vu5Var.n(z, new ya5(uj5Var, (byte) 11), new o1(uj5Var, (byte) 24), 0);
                uj5Var.Q.I(0);
                uj5Var.Q.L(43);
                uj5Var.f.d();
                return;
            case 10:
                ((ik5) obj).d.i0(null);
                return;
            case 11:
                ((uk5) obj).dismiss();
                return;
            case 12:
                rl5 rl5Var = (rl5) obj;
                rl5Var.a0(!rl5Var.E, true);
                sk7 sk7Var = rl5Var.r;
                boolean z2 = rl5Var.E;
                ValueAnimator valueAnimator = sk7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = sk7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                sk7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(sk7Var, (byte) 8));
                sk7Var.f.addListener(new xk4((byte) 14, sk7Var, z2));
                sk7Var.f.setDuration(320L);
                sk7Var.f.setInterpolator(a73.h);
                sk7Var.f.start();
                return;
            case 13:
                ((aw5) obj).dismiss();
                return;
            case 14:
                ((gz5) obj).f0();
                return;
            case 15:
                ((l06) obj).performClick();
                return;
            case 16:
                b36 b36Var = (b36) obj;
                b36Var.u1 = pk7.u1(b36Var.a).l1(fc7.F1(b36Var.s1));
                b36Var.v1 = true;
                b36Var.dismiss();
                return;
            case 17:
                d36 d36Var = (d36) obj;
                d36Var.h1 = true;
                d36Var.dismiss();
                return;
            case 18:
                ((j36) obj).dismiss();
                return;
            case 19:
                ((ga5) obj).run();
                return;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.D0;
                launchActivity.G0 = null;
                launchActivity.u0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                return;
            case 21:
                ((ud6) obj).performClick();
                return;
            case 22:
                bd6 bd6Var = (bd6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bd6Var.getParentActivity());
                String M0 = wi6.M0(2131745615, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = wi6.M0(2131745612, null);
                alertDialog$Builder.j(wi6.M0(2131745613, null), new rc6(bd6Var, (byte) 1));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                bd6Var.showDialog(deVar);
                return;
            case 23:
                ((kf8) obj).p(!kf8Var.g0, true);
                return;
            case 24:
                ((dk6) obj).J();
                return;
            case 25:
                final gn6 gn6Var = (gn6) obj;
                cp6 cp6Var = gn6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cp6Var.getParentActivity());
                String M02 = wi6.M0(2131745660, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = wi6.M0(2131745664, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(wi6.M0(2131747424, null), new vd() {
                    @Override
                    public final void u(de deVar3, int i2) {
                        byte b2 = r2;
                        gn6 gn6Var2 = gn6Var;
                        switch (b2) {
                            case 0:
                                gn6Var2.E.T1(6, true, new Bundle(), true);
                                return;
                            default:
                                gn6Var2.E.Y1(gn6Var2.r, gn6Var2.s, gn6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(wi6.M0(2131745706, null), new vd() {
                    @Override
                    public final void u(de deVar3, int i2) {
                        byte b2 = r2;
                        gn6 gn6Var2 = gn6Var;
                        switch (b2) {
                            case 0:
                                gn6Var2.E.T1(6, true, new Bundle(), true);
                                return;
                            default:
                                gn6Var2.E.Y1(gn6Var2.r, gn6Var2.s, gn6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = cp6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 26:
                on6 on6Var = (on6) obj;
                cp6 cp6Var2 = on6Var.H;
                if (cp6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(cp6Var2.getParentActivity());
                    String M03 = wi6.M0(2131745688, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M03;
                    deVar3.U = wi6.M0(2131745686, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(wi6.M0(2131745687, "ResetMyAccountWarningReset"), new c45(on6Var, (byte) 29));
                    alertDialog$Builder3.g(wi6.M0(2131752564, "Cancel"), null);
                    cp6Var2.showDialog(deVar3);
                    return;
                }
                return;
            case 27:
                qn6 qn6Var = (qn6) obj;
                xw7.e().a(new id0(qn6Var, (byte) 2), 314);
                Context context = qn6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = l21.h;
                saf.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                ne4 a = m2f.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new t64(qn6Var, a, (byte) 26));
                return;
            case 28:
                xq6 xq6Var = (xq6) obj;
                xq6Var.M.c(xq6Var, true);
                return;
            default:
                final lr6 lr6Var = (lr6) obj;
                or6 or6Var = lr6Var.L;
                if (lr6Var.n != null) {
                    View view2 = or6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        g16 I = g16.I((ViewGroup) view2, null, lr6Var);
                        if (lr6Var.n.revoked) {
                            I.b(2131232122, wi6.M0(2131751554, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    lr6 lr6Var3 = lr6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            lr6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            return;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232117, wi6.M0(2131751718, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            return;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232377, wi6.M0(2131745042, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            return;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232130, wi6.M0(2131751233, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            return;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (lr6Var.n.permanent || !or6Var.q0) ? false : false);
                            I.m(2131232122, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final lr6 lr6Var2 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = lr6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(lr6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = wi6.M0(2131751490, null);
                                            alertDialog$Builder4.a.U = wi6.M0(2131751489, null);
                                            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    lr6 lr6Var32 = lr6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            lr6 lr6Var3 = lr6Var;
                                            try {
                                                if (lr6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lr6Var3.n.link));
                                                    j41.j(lr6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            lr6 lr6Var4 = lr6Var;
                                            or6 or6Var2 = lr6Var4.L;
                                            try {
                                                if (lr6Var4.n.link != null) {
                                                    Context context2 = lr6Var4.getContext();
                                                    String str3 = lr6Var4.n.link;
                                                    or6Var2.showDialog(new kr6(lr6Var4, context2, str3, str3, or6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            lr6 lr6Var5 = lr6Var;
                                            or6 or6Var3 = lr6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lr6Var5.n;
                                            bd6 bd6Var2 = new bd6(1, or6Var3.n);
                                            bd6Var2.T = or6Var3.t0;
                                            bd6Var2.d0(tL_chatInviteExported2);
                                            or6Var3.presentFragment(bd6Var2);
                                            return;
                                        default:
                                            final lr6 lr6Var6 = lr6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = lr6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(lr6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = wi6.M0(2131745615, null);
                                            alertDialog$Builder5.a.S = wi6.M0(2131745612, null);
                                            alertDialog$Builder5.j(wi6.M0(2131745613, null), new vd() {
                                                @Override
                                                public final void u(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    lr6 lr6Var32 = lr6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            lr6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            lr6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            vu8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, wi6.M0(2131745612, null), or6Var.q0, true);
                        }
                        I.Z(or6Var.b.c1(lr6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
