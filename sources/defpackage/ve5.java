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
public final class ve5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ve5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        kb8 kb8Var;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ye5 ye5Var = (ye5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ye5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ye5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 1:
                jc5 jc5Var = (jc5) obj;
                jc5Var.z0(jc5Var.m1);
                jc5Var.dismiss();
                return;
            case 2:
                di2 di2Var = (di2) obj;
                CheckBoxBase checkBoxBase = di2Var.a;
                di2Var.a(!checkBoxBase.q, true);
                kh7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 3:
                cg5 cg5Var = (cg5) obj;
                cg5Var.d(cg5Var);
                return;
            case 4:
                ((eg5) obj).b.a1(19);
                return;
            case 5:
                ug5 ug5Var = ((sg5) obj).J;
                ug5Var.Y = null;
                ug5Var.a0.b();
                ug5Var.h.b();
                ug5Var.m0();
                ug5Var.w0();
                return;
            case 6:
                ((nh5) obj).d.i0(null);
                return;
            case 7:
                ((ai5) obj).dismiss();
                return;
            case 8:
                xi5 xi5Var = (xi5) obj;
                xi5Var.a0(!xi5Var.E, true);
                nh7 nh7Var = xi5Var.r;
                boolean z2 = xi5Var.E;
                ValueAnimator valueAnimator = nh7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = nh7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                nh7Var.f = ofFloat;
                ofFloat.addUpdateListener(new af0(nh7Var, (byte) 9));
                nh7Var.f.addListener(new ki4((byte) 15, nh7Var, z2));
                nh7Var.f.setDuration(320L);
                nh7Var.f.setInterpolator(j63.h);
                nh7Var.f.start();
                return;
            case 9:
                ((gt5) obj).dismiss();
                return;
            case 10:
                ((mw5) obj).f0();
                return;
            case 11:
                ((rx5) obj).performClick();
                return;
            case 12:
                i06 i06Var = (i06) obj;
                i06Var.u1 = kh7.s1(i06Var.a).j1(e97.C1(i06Var.s1));
                i06Var.v1 = true;
                i06Var.dismiss();
                return;
            case 13:
                k06 k06Var = (k06) obj;
                k06Var.h1 = true;
                k06Var.dismiss();
                return;
            case 14:
                ((q06) obj).dismiss();
                return;
            case 15:
                ((na5) obj).run();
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
                ((ya6) obj).performClick();
                return;
            case 18:
                ea6 ea6Var = (ea6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ea6Var.getParentActivity());
                String M0 = ag6.M0(2131745697, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.U = M0;
                qdVar.S = ag6.M0(2131745694, null);
                alertDialog$Builder.j(ag6.M0(2131745695, null), new u96(ea6Var, (byte) 1));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                ea6Var.showDialog(qdVar);
                return;
            case 19:
                ((kb8) obj).p(!kb8Var.g0, true);
                return;
            case 20:
                ((hh6) obj).J();
                return;
            case 21:
                final ik6 ik6Var = (ik6) obj;
                dm6 dm6Var = ik6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dm6Var.getParentActivity());
                String M02 = ag6.M0(2131745742, "RestorePasswordNoEmailTitle");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                qdVar2.U = ag6.M0(2131745746, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(ag6.M0(2131747505, null), new nd() {
                    @Override
                    public final void n(qd qdVar3, int i2) {
                        byte b2 = r2;
                        ik6 ik6Var2 = ik6Var;
                        switch (b2) {
                            case 0:
                                ik6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                ik6Var2.E.O1(ik6Var2.r, ik6Var2.s, ik6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ag6.M0(2131745788, null), new nd() {
                    @Override
                    public final void n(qd qdVar3, int i2) {
                        byte b2 = r2;
                        ik6 ik6Var2 = ik6Var;
                        switch (b2) {
                            case 0:
                                ik6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                ik6Var2.E.O1(ik6Var2.r, ik6Var2.s, ik6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = dm6Var.showDialog(qdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                qk6 qk6Var = (qk6) obj;
                dm6 dm6Var2 = qk6Var.H;
                if (dm6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(dm6Var2.getParentActivity());
                    String M03 = ag6.M0(2131745770, "ResetMyAccountWarning");
                    qd qdVar3 = alertDialog$Builder3.a;
                    qdVar3.S = M03;
                    qdVar3.U = ag6.M0(2131745768, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ag6.M0(2131745769, "ResetMyAccountWarningReset"), new x35(qk6Var, (byte) 28));
                    alertDialog$Builder3.g(ag6.M0(2131752562, "Cancel"), null);
                    dm6Var2.showDialog(qdVar3);
                    return;
                }
                return;
            case 23:
                sk6 sk6Var = (sk6) obj;
                rt7.e().a(new xc0(sk6Var, (byte) 2), 311);
                Context context = sk6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = e21.h;
                n4f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                sd4 a = hwe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new y54(sk6Var, a, (byte) 25));
                return;
            case 24:
                wn6 wn6Var = (wn6) obj;
                wn6Var.M.d(wn6Var, true);
                return;
            case 25:
                final ko6 ko6Var = (ko6) obj;
                no6 no6Var = ko6Var.L;
                if (ko6Var.n != null) {
                    View view2 = no6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        ny5 I = ny5.I((ViewGroup) view2, null, ko6Var);
                        if (ko6Var.n.revoked) {
                            I.b(2131232116, ag6.M0(2131751555, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ko6 ko6Var2 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ko6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ko6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ag6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ag6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ag6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    ko6 ko6Var3 = ko6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            ko6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ko6 ko6Var3 = ko6Var;
                                            try {
                                                if (ko6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ko6Var3.n.link));
                                                    c41.j(ko6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ko6 ko6Var4 = ko6Var;
                                            no6 no6Var2 = ko6Var4.L;
                                            try {
                                                if (ko6Var4.n.link != null) {
                                                    Context context2 = ko6Var4.getContext();
                                                    String str3 = ko6Var4.n.link;
                                                    no6Var2.showDialog(new jo6(ko6Var4, context2, str3, str3, no6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ef4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ko6 ko6Var5 = ko6Var;
                                            no6 no6Var3 = ko6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ko6Var5.n;
                                            ea6 ea6Var2 = new ea6(1, no6Var3.n);
                                            ea6Var2.T = no6Var3.t0;
                                            ea6Var2.d0(tL_chatInviteExported2);
                                            no6Var3.presentFragment(ea6Var2);
                                            return;
                                        default:
                                            final ko6 ko6Var6 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ko6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ko6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ag6.M0(2131745697, null);
                                            alertDialog$Builder5.a.S = ag6.M0(2131745694, null);
                                            alertDialog$Builder5.j(ag6.M0(2131745695, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ko6 ko6Var32 = ko6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232111, ag6.M0(2131751719, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ko6 ko6Var2 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ko6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ko6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ag6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ag6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ag6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ko6 ko6Var32 = ko6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ko6 ko6Var3 = ko6Var;
                                            try {
                                                if (ko6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ko6Var3.n.link));
                                                    c41.j(ko6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ko6 ko6Var4 = ko6Var;
                                            no6 no6Var2 = ko6Var4.L;
                                            try {
                                                if (ko6Var4.n.link != null) {
                                                    Context context2 = ko6Var4.getContext();
                                                    String str3 = ko6Var4.n.link;
                                                    no6Var2.showDialog(new jo6(ko6Var4, context2, str3, str3, no6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ef4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ko6 ko6Var5 = ko6Var;
                                            no6 no6Var3 = ko6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ko6Var5.n;
                                            ea6 ea6Var2 = new ea6(1, no6Var3.n);
                                            ea6Var2.T = no6Var3.t0;
                                            ea6Var2.d0(tL_chatInviteExported2);
                                            no6Var3.presentFragment(ea6Var2);
                                            return;
                                        default:
                                            final ko6 ko6Var6 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ko6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ko6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ag6.M0(2131745697, null);
                                            alertDialog$Builder5.a.S = ag6.M0(2131745694, null);
                                            alertDialog$Builder5.j(ag6.M0(2131745695, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ko6 ko6Var32 = ko6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232371, ag6.M0(2131745130, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ko6 ko6Var2 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ko6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ko6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ag6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ag6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ag6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ko6 ko6Var32 = ko6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ko6 ko6Var3 = ko6Var;
                                            try {
                                                if (ko6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ko6Var3.n.link));
                                                    c41.j(ko6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ko6 ko6Var4 = ko6Var;
                                            no6 no6Var2 = ko6Var4.L;
                                            try {
                                                if (ko6Var4.n.link != null) {
                                                    Context context2 = ko6Var4.getContext();
                                                    String str3 = ko6Var4.n.link;
                                                    no6Var2.showDialog(new jo6(ko6Var4, context2, str3, str3, no6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ef4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ko6 ko6Var5 = ko6Var;
                                            no6 no6Var3 = ko6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ko6Var5.n;
                                            ea6 ea6Var2 = new ea6(1, no6Var3.n);
                                            ea6Var2.T = no6Var3.t0;
                                            ea6Var2.d0(tL_chatInviteExported2);
                                            no6Var3.presentFragment(ea6Var2);
                                            return;
                                        default:
                                            final ko6 ko6Var6 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ko6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ko6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ag6.M0(2131745697, null);
                                            alertDialog$Builder5.a.S = ag6.M0(2131745694, null);
                                            alertDialog$Builder5.j(ag6.M0(2131745695, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ko6 ko6Var32 = ko6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232124, ag6.M0(2131751234, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ko6 ko6Var2 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ko6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ko6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ag6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ag6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ag6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ko6 ko6Var32 = ko6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ko6 ko6Var3 = ko6Var;
                                            try {
                                                if (ko6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ko6Var3.n.link));
                                                    c41.j(ko6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ko6 ko6Var4 = ko6Var;
                                            no6 no6Var2 = ko6Var4.L;
                                            try {
                                                if (ko6Var4.n.link != null) {
                                                    Context context2 = ko6Var4.getContext();
                                                    String str3 = ko6Var4.n.link;
                                                    no6Var2.showDialog(new jo6(ko6Var4, context2, str3, str3, no6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ef4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ko6 ko6Var5 = ko6Var;
                                            no6 no6Var3 = ko6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ko6Var5.n;
                                            ea6 ea6Var2 = new ea6(1, no6Var3.n);
                                            ea6Var2.T = no6Var3.t0;
                                            ea6Var2.d0(tL_chatInviteExported2);
                                            no6Var3.presentFragment(ea6Var2);
                                            return;
                                        default:
                                            final ko6 ko6Var6 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ko6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ko6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ag6.M0(2131745697, null);
                                            alertDialog$Builder5.a.S = ag6.M0(2131745694, null);
                                            alertDialog$Builder5.j(ag6.M0(2131745695, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ko6 ko6Var32 = ko6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (ko6Var.n.permanent || !no6Var.q0) ? false : false);
                            I.m(2131232116, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final ko6 ko6Var2 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = ko6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(ko6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = ag6.M0(2131751491, null);
                                            alertDialog$Builder4.a.U = ag6.M0(2131751490, null);
                                            alertDialog$Builder4.j(ag6.M0(2131751555, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    ko6 ko6Var32 = ko6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            ko6 ko6Var3 = ko6Var;
                                            try {
                                                if (ko6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ko6Var3.n.link));
                                                    c41.j(ko6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            ko6 ko6Var4 = ko6Var;
                                            no6 no6Var2 = ko6Var4.L;
                                            try {
                                                if (ko6Var4.n.link != null) {
                                                    Context context2 = ko6Var4.getContext();
                                                    String str3 = ko6Var4.n.link;
                                                    no6Var2.showDialog(new jo6(ko6Var4, context2, str3, str3, no6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                ef4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            ko6 ko6Var5 = ko6Var;
                                            no6 no6Var3 = ko6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ko6Var5.n;
                                            ea6 ea6Var2 = new ea6(1, no6Var3.n);
                                            ea6Var2.T = no6Var3.t0;
                                            ea6Var2.d0(tL_chatInviteExported2);
                                            no6Var3.presentFragment(ea6Var2);
                                            return;
                                        default:
                                            final ko6 ko6Var6 = ko6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = ko6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(ko6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = ag6.M0(2131745697, null);
                                            alertDialog$Builder5.a.S = ag6.M0(2131745694, null);
                                            alertDialog$Builder5.j(ag6.M0(2131745695, null), new nd() {
                                                @Override
                                                public final void n(qd qdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    ko6 ko6Var32 = ko6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            ko6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            ko6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            xq8.y(null, 2131752562, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, ag6.M0(2131745694, null), no6Var.q0, true);
                        }
                        I.Z(no6Var.b.Z0(ko6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((xy6) obj).dismiss();
                return;
            case 27:
                ia7 ia7Var = (ia7) obj;
                ia7.b(ia7Var.getContext(), ia7Var.a, ia7Var.n, false, ia7Var.y, new ka6(ia7Var, (byte) 29), ia7Var.c);
                return;
            case 28:
                nb7 nb7Var = (nb7) obj;
                long j = nb7Var.b;
                if (!nb7Var.n.x4()) {
                    if (nb7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) nb7Var.getParentLayout().getFragmentStack().get(nb7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof bw1) && ((bw1) eVar).e.id == j) {
                            nb7Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = wx6.k(j, "chat_id");
                    k.putInt("message_id", nb7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    nb7Var.presentFragment(new bw1(k));
                    return;
                }
                return;
            default:
                ((pb7) obj).dismiss();
                return;
        }
    }
}
