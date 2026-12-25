package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
public final class h8 implements View.OnTouchListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public h8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        int i6;
        j76 j76Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                o8 o8Var = (o8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = cn.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                z40 z40Var = (z40) obj2;
                b50 b50Var = (b50) obj;
                if (motionEvent.getAction() == 0) {
                    a50 a50Var = z40Var.n;
                    a50Var.z1.s(a50Var.q1.W(b50Var));
                }
                return false;
            case 2:
                j14 j14Var = (j14) obj2;
                ip5 ip5Var = (ip5) obj;
                if (motionEvent.getAction() == 0) {
                    m14 m14Var = j14Var.f;
                    m14Var.c.s(m14Var.b.W(ip5Var));
                }
                return false;
            case 3:
                k34 k34Var = (k34) obj2;
                n13 e = n13.e();
                ew ewVar = k34Var.b;
                g34 g34Var = k34Var.f;
                b44 b44Var = k34Var.r;
                int i7 = b44.B1;
                return e.i(motionEvent, ewVar, (t) obj, g34Var, b44Var.K0);
            case 4:
                m54 m54Var = (m54) obj2;
                return n13.e().i(motionEvent, m54Var.p1, (z92) obj, m54Var.G1, m54Var.K0);
            case 5:
                eq4 eq4Var = (eq4) obj2;
                aq4 aq4Var = (aq4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = eq4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(aq4Var));
                }
                return false;
            case 6:
                wg8 wg8Var = (wg8) obj2;
                Context context = (Context) obj;
                if (wg8Var.getParentActivity() == null) {
                    return false;
                }
                if (motionEvent.getAction() != 1) {
                    return true;
                }
                Calendar calendar = Calendar.getInstance();
                calendar.get(1);
                calendar.get(2);
                calendar.get(5);
                try {
                    EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                    int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                    if (intValue == 8) {
                        i2 = 0;
                        M0 = uo6.M0(2131747032, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = uo6.M0(2131747033, null);
                        i3 = 0;
                    }
                    String[] split = editTextBoldCursor.getText().toString().split("\\.");
                    if (split.length == 3) {
                        i4 = Utilities.z(split[0]).intValue();
                        i6 = Utilities.z(split[1]).intValue();
                        i5 = Utilities.z(split[2]).intValue();
                    } else {
                        i4 = -1;
                        i5 = -1;
                        i6 = -1;
                    }
                    if (intValue == 8) {
                        z = true;
                    }
                    AlertDialog$Builder w = el.w(context, i, i3, i2, i4, i6, i5, M0, z, new xg(wg8Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(uo6.M0(2131747030, null), new tu6(wg8Var, editTextBoldCursor, (byte) 17));
                    }
                    wg8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return true;
                }
            case 7:
                ptc ptcVar = (ptc) obj2;
                hmb hmbVar = (hmb) obj;
                if (motionEvent.getAction() == 0 && (j76Var = ptcVar.k3) != null) {
                    j76Var.s(ptcVar.W(hmbVar));
                }
                return false;
            default:
                return ((cyb) obj2).g((nf9) obj, motionEvent);
        }
    }
}
