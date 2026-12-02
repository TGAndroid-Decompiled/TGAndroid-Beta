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
public final class ne5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ne5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        ba8 ba8Var;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                qe5 qe5Var = (qe5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(qe5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    qe5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 1:
                ac5 ac5Var = (ac5) obj;
                ac5Var.z0(ac5Var.m1);
                ac5Var.dismiss();
                return;
            case 2:
                di2 di2Var = (di2) obj;
                CheckBoxBase checkBoxBase = di2Var.a;
                di2Var.a(!checkBoxBase.q, true);
                zg7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 3:
                uf5 uf5Var = (uf5) obj;
                uf5Var.d(uf5Var);
                return;
            case 4:
                ((wf5) obj).b.a1(19);
                return;
            case 5:
                mg5 mg5Var = ((kg5) obj).J;
                mg5Var.Y = null;
                mg5Var.a0.b();
                mg5Var.h.b();
                mg5Var.m0();
                mg5Var.w0();
                return;
            case 6:
                ((fh5) obj).d.i0(null);
                return;
            case 7:
                ((rh5) obj).dismiss();
                return;
            case 8:
                oi5 oi5Var = (oi5) obj;
                oi5Var.a0(!oi5Var.E, true);
                ch7 ch7Var = oi5Var.r;
                boolean z2 = oi5Var.E;
                ValueAnimator valueAnimator = ch7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = ch7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                ch7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ze0(ch7Var, (byte) 9));
                ch7Var.f.addListener(new ai4((byte) 15, ch7Var, z2));
                ch7Var.f.setDuration(320L);
                ch7Var.f.setInterpolator(j63.h);
                ch7Var.f.start();
                return;
            case 9:
                ((ys5) obj).dismiss();
                return;
            case 10:
                ((dw5) obj).f0();
                return;
            case 11:
                ((ix5) obj).performClick();
                return;
            case 12:
                yz5 yz5Var = (yz5) obj;
                yz5Var.u1 = zg7.s1(yz5Var.a).j1(t87.B1(yz5Var.s1));
                yz5Var.v1 = true;
                yz5Var.dismiss();
                return;
            case 13:
                a06 a06Var = (a06) obj;
                a06Var.h1 = true;
                a06Var.dismiss();
                return;
            case 14:
                ((g06) obj).dismiss();
                return;
            case 15:
                ((ea5) obj).run();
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
                ((na6) obj).performClick();
                return;
            case 18:
                t96 t96Var = (t96) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(t96Var.getParentActivity());
                String M0 = pf6.M0(2131745740, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.U = M0;
                pdVar.S = pf6.M0(2131745737, null);
                alertDialog$Builder.j(pf6.M0(2131745738, null), new j96(t96Var, (byte) 1));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                t96Var.showDialog(pdVar);
                return;
            case 19:
                ((ba8) obj).p(!ba8Var.g0, true);
                return;
            case 20:
                ((wg6) obj).J();
                return;
            case 21:
                final xj6 xj6Var = (xj6) obj;
                sl6 sl6Var = xj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sl6Var.getParentActivity());
                String M02 = pf6.M0(2131745785, "RestorePasswordNoEmailTitle");
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                pdVar2.U = pf6.M0(2131745789, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(pf6.M0(2131747545, null), new md() {
                    @Override
                    public final void n(pd pdVar3, int i2) {
                        byte b2 = r2;
                        xj6 xj6Var2 = xj6Var;
                        switch (b2) {
                            case 0:
                                xj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                xj6Var2.E.O1(xj6Var2.r, xj6Var2.s, xj6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(pf6.M0(2131745831, null), new md() {
                    @Override
                    public final void n(pd pdVar3, int i2) {
                        byte b2 = r2;
                        xj6 xj6Var2 = xj6Var;
                        switch (b2) {
                            case 0:
                                xj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                xj6Var2.E.O1(xj6Var2.r, xj6Var2.s, xj6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = sl6Var.showDialog(pdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                fk6 fk6Var = (fk6) obj;
                sl6 sl6Var2 = fk6Var.H;
                if (sl6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(sl6Var2.getParentActivity());
                    String M03 = pf6.M0(2131745813, "ResetMyAccountWarning");
                    pd pdVar3 = alertDialog$Builder3.a;
                    pdVar3.S = M03;
                    pdVar3.U = pf6.M0(2131745811, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(pf6.M0(2131745812, "ResetMyAccountWarningReset"), new o35(fk6Var, (byte) 28));
                    alertDialog$Builder3.g(pf6.M0(2131752562, "Cancel"), null);
                    sl6Var2.showDialog(pdVar3);
                    return;
                }
                return;
            case 23:
                hk6 hk6Var = (hk6) obj;
                es7.e().a(new wc0(hk6Var, (byte) 2), 309);
                Context context = hk6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = d21.h;
                v2f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                jd4 a = sue.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new x54(hk6Var, a, (byte) 25));
                return;
            case 24:
                ln6 ln6Var = (ln6) obj;
                ln6Var.M.a(ln6Var, true);
                return;
            case 25:
                final zn6 zn6Var = (zn6) obj;
                co6 co6Var = zn6Var.L;
                if (zn6Var.n != null) {
                    View view2 = co6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        cy5 I = cy5.I((ViewGroup) view2, null, zn6Var);
                        if (zn6Var.n.revoked) {
                            I.b(2131232116, pf6.M0(2131751555, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zn6 zn6Var2 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = pf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = pf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(pf6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    zn6 zn6Var3 = zn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            zn6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zn6 zn6Var3 = zn6Var;
                                            try {
                                                if (zn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zn6Var3.n.link));
                                                    b41.j(zn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zn6 zn6Var4 = zn6Var;
                                            co6 co6Var2 = zn6Var4.L;
                                            try {
                                                if (zn6Var4.n.link != null) {
                                                    Context context2 = zn6Var4.getContext();
                                                    String str3 = zn6Var4.n.link;
                                                    co6Var2.showDialog(new yn6(zn6Var4, context2, str3, str3, co6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zn6 zn6Var5 = zn6Var;
                                            co6 co6Var3 = zn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zn6Var5.n;
                                            t96 t96Var2 = new t96(1, co6Var3.n);
                                            t96Var2.T = co6Var3.t0;
                                            t96Var2.d0(tL_chatInviteExported2);
                                            co6Var3.presentFragment(t96Var2);
                                            return;
                                        default:
                                            final zn6 zn6Var6 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = pf6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = pf6.M0(2131745737, null);
                                            alertDialog$Builder5.j(pf6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zn6 zn6Var32 = zn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232111, pf6.M0(2131751719, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zn6 zn6Var2 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = pf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = pf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(pf6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zn6 zn6Var32 = zn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zn6 zn6Var3 = zn6Var;
                                            try {
                                                if (zn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zn6Var3.n.link));
                                                    b41.j(zn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zn6 zn6Var4 = zn6Var;
                                            co6 co6Var2 = zn6Var4.L;
                                            try {
                                                if (zn6Var4.n.link != null) {
                                                    Context context2 = zn6Var4.getContext();
                                                    String str3 = zn6Var4.n.link;
                                                    co6Var2.showDialog(new yn6(zn6Var4, context2, str3, str3, co6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zn6 zn6Var5 = zn6Var;
                                            co6 co6Var3 = zn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zn6Var5.n;
                                            t96 t96Var2 = new t96(1, co6Var3.n);
                                            t96Var2.T = co6Var3.t0;
                                            t96Var2.d0(tL_chatInviteExported2);
                                            co6Var3.presentFragment(t96Var2);
                                            return;
                                        default:
                                            final zn6 zn6Var6 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = pf6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = pf6.M0(2131745737, null);
                                            alertDialog$Builder5.j(pf6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zn6 zn6Var32 = zn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232371, pf6.M0(2131745173, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zn6 zn6Var2 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = pf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = pf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(pf6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zn6 zn6Var32 = zn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zn6 zn6Var3 = zn6Var;
                                            try {
                                                if (zn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zn6Var3.n.link));
                                                    b41.j(zn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zn6 zn6Var4 = zn6Var;
                                            co6 co6Var2 = zn6Var4.L;
                                            try {
                                                if (zn6Var4.n.link != null) {
                                                    Context context2 = zn6Var4.getContext();
                                                    String str3 = zn6Var4.n.link;
                                                    co6Var2.showDialog(new yn6(zn6Var4, context2, str3, str3, co6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zn6 zn6Var5 = zn6Var;
                                            co6 co6Var3 = zn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zn6Var5.n;
                                            t96 t96Var2 = new t96(1, co6Var3.n);
                                            t96Var2.T = co6Var3.t0;
                                            t96Var2.d0(tL_chatInviteExported2);
                                            co6Var3.presentFragment(t96Var2);
                                            return;
                                        default:
                                            final zn6 zn6Var6 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = pf6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = pf6.M0(2131745737, null);
                                            alertDialog$Builder5.j(pf6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zn6 zn6Var32 = zn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232124, pf6.M0(2131751234, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zn6 zn6Var2 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = pf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = pf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(pf6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zn6 zn6Var32 = zn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zn6 zn6Var3 = zn6Var;
                                            try {
                                                if (zn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zn6Var3.n.link));
                                                    b41.j(zn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zn6 zn6Var4 = zn6Var;
                                            co6 co6Var2 = zn6Var4.L;
                                            try {
                                                if (zn6Var4.n.link != null) {
                                                    Context context2 = zn6Var4.getContext();
                                                    String str3 = zn6Var4.n.link;
                                                    co6Var2.showDialog(new yn6(zn6Var4, context2, str3, str3, co6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zn6 zn6Var5 = zn6Var;
                                            co6 co6Var3 = zn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zn6Var5.n;
                                            t96 t96Var2 = new t96(1, co6Var3.n);
                                            t96Var2.T = co6Var3.t0;
                                            t96Var2.d0(tL_chatInviteExported2);
                                            co6Var3.presentFragment(t96Var2);
                                            return;
                                        default:
                                            final zn6 zn6Var6 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = pf6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = pf6.M0(2131745737, null);
                                            alertDialog$Builder5.j(pf6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zn6 zn6Var32 = zn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (zn6Var.n.permanent || !co6Var.q0) ? false : false);
                            I.m(2131232116, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zn6 zn6Var2 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zn6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zn6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = pf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = pf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(pf6.M0(2131751555, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zn6 zn6Var32 = zn6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zn6 zn6Var3 = zn6Var;
                                            try {
                                                if (zn6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zn6Var3.n.link));
                                                    b41.j(zn6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zn6 zn6Var4 = zn6Var;
                                            co6 co6Var2 = zn6Var4.L;
                                            try {
                                                if (zn6Var4.n.link != null) {
                                                    Context context2 = zn6Var4.getContext();
                                                    String str3 = zn6Var4.n.link;
                                                    co6Var2.showDialog(new yn6(zn6Var4, context2, str3, str3, co6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zn6 zn6Var5 = zn6Var;
                                            co6 co6Var3 = zn6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zn6Var5.n;
                                            t96 t96Var2 = new t96(1, co6Var3.n);
                                            t96Var2.T = co6Var3.t0;
                                            t96Var2.d0(tL_chatInviteExported2);
                                            co6Var3.presentFragment(t96Var2);
                                            return;
                                        default:
                                            final zn6 zn6Var6 = zn6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zn6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zn6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = pf6.M0(2131745740, null);
                                            alertDialog$Builder5.a.S = pf6.M0(2131745737, null);
                                            alertDialog$Builder5.j(pf6.M0(2131745738, null), new md() {
                                                @Override
                                                public final void n(pd pdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zn6 zn6Var32 = zn6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zn6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zn6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, pf6.M0(2131745737, null), co6Var.q0, true);
                        }
                        I.Z(co6Var.b.Z0(zn6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((ly6) obj).dismiss();
                return;
            case 27:
                x97 x97Var = (x97) obj;
                x97.b(x97Var.getContext(), x97Var.a, x97Var.n, false, x97Var.y, new qc6(x97Var, (byte) 28), x97Var.c);
                return;
            case 28:
                cb7 cb7Var = (cb7) obj;
                long j = cb7Var.b;
                if (!cb7Var.n.w4()) {
                    if (cb7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) cb7Var.getParentLayout().getFragmentStack().get(cb7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof bw1) && ((bw1) eVar).e.id == j) {
                            cb7Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = ny6.k(j, "chat_id");
                    k.putInt("message_id", cb7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    cb7Var.presentFragment(new bw1(k));
                    return;
                }
                return;
            default:
                ((db7) obj).dismiss();
                return;
        }
    }
}
