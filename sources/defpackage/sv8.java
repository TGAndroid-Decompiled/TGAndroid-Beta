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
public final class sv8 implements mn4, nd, ux7, qv8, jd9, sa4, o2b, og5, rj7 {
    public final byte a;
    public final ProfileActivity b;

    public sv8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        RectF rectF = ProfileActivity.a7;
        this.b.J3();
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        RectF rectF = ProfileActivity.a7;
        int i = tadVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.Q6 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.Q6 + profileActivity.P6;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.z1();
            ana anaVar = profileActivity.O.b0;
            if (anaVar != null) {
                anaVar.setButtonOffset(profileActivity.Q6 + profileActivity.P6);
            }
        }
        return tad.b;
    }

    @Override
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.b;
        xy8 xy8Var = profileActivity.e;
        if (xy8Var.x || xy8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = ag6.M0(2131752013, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131752018, null);
        alertDialog$Builder.j(ag6.M0(2131752056, null), new sv8(profileActivity, (byte) 1));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        profileActivity.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, null);
        }
        return true;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.a7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new tw(arrayList2, (byte) 13), new tw(profileActivity, (byte) 14), new bc8(profileActivity, arrayList2, hashSet, (byte) 14));
    }

    @Override
    public final void g(boolean z) {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        rt7 notificationCenter = profileActivity.getNotificationCenter();
        int i = rt7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(rt7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.a7;
                xy8 xy8Var = profileActivity.e;
                xy8Var.w.clear();
                kh7.e1().edit().remove("settingsSearchRecent2").commit();
                xy8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.getClass();
                tla.k = null;
                tla.l = null;
                tla.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.a7;
                wx8 wx8Var = profileActivity.O;
                if (wx8Var != null) {
                    wx8Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.a7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (c41.a(profileActivity)) {
                    c41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.E2 == null && !profileActivity.q2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
