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
public final class h59 implements et4, we, a78, f59, kn9, fg4, ydb, uo5, hs7, va9 {
    public final byte a;
    public final ProfileActivity b;

    public h59(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        r89 r89Var = profileActivity.e;
        if (r89Var.x || r89Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = uo6.M0(2131751979, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131751984, null);
        alertDialog$Builder.j(uo6.M0(2131752022, null), new h59(profileActivity, (byte) 1));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        profileActivity.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
        return true;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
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
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new gy(arrayList2, (byte) 13), new gy(profileActivity, (byte) 14), new m98(profileActivity, arrayList2, hashSet, (byte) 22));
    }

    @Override
    public final void p(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        v28 notificationCenter = profileActivity.getNotificationCenter();
        int i = v28.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(v28.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override
    public final boolean mo5run() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.H2 == null && !profileActivity.K2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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
                r89 r89Var = profileActivity.e;
                r89Var.w.clear();
                cq7.g1().edit().remove("settingsSearchRecent2").commit();
                r89Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                xwa.k = null;
                xwa.l = null;
                xwa.z();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                g69 g69Var = profileActivity.R;
                if (g69Var != null) {
                    g69Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (b61.a(profileActivity)) {
                    b61.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        RectF rectF = ProfileActivity.o7;
        int i = ipdVar.a.f(519).d;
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
            dya dyaVar = profileActivity.R.O;
            if (dyaVar != null) {
                dyaVar.setButtonOffset(profileActivity.e7 + profileActivity.d7);
            }
        }
        return ipd.b;
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
