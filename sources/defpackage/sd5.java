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
public final class sd5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public sd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        l98 l98Var;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                vd5 vd5Var = (vd5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(vd5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    vd5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 1:
                fb5 fb5Var = (fb5) obj;
                fb5Var.z0(fb5Var.m1);
                fb5Var.dismiss();
                return;
            case 2:
                qh2 qh2Var = (qh2) obj;
                CheckBoxBase checkBoxBase = qh2Var.a;
                qh2Var.a(!checkBoxBase.q, true);
                fg7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 3:
                ze5 ze5Var = (ze5) obj;
                ze5Var.d(ze5Var);
                return;
            case 4:
                ((bf5) obj).b.a1(19);
                return;
            case 5:
                rf5 rf5Var = ((pf5) obj).J;
                rf5Var.Y = null;
                rf5Var.a0.b();
                rf5Var.h.b();
                rf5Var.m0();
                rf5Var.w0();
                return;
            case 6:
                ((kg5) obj).d.i0(null);
                return;
            case 7:
                ((wg5) obj).dismiss();
                return;
            case 8:
                th5 th5Var = (th5) obj;
                th5Var.a0(!th5Var.E, true);
                ig7 ig7Var = th5Var.r;
                boolean z2 = th5Var.E;
                ValueAnimator valueAnimator = ig7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = ig7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                ig7Var.f = ofFloat;
                ofFloat.addUpdateListener(new me0(ig7Var, (byte) 9));
                ig7Var.f.addListener(new eh4((byte) 15, ig7Var, z2));
                ig7Var.f.setDuration(320L);
                ig7Var.f.setInterpolator(q53.h);
                ig7Var.f.start();
                return;
            case 9:
                ((ds5) obj).dismiss();
                return;
            case 10:
                ((iv5) obj).f0();
                return;
            case 11:
                ((nw5) obj).performClick();
                return;
            case 12:
                dz5 dz5Var = (dz5) obj;
                dz5Var.u1 = fg7.s1(dz5Var.a).j1(z77.B1(dz5Var.s1));
                dz5Var.v1 = true;
                dz5Var.dismiss();
                return;
            case 13:
                fz5 fz5Var = (fz5) obj;
                fz5Var.h1 = true;
                fz5Var.dismiss();
                return;
            case 14:
                ((lz5) obj).dismiss();
                return;
            case 15:
                ((j95) obj).run();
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
                ((t96) obj).performClick();
                return;
            case 18:
                y86 y86Var = (y86) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y86Var.getParentActivity());
                String M0 = ue6.M0(2131745740, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ue6.M0(2131745737, null);
                alertDialog$Builder.j(ue6.M0(2131745738, null), new o86(y86Var, (byte) 1));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                y86Var.showDialog(hdVar);
                return;
            case 19:
                ((l98) obj).p(!l98Var.g0, true);
                return;
            case 20:
                ((bg6) obj).J();
                return;
            case 21:
                final cj6 cj6Var = (cj6) obj;
                xk6 xk6Var = cj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xk6Var.getParentActivity());
                String M02 = ue6.M0(2131745785, "RestorePasswordNoEmailTitle");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                hdVar2.U = ue6.M0(2131745789, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(ue6.M0(2131747545, null), new ed() {
                    @Override
                    public final void r(hd hdVar3, int i2) {
                        byte b2 = r2;
                        cj6 cj6Var2 = cj6Var;
                        switch (b2) {
                            case 0:
                                cj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                cj6Var2.E.O1(cj6Var2.r, cj6Var2.s, cj6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ue6.M0(2131745831, null), new ed() {
                    @Override
                    public final void r(hd hdVar3, int i2) {
                        byte b2 = r2;
                        cj6 cj6Var2 = cj6Var;
                        switch (b2) {
                            case 0:
                                cj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                cj6Var2.E.O1(cj6Var2.r, cj6Var2.s, cj6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = xk6Var.showDialog(hdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                kj6 kj6Var = (kj6) obj;
                xk6 xk6Var2 = kj6Var.H;
                if (xk6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(xk6Var2.getParentActivity());
                    String M03 = ue6.M0(2131745813, "ResetMyAccountWarning");
                    hd hdVar3 = alertDialog$Builder3.a;
                    hdVar3.S = M03;
                    hdVar3.U = ue6.M0(2131745811, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ue6.M0(2131745812, "ResetMyAccountWarningReset"), new t25(kj6Var, (byte) 28));
                    alertDialog$Builder3.g(ue6.M0(2131752562, "Cancel"), null);
                    xk6Var2.showDialog(hdVar3);
                    return;
                }
                return;
            case 23:
                mj6 mj6Var = (mj6) obj;
                or7.e().a(new jc0(mj6Var, (byte) 2), 309);
                Context context = mj6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = r11.h;
                x1f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                nc4 a = tte.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new c54(mj6Var, a, (byte) 25));
                return;
            case 24:
                rm6 rm6Var = (rm6) obj;
                rm6Var.M.a(rm6Var, true);
                return;
            case 25:
                final fn6 fn6Var = (fn6) obj;
                in6 in6Var = fn6Var.L;
                if (fn6Var.n != null) {
                    View view2 = in6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        hx5 I = hx5.I((ViewGroup) view2, null, fn6Var);
                        if (fn6Var.n.revoked) {
                            I.b(2131232116, ue6.M0(2131751555, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    fn6 fn6Var3 = fn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            fn6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            return;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232111, ue6.M0(2131751719, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            return;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232371, ue6.M0(2131745173, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            return;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232124, ue6.M0(2131751234, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            return;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (fn6Var.n.permanent || !in6Var.q0) ? false : false);
                            I.m(2131232116, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final fn6 fn6Var2 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = fn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(fn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ue6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ue6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    fn6 fn6Var32 = fn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            fn6 fn6Var3 = fn6Var;
                                            try {
                                                if (fn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fn6Var3.n.link));
                                                    p31.j(fn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            fn6 fn6Var4 = fn6Var;
                                            in6 in6Var2 = fn6Var4.L;
                                            try {
                                                if (fn6Var4.n.link != null) {
                                                    Context context2 = fn6Var4.getContext();
                                                    String str3 = fn6Var4.n.link;
                                                    in6Var2.showDialog(new en6(fn6Var4, context2, str3, str3, in6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                zd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            fn6 fn6Var5 = fn6Var;
                                            in6 in6Var3 = fn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = fn6Var5.n;
                                            y86 y86Var2 = new y86(1, in6Var3.n);
                                            y86Var2.T = in6Var3.t0;
                                            y86Var2.d0(tL_chatInviteExported2);
                                            in6Var3.presentFragment(y86Var2);
                                            return;
                                        default:
                                            final fn6 fn6Var6 = fn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = fn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(fn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ue6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = ue6.M0(2131745737, null);
                                            alertDialog$Builder5.j(ue6.M0(2131745738, null), new ed() {
                                                @Override
                                                public final void r(hd hdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    fn6 fn6Var32 = fn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            fn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            fn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            zo8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, ue6.M0(2131745737, null), in6Var.q0, true);
                        }
                        I.Z(in6Var.b.Z0(fn6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((sx6) obj).dismiss();
                return;
            case 27:
                d97 d97Var = (d97) obj;
                d97.b(d97Var.getContext(), d97Var.a, d97Var.n, false, d97Var.y, new f96(d97Var, (byte) 29), d97Var.c);
                return;
            case 28:
                ia7 ia7Var = (ia7) obj;
                long j = ia7Var.b;
                if (!ia7Var.n.w4()) {
                    if (ia7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) ia7Var.getParentLayout().getFragmentStack().get(ia7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof ov1) && ((ov1) eVar).e.id == j) {
                            ia7Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = rw6.k(j, "chat_id");
                    k.putInt("message_id", ia7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    ia7Var.presentFragment(new ov1(k));
                    return;
                }
                return;
            default:
                ((ka7) obj).dismiss();
                return;
        }
    }
}
