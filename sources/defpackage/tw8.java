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
public final class tw8 implements rn4, ud, ty7, rw8, vkc, oe9, za4, yh5, o3b, qk7 {
    public final byte a;
    public final ProfileActivity b;

    public tw8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        RectF rectF = ProfileActivity.s7;
        int i = kbdVar.a.f(519).d;
        ProfileActivity profileActivity = this.b;
        profileActivity.i7 = i;
        FrameLayout frameLayout = profileActivity.y5;
        if (frameLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            int i2 = profileActivity.i7 + profileActivity.h7;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                marginLayoutParams.bottomMargin = i2;
                profileActivity.y5.setLayoutParams(marginLayoutParams);
            }
        }
        if (profileActivity.O != null) {
            profileActivity.F1();
            aoa aoaVar = profileActivity.O.b0;
            if (aoaVar != null) {
                aoaVar.setButtonOffset(profileActivity.i7 + profileActivity.h7);
            }
        }
        return kbd.b;
    }

    @Override
    public final boolean d(int i, View view) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        e09 e09Var = profileActivity.e;
        if (e09Var.x || e09Var.w.isEmpty()) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
        String M0 = jh6.M0(2131752015, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752020, null);
        alertDialog$Builder.j(jh6.M0(2131752058, null), new tw8(profileActivity, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        profileActivity.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
        return true;
    }

    @Override
    public final void f(boolean z) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.J1 = (byte) 0;
        ru7 notificationCenter = profileActivity.getNotificationCenter();
        int i = ru7.s;
        notificationCenter.n(profileActivity, i);
        profileActivity.getNotificationCenter().k(i, new Object[0]);
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(ru7.L2, Long.valueOf(-profileActivity.F2.id), null, profileActivity.F2, Boolean.valueOf(z));
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        TLRPC.ChatParticipants chatParticipants;
        RectF rectF = ProfileActivity.s7;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        ProfileActivity profileActivity = this.b;
        TLRPC.ChatFull chatFull = profileActivity.v2;
        if (chatFull != null && (chatParticipants = chatFull.participants) != null && chatParticipants.participants != null) {
            for (int i2 = 0; i2 < profileActivity.v2.participants.participants.size(); i2++) {
                hashSet.add(Long.valueOf(profileActivity.v2.participants.participants.get(i2).user_id));
            }
        }
        profileActivity.getMessagesController().l(profileActivity.F2, profileActivity, arrayList, i, new cx(arrayList2, (byte) 13), new cx(profileActivity, (byte) 14), new p98(profileActivity, arrayList2, hashSet, (byte) 13));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        profileActivity.X1((Canvas) obj, profileActivity.a, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue());
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                e09 e09Var = profileActivity.e;
                e09Var.w.clear();
                li7.e1().edit().remove("settingsSearchRecent2").commit();
                e09Var.f();
                return;
            case 2:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                uma.k = null;
                uma.l = null;
                uma.x();
                profileActivity.getConnectionsManager().switchBackend(true);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.s7;
                sx8 sx8Var = profileActivity.O;
                if (sx8Var != null) {
                    sx8Var.J();
                    return;
                }
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getMessagesController().u(profileActivity.e1);
                if (m41.a(profileActivity)) {
                    m41.d(profileActivity, true).j();
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        RectF rectF = ProfileActivity.s7;
        this.b.U3();
    }

    @Override
    public final boolean run() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.E2 == null && !profileActivity.B2()) {
            return false;
        }
        return true;
    }

    @Override
    public final void g(TLRPC.User user) {
    }

    @Override
    public final void I(float f, int i) {
    }
}
