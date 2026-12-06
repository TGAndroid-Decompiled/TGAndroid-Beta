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
public final class bf5 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public bf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        rb8 rb8Var;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ef5 ef5Var = (ef5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(ef5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    ef5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 1:
                pc5 pc5Var = (pc5) obj;
                pc5Var.z0(pc5Var.m1);
                pc5Var.dismiss();
                return;
            case 2:
                ii2 ii2Var = (ii2) obj;
                CheckBoxBase checkBoxBase = ii2Var.a;
                ii2Var.a(!checkBoxBase.q, true);
                qh7.e1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 3:
                ig5 ig5Var = (ig5) obj;
                ig5Var.d(ig5Var);
                return;
            case 4:
                ((kg5) obj).b.a1(19);
                return;
            case 5:
                ah5 ah5Var = ((yg5) obj).J;
                ah5Var.Y = null;
                ah5Var.a0.b();
                ah5Var.h.b();
                ah5Var.m0();
                ah5Var.w0();
                return;
            case 6:
                ((th5) obj).d.i0(null);
                return;
            case 7:
                ((gi5) obj).dismiss();
                return;
            case 8:
                dj5 dj5Var = (dj5) obj;
                dj5Var.a0(!dj5Var.E, true);
                th7 th7Var = dj5Var.r;
                boolean z2 = dj5Var.E;
                ValueAnimator valueAnimator = th7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = th7Var.e;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                th7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ff0(th7Var, (byte) 9));
                th7Var.f.addListener(new oi4((byte) 15, th7Var, z2));
                th7Var.f.setDuration(320L);
                th7Var.f.setInterpolator(n63.h);
                th7Var.f.start();
                return;
            case 9:
                ((nt5) obj).dismiss();
                return;
            case 10:
                ((rw5) obj).f0();
                return;
            case 11:
                ((wx5) obj).performClick();
                return;
            case 12:
                n06 n06Var = (n06) obj;
                n06Var.u1 = qh7.s1(n06Var.a).j1(k97.C1(n06Var.s1));
                n06Var.v1 = true;
                n06Var.dismiss();
                return;
            case 13:
                p06 p06Var = (p06) obj;
                p06Var.h1 = true;
                p06Var.dismiss();
                return;
            case 14:
                ((v06) obj).dismiss();
                return;
            case 15:
                ((ta5) obj).run();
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
                ((db6) obj).performClick();
                return;
            case 18:
                ja6 ja6Var = (ja6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ja6Var.getParentActivity());
                String M0 = fg6.M0(2131745698, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.U = M0;
                wdVar.S = fg6.M0(2131745695, null);
                alertDialog$Builder.j(fg6.M0(2131745696, null), new z96(ja6Var, (byte) 1));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                ja6Var.showDialog(wdVar);
                return;
            case 19:
                ((rb8) obj).p(!rb8Var.g0, true);
                return;
            case 20:
                ((mh6) obj).J();
                return;
            case 21:
                final nk6 nk6Var = (nk6) obj;
                im6 im6Var = nk6Var.E;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(im6Var.getParentActivity());
                String M02 = fg6.M0(2131745743, "RestorePasswordNoEmailTitle");
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                wdVar2.U = fg6.M0(2131745747, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(fg6.M0(2131747506, null), new td() {
                    @Override
                    public final void r(wd wdVar3, int i2) {
                        byte b2 = r2;
                        nk6 nk6Var2 = nk6Var;
                        switch (b2) {
                            case 0:
                                nk6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                nk6Var2.E.O1(nk6Var2.r, nk6Var2.s, nk6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(fg6.M0(2131745789, null), new td() {
                    @Override
                    public final void r(wd wdVar3, int i2) {
                        byte b2 = r2;
                        nk6 nk6Var2 = nk6Var;
                        switch (b2) {
                            case 0:
                                nk6Var2.E.J1(6, true, new Bundle(), true);
                                return;
                            default:
                                nk6Var2.E.O1(nk6Var2.r, nk6Var2.s, nk6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = im6Var.showDialog(wdVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 22:
                vk6 vk6Var = (vk6) obj;
                im6 im6Var2 = vk6Var.H;
                if (im6Var2.W.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(im6Var2.getParentActivity());
                    String M03 = fg6.M0(2131745771, "ResetMyAccountWarning");
                    wd wdVar3 = alertDialog$Builder3.a;
                    wdVar3.S = M03;
                    wdVar3.U = fg6.M0(2131745769, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(fg6.M0(2131745770, "ResetMyAccountWarningReset"), new d45(vk6Var, (byte) 28));
                    alertDialog$Builder3.g(fg6.M0(2131752563, "Cancel"), null);
                    im6Var2.showDialog(wdVar3);
                    return;
                }
                return;
            case 23:
                xk6 xk6Var = (xk6) obj;
                yt7.e().a(new cd0(xk6Var, (byte) 2), 311);
                Context context = xk6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = j21.h;
                r4f.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.F)) {
                    Scope scope = GoogleSignInOptions.E;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                wd4 a = mwe.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new c64(xk6Var, a, (byte) 25));
                return;
            case 24:
                co6 co6Var = (co6) obj;
                co6Var.M.c(co6Var, true);
                return;
            case 25:
                final qo6 qo6Var = (qo6) obj;
                to6 to6Var = qo6Var.L;
                if (qo6Var.n != null) {
                    View view2 = to6Var.fragmentView;
                    if (view2 instanceof ViewGroup) {
                        sy5 I = sy5.I((ViewGroup) view2, null, qo6Var);
                        if (qo6Var.n.revoked) {
                            I.b(2131232116, fg6.M0(2131751556, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                                                    qo6 qo6Var3 = qo6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var3.L.j0(tL_chatInviteExported2);
                                                            return;
                                                        default:
                                                            qo6Var3.L.e0(tL_chatInviteExported2);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            return;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, true);
                        } else {
                            I.b(2131232111, fg6.M0(2131751720, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            return;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.b(2131232371, fg6.M0(2131745131, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            return;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, false);
                            I.l(2131232124, fg6.M0(2131751235, null), new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            return;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, (qo6Var.n.permanent || !to6Var.q0) ? false : false);
                            I.m(2131232116, new Runnable() {
                                @Override
                                public final void run() {
                                    switch (r2) {
                                        case 0:
                                            final qo6 qo6Var2 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported = qo6Var2.n;
                                            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(qo6Var2.L.getParentActivity());
                                            alertDialog$Builder4.a.S = fg6.M0(2131751492, null);
                                            alertDialog$Builder4.a.U = fg6.M0(2131751491, null);
                                            alertDialog$Builder4.j(fg6.M0(2131751556, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported;
                                                    qo6 qo6Var32 = qo6Var2;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder4, null);
                                            return;
                                        case 1:
                                            qo6 qo6Var3 = qo6Var;
                                            try {
                                                if (qo6Var3.n.link != null) {
                                                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qo6Var3.n.link));
                                                    h41.j(qo6Var3.L).j();
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                                return;
                                            }
                                        case 2:
                                            qo6 qo6Var4 = qo6Var;
                                            to6 to6Var2 = qo6Var4.L;
                                            try {
                                                if (qo6Var4.n.link != null) {
                                                    Context context2 = qo6Var4.getContext();
                                                    String str3 = qo6Var4.n.link;
                                                    to6Var2.showDialog(new po6(qo6Var4, context2, str3, str3, to6Var2.getResourceProvider()));
                                                    return;
                                                }
                                                return;
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                                return;
                                            }
                                        case 3:
                                            qo6 qo6Var5 = qo6Var;
                                            to6 to6Var3 = qo6Var5.L;
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = qo6Var5.n;
                                            ja6 ja6Var2 = new ja6(1, to6Var3.n);
                                            ja6Var2.T = to6Var3.t0;
                                            ja6Var2.d0(tL_chatInviteExported2);
                                            to6Var3.presentFragment(ja6Var2);
                                            return;
                                        default:
                                            final qo6 qo6Var6 = qo6Var;
                                            final TLRPC.TL_chatInviteExported tL_chatInviteExported3 = qo6Var6.n;
                                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(qo6Var6.L.getParentActivity());
                                            alertDialog$Builder5.a.U = fg6.M0(2131745698, null);
                                            alertDialog$Builder5.a.S = fg6.M0(2131745695, null);
                                            alertDialog$Builder5.j(fg6.M0(2131745696, null), new td() {
                                                @Override
                                                public final void r(wd wdVar4, int i2) {
                                                    byte b2 = r3;
                                                    TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported3;
                                                    qo6 qo6Var32 = qo6Var6;
                                                    switch (b2) {
                                                        case 0:
                                                            qo6Var32.L.j0(tL_chatInviteExported22);
                                                            return;
                                                        default:
                                                            qo6Var32.L.e0(tL_chatInviteExported22);
                                                            return;
                                                    }
                                                }
                                            });
                                            er8.y(null, 2131752563, alertDialog$Builder5, null);
                                            return;
                                    }
                                }
                            }, fg6.M0(2131745695, null), to6Var.q0, true);
                        }
                        I.Z(to6Var.b.a1(qo6Var, false));
                        I.c0();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((cz6) obj).dismiss();
                return;
            case 27:
                oa7 oa7Var = (oa7) obj;
                oa7.b(oa7Var.getContext(), oa7Var.a, oa7Var.n, false, oa7Var.y, new pa6(oa7Var, (byte) 29), oa7Var.c);
                return;
            case 28:
                tb7 tb7Var = (tb7) obj;
                long j = tb7Var.b;
                if (!tb7Var.n.x4()) {
                    if (tb7Var.getParentLayout().getFragmentStack().size() > 1) {
                        e eVar = (e) tb7Var.getParentLayout().getFragmentStack().get(tb7Var.getParentLayout().getFragmentStack().size() - 2);
                        if ((eVar instanceof gw1) && ((gw1) eVar).e.id == j) {
                            tb7Var.finishFragment();
                            return;
                        }
                    }
                    Bundle k = ez6.k(j, "chat_id");
                    k.putInt("message_id", tb7Var.c);
                    k.putBoolean("need_remove_previous_same_chat_activity", false);
                    tb7Var.presentFragment(new gw1(k));
                    return;
                }
                return;
            default:
                ((vb7) obj).dismiss();
                return;
        }
    }
}
