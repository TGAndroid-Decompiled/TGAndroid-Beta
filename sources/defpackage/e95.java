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
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class e95 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public e95(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        yl8 yl8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                g95 g95Var = (g95) obj;
                g95Var.z0();
                g95Var.dismiss();
                return;
            case 1:
                ((ll5) obj).dismiss();
                return;
            case 2:
                ym5 ym5Var = (ym5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ym5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 3:
                ((fn5) obj).f(false);
                return;
            case 4:
                in5 in5Var = (in5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(in5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    in5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 5:
                vk5 vk5Var = (vk5) obj;
                vk5Var.A0(vk5Var.p1);
                vk5Var.dismiss();
                return;
            case 6:
                fl2 fl2Var = (fl2) obj;
                CheckBoxBase checkBoxBase = fl2Var.a;
                fl2Var.a(!checkBoxBase.q, true);
                pq7.f1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 7:
                mo5 mo5Var = (mo5) obj;
                mo5Var.d(mo5Var);
                return;
            case 8:
                ((oo5) obj).b.i1(19);
                return;
            case 9:
                ep5 ep5Var = ((cp5) obj).M;
                ep5Var.b0 = null;
                ep5Var.d0.b();
                ep5Var.h.b();
                ep5Var.t0();
                ep5Var.E0();
                return;
            case 10:
                jp5 jp5Var = (jp5) obj;
                m06 m06Var = jp5Var.P;
                if (jp5Var.x == null) {
                    z = false;
                }
                m06Var.n(z, new rb5(jp5Var, (byte) 17), new n1(jp5Var, (byte) 24), 0);
                jp5Var.T.I(0);
                jp5Var.T.L(43);
                jp5Var.f.d();
                return;
            case 11:
                ((wp5) obj).d.p0(null);
                return;
            case 12:
                ((iq5) obj).dismiss();
                return;
            case 13:
                fr5 fr5Var = (fr5) obj;
                fr5Var.h0(!fr5Var.H, true);
                sq7 sq7Var = fr5Var.r;
                boolean z2 = fr5Var.H;
                ValueAnimator valueAnimator = sq7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = sq7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                sq7Var.f = ofFloat;
                ofFloat.addUpdateListener(new xg0(sq7Var, (byte) 8));
                sq7Var.f.addListener(new yp4((byte) 14, sq7Var, z2));
                sq7Var.f.setDuration(320L);
                sq7Var.f.setInterpolator(m93.h);
                sq7Var.f.start();
                return;
            case 14:
                ((q16) obj).dismiss();
                return;
            case 15:
                ((g56) obj).m0();
                return;
            case 16:
                ((l66) obj).performClick();
                return;
            case 17:
                d96 d96Var = (d96) obj;
                d96Var.x1 = pq7.v1(d96Var.a).m1(fi7.F1(d96Var.v1));
                d96Var.y1 = true;
                d96Var.dismiss();
                return;
            case 18:
                f96 f96Var = (f96) obj;
                f96Var.k1 = true;
                f96Var.dismiss();
                return;
            case 19:
                ((l96) obj).dismiss();
                return;
            case 20:
                ((xf5) obj).run();
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.J1;
                ArrayList arrayList = launchActivity.G0;
                launchActivity.J0 = null;
                launchActivity.u0(new LanguageSelectActivity());
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((Dialog) arrayList.get(i)).isShowing()) {
                        ((Dialog) arrayList.get(i)).dismiss();
                    }
                }
                arrayList.clear();
                return;
            case 22:
                ((vj6) obj).performClick();
                return;
            case 23:
                cj6 cj6Var = (cj6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cj6Var.getParentActivity());
                String M0 = xo6.M0(2131745584, null);
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                efVar.V = xo6.M0(2131745581, null);
                alertDialog$Builder.j(xo6.M0(2131745582, null), new si6(cj6Var, (byte) 1));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                cj6Var.showDialog(efVar);
                return;
            case 24:
                ((yl8) obj).p(!yl8Var.j0, true);
                return;
            case 25:
                ((fq6) obj).J();
                return;
            case 26:
                final it6 it6Var = (it6) obj;
                ev6 ev6Var = it6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ev6Var.getParentActivity());
                String M02 = xo6.M0(2131745629, "RestorePasswordNoEmailTitle");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                efVar2.X = xo6.M0(2131745633, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(xo6.M0(2131747393, null), new we() {
                    @Override
                    public final void y(ef efVar3, int i2) {
                        byte b2 = r2;
                        it6 it6Var2 = it6Var;
                        switch (b2) {
                            case 0:
                                it6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                it6Var2.H.f2(it6Var2.r, it6Var2.s, it6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(xo6.M0(2131745675, null), new we() {
                    @Override
                    public final void y(ef efVar3, int i2) {
                        byte b2 = r2;
                        it6 it6Var2 = it6Var;
                        switch (b2) {
                            case 0:
                                it6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                it6Var2.H.f2(it6Var2.r, it6Var2.s, it6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = ev6Var.showDialog(efVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 27:
                rt6 rt6Var = (rt6) obj;
                ev6 ev6Var2 = rt6Var.K;
                if (ev6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ev6Var2.getParentActivity());
                    String M03 = xo6.M0(2131745657, "ResetMyAccountWarning");
                    ef efVar3 = alertDialog$Builder3.a;
                    efVar3.V = M03;
                    efVar3.X = xo6.M0(2131745655, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(xo6.M0(2131745656, "ResetMyAccountWarningReset"), new xs6(rt6Var, (byte) 1));
                    alertDialog$Builder3.g(xo6.M0(2131752532, "Cancel"), null);
                    ev6Var2.showDialog(efVar3);
                    return;
                }
                return;
            case 28:
                tt6 tt6Var = (tt6) obj;
                j38.e().a(new te0(tt6Var, (byte) 2), 315);
                Context context = tt6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = g41.h;
                zkf.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                hj4 a = ocf.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new x44(tt6Var, a, (byte) 28));
                return;
            default:
                yw6 yw6Var = (yw6) obj;
                yw6Var.P.c(yw6Var, true);
                return;
        }
    }
}
