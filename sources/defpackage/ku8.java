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
public final class ku8 implements bn4, md, kw7, iu8, bc9, sa4, a1b, fg5, fj7 {
    public final byte a;
    public final ProfileActivity b;

    public ku8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        RectF rectF = ProfileActivity.Z6;
        this.b.J3();
    }

    @Override
    public final boolean c(int i, View view) {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        ox8 ox8Var = profileActivity.e;
        if (ox8Var.x || ox8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = of6.M0(2131752013, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131752018, null);
        alertDialog$Builder.j(of6.M0(2131752056, null), new ku8(profileActivity, (byte) 1));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        profileActivity.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
        return true;
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.Z6;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new sw(arrayList2, (byte) 13), new sw(profileActivity, (byte) 14), new ab8(profileActivity, arrayList2, hashSet, (byte) 13));
    }

    @Override
    public final void i(boolean z) {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        ds7 notificationCenter = profileActivity.getNotificationCenter();
        int i = ds7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(ds7.J2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                ox8 ox8Var = profileActivity.e;
                ox8Var.w.clear();
                yg7.e1().edit().remove("settingsSearchRecent2").commit();
                ox8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                lka.k = null;
                lka.l = null;
                lka.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            default:
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (b41.a(profileActivity)) {
                    b41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        RectF rectF = ProfileActivity.Z6;
        int i = d9dVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.P6 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.P6 + profileActivity.O6;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.z1();
            qla qlaVar = profileActivity.O.b0;
            if (qlaVar != null) {
                qlaVar.setButtonOffset(profileActivity.P6 + profileActivity.O6);
            }
        }
        return d9d.b;
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.Z6;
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
