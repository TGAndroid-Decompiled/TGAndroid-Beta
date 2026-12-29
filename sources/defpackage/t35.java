package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class t35 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public t35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        if8 if8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                a45 a45Var = (a45) obj;
                LinkedHashMap linkedHashMap = a45Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    a45Var.dismiss();
                    ((fs0) a45Var.T1.b).a(arrayList);
                    return;
                }
                return;
            case 1:
                au1 au1Var = (au1) obj;
                switch (au1Var.k1) {
                    case 0:
                        yv1 yv1Var = (yv1) au1Var.l1;
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            undoView.j(75, 0L, null);
                            yv1Var.getMessagesController().A4(yv1Var.q6, "CONVERT_GIGAGROUP");
                            break;
                        }
                        break;
                }
                au1Var.dismiss();
                return;
            case 2:
                ((bg5) obj).dismiss();
                return;
            case 3:
                nh5 nh5Var = (nh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                nh5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 4:
                ((th5) obj).f(false);
                return;
            case 5:
                vh5 vh5Var = (vh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(vh5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    vh5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 6:
                pf5 pf5Var = (pf5) obj;
                pf5Var.z0(pf5Var.p1);
                pf5Var.dismiss();
                return;
            case 7:
                ki2 ki2Var = (ki2) obj;
                CheckBoxBase checkBoxBase = ki2Var.a;
                ki2Var.a(!checkBoxBase.q, true);
                mk7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 8:
                ui5 ui5Var = (ui5) obj;
                ui5Var.d(ui5Var);
                return;
            case 9:
                ((wi5) obj).b.i1(19);
                return;
            case 10:
                lj5 lj5Var = ((jj5) obj).M;
                lj5Var.b0 = null;
                lj5Var.d0.b();
                lj5Var.h.b();
                lj5Var.u0();
                lj5Var.E0();
                return;
            case 11:
                pj5 pj5Var = (pj5) obj;
                qu5 qu5Var = pj5Var.P;
                if (pj5Var.x == null) {
                    z = false;
                }
                qu5Var.n(z, new s45(pj5Var, (byte) 19), new n1(pj5Var, (byte) 24), 0);
                pj5Var.T.I(0);
                pj5Var.T.L(43);
                pj5Var.f.d();
                return;
            case 12:
                ((ck5) obj).d.q0(null);
                return;
            case 13:
                ((nk5) obj).dismiss();
                return;
            case 14:
                kl5 kl5Var = (kl5) obj;
                kl5Var.i0(!kl5Var.H, true);
                pk7 pk7Var = kl5Var.r;
                boolean z2 = kl5Var.H;
                ValueAnimator valueAnimator = pk7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = pk7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                pk7Var.f = ofFloat;
                ofFloat.addUpdateListener(new bg0(pk7Var, (byte) 8));
                pk7Var.f.addListener(new wl4(pk7Var, z2, (byte) 14));
                pk7Var.f.setDuration(320L);
                pk7Var.f.setInterpolator(i63.h);
                pk7Var.f.start();
                return;
            case 15:
                ((uv5) obj).dismiss();
                return;
            case 16:
                ((mz5) obj).n0();
                return;
            case 17:
                ((m06) obj).performClick();
                return;
            case 18:
                z26 z26Var = (z26) obj;
                z26Var.x1 = mk7.w1(z26Var.a).n1(dc7.G1(z26Var.v1));
                z26Var.y1 = true;
                z26Var.dismiss();
                return;
            case 19:
                b36 b36Var = (b36) obj;
                b36Var.k1 = true;
                b36Var.dismiss();
                return;
            case 20:
                ((h36) obj).dismiss();
                return;
            case 21:
                ((nb5) obj).run();
                return;
            case 22:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList2 = launchActivity.G0;
                launchActivity.J0 = null;
                launchActivity.u0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (((Dialog) arrayList2.get(i)).isShowing()) {
                        ((Dialog) arrayList2.get(i)).dismiss();
                    }
                }
                arrayList2.clear();
                return;
            case 23:
                ((od6) obj).performClick();
                return;
            case 24:
                wc6 wc6Var = (wc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wc6Var.getParentActivity());
                String M0 = fj6.M0(2131745554, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = fj6.M0(2131745551, null);
                alertDialog$Builder.j(fj6.M0(2131745552, null), new mc6(wc6Var, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                wc6Var.showDialog(zeVar);
                return;
            case 25:
                ((if8) obj).p(!if8Var.j0, true);
                return;
            case 26:
                ((mk6) obj).J();
                return;
            case 27:
                final pn6 pn6Var = (pn6) obj;
                kp6 kp6Var = pn6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kp6Var.getParentActivity());
                String M02 = fj6.M0(2131745599, "RestorePasswordNoEmailTitle");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                zeVar2.X = fj6.M0(2131745603, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(fj6.M0(2131747363, null), new re() {
                    @Override
                    public final void u(ze zeVar3, int i2) {
                        byte b2 = r2;
                        pn6 pn6Var2 = pn6Var;
                        switch (b2) {
                            case 0:
                                pn6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                pn6Var2.H.f2(pn6Var2.r, pn6Var2.s, pn6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(fj6.M0(2131745645, null), new re() {
                    @Override
                    public final void u(ze zeVar3, int i2) {
                        byte b2 = r2;
                        pn6 pn6Var2 = pn6Var;
                        switch (b2) {
                            case 0:
                                pn6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                pn6Var2.H.f2(pn6Var2.r, pn6Var2.s, pn6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = kp6Var.showDialog(zeVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 28:
                yn6 yn6Var = (yn6) obj;
                kp6 kp6Var2 = yn6Var.K;
                if (kp6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(kp6Var2.getParentActivity());
                    String M03 = fj6.M0(2131745627, "ResetMyAccountWarning");
                    ze zeVar3 = alertDialog$Builder3.a;
                    zeVar3.V = M03;
                    zeVar3.X = fj6.M0(2131745625, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(fj6.M0(2131745626, "ResetMyAccountWarningReset"), new b96(yn6Var, (byte) 4));
                    alertDialog$Builder3.g(fj6.M0(2131752532, "Cancel"), null);
                    kp6Var2.showDialog(zeVar3);
                    return;
                }
                return;
            default:
                bo6 bo6Var = (bo6) obj;
                ex7.e().a(new ae0(bo6Var, (byte) 2), 315);
                Context context = bo6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = z21.h;
                ryh.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                if4 a = nqh.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new ao6(bo6Var, a, (byte) 0));
                return;
        }
    }
}
