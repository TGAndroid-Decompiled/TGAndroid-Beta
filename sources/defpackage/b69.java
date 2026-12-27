package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
public final class b69 implements zs4, ve, s78, z59, eo9, ag4, reb, po5, rs7, qb9 {
    public final byte a;
    public final ProfileActivity b;

    public b69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        RectF rectF = ProfileActivity.o7;
        int i = w9fVar.a.f(519).d;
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
            uya uyaVar = profileActivity.R.O;
            if (uyaVar != null) {
                uyaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return w9f.b;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        RectF rectF = ProfileActivity.o7;
        this.b.g4();
    }

    @Override
    public final boolean e(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        m99 m99Var = profileActivity.e;
        if (m99Var.x || m99Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = qo6.M0(2131751979, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751984, null);
        alertDialog$Builder.j(qo6.M0(2131752022, null), new b69(profileActivity, (byte) 1));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        profileActivity.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
        return true;
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.o7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.y2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.y2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.y2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new ey(arrayList2, (byte) 13), new ey(profileActivity, (byte) 14), new m98(profileActivity, arrayList2, hashSet, (byte) 23));
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                m99 m99Var = profileActivity.e;
                m99Var.w.clear();
                kq7.g1().edit().remove("settingsSearchRecent2").commit();
                m99Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                pxa.k = null;
                pxa.l = null;
                pxa.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                a79 a79Var = profileActivity.R;
                if (a79Var != null) {
                    a79Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (x51.a(profileActivity)) {
                    x51.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        e38 notificationCenter = profileActivity.getNotificationCenter();
        int i = e38.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(e38.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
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
    public final void g(TLRPC.User user) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
