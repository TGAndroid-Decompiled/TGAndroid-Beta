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
public final class nx8 implements bp4, re, c08, lx8, af9, kc4, n3b, dj5, ol7, v29 {
    public final byte a;
    public final ProfileActivity b;

    public nx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        RectF rectF = ProfileActivity.o7;
        this.b.g4();
    }

    @Override
    public final boolean f(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        s09 s09Var = profileActivity.e;
        if (s09Var.x || s09Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = ki6.M0(2131751979, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751984, null);
        alertDialog$Builder.j(ki6.M0(2131752022, null), new nx8(profileActivity, (byte) 1));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        profileActivity.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
        return true;
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        lwb lwbVar;
        RectF rectF = ProfileActivity.o7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        vub vubVar = profileActivity.y2;
        if (vubVar != null && (lwbVar = vubVar.participants) != null && lwbVar.participants != null) {
            for (int i2 = 0; i2 < profileActivity.y2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.y2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new px(arrayList2, (byte) 13), new px(profileActivity, (byte) 14), new o28(profileActivity, arrayList2, hashSet, (byte) 22));
    }

    @Override
    public final void n(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        yv7 notificationCenter = profileActivity.getNotificationCenter();
        int i = yv7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(yv7.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        RectF rectF = ProfileActivity.o7;
        int i = g0gVar.a.f(519).d;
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
            loa loaVar = profileActivity.R.O;
            if (loaVar != null) {
                loaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return g0g.b;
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
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                s09 s09Var = profileActivity.e;
                s09Var.w.clear();
                gj7.g1().edit().remove("settingsSearchRecent2").commit();
                s09Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                fna.k = null;
                fna.l = null;
                fna.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                my8 my8Var = profileActivity.R;
                if (my8Var != null) {
                    my8Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (u41.a(profileActivity)) {
                    u41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(qzc qzcVar) {
    }

    @Override
    public final void a0(float f, int i) {
    }
}
