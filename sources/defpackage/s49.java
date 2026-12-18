package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
public final class s49 implements as4, wd, i68, q49, wvc, rm9, df4, rn5, adb, jr7 {
    public final byte a;
    public final ProfileActivity b;

    public s49(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        RectF rectF = ProfileActivity.v7;
        int i = codVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.l7 = i;
        FrameLayout frameLayout = profileActivity.B5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.l7 + profileActivity.k7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.B5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.R != null) {
            profileActivity.M1();
            mxa mxaVar = profileActivity.R.O;
            if (mxaVar != null) {
                mxaVar.setButtonOffset(profileActivity.l7 + profileActivity.k7);
            }
        }
        return cod.b;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        RectF rectF = ProfileActivity.v7;
        this.b.b4();
    }

    @Override
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.b;
        e89 e89Var = profileActivity.e;
        if (e89Var.x || e89Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
        String M0 = on6.M0(2131752015, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752020, null);
        alertDialog$Builder.j(on6.M0(2131752058, null), new s49(profileActivity, (byte) 1));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        profileActivity.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
        return true;
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.v7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.y2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.y2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.y2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.I2, profileActivity, arrayList, i, new fx(arrayList2, (byte) 13), new fx(profileActivity, (byte) 14), new yf8(profileActivity, arrayList2, hashSet, (byte) 18));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.b;
        profileActivity.e2((Canvas) obj, profileActivity.a, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue());
    }

    @Override
    public final void m(boolean z) {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.b;
        profileActivity.M1 = (byte) 0;
        v18 notificationCenter = profileActivity.getNotificationCenter();
        int i = v18.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(v18.L2, Long.valueOf(-profileActivity.I2.id), null, profileActivity.I2, Boolean.valueOf(z));
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.v7;
                e89 e89Var = profileActivity.e;
                e89Var.w.clear();
                ep7.e1().edit().remove("settingsSearchRecent2").commit();
                e89Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.v7;
                profileActivity.getClass();
                hwa.k = null;
                hwa.l = null;
                hwa.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.v7;
                s59 s59Var = profileActivity.R;
                if (s59Var != null) {
                    s59Var.I();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.v7;
                profileActivity.getMessagesController().u(profileActivity.h1);
                if (d51.a(profileActivity)) {
                    d51.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean mo23run() {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.H2 == null && !profileActivity.I2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
