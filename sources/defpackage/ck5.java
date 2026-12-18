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
public final class ck5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ck5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        mk8 mk8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ek5) obj).dismiss();
                return;
            case 1:
                rl5 rl5Var = (rl5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                rl5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 2:
                ((yl5) obj).f(false);
                return;
            case 3:
                bm5 bm5Var = (bm5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(bm5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    bm5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 4:
                nj5 nj5Var = (nj5) obj;
                nj5Var.y0(nj5Var.p1);
                nj5Var.dismiss();
                return;
            case 5:
                ck2 ck2Var = (ck2) obj;
                CheckBoxBase checkBoxBase = ck2Var.a;
                ck2Var.a(!checkBoxBase.q, true);
                ep7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 6:
                fn5 fn5Var = (fn5) obj;
                fn5Var.d(fn5Var);
                return;
            case 7:
                ((hn5) obj).b.i1(19);
                return;
            case 8:
                xn5 xn5Var = ((vn5) obj).M;
                xn5Var.b0 = null;
                xn5Var.d0.b();
                xn5Var.h.b();
                xn5Var.t0();
                xn5Var.E0();
                return;
            case 9:
                co5 co5Var = (co5) obj;
                fz5 fz5Var = co5Var.P;
                if (co5Var.x == null) {
                    z = false;
                }
                fz5Var.n(z, new ff5(co5Var, (byte) 11), new n1(co5Var, (byte) 24), 0);
                co5Var.T.I(0);
                co5Var.T.L(43);
                co5Var.f.d();
                return;
            case 10:
                ((po5) obj).d.p0(null);
                return;
            case 11:
                ((bp5) obj).dismiss();
                return;
            case 12:
                yp5 yp5Var = (yp5) obj;
                yp5Var.h0(!yp5Var.H, true);
                hp7 hp7Var = yp5Var.r;
                boolean z2 = yp5Var.H;
                ValueAnimator valueAnimator = hp7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = hp7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                hp7Var.f = ofFloat;
                ofFloat.addUpdateListener(new wf0(hp7Var, (byte) 8));
                hp7Var.f.addListener(new ro4((byte) 14, hp7Var, z2));
                hp7Var.f.setDuration(320L);
                hp7Var.f.setInterpolator(i83.h);
                hp7Var.f.start();
                return;
            case 13:
                ((j06) obj).dismiss();
                return;
            case 14:
                ((y36) obj).m0();
                return;
            case 15:
                ((d56) obj).performClick();
                return;
            case 16:
                v76 v76Var = (v76) obj;
                v76Var.x1 = ep7.s1(v76Var.a).j1(ug7.C1(v76Var.v1));
                v76Var.y1 = true;
                v76Var.dismiss();
                return;
            case 17:
                x76 x76Var = (x76) obj;
                x76Var.k1 = true;
                x76Var.dismiss();
                return;
            case 18:
                ((d86) obj).dismiss();
                return;
            case 19:
                ((rh5) obj).run();
                return;
            case 20:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.G0;
                launchActivity.J0 = null;
                launchActivity.t0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                return;
            case 21:
                ((mi6) obj).performClick();
                return;
            case 22:
                th6 th6Var = (th6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(th6Var.getParentActivity());
                String M0 = on6.M0(2131745629, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.X = M0;
                eeVar.V = on6.M0(2131745626, null);
                alertDialog$Builder.j(on6.M0(2131745627, null), new jh6(th6Var, (byte) 1));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                th6Var.showDialog(eeVar);
                return;
            case 23:
                ((mk8) obj).p(!mk8Var.j0, true);
                return;
            case 24:
                ((wo6) obj).J();
                return;
            case 25:
                final yr6 yr6Var = (yr6) obj;
                ut6 ut6Var = yr6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ut6Var.getParentActivity());
                String M02 = on6.M0(2131745674, "RestorePasswordNoEmailTitle");
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                eeVar2.X = on6.M0(2131745678, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(on6.M0(2131747437, null), new wd() {
                    @Override
                    public final void p(ee eeVar3, int i2) {
                        byte b2 = r2;
                        yr6 yr6Var2 = yr6Var;
                        switch (b2) {
                            case 0:
                                yr6Var2.H.S1(6, true, new Bundle(), true);
                                return;
                            default:
                                yr6Var2.H.X1(yr6Var2.r, yr6Var2.s, yr6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(on6.M0(2131745720, null), new wd() {
                    @Override
                    public final void p(ee eeVar3, int i2) {
                        byte b2 = r2;
                        yr6 yr6Var2 = yr6Var;
                        switch (b2) {
                            case 0:
                                yr6Var2.H.S1(6, true, new Bundle(), true);
                                return;
                            default:
                                yr6Var2.H.X1(yr6Var2.r, yr6Var2.s, yr6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = ut6Var.showDialog(eeVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 26:
                gs6 gs6Var = (gs6) obj;
                ut6 ut6Var2 = gs6Var.K;
                if (ut6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ut6Var2.getParentActivity());
                    String M03 = on6.M0(2131745702, "ResetMyAccountWarning");
                    ee eeVar3 = alertDialog$Builder3.a;
                    eeVar3.V = M03;
                    eeVar3.X = on6.M0(2131745700, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(on6.M0(2131745701, "ResetMyAccountWarningReset"), new qa5(gs6Var, (byte) 28));
                    alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), null);
                    ut6Var2.showDialog(eeVar3);
                    return;
                }
                return;
            case 27:
                is6 is6Var = (is6) obj;
                v18.e().a(new td0(is6Var, (byte) 2), 311);
                Context context = is6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = g31.h;
                mif.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                di4 a = baf.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new p34(is6Var, a, (byte) 28));
                return;
            case 28:
                ov6 ov6Var = (ov6) obj;
                ov6Var.P.c(ov6Var, true);
                return;
            default:
                final cw6 cw6Var = (cw6) obj;
                fw6 fw6Var = cw6Var.O;
                if (cw6Var.n != null) {
                    View view2 = fw6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        y56 I = y56.I((ViewGroup) view2, null, cw6Var);
                        if (cw6Var.n.revoked) {
                            I.b(2131232122, on6.M0(2131751557, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    cw6 cw6Var3 = cw6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var3.O.q0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            cw6Var3.O.l0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            return;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232117, on6.M0(2131751721, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            return;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232377, on6.M0(2131745056, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            return;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232130, on6.M0(2131751236, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            return;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (cw6Var.n.permanent || !fw6Var.t0) ? false : false);
                            I.m(2131232122, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final cw6 cw6Var2 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = cw6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(cw6Var2.O.getParentActivity());
                                            alertDialog$Builder4.a.V = on6.M0(2131751493, null);
                                            alertDialog$Builder4.a.X = on6.M0(2131751492, null);
                                            alertDialog$Builder4.j(on6.M0(2131751557, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    cw6 cw6Var32 = cw6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            cw6 cw6Var3 = cw6Var;
                                            try {
                                                if (cw6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cw6Var3.n.link));
                                                    d51.j(cw6Var3.O).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            cw6 cw6Var4 = cw6Var;
                                            fw6 fw6Var2 = cw6Var4.O;
                                            try {
                                                if (cw6Var4.n.link != null) {
                                                    Context context2 = cw6Var4.getContext();
                                                    String str3 = cw6Var4.n.link;
                                                    fw6Var2.showDialog(new bw6(cw6Var4, context2, str3, str3, fw6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                pj4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            cw6 cw6Var5 = cw6Var;
                                            fw6 fw6Var3 = cw6Var5.O;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = cw6Var5.n;
                                            th6 th6Var2 = new th6(1, fw6Var3.n);
                                            th6Var2.W = fw6Var3.w0;
                                            th6Var2.k0(tL_chatInviteExported2);
                                            fw6Var3.presentFragment(th6Var2);
                                            return;
                                        default:
                                            final cw6 cw6Var6 = cw6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = cw6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(cw6Var6.O.getParentActivity());
                                            alertDialog$Builder5.a.X = on6.M0(2131745629, null);
                                            alertDialog$Builder5.a.V = on6.M0(2131745626, null);
                                            alertDialog$Builder5.j(on6.M0(2131745627, null), new wd() {
                                                @Override
                                                public final void p(ee eeVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    cw6 cw6Var32 = cw6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            cw6Var32.O.q0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            cw6Var32.O.l0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            wz8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, on6.M0(2131745626, null), fw6Var.t0, true);
                        }
                        I.Z(fw6Var.b.b1(cw6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
