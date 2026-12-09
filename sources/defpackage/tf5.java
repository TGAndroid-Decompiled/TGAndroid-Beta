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
public final class tf5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public tf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        wc8 wc8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                yf5 yf5Var = (yf5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                yf5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 1:
                ((fg5) obj).f(false);
                return;
            case 2:
                ig5 ig5Var = (ig5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ig5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ig5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 3:
                ud5 ud5Var = (ud5) obj;
                ud5Var.z0(ud5Var.m1);
                ud5Var.dismiss();
                return;
            case 4:
                mi2 mi2Var = (mi2) obj;
                CheckBoxBase checkBoxBase = mi2Var.a;
                mi2Var.a(!checkBoxBase.q, true);
                xi7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 5:
                mh5 mh5Var = (mh5) obj;
                mh5Var.d(mh5Var);
                return;
            case 6:
                ((oh5) obj).b.a1(19);
                return;
            case 7:
                ei5 ei5Var = ((ci5) obj).J;
                ei5Var.Y = null;
                ei5Var.a0.b();
                ei5Var.h.b();
                ei5Var.m0();
                ei5Var.w0();
                return;
            case 8:
                ((yi5) obj).d.i0(null);
                return;
            case 9:
                ((kj5) obj).dismiss();
                return;
            case 10:
                hk5 hk5Var = (hk5) obj;
                hk5Var.a0(!hk5Var.E, true);
                aj7 aj7Var = hk5Var.r;
                boolean z2 = hk5Var.E;
                ValueAnimator valueAnimator = aj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = aj7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                aj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new kf0(aj7Var, (byte) 9));
                aj7Var.f.addListener(new si4((byte) 15, aj7Var, z2));
                aj7Var.f.setDuration(320L);
                aj7Var.f.setInterpolator(t63.h);
                aj7Var.f.start();
                return;
            case 11:
                ((ru5) obj).dismiss();
                return;
            case 12:
                ((wx5) obj).f0();
                return;
            case 13:
                ((bz5) obj).performClick();
                return;
            case 14:
                r16 r16Var = (r16) obj;
                r16Var.u1 = xi7.s1(r16Var.a).j1(pa7.C1(r16Var.s1));
                r16Var.v1 = true;
                r16Var.dismiss();
                return;
            case 15:
                t16 t16Var = (t16) obj;
                t16Var.h1 = true;
                t16Var.dismiss();
                return;
            case 16:
                ((z16) obj).dismiss();
                return;
            case 17:
                ((yb5) obj).run();
                return;
            case 18:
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
            case 19:
                ((ic6) obj).performClick();
                return;
            case 20:
                pb6 pb6Var = (pb6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pb6Var.getParentActivity());
                String M0 = kh6.M0(2131745689, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = kh6.M0(2131745686, null);
                alertDialog$Builder.j(kh6.M0(2131745687, null), new fb6(pb6Var, (byte) 1));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                pb6Var.showDialog(deVar);
                return;
            case 21:
                ((wc8) obj).p(!wc8Var.g0, true);
                return;
            case 22:
                ((ri6) obj).J();
                return;
            case 23:
                final tl6 tl6Var = (tl6) obj;
                nn6 nn6Var = tl6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nn6Var.getParentActivity());
                String M02 = kh6.M0(2131745734, "RestorePasswordNoEmailTitle");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                deVar2.U = kh6.M0(2131745738, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(kh6.M0(2131747497, null), new vd() {
                    @Override
                    public final void m(de deVar3, int i2) {
                        byte b2 = r2;
                        tl6 tl6Var2 = tl6Var;
                        switch (b2) {
                            case 0:
                                tl6Var2.E.K1(6, true, new Bundle(), true);
                                return;
                            default:
                                tl6Var2.E.P1(tl6Var2.r, tl6Var2.s, tl6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(kh6.M0(2131745780, null), new vd() {
                    @Override
                    public final void m(de deVar3, int i2) {
                        byte b2 = r2;
                        tl6 tl6Var2 = tl6Var;
                        switch (b2) {
                            case 0:
                                tl6Var2.E.K1(6, true, new Bundle(), true);
                                return;
                            default:
                                tl6Var2.E.P1(tl6Var2.r, tl6Var2.s, tl6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = nn6Var.showDialog(deVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 24:
                bm6 bm6Var = (bm6) obj;
                nn6 nn6Var2 = bm6Var.H;
                if (nn6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(nn6Var2.getParentActivity());
                    String M03 = kh6.M0(2131745762, "ResetMyAccountWarning");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M03;
                    deVar3.U = kh6.M0(2131745760, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(kh6.M0(2131745761, "ResetMyAccountWarningReset"), new c35(bm6Var, (byte) 29));
                    alertDialog$Builder3.g(kh6.M0(2131752563, "Cancel"), null);
                    nn6Var2.showDialog(deVar3);
                    return;
                }
                return;
            case 25:
                dm6 dm6Var = (dm6) obj;
                dv7.e().a(new hd0(dm6Var, (byte) 2), 311);
                Context context = dm6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = o21.h;
                o5f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                ae4 a = lxe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new g64(dm6Var, a, (byte) 25));
                return;
            case 26:
                jp6 jp6Var = (jp6) obj;
                jp6Var.M.c(jp6Var, true);
                return;
            case 27:
                final xp6 xp6Var = (xp6) obj;
                aq6 aq6Var = xp6Var.L;
                if (xp6Var.n != null) {
                    View view2 = aq6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        wz5 I = wz5.I((ViewGroup) view2, null, xp6Var);
                        if (xp6Var.n.revoked) {
                            I.b(2131232118, kh6.M0(2131751556, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    xp6 xp6Var3 = xp6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            xp6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            return;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232113, kh6.M0(2131751720, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            return;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232373, kh6.M0(2131745122, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            return;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232126, kh6.M0(2131751235, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            return;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (xp6Var.n.permanent || !aq6Var.q0) ? false : false);
                            I.m(2131232118, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final xp6 xp6Var2 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = xp6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(xp6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = kh6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = kh6.M0(2131751491, null);
                                            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    xp6 xp6Var32 = xp6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            xp6 xp6Var3 = xp6Var;
                                            try {
                                                if (xp6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xp6Var3.n.link));
                                                    m41.j(xp6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            xp6 xp6Var4 = xp6Var;
                                            aq6 aq6Var2 = xp6Var4.L;
                                            try {
                                                if (xp6Var4.n.link != null) {
                                                    Context context2 = xp6Var4.getContext();
                                                    String str3 = xp6Var4.n.link;
                                                    aq6Var2.showDialog(new wp6(xp6Var4, context2, str3, str3, aq6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            xp6 xp6Var5 = xp6Var;
                                            aq6 aq6Var3 = xp6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = xp6Var5.n;
                                            pb6 pb6Var2 = new pb6(1, aq6Var3.n);
                                            pb6Var2.T = aq6Var3.t0;
                                            pb6Var2.d0(tL_chatInviteExported2);
                                            aq6Var3.presentFragment(pb6Var2);
                                            return;
                                        default:
                                            final xp6 xp6Var6 = xp6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = xp6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(xp6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = kh6.M0(2131745689, null);
                                            alertDialog$Builder5.a.S = kh6.M0(2131745686, null);
                                            alertDialog$Builder5.j(kh6.M0(2131745687, null), new vd() {
                                                @Override
                                                public final void m(de deVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    xp6 xp6Var32 = xp6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            xp6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            xp6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            js8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, kh6.M0(2131745686, null), aq6Var.q0, true);
                        }
                        I.Z(aq6Var.b.a1(xp6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ((h07) obj).dismiss();
                return;
            default:
                tb7 tb7Var = (tb7) obj;
                tb7.b(tb7Var.getContext(), tb7Var.a, tb7Var.n, false, tb7Var.y, new o97(tb7Var, (byte) 3), tb7Var.c);
                return;
        }
    }
}
