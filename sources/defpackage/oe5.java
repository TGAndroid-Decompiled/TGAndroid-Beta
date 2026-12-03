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
public final class oe5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public oe5(Object obj, byte b) {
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
                re5 re5Var = (re5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(re5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    re5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 1:
                bc5 bc5Var = (bc5) obj;
                bc5Var.z0(bc5Var.m1);
                bc5Var.dismiss();
                return;
            case 2:
                ei2 ei2Var = (ei2) obj;
                CheckBoxBase checkBoxBase = ei2Var.a;
                ei2Var.a(!checkBoxBase.q, true);
                ah7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 3:
                vf5 vf5Var = (vf5) obj;
                vf5Var.d(vf5Var);
                return;
            case 4:
                ((xf5) obj).b.a1(19);
                return;
            case 5:
                ng5 ng5Var = ((lg5) obj).J;
                ng5Var.Y = null;
                ng5Var.a0.b();
                ng5Var.h.b();
                ng5Var.m0();
                ng5Var.w0();
                return;
            case 6:
                ((gh5) obj).d.i0(null);
                return;
            case 7:
                ((sh5) obj).dismiss();
                return;
            case 8:
                pi5 pi5Var = (pi5) obj;
                pi5Var.a0(!pi5Var.E, true);
                dh7 dh7Var = pi5Var.r;
                boolean z2 = pi5Var.E;
                ValueAnimator valueAnimator = dh7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = dh7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                dh7Var.f = ofFloat;
                ofFloat.addUpdateListener(new af0(dh7Var, (byte) 9));
                dh7Var.f.addListener(new ai4((byte) 15, dh7Var, z2));
                dh7Var.f.setDuration(320L);
                dh7Var.f.setInterpolator(k63.h);
                dh7Var.f.start();
                return;
            case 9:
                ((zs5) obj).dismiss();
                return;
            case 10:
                ((ew5) obj).f0();
                return;
            case 11:
                ((jx5) obj).performClick();
                return;
            case 12:
                zz5 zz5Var = (zz5) obj;
                zz5Var.u1 = ah7.s1(zz5Var.a).j1(u87.C1(zz5Var.s1));
                zz5Var.v1 = true;
                zz5Var.dismiss();
                return;
            case 13:
                b06 b06Var = (b06) obj;
                b06Var.h1 = true;
                b06Var.dismiss();
                return;
            case 14:
                ((h06) obj).dismiss();
                return;
            case 15:
                ((fa5) obj).run();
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
                ((oa6) obj).performClick();
                return;
            case 18:
                u96 u96Var = (u96) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u96Var.getParentActivity());
                String M0 = qf6.M0(2131745738, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.U = M0;
                qdVar.S = qf6.M0(2131745735, null);
                alertDialog$Builder.j(qf6.M0(2131745736, null), new k96(u96Var, (byte) 1));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                u96Var.showDialog(qdVar);
                return;
            case 19:
                ((ba8) obj).p(!ba8Var.g0, true);
                return;
            case 20:
                ((xg6) obj).J();
                return;
            case 21:
                final yj6 yj6Var = (yj6) obj;
                tl6 tl6Var = yj6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tl6Var.getParentActivity());
                String M02 = qf6.M0(2131745783, "RestorePasswordNoEmailTitle");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                qdVar2.U = qf6.M0(2131745787, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(qf6.M0(2131747545, null), new nd() {
                    @Override
                    public final void n(qd qdVar3, int i2) {
                        byte b2 = r2;
                        yj6 yj6Var2 = yj6Var;
                        switch (b2) {
                            case 0:
                                yj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                yj6Var2.E.O1(yj6Var2.r, yj6Var2.s, yj6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(qf6.M0(2131745829, null), new nd() {
                    @Override
                    public final void n(qd qdVar3, int i2) {
                        byte b2 = r2;
                        yj6 yj6Var2 = yj6Var;
                        switch (b2) {
                            case 0:
                                yj6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                yj6Var2.E.O1(yj6Var2.r, yj6Var2.s, yj6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = tl6Var.showDialog(qdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                gk6 gk6Var = (gk6) obj;
                tl6 tl6Var2 = gk6Var.H;
                if (tl6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(tl6Var2.getParentActivity());
                    String M03 = qf6.M0(2131745811, "ResetMyAccountWarning");
                    qd qdVar3 = alertDialog$Builder3.a;
                    qdVar3.S = M03;
                    qdVar3.U = qf6.M0(2131745809, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(qf6.M0(2131745810, "ResetMyAccountWarningReset"), new p35(gk6Var, (byte) 28));
                    alertDialog$Builder3.g(qf6.M0(2131752562, "Cancel"), null);
                    tl6Var2.showDialog(qdVar3);
                    return;
                }
                return;
            case 23:
                ik6 ik6Var = (ik6) obj;
                es7.e().a(new xc0(ik6Var, (byte) 2), 309);
                Context context = ik6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = e21.h;
                u2f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                jd4 a = rue.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new y54(ik6Var, a, (byte) 25));
                return;
            case 24:
                mn6 mn6Var = (mn6) obj;
                mn6Var.M.a(mn6Var, true);
                return;
            case 25:
                final ao6 ao6Var = (ao6) obj;
                do6 do6Var = ao6Var.L;
                if (ao6Var.n != null) {
                    View view2 = do6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        dy5 I = dy5.I((ViewGroup) view2, null, ao6Var);
                        if (ao6Var.n.revoked) {
                            I.b(2131232116, qf6.M0(2131751555, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    ao6 ao6Var3 = ao6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            ao6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            return;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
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
                            I.b(2131232111, qf6.M0(2131751719, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            return;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232371, qf6.M0(2131745171, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            return;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232124, qf6.M0(2131751234, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            return;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (ao6Var.n.permanent || !do6Var.q0) ? false : false);
                            I.m(2131232116, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ao6 ao6Var2 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ao6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ao6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = qf6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = qf6.M0(2131751490, null);
                                            alertDialog$Builder4.j(qf6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ao6 ao6Var32 = ao6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ao6 ao6Var3 = ao6Var;
                                            try {
                                                if (ao6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ao6Var3.n.link));
                                                    c41.j(ao6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ao6 ao6Var4 = ao6Var;
                                            do6 do6Var2 = ao6Var4.L;
                                            try {
                                                if (ao6Var4.n.link != null) {
                                                    Context context2 = ao6Var4.getContext();
                                                    String str3 = ao6Var4.n.link;
                                                    do6Var2.showDialog(new zn6(ao6Var4, context2, str3, str3, do6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ao6 ao6Var5 = ao6Var;
                                            do6 do6Var3 = ao6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ao6Var5.n;
                                            u96 u96Var2 = new u96(1, do6Var3.n);
                                            u96Var2.T = do6Var3.t0;
                                            u96Var2.d0(tL_chatInviteExported2);
                                            do6Var3.presentFragment(u96Var2);
                                            return;
                                        default:
                                            final ao6 ao6Var6 = ao6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ao6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ao6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = qf6.M0(2131745738, null);
                                            alertDialog$Builder5.a.S = qf6.M0(2131745735, null);
                                            alertDialog$Builder5.j(qf6.M0(2131745736, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ao6 ao6Var32 = ao6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ao6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ao6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            op8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, qf6.M0(2131745735, null), do6Var.q0, true);
                        }
                        I.Z(do6Var.b.Z0(ao6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((my6) obj).dismiss();
                return;
            case 27:
                y97 y97Var = (y97) obj;
                y97.b(y97Var.getContext(), y97Var.a, y97Var.n, false, y97Var.y, new rc6(y97Var, (byte) 28), y97Var.c);
                return;
            case 28:
                db7 db7Var = (db7) obj;
                long j = db7Var.b;
                if (!db7Var.n.x4()) {
                    if (db7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) db7Var.getParentLayout().getFragmentStack().get(db7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof cw1) && ((cw1) eVar).e.id == j) {
                            db7Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = x07.k(j, "chat_id");
                    k.putInt("message_id", db7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    db7Var.presentFragment(new cw1(k));
                    return;
                }
                return;
            default:
                ((eb7) obj).dismiss();
                return;
        }
    }
}
