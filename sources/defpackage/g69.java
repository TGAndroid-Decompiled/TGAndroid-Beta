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
public final class g69 implements gt4, we, x78, e69, ko9, hg4, xeb, yo5, vs7, ub9 {
    public final byte a;
    public final ProfileActivity b;

    public g69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        RectF rectF = ProfileActivity.o7;
        int i = rqdVar.a.f(519).d;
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
            dza dzaVar = profileActivity.R.O;
            if (dzaVar != null) {
                dzaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return rqd.b;
    }

    @Override
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        q99 q99Var = profileActivity.e;
        if (q99Var.x || q99Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = xo6.M0(2131751979, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131751984, null);
        alertDialog$Builder.j(xo6.M0(2131752022, null), new g69(profileActivity, (byte) 1));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        profileActivity.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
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
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new gy(arrayList2, (byte) 13), new gy(profileActivity, (byte) 14), new r98(profileActivity, arrayList2, hashSet, (byte) 23));
    }

    @Override
    public final void p(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        j38 notificationCenter = profileActivity.getNotificationCenter();
        int i = j38.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(j38.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override
    public final boolean mo9run() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.H2 == null && !profileActivity.K2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        RectF rectF = ProfileActivity.o7;
        this.b.g4();
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                q99 q99Var = profileActivity.e;
                q99Var.w.clear();
                pq7.f1().edit().remove("settingsSearchRecent2").commit();
                q99Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                yxa.k = null;
                yxa.l = null;
                yxa.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                f79 f79Var = profileActivity.R;
                if (f79Var != null) {
                    f79Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (d61.a(profileActivity)) {
                    d61.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
