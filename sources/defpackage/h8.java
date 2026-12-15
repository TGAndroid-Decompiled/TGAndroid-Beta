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
        b16 b16Var;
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
                    RectF rectF = bm.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                o30 o30Var = (o30) obj2;
                q30 q30Var = (q30) obj;
                if (motionEvent.getAction() == 0) {
                    p30 p30Var = o30Var.n;
                    p30Var.w1.s(p30Var.n1.V(q30Var));
                }
                return false;
            case 2:
                rx3 rx3Var = (rx3) obj2;
                mj5 mj5Var = (mj5) obj;
                if (motionEvent.getAction() == 0) {
                    ux3 ux3Var = rx3Var.f;
                    ux3Var.c.s(ux3Var.b.V(mj5Var));
                }
                return false;
            case 3:
                kz3 kz3Var = (kz3) obj2;
                iz2 e = iz2.e();
                cv cvVar = kz3Var.b;
                hz3 hz3Var = kz3Var.f;
                b04 b04Var = kz3Var.r;
                int i7 = b04.y1;
                return e.i(motionEvent, cvVar, (u) obj, hz3Var, b04Var.H0);
            case 4:
                m14 m14Var = (m14) obj2;
                return iz2.e().i(motionEvent, m14Var.m1, (b82) obj, m14Var.D1, m14Var.H0);
            case 5:
                il4 il4Var = (il4) obj2;
                el4 el4Var = (el4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = il4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.V(el4Var));
                }
                return false;
            case 6:
                u98 u98Var = (u98) obj2;
                Context context = (Context) obj;
                if (u98Var.getParentActivity() == null) {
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
                        M0 = ki6.M0(2131747109, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = ki6.M0(2131747110, null);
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
                    AlertDialog$Builder w = dk.w(context, i, i3, i2, i4, i6, i5, M0, z, new wf(u98Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(ki6.M0(2131747107, null), new jt6(u98Var, editTextBoldCursor, (byte) 15));
                    }
                    u98Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return true;
                }
            case 7:
                akc akcVar = (akc) obj2;
                qdb qdbVar = (qdb) obj;
                if (motionEvent.getAction() == 0 && (b16Var = akcVar.i3) != null) {
                    b16Var.s(akcVar.V(qdbVar));
                }
                return false;
            default:
                return ((hpb) obj2).g((jc9) obj, motionEvent);
        }
    }
}
