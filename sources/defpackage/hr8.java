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
public final class hr8 implements gl4, ed, it7, fr8, b99, b94, wxa, jd5, jg7 {
    public final byte a;
    public final ProfileActivity b;

    public hr8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void A(boolean z) {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        ep7 notificationCenter = profileActivity.getNotificationCenter();
        int i = ep7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(ep7.K2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        RectF rectF = ProfileActivity.Z6;
        int i = i5dVar.a.f(519).d;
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
            profileActivity.y1();
            pia piaVar = profileActivity.O.b0;
            if (piaVar != null) {
                piaVar.setButtonOffset(profileActivity.P6 + profileActivity.O6);
            }
        }
        return i5d.b;
    }

    @Override
    public final boolean e(int i, View view) {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        lu8 lu8Var = profileActivity.e;
        if (lu8Var.x || lu8Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = sc6.M0(2131752013, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752018, null);
        alertDialog$Builder.j(sc6.M0(2131752056, null), new hr8(profileActivity, (byte) 1));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        profileActivity.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
        return true;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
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
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new gw(arrayList2, (byte) 13), new gw(profileActivity, (byte) 14), new a88(profileActivity, arrayList2, hashSet, (byte) 13));
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.E2 == null && !profileActivity.p2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        RectF rectF = ProfileActivity.Z6;
        this.b.I3();
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                lu8 lu8Var = profileActivity.e;
                lu8Var.w.clear();
                ce7.e1().edit().remove("settingsSearchRecent2").commit();
                lu8Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                kha.k = null;
                kha.l = null;
                kha.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            default:
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (e31.a(profileActivity)) {
                    e31.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(TLRPC.User user) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
