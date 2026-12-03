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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class me5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public me5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        aa8 aa8Var;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                pe5 pe5Var = (pe5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(pe5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    pe5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 1:
                zb5 zb5Var = (zb5) obj;
                zb5Var.z0(zb5Var.m1);
                zb5Var.dismiss();
                return;
            case 2:
                di2 di2Var = (di2) obj;
                CheckBoxBase checkBoxBase = di2Var.a;
                di2Var.a(!checkBoxBase.q, true);
                yg7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 3:
                tf5 tf5Var = (tf5) obj;
                tf5Var.d(tf5Var);
                return;
            case 4:
                ((vf5) obj).b.a1(19);
                return;
            case 5:
                lg5 lg5Var = ((jg5) obj).J;
                lg5Var.Y = null;
                lg5Var.a0.b();
                lg5Var.h.b();
                lg5Var.m0();
                lg5Var.w0();
                return;
            case 6:
                ((eh5) obj).d.i0(null);
                return;
            case 7:
                ((qh5) obj).dismiss();
                return;
            case 8:
                ni5 ni5Var = (ni5) obj;
                ni5Var.a0(!ni5Var.E, true);
                bh7 bh7Var = ni5Var.r;
                boolean z2 = ni5Var.E;
                ValueAnimator valueAnimator = bh7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = bh7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                bh7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ze0(bh7Var, (byte) 9));
                bh7Var.f.addListener(new zh4((byte) 15, bh7Var, z2));
                bh7Var.f.setDuration(320L);
                bh7Var.f.setInterpolator(j63.h);
                bh7Var.f.start();
                return;
            case 9:
                ((xs5) obj).dismiss();
                return;
            case 10:
                ((cw5) obj).f0();
                return;
            case 11:
                ((hx5) obj).performClick();
                return;
            case 12:
                xz5 xz5Var = (xz5) obj;
                xz5Var.u1 = yg7.s1(xz5Var.a).j1(s87.B1(xz5Var.s1));
                xz5Var.v1 = true;
                xz5Var.dismiss();
                return;
            case 13:
                zz5 zz5Var = (zz5) obj;
                zz5Var.h1 = true;
                zz5Var.dismiss();
                return;
            case 14:
                ((f06) obj).dismiss();
                return;
            case 15:
                ((da5) obj).run();
                return;
            case 16:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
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
            case 17:
                ((ma6) obj).performClick();
                return;
            case 18:
                s96 s96Var = (s96) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s96Var.getParentActivity());
                String M0 = of6.M0(2131745740, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.U = M0;
                pdVar.S = of6.M0(2131745737, null);
                alertDialog$Builder.j(of6.M0(2131745738, null), new i96(s96Var, (byte) 1));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                s96Var.showDialog(pdVar);
                return;
            case 19:
                ((aa8) obj).p(!aa8Var.g0, true);
                return;
            case 20:
                ((vg6) obj).J();
                return;
            case 21:
                final wj6 wj6Var = (wj6) obj;
                rl6 rl6Var = wj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl6Var.getParentActivity());
                String M02 = of6.M0(2131745785, "RestorePasswordNoEmailTitle");
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                pdVar2.U = of6.M0(2131745789, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(of6.M0(2131747545, null), new md() {
                    @Override
                    public final void n(pd pdVar3, int i2) {
                        byte b2 = r2;
                        wj6 wj6Var2 = wj6Var;
                        switch (b2) {
                            case 0:
                                wj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                wj6Var2.E.O1(wj6Var2.r, wj6Var2.s, wj6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(of6.M0(2131745831, null), new md() {
                    @Override
                    public final void n(pd pdVar3, int i2) {
                        byte b2 = r2;
                        wj6 wj6Var2 = wj6Var;
                        switch (b2) {
                            case 0:
                                wj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                wj6Var2.E.O1(wj6Var2.r, wj6Var2.s, wj6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = rl6Var.showDialog(pdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                ek6 ek6Var = (ek6) obj;
                rl6 rl6Var2 = ek6Var.H;
                if (rl6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rl6Var2.getParentActivity());
                    String M03 = of6.M0(2131745813, "ResetMyAccountWarning");
                    pd pdVar3 = alertDialog$Builder3.a;
                    pdVar3.S = M03;
                    pdVar3.U = of6.M0(2131745811, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(of6.M0(2131745812, "ResetMyAccountWarningReset"), new n35(ek6Var, (byte) 28));
                    alertDialog$Builder3.g(of6.M0(2131752562, "Cancel"), null);
                    rl6Var2.showDialog(pdVar3);
                    return;
                }
                return;
            case 23:
                gk6 gk6Var = (gk6) obj;
                ds7.e().a(new wc0(gk6Var, (byte) 2), 309);
                Context context = gk6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = d21.h;
                u2f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                id4 a = rue.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new x54(gk6Var, a, (byte) 25));
                return;
            case 24:
                kn6 kn6Var = (kn6) obj;
                kn6Var.M.a(kn6Var, true);
                return;
            case 25:
                final yn6 yn6Var = (yn6) obj;
                bo6 bo6Var = yn6Var.L;
                if (yn6Var.n != null) {
                    View view2 = bo6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        by5 I = by5.I((ViewGroup) view2, null, yn6Var);
                        if (yn6Var.n.revoked) {
                            I.b(2131232116, of6.M0(2131751555, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(yn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = of6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = of6.M0(2131751490, null);
                                            alertDialog$Builder4.j(of6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    yn6 yn6Var3 = yn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            yn6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    b41.j(yn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ue4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            bo6 bo6Var2 = yn6Var4.L;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context2 = yn6Var4.getContext();
                                                    String str3 = yn6Var4.n.link;
                                                    bo6Var2.showDialog(new xn6(yn6Var4, context2, str3, str3, bo6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ue4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            bo6 bo6Var3 = yn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yn6Var5.n;
                                            s96 s96Var2 = new s96(1, bo6Var3.n);
                                            s96Var2.T = bo6Var3.t0;
                                            s96Var2.d0(tL_chatInviteExported2);
                                            bo6Var3.presentFragment(s96Var2);
                                            return;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(yn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = of6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = of6.M0(2131745737, null);
                                            alertDialog$Builder5.j(of6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232111, of6.M0(2131751719, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(yn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = of6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = of6.M0(2131751490, null);
                                            alertDialog$Builder4.j(of6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    b41.j(yn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ue4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            bo6 bo6Var2 = yn6Var4.L;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context2 = yn6Var4.getContext();
                                                    String str3 = yn6Var4.n.link;
                                                    bo6Var2.showDialog(new xn6(yn6Var4, context2, str3, str3, bo6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ue4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            bo6 bo6Var3 = yn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yn6Var5.n;
                                            s96 s96Var2 = new s96(1, bo6Var3.n);
                                            s96Var2.T = bo6Var3.t0;
                                            s96Var2.d0(tL_chatInviteExported2);
                                            bo6Var3.presentFragment(s96Var2);
                                            return;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(yn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = of6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = of6.M0(2131745737, null);
                                            alertDialog$Builder5.j(of6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232371, of6.M0(2131745173, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(yn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = of6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = of6.M0(2131751490, null);
                                            alertDialog$Builder4.j(of6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    b41.j(yn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ue4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            bo6 bo6Var2 = yn6Var4.L;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context2 = yn6Var4.getContext();
                                                    String str3 = yn6Var4.n.link;
                                                    bo6Var2.showDialog(new xn6(yn6Var4, context2, str3, str3, bo6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ue4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            bo6 bo6Var3 = yn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yn6Var5.n;
                                            s96 s96Var2 = new s96(1, bo6Var3.n);
                                            s96Var2.T = bo6Var3.t0;
                                            s96Var2.d0(tL_chatInviteExported2);
                                            bo6Var3.presentFragment(s96Var2);
                                            return;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(yn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = of6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = of6.M0(2131745737, null);
                                            alertDialog$Builder5.j(of6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232124, of6.M0(2131751234, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(yn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = of6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = of6.M0(2131751490, null);
                                            alertDialog$Builder4.j(of6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    b41.j(yn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ue4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            bo6 bo6Var2 = yn6Var4.L;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context2 = yn6Var4.getContext();
                                                    String str3 = yn6Var4.n.link;
                                                    bo6Var2.showDialog(new xn6(yn6Var4, context2, str3, str3, bo6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ue4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            bo6 bo6Var3 = yn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yn6Var5.n;
                                            s96 s96Var2 = new s96(1, bo6Var3.n);
                                            s96Var2.T = bo6Var3.t0;
                                            s96Var2.d0(tL_chatInviteExported2);
                                            bo6Var3.presentFragment(s96Var2);
                                            return;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(yn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = of6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = of6.M0(2131745737, null);
                                            alertDialog$Builder5.j(of6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (yn6Var.n.permanent || !bo6Var.q0) ? false : false);
                            I.m(2131232116, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final yn6 yn6Var2 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = yn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(yn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = of6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = of6.M0(2131751490, null);
                                            alertDialog$Builder4.j(of6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    yn6 yn6Var32 = yn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            yn6 yn6Var3 = yn6Var;
                                            try {
                                                if (yn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yn6Var3.n.link));
                                                    b41.j(yn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ue4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            yn6 yn6Var4 = yn6Var;
                                            bo6 bo6Var2 = yn6Var4.L;
                                            try {
                                                if (yn6Var4.n.link != null) {
                                                    Context context2 = yn6Var4.getContext();
                                                    String str3 = yn6Var4.n.link;
                                                    bo6Var2.showDialog(new xn6(yn6Var4, context2, str3, str3, bo6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ue4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            yn6 yn6Var5 = yn6Var;
                                            bo6 bo6Var3 = yn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yn6Var5.n;
                                            s96 s96Var2 = new s96(1, bo6Var3.n);
                                            s96Var2.T = bo6Var3.t0;
                                            s96Var2.d0(tL_chatInviteExported2);
                                            bo6Var3.presentFragment(s96Var2);
                                            return;
                                        default:
                                            final yn6 yn6Var6 = yn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = yn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(yn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = of6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = of6.M0(2131745737, null);
                                            alertDialog$Builder5.j(of6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    yn6 yn6Var32 = yn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            yn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            yn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            np8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, of6.M0(2131745737, null), bo6Var.q0, true);
                        }
                        I.Z(bo6Var.b.Z0(yn6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((ky6) obj).dismiss();
                return;
            case 27:
                w97 w97Var = (w97) obj;
                w97.b(w97Var.getContext(), w97Var.a, w97Var.n, false, w97Var.y, new pc6(w97Var, (byte) 28), w97Var.c);
                return;
            case 28:
                bb7 bb7Var = (bb7) obj;
                long j = bb7Var.b;
                if (!bb7Var.n.w4()) {
                    if (bb7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) bb7Var.getParentLayout().getFragmentStack().get(bb7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof bw1) && ((bw1) eVar).e.id == j) {
                            bb7Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = my6.k(j, "chat_id");
                    k.putInt("message_id", bb7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    bb7Var.presentFragment(new bw1(k));
                    return;
                }
                return;
            default:
                ((cb7) obj).dismiss();
                return;
        }
    }
}
