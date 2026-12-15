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
public final class qg5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public qg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        sd8 sd8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                vg5 vg5Var = (vg5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                vg5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 1:
                ((ch5) obj).f(false);
                return;
            case 2:
                fh5 fh5Var = (fh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(fh5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    fh5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 3:
                re5 re5Var = (re5) obj;
                re5Var.z0(re5Var.m1);
                re5Var.dismiss();
                return;
            case 4:
                yi2 yi2Var = (yi2) obj;
                CheckBoxBase checkBoxBase = yi2Var.a;
                yi2Var.a(!checkBoxBase.q, true);
                lj7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 5:
                ji5 ji5Var = (ji5) obj;
                ji5Var.d(ji5Var);
                return;
            case 6:
                ((li5) obj).b.b1(19);
                return;
            case 7:
                bj5 bj5Var = ((zi5) obj).J;
                bj5Var.Y = null;
                bj5Var.a0.b();
                bj5Var.h.b();
                bj5Var.n0();
                bj5Var.x0();
                return;
            case 8:
                gj5 gj5Var = (gj5) obj;
                iu5 iu5Var = gj5Var.M;
                if (gj5Var.x == null) {
                    z = false;
                }
                iu5Var.n(z, new wb5(gj5Var, (byte) 10), new o1(gj5Var, (byte) 24), 0);
                gj5Var.Q.I(0);
                gj5Var.Q.L(43);
                gj5Var.f.d();
                return;
            case 9:
                ((uj5) obj).d.j0(null);
                return;
            case 10:
                ((gk5) obj).dismiss();
                return;
            case 11:
                dl5 dl5Var = (dl5) obj;
                dl5Var.b0(!dl5Var.E, true);
                oj7 oj7Var = dl5Var.r;
                boolean z2 = dl5Var.E;
                ValueAnimator valueAnimator = oj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = oj7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                oj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new lf0(oj7Var, (byte) 9));
                oj7Var.f.addListener(new fj4((byte) 15, oj7Var, z2));
                oj7Var.f.setDuration(320L);
                oj7Var.f.setInterpolator(f73.h);
                oj7Var.f.start();
                return;
            case 12:
                ((nv5) obj).dismiss();
                return;
            case 13:
                ((sy5) obj).g0();
                return;
            case 14:
                ((xz5) obj).performClick();
                return;
            case 15:
                n26 n26Var = (n26) obj;
                n26Var.u1 = lj7.s1(n26Var.a).j1(ab7.C1(n26Var.s1));
                n26Var.v1 = true;
                n26Var.dismiss();
                return;
            case 16:
                p26 p26Var = (p26) obj;
                p26Var.h1 = true;
                p26Var.dismiss();
                return;
            case 17:
                ((v26) obj).dismiss();
                return;
            case 18:
                ((vc5) obj).run();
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
                ((fd6) obj).performClick();
                return;
            case 21:
                mc6 mc6Var = (mc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mc6Var.getParentActivity());
                String M0 = hi6.M0(2131745665, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = hi6.M0(2131745662, null);
                alertDialog$Builder.j(hi6.M0(2131745663, null), new cc6(mc6Var, (byte) 1));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                mc6Var.showDialog(deVar);
                return;
            case 22:
                ((sd8) obj).p(!sd8Var.g0, true);
                return;
            case 23:
                ((oj6) obj).J();
                return;
            case 24:
                final qm6 qm6Var = (qm6) obj;
                ko6 ko6Var = qm6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ko6Var.getParentActivity());
                String M02 = hi6.M0(2131745710, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = hi6.M0(2131745714, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(hi6.M0(2131747473, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        qm6 qm6Var2 = qm6Var;
                        switch (b2) {
                            case 0:
                                qm6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                qm6Var2.E.Q1(qm6Var2.r, qm6Var2.s, qm6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(hi6.M0(2131745756, null), new vd() {
                    @Override
                    public final void o(de deVar3, int i2) {
                        byte b2 = r2;
                        qm6 qm6Var2 = qm6Var;
                        switch (b2) {
                            case 0:
                                qm6Var2.E.L1(6, true, new Bundle(), true);
                                return;
                            default:
                                qm6Var2.E.Q1(qm6Var2.r, qm6Var2.s, qm6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = ko6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 25:
                ym6 ym6Var = (ym6) obj;
                ko6 ko6Var2 = ym6Var.H;
                if (ko6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ko6Var2.getParentActivity());
                    String M03 = hi6.M0(2131745738, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M03;
                    deVar3.U = hi6.M0(2131745736, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(hi6.M0(2131745737, "ResetMyAccountWarningReset"), new z55(ym6Var, (byte) 28));
                    alertDialog$Builder3.g(hi6.M0(2131752564, "Cancel"), null);
                    ko6Var2.showDialog(deVar3);
                    return;
                }
                return;
            case 26:
                an6 an6Var = (an6) obj;
                rv7.e().a(new id0(an6Var, (byte) 2), 311);
                Context context = an6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                j7f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                pe4 a = hze.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new u64(an6Var, a, (byte) 26));
                return;
            case 27:
                eq6 eq6Var = (eq6) obj;
                eq6Var.M.d(eq6Var, true);
                return;
            case 28:
                final sq6 sq6Var = (sq6) obj;
                vq6 vq6Var = sq6Var.L;
                if (sq6Var.n != null) {
                    View view2 = vq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        s06 I = s06.I((ViewGroup) view2, null, sq6Var);
                        if (sq6Var.n.revoked) {
                            I.b(2131232118, hi6.M0(2131751557, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final sq6 sq6Var2 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = sq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(sq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = hi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = hi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(hi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    sq6 sq6Var3 = sq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var3.L.k0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            sq6Var3.L.f0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            sq6 sq6Var3 = sq6Var;
                                            try {
                                                if (sq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", sq6Var3.n.link));
                                                    m41.j(sq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                bg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            sq6 sq6Var4 = sq6Var;
                                            vq6 vq6Var2 = sq6Var4.L;
                                            try {
                                                if (sq6Var4.n.link != null) {
                                                    Context context2 = sq6Var4.getContext();
                                                    String str3 = sq6Var4.n.link;
                                                    vq6Var2.showDialog(new rq6(sq6Var4, context2, str3, str3, vq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                bg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            sq6 sq6Var5 = sq6Var;
                                            vq6 vq6Var3 = sq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = sq6Var5.n;
                                            mc6 mc6Var2 = new mc6(1, vq6Var3.n);
                                            mc6Var2.T = vq6Var3.t0;
                                            mc6Var2.e0(tL_chatInviteExported2);
                                            vq6Var3.presentFragment(mc6Var2);
                                            return;
                                        default:
                                            final sq6 sq6Var6 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = sq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(sq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = hi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = hi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(hi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    sq6 sq6Var32 = sq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232113, hi6.M0(2131751721, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final sq6 sq6Var2 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = sq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(sq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = hi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = hi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(hi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    sq6 sq6Var32 = sq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            sq6 sq6Var3 = sq6Var;
                                            try {
                                                if (sq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", sq6Var3.n.link));
                                                    m41.j(sq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                bg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            sq6 sq6Var4 = sq6Var;
                                            vq6 vq6Var2 = sq6Var4.L;
                                            try {
                                                if (sq6Var4.n.link != null) {
                                                    Context context2 = sq6Var4.getContext();
                                                    String str3 = sq6Var4.n.link;
                                                    vq6Var2.showDialog(new rq6(sq6Var4, context2, str3, str3, vq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                bg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            sq6 sq6Var5 = sq6Var;
                                            vq6 vq6Var3 = sq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = sq6Var5.n;
                                            mc6 mc6Var2 = new mc6(1, vq6Var3.n);
                                            mc6Var2.T = vq6Var3.t0;
                                            mc6Var2.e0(tL_chatInviteExported2);
                                            vq6Var3.presentFragment(mc6Var2);
                                            return;
                                        default:
                                            final sq6 sq6Var6 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = sq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(sq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = hi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = hi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(hi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    sq6 sq6Var32 = sq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232373, hi6.M0(2131745092, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final sq6 sq6Var2 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = sq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(sq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = hi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = hi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(hi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    sq6 sq6Var32 = sq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            sq6 sq6Var3 = sq6Var;
                                            try {
                                                if (sq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", sq6Var3.n.link));
                                                    m41.j(sq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                bg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            sq6 sq6Var4 = sq6Var;
                                            vq6 vq6Var2 = sq6Var4.L;
                                            try {
                                                if (sq6Var4.n.link != null) {
                                                    Context context2 = sq6Var4.getContext();
                                                    String str3 = sq6Var4.n.link;
                                                    vq6Var2.showDialog(new rq6(sq6Var4, context2, str3, str3, vq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                bg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            sq6 sq6Var5 = sq6Var;
                                            vq6 vq6Var3 = sq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = sq6Var5.n;
                                            mc6 mc6Var2 = new mc6(1, vq6Var3.n);
                                            mc6Var2.T = vq6Var3.t0;
                                            mc6Var2.e0(tL_chatInviteExported2);
                                            vq6Var3.presentFragment(mc6Var2);
                                            return;
                                        default:
                                            final sq6 sq6Var6 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = sq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(sq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = hi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = hi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(hi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    sq6 sq6Var32 = sq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232126, hi6.M0(2131751236, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final sq6 sq6Var2 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = sq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(sq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = hi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = hi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(hi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    sq6 sq6Var32 = sq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            sq6 sq6Var3 = sq6Var;
                                            try {
                                                if (sq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", sq6Var3.n.link));
                                                    m41.j(sq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                bg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            sq6 sq6Var4 = sq6Var;
                                            vq6 vq6Var2 = sq6Var4.L;
                                            try {
                                                if (sq6Var4.n.link != null) {
                                                    Context context2 = sq6Var4.getContext();
                                                    String str3 = sq6Var4.n.link;
                                                    vq6Var2.showDialog(new rq6(sq6Var4, context2, str3, str3, vq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                bg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            sq6 sq6Var5 = sq6Var;
                                            vq6 vq6Var3 = sq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = sq6Var5.n;
                                            mc6 mc6Var2 = new mc6(1, vq6Var3.n);
                                            mc6Var2.T = vq6Var3.t0;
                                            mc6Var2.e0(tL_chatInviteExported2);
                                            vq6Var3.presentFragment(mc6Var2);
                                            return;
                                        default:
                                            final sq6 sq6Var6 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = sq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(sq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = hi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = hi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(hi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    sq6 sq6Var32 = sq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (sq6Var.n.permanent || !vq6Var.q0) ? false : false);
                            I.m(2131232118, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final sq6 sq6Var2 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = sq6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(sq6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = hi6.M0(2131751493, null);
                                            alertDialog$Builder4.a.U = hi6.M0(2131751492, null);
                                            alertDialog$Builder4.j(hi6.M0(2131751557, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    sq6 sq6Var32 = sq6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            sq6 sq6Var3 = sq6Var;
                                            try {
                                                if (sq6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", sq6Var3.n.link));
                                                    m41.j(sq6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                bg4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            sq6 sq6Var4 = sq6Var;
                                            vq6 vq6Var2 = sq6Var4.L;
                                            try {
                                                if (sq6Var4.n.link != null) {
                                                    Context context2 = sq6Var4.getContext();
                                                    String str3 = sq6Var4.n.link;
                                                    vq6Var2.showDialog(new rq6(sq6Var4, context2, str3, str3, vq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                bg4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            sq6 sq6Var5 = sq6Var;
                                            vq6 vq6Var3 = sq6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = sq6Var5.n;
                                            mc6 mc6Var2 = new mc6(1, vq6Var3.n);
                                            mc6Var2.T = vq6Var3.t0;
                                            mc6Var2.e0(tL_chatInviteExported2);
                                            vq6Var3.presentFragment(mc6Var2);
                                            return;
                                        default:
                                            final sq6 sq6Var6 = sq6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = sq6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(sq6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = hi6.M0(2131745665, null);
                                            alertDialog$Builder5.a.S = hi6.M0(2131745662, null);
                                            alertDialog$Builder5.j(hi6.M0(2131745663, null), new vd() {
                                                @Override
                                                public final void o(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    sq6 sq6Var32 = sq6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            sq6Var32.L.k0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            sq6Var32.L.f0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            ct8.z(null, 2131752564, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, hi6.M0(2131745662, null), vq6Var.q0, true);
                        }
                        I.Z(vq6Var.b.b1(sq6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((t07) obj).dismiss();
                return;
        }
    }
}
