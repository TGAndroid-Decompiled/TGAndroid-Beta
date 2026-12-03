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
public final class lu8 implements cn4, nd, lw7, ju8, cc9, ta4, b1b, hg5, gj7 {
    public final byte a;
    public final ProfileActivity b;

    public lu8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        RectF rectF = ProfileActivity.a7;
        this.b.J3();
    }

    @Override
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.b;
        qx8 qx8Var = profileActivity.e;
        if (qx8Var.x || qx8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = qf6.M0(2131752013, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752018, null);
        alertDialog$Builder.j(qf6.M0(2131752056, null), new lu8(profileActivity, (byte) 1));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        profileActivity.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
        return true;
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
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
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new tw(arrayList2, (byte) 13), new tw(profileActivity, (byte) 14), new bb8(profileActivity, arrayList2, hashSet, (byte) 13));
    }

    @Override
    public final void i(boolean z) {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        es7 notificationCenter = profileActivity.getNotificationCenter();
        int i = es7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(es7.J2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.a7;
                qx8 qx8Var = profileActivity.e;
                qx8Var.w.clear();
                ah7.e1().edit().remove("settingsSearchRecent2").commit();
                qx8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.getClass();
                mka.k = null;
                mka.l = null;
                mka.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 6:
                RectF rectF3 = ProfileActivity.a7;
                qw8 qw8Var = profileActivity.O;
                if (qw8Var != null) {
                    qw8Var.J();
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
    public final d9d p0(View view, d9d d9dVar) {
        RectF rectF = ProfileActivity.a7;
        int i = d9dVar.a.f(519).d;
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
            sla slaVar = profileActivity.O.b0;
            if (slaVar != null) {
                slaVar.setButtonOffset(profileActivity.Q6 + profileActivity.P6);
            }
        }
        return d9d.b;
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
    public final void f(TLRPC.User user) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
