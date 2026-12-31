package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
public final class eu8 implements qm4, te, lx7, cu8, hb9, ka4, kya, gg5, ni7, hz8 {
    public final byte a;
    public final ProfileActivity b;

    public eu8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        RectF rectF = ProfileActivity.o7;
        this.b.g4();
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        RectF rectF = ProfileActivity.o7;
        int i = qbgVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.e7 = i;
        FrameLayout frameLayout = profileActivity.H5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.e7 + profileActivity.d7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.H5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.R != null) {
            profileActivity.M1();
            sja sjaVar = profileActivity.R.O;
            if (sjaVar != null) {
                sjaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return qbg.b;
    }

    @Override
    public final boolean f(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        gx8 gx8Var = profileActivity.e;
        if (gx8Var.x || gx8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = rf6.M0(2131751979, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751984, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new eu8(profileActivity, (byte) 1));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        profileActivity.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
        return true;
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        rsb rsbVar;
        RectF rectF = ProfileActivity.o7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        lqb lqbVar = profileActivity.y2;
        if (lqbVar != null && (rsbVar = lqbVar.participants) != null && rsbVar.participants != null) {
            for (int i2 = 0; i2 < profileActivity.y2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.y2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new lx(arrayList2, (byte) 13), new lx(profileActivity, (byte) 14), new ky7(profileActivity, arrayList2, hashSet, (byte) 25));
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                gx8 gx8Var = profileActivity.e;
                gx8Var.w.clear();
                gg7.g1().edit().remove("settingsSearchRecent2").commit();
                gx8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                oia.k = null;
                oia.l = null;
                oia.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                dv8 dv8Var = profileActivity.R;
                if (dv8Var != null) {
                    dv8Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (j41.a(profileActivity)) {
                    j41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.H2 == null && !profileActivity.K2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void s(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        ws7 notificationCenter = profileActivity.getNotificationCenter();
        int i = ws7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(ws7.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override
    public final void e(s8d s8dVar) {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
