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
public final class s35 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public s35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        qd8 qd8Var;
        byte b = this.a;
        float f = 0.0f;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                z35 z35Var = (z35) obj;
                LinkedHashMap linkedHashMap = z35Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList(linkedHashMap.values());
                    z35Var.dismiss();
                    ((fs0) z35Var.T1.b).a(arrayList);
                    return;
                }
                return;
            case 1:
                yt1 yt1Var = (yt1) obj;
                switch (yt1Var.k1) {
                    case 0:
                        yv1 yv1Var = (yv1) yt1Var.l1;
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            undoView.j(75, 0L, null);
                            yv1Var.getMessagesController().C4(yv1Var.q6, "CONVERT_GIGAGROUP");
                            break;
                        }
                        break;
                }
                yt1Var.dismiss();
                return;
            case 2:
                ((zf5) obj).dismiss();
                return;
            case 3:
                lh5 lh5Var = (lh5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                lh5Var.R.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            case 4:
                ((rh5) obj).f(false);
                return;
            case 5:
                th5 th5Var = (th5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    Intent action = new Intent(th5Var.getContext(), LaunchActivity.class).setAction("voip_chat");
                    action.putExtra("currentAccount", VoIPService.getSharedInstance().getAccount());
                    th5Var.getContext().startActivity(action);
                    return;
                }
                return;
            case 6:
                nf5 nf5Var = (nf5) obj;
                nf5Var.z0(nf5Var.p1);
                nf5Var.dismiss();
                return;
            case 7:
                ji2 ji2Var = (ji2) obj;
                CheckBoxBase checkBoxBase = ji2Var.a;
                ji2Var.a(!checkBoxBase.q, true);
                gj7.g1().edit().putBoolean("callmiconstart", checkBoxBase.q).apply();
                return;
            case 8:
                si5 si5Var = (si5) obj;
                si5Var.d(si5Var);
                return;
            case 9:
                ((ui5) obj).b.i1(19);
                return;
            case 10:
                jj5 jj5Var = ((hj5) obj).M;
                jj5Var.b0 = null;
                jj5Var.d0.b();
                jj5Var.h.b();
                jj5Var.u0();
                jj5Var.E0();
                return;
            case 11:
                nj5 nj5Var = (nj5) obj;
                ou5 ou5Var = nj5Var.P;
                if (nj5Var.x == null) {
                    z = false;
                }
                ou5Var.n(z, new r45(nj5Var, (byte) 19), new n1(nj5Var, (byte) 24), 0);
                nj5Var.T.I(0);
                nj5Var.T.L(43);
                nj5Var.f.d();
                return;
            case 12:
                ((ak5) obj).d.q0(null);
                return;
            case 13:
                ((lk5) obj).dismiss();
                return;
            case 14:
                il5 il5Var = (il5) obj;
                il5Var.i0(!il5Var.H, true);
                jj7 jj7Var = il5Var.r;
                boolean z2 = il5Var.H;
                ValueAnimator valueAnimator = jj7Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f2 = jj7Var.e;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                jj7Var.f = ofFloat;
                ofFloat.addUpdateListener(new bg0(jj7Var, (byte) 8));
                jj7Var.f.addListener(new vl4(jj7Var, z2, (byte) 14));
                jj7Var.f.setDuration(320L);
                jj7Var.f.setInterpolator(h63.h);
                jj7Var.f.start();
                return;
            case 15:
                ((sv5) obj).dismiss();
                return;
            case 16:
                ((kz5) obj).n0();
                return;
            case 17:
                ((l06) obj).performClick();
                return;
            case 18:
                y26 y26Var = (y26) obj;
                y26Var.x1 = gj7.w1(y26Var.a).n1(xa7.G1(y26Var.v1));
                y26Var.y1 = true;
                y26Var.dismiss();
                return;
            case 19:
                a36 a36Var = (a36) obj;
                a36Var.k1 = true;
                a36Var.dismiss();
                return;
            case 20:
                ((g36) obj).dismiss();
                return;
            case 21:
                ((lb5) obj).run();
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
                ((kd6) obj).performClick();
                return;
            case 24:
                sc6 sc6Var = (sc6) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sc6Var.getParentActivity());
                String M0 = ki6.M0(2131745587, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = ki6.M0(2131745584, null);
                alertDialog$Builder.j(ki6.M0(2131745585, null), new ic6(sc6Var, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                sc6Var.showDialog(zeVar);
                return;
            case 25:
                ((qd8) obj).p(!qd8Var.j0, true);
                return;
            case 26:
                ((rj6) obj).J();
                return;
            case 27:
                final tm6 tm6Var = (tm6) obj;
                po6 po6Var = tm6Var.H;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(po6Var.getParentActivity());
                String M02 = ki6.M0(2131745632, "RestorePasswordNoEmailTitle");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                zeVar2.X = ki6.M0(2131745636, "RestoreEmailTroubleText");
                alertDialog$Builder2.j(ki6.M0(2131747396, null), new re() {
                    @Override
                    public final void u(ze zeVar3, int i2) {
                        byte b2 = r2;
                        tm6 tm6Var2 = tm6Var;
                        switch (b2) {
                            case 0:
                                tm6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                tm6Var2.H.f2(tm6Var2.r, tm6Var2.s, tm6Var2.w);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ki6.M0(2131745678, null), new re() {
                    @Override
                    public final void u(ze zeVar3, int i2) {
                        byte b2 = r2;
                        tm6 tm6Var2 = tm6Var;
                        switch (b2) {
                            case 0:
                                tm6Var2.H.a2(6, true, new Bundle(), true);
                                return;
                            default:
                                tm6Var2.H.f2(tm6Var2.r, tm6Var2.s, tm6Var2.w);
                                return;
                        }
                    }
                });
                Dialog showDialog = po6Var.showDialog(zeVar2);
                if (showDialog != null) {
                    showDialog.setCanceledOnTouchOutside(false);
                    showDialog.setCancelable(false);
                    return;
                }
                return;
            case 28:
                cn6 cn6Var = (cn6) obj;
                po6 po6Var2 = cn6Var.K;
                if (po6Var2.Z.getTag() == null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(po6Var2.getParentActivity());
                    String M03 = ki6.M0(2131745660, "ResetMyAccountWarning");
                    ze zeVar3 = alertDialog$Builder3.a;
                    zeVar3.V = M03;
                    zeVar3.X = ki6.M0(2131745658, "ResetMyAccountWarningText");
                    alertDialog$Builder3.j(ki6.M0(2131745659, "ResetMyAccountWarningReset"), new vl6(cn6Var, (byte) 2));
                    alertDialog$Builder3.g(ki6.M0(2131752532, "Cancel"), null);
                    po6Var2.showDialog(zeVar3);
                    return;
                }
                return;
            default:
                en6 en6Var = (en6) obj;
                yv7.e().a(new ae0(en6Var, (byte) 2), 315);
                Context context = en6Var.getContext();
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                String str2 = y21.h;
                dvh.f(str2);
                hashSet.add(GoogleSignInOptions.x);
                if (hashSet.contains(GoogleSignInOptions.I)) {
                    Scope scope = GoogleSignInOptions.H;
                    if (hashSet.contains(scope)) {
                        hashSet.remove(scope);
                    }
                }
                hashSet.add(GoogleSignInOptions.y);
                hf4 a = umh.a(context, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str2, null, hashMap, null));
                a.k().addOnCompleteListener(new ix3(en6Var, a, (byte) 29));
                return;
        }
    }
}
