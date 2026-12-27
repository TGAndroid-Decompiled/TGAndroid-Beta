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
        e76 e76Var;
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
                    RectF rectF = an.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                x40 x40Var = (x40) obj2;
                z40 z40Var = (z40) obj;
                if (motionEvent.getAction() == 0) {
                    y40 y40Var = x40Var.n;
                    y40Var.z1.s(y40Var.q1.W(z40Var));
                }
                return false;
            case 2:
                g14 g14Var = (g14) obj2;
                dp5 dp5Var = (dp5) obj;
                if (motionEvent.getAction() == 0) {
                    j14 j14Var = g14Var.f;
                    j14Var.c.s(j14Var.b.W(dp5Var));
                }
                return false;
            case 3:
                h34 h34Var = (h34) obj2;
                h13 e = h13.e();
                cw cwVar = h34Var.b;
                d34 d34Var = h34Var.f;
                y34 y34Var = h34Var.r;
                int i7 = y34.B1;
                return e.i(motionEvent, cwVar, (t) obj, d34Var, y34Var.K0);
            case 4:
                i54 i54Var = (i54) obj2;
                return h13.e().i(motionEvent, i54Var.p1, (u92) obj, i54Var.G1, i54Var.K0);
            case 5:
                xp4 xp4Var = (xp4) obj2;
                tp4 tp4Var = (tp4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = xp4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(tp4Var));
                }
                return false;
            case 6:
                rh8 rh8Var = (rh8) obj2;
                Context context = (Context) obj;
                if (rh8Var.getParentActivity() == null) {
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
                        M0 = qo6.M0(2131747032, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = qo6.M0(2131747033, null);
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
                    AlertDialog$Builder w = dl.w(context, i, i3, i2, i4, i6, i5, M0, z, new wg(rh8Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(qo6.M0(2131747030, null), new tt6(rh8Var, editTextBoldCursor, (byte) 18));
                    }
                    rh8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return true;
                }
            case 7:
                cee ceeVar = (cee) obj2;
                zmb zmbVar = (zmb) obj;
                if (motionEvent.getAction() == 0 && (e76Var = ceeVar.k3) != null) {
                    e76Var.s(ceeVar.W(zmbVar));
                }
                return false;
            default:
                return ((czb) obj2).g((ig9) obj, motionEvent);
        }
    }
}
