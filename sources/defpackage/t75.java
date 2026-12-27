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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class t75 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public t75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        tl8 tl8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                b85 b85Var = (b85) obj;
                LinkedHashMap linkedHashMap = b85Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    b85Var.dismiss();
                    b85Var.T1.c.a(arrayList);
                    return;
                }
                return;
            case 1:
                a95 a95Var = (a95) obj;
                a95Var.z0();
                a95Var.dismiss();
                return;
            case 2:
                ((cl5) obj).dismiss();
                return;
            case 3:
                pm5 pm5Var = (pm5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                pm5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 4:
                ((wm5) obj).f(false);
                return;
            case 5:
                zm5 zm5Var = (zm5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(zm5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    zm5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 6:
                mk5 mk5Var = (mk5) obj;
                mk5Var.A0(mk5Var.p1);
                mk5Var.dismiss();
                return;
            case 7:
                wk2 wk2Var = (wk2) obj;
                CheckBoxBase checkBoxBase = wk2Var.a;
                wk2Var.a(!checkBoxBase.q, true);
                kq7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 8:
                do5 do5Var = (do5) obj;
                do5Var.d(do5Var);
                return;
            case 9:
                ((fo5) obj).b.i1(19);
                return;
            case 10:
                vo5 vo5Var = ((to5) obj).M;
                vo5Var.b0 = null;
                vo5Var.d0.b();
                vo5Var.h.b();
                vo5Var.u0();
                vo5Var.E0();
                return;
            case 11:
                ap5 ap5Var = (ap5) obj;
                e06 e06Var = ap5Var.P;
                if (ap5Var.x == null) {
                    z = false;
                }
                e06Var.n(z, new lb5(ap5Var, (byte) 17), new n1(ap5Var, (byte) 24), 0);
                ap5Var.T.I(0);
                ap5Var.T.L(43);
                ap5Var.f.d();
                return;
            case 12:
                ((np5) obj).d.q0(null);
                return;
            case 13:
                ((zp5) obj).dismiss();
                return;
            case 14:
                wq5 wq5Var = (wq5) obj;
                wq5Var.i0(!wq5Var.H, true);
                nq7 nq7Var = wq5Var.r;
                boolean z2 = wq5Var.H;
                ValueAnimator valueAnimator = nq7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = nq7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                nq7Var.f = ofFloat;
                ofFloat.addUpdateListener(new ug0(nq7Var, (byte) 8));
                nq7Var.f.addListener(new pp4((byte) 14, nq7Var, z2));
                nq7Var.f.setDuration(320L);
                nq7Var.f.setInterpolator(d93.h);
                nq7Var.f.start();
                return;
            case 15:
                ((i16) obj).dismiss();
                return;
            case 16:
                ((y46) obj).n0();
                return;
            case 17:
                ((d66) obj).performClick();
                return;
            case 18:
                v86 v86Var = (v86) obj;
                v86Var.x1 = kq7.w1(v86Var.a).n1(vh7.F1(v86Var.v1));
                v86Var.y1 = true;
                v86Var.dismiss();
                return;
            case 19:
                x86 x86Var = (x86) obj;
                x86Var.k1 = true;
                x86Var.dismiss();
                return;
            case 20:
                ((d96) obj).dismiss();
                return;
            case 21:
                ((pf5) obj).run();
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
                ((pj6) obj).performClick();
                return;
            case 24:
                wi6 wi6Var = (wi6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wi6Var.getParentActivity());
                String M0 = qo6.M0(2131745587, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = qo6.M0(2131745584, null);
                alertDialog$Builder.j(qo6.M0(2131745585, null), new mi6(wi6Var, (byte) 1));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                wi6Var.showDialog(dfVar);
                return;
            case 25:
                ((tl8) obj).p(!tl8Var.j0, true);
                return;
            case 26:
                ((yp6) obj).J();
                return;
            case 27:
                final bt6 bt6Var = (bt6) obj;
                xu6 xu6Var = bt6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xu6Var.getParentActivity());
                String M02 = qo6.M0(2131745632, "RestorePasswordNoEmailTitle");
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                dfVar2.X = qo6.M0(2131745636, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(qo6.M0(2131747396, null), new ve() {
                    @Override
                    public final void o(df dfVar3, int i2) {
                        byte b2 = r2;
                        bt6 bt6Var2 = bt6Var;
                        switch (b2) {
                            case 0:
                                bt6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                bt6Var2.H.f2(bt6Var2.r, bt6Var2.s, bt6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(qo6.M0(2131745678, null), new ve() {
                    @Override
                    public final void o(df dfVar3, int i2) {
                        byte b2 = r2;
                        bt6 bt6Var2 = bt6Var;
                        switch (b2) {
                            case 0:
                                bt6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                bt6Var2.H.f2(bt6Var2.r, bt6Var2.s, bt6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = xu6Var.showDialog(dfVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 28:
                kt6 kt6Var = (kt6) obj;
                xu6 xu6Var2 = kt6Var.K;
                if (xu6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(xu6Var2.getParentActivity());
                    String M03 = qo6.M0(2131745660, "ResetMyAccountWarning");
                    df dfVar3 = alertDialog$Builder3.a;
                    dfVar3.V = M03;
                    dfVar3.X = qo6.M0(2131745658, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(qo6.M0(2131745659, "ResetMyAccountWarningReset"), new cs6(kt6Var, (byte) 2));
                    alertDialog$Builder3.g(qo6.M0(2131752532, "Cancel"), null);
                    xu6Var2.showDialog(dfVar3);
                    return;
                }
                return;
            default:
                mt6 mt6Var = (mt6) obj;
                e38.e().a(new re0(mt6Var, (byte) 2), 315);
                Context context = mt6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = a41.h;
                g4h.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                aj4 a = yvg.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new j04(mt6Var, a, (byte) 29));
                return;
        }
    }
}
