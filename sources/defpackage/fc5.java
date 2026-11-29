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
public final class fc5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public fc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        k78 k78Var;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mc5) obj).f(false);
                return;
            case 1:
                pc5 pc5Var = (pc5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(pc5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    pc5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 2:
                z95 z95Var = (z95) obj;
                z95Var.F0(z95Var.q1);
                z95Var.dismiss();
                return;
            case 3:
                vh2 vh2Var = (vh2) obj;
                CheckBoxBase checkBoxBase = vh2Var.a;
                vh2Var.a(!checkBoxBase.q, true);
                ye7.f1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 4:
                td5 td5Var = (td5) obj;
                td5Var.d(td5Var);
                return;
            case 5:
                ((vd5) obj).b.a1(19);
                return;
            case 6:
                le5 le5Var = ((je5) obj).J;
                le5Var.Y = null;
                le5Var.a0.b();
                le5Var.h.b();
                le5Var.m0();
                le5Var.w0();
                return;
            case 7:
                ((ef5) obj).d.i0(null);
                return;
            case 8:
                ((qf5) obj).dismiss();
                return;
            case 9:
                ng5 ng5Var = (ng5) obj;
                ng5Var.a0(!ng5Var.E, true);
                bf7 bf7Var = ng5Var.r;
                boolean z2 = ng5Var.E;
                ValueAnimator valueAnimator = bf7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = bf7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                bf7Var.f = ofFloat;
                ofFloat.addUpdateListener(new cf0(bf7Var, (byte) 9));
                bf7Var.f.addListener(new kg4((byte) 15, bf7Var, z2));
                bf7Var.f.setDuration(320L);
                bf7Var.f.setInterpolator(r53.h);
                bf7Var.f.start();
                return;
            case 10:
                ((zq5) obj).dismiss();
                return;
            case 11:
                ((cu5) obj).f0();
                return;
            case 12:
                ((hv5) obj).performClick();
                return;
            case 13:
                xx5 xx5Var = (xx5) obj;
                xx5Var.y1 = ye7.t1(xx5Var.a).k1(s67.B1(xx5Var.w1));
                xx5Var.z1 = true;
                xx5Var.dismiss();
                return;
            case 14:
                zx5 zx5Var = (zx5) obj;
                zx5Var.l1 = true;
                zx5Var.dismiss();
                return;
            case 15:
                ((fy5) obj).dismiss();
                return;
            case 16:
                ((d85) obj).run();
                return;
            case 17:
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
            case 18:
                ((n86) obj).performClick();
                return;
            case 19:
                t76 t76Var = (t76) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(t76Var.getParentActivity());
                String M0 = nd6.M0(2131745721, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.U = M0;
                ieVar.S = nd6.M0(2131745718, null);
                alertDialog$Builder.j(nd6.M0(2131745719, null), new j76(t76Var, (byte) 1));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                t76Var.showDialog(ieVar);
                return;
            case 20:
                ((k78) obj).p(!k78Var.g0, true);
                return;
            case 21:
                ((ue6) obj).J();
                return;
            case 22:
                final wh6 wh6Var = (wh6) obj;
                rj6 rj6Var = wh6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rj6Var.getParentActivity());
                String M02 = nd6.M0(2131745766, "RestorePasswordNoEmailTitle");
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M02;
                ieVar2.U = nd6.M0(2131745770, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(nd6.M0(2131747526, null), new fe() {
                    @Override
                    public final void v(ie ieVar3, int i2) {
                        byte b2 = r2;
                        wh6 wh6Var2 = wh6Var;
                        switch (b2) {
                            case 0:
                                wh6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                wh6Var2.E.O1(wh6Var2.r, wh6Var2.s, wh6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(nd6.M0(2131745812, null), new fe() {
                    @Override
                    public final void v(ie ieVar3, int i2) {
                        byte b2 = r2;
                        wh6 wh6Var2 = wh6Var;
                        switch (b2) {
                            case 0:
                                wh6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                wh6Var2.E.O1(wh6Var2.r, wh6Var2.s, wh6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = rj6Var.showDialog(ieVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 23:
                ei6 ei6Var = (ei6) obj;
                rj6 rj6Var2 = ei6Var.H;
                if (rj6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rj6Var2.getParentActivity());
                    String M03 = nd6.M0(2131745794, "ResetMyAccountWarning");
                    ie ieVar3 = alertDialog$Builder3.a;
                    ieVar3.S = M03;
                    ieVar3.U = nd6.M0(2131745792, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(nd6.M0(2131745793, "ResetMyAccountWarningReset"), new lh6(ei6Var, (byte) 1));
                    alertDialog$Builder3.g(nd6.M0(2131752538, "Cancel"), null);
                    rj6Var2.showDialog(ieVar3);
                    return;
                }
                return;
            case 24:
                gi6 gi6Var = (gi6) obj;
                op7.e().a(new zc0(gi6Var, (byte) 2), 309);
                Context context = gi6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = f21.h;
                hze.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                tb4 a = cre.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new z44(gi6Var, a, (byte) 25));
                return;
            case 25:
                ll6 ll6Var = (ll6) obj;
                ll6Var.M.a(ll6Var, true);
                return;
            case 26:
                final zl6 zl6Var = (zl6) obj;
                cm6 cm6Var = zl6Var.L;
                if (zl6Var.n != null) {
                    View view2 = cm6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        bw5 G = bw5.G((ViewGroup) view2, null, zl6Var);
                        if (zl6Var.n.revoked) {
                            G.b(2131232114, nd6.M0(2131751531, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    zl6 zl6Var3 = zl6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            zl6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            return;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            G.b(2131232109, nd6.M0(2131751695, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            return;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            G.b(2131232369, nd6.M0(2131745154, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            return;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            G.k(2131232122, nd6.M0(2131751210, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            return;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (zl6Var.n.permanent || !cm6Var.q0) ? false : false);
                            G.l(2131232114, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final zl6 zl6Var2 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = zl6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(zl6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = nd6.M0(2131751467, null);
                                            alertDialog$Builder4.a.U = nd6.M0(2131751466, null);
                                            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    zl6 zl6Var32 = zl6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            zl6 zl6Var3 = zl6Var;
                                            try {
                                                if (zl6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zl6Var3.n.link));
                                                    d41.j(zl6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            zl6 zl6Var4 = zl6Var;
                                            cm6 cm6Var2 = zl6Var4.L;
                                            try {
                                                if (zl6Var4.n.link != null) {
                                                    Context context2 = zl6Var4.getContext();
                                                    String str3 = zl6Var4.n.link;
                                                    cm6Var2.showDialog(new yl6(zl6Var4, context2, str3, str3, cm6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            zl6 zl6Var5 = zl6Var;
                                            cm6 cm6Var3 = zl6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zl6Var5.n;
                                            t76 t76Var2 = new t76(1, cm6Var3.n);
                                            t76Var2.T = cm6Var3.t0;
                                            t76Var2.d0(tL_chatInviteExported2);
                                            cm6Var3.presentFragment(t76Var2);
                                            return;
                                        default:
                                            final zl6 zl6Var6 = zl6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = zl6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(zl6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = nd6.M0(2131745721, null);
                                            alertDialog$Builder5.a.S = nd6.M0(2131745718, null);
                                            alertDialog$Builder5.j(nd6.M0(2131745719, null), new fe() {
                                                @Override
                                                public final void v(ie ieVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    zl6 zl6Var32 = zl6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            zl6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            zl6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            um8.y(null, 2131752538, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, nd6.M0(2131745718, null), cm6Var.q0, true);
                        }
                        G.X(cm6Var.b.X0(zl6Var, false));
                        G.a0();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((mw6) obj).dismiss();
                return;
            case 28:
                v77 v77Var = (v77) obj;
                v77.b(v77Var.getContext(), v77Var.a, v77Var.n, false, v77Var.y, new z76(v77Var, (byte) 29), v77Var.c);
                return;
            default:
                a97 a97Var = (a97) obj;
                long j = a97Var.b;
                if (!a97Var.n.w4()) {
                    if (a97Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) a97Var.getParentLayout().getFragmentStack().get(a97Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof zv1) && ((zv1) eVar).e.id == j) {
                            a97Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = ow6.k(j, "chat_id");
                    k.putInt("message_id", a97Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    a97Var.presentFragment(new zv1(k));
                    return;
                }
                return;
        }
    }
}
