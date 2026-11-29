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
public final class qr8 implements ol4, fe, st7, or8, k99, v94, dya, fe5, fh7 {
    public final byte a;
    public final ProfileActivity b;

    public qr8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void A(boolean z) {
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        op7 notificationCenter = profileActivity.getNotificationCenter();
        int i = op7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(op7.J2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        RectF rectF = ProfileActivity.e7;
        this.b.M3();
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        RectF rectF = ProfileActivity.e7;
        int i = t5dVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.U6 = i;
        FrameLayout frameLayout = profileActivity.D5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.U6 + profileActivity.T6;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.D5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.A1();
            xia xiaVar = profileActivity.O.b0;
            if (xiaVar != null) {
                xiaVar.setButtonOffset(profileActivity.U6 + profileActivity.T6);
            }
        }
        return t5d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.b;
        uu8 uu8Var = profileActivity.e;
        if (uu8Var.x || uu8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = nd6.M0(2131751989, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131751994, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new qr8(profileActivity, (byte) 1));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        profileActivity.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
        return true;
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.e7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new gx(arrayList2, (byte) 13), new gx(profileActivity, (byte) 14), new bd8(profileActivity, arrayList2, hashSet, (byte) 8));
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.E2 == null && !profileActivity.s2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.e7;
                uu8 uu8Var = profileActivity.e;
                uu8Var.w.clear();
                ye7.f1().edit().remove("settingsSearchRecent2").commit();
                uu8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.e7;
                profileActivity.getClass();
                rha.k = null;
                rha.l = null;
                rha.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            default:
                RectF rectF3 = ProfileActivity.e7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (d41.a(profileActivity)) {
                    d41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
