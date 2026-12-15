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
        w06 w06Var;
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
                ox3 ox3Var = (ox3) obj2;
                hj5 hj5Var = (hj5) obj;
                if (motionEvent.getAction() == 0) {
                    rx3 rx3Var = ox3Var.f;
                    rx3Var.c.s(rx3Var.b.V(hj5Var));
                }
                return false;
            case 3:
                hz3 hz3Var = (hz3) obj2;
                iz2 e = iz2.e();
                cv cvVar = hz3Var.b;
                ez3 ez3Var = hz3Var.f;
                yz3 yz3Var = hz3Var.r;
                int i7 = yz3.y1;
                return e.i(motionEvent, cvVar, (u) obj, ez3Var, yz3Var.H0);
            case 4:
                j14 j14Var = (j14) obj2;
                return iz2.e().i(motionEvent, j14Var.m1, (b82) obj, j14Var.D1, j14Var.H0);
            case 5:
                fl4 fl4Var = (fl4) obj2;
                bl4 bl4Var = (bl4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.V(bl4Var));
                }
                return false;
            case 6:
                o98 o98Var = (o98) obj2;
                Context context = (Context) obj;
                if (o98Var.getParentActivity() == null) {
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
                        M0 = fi6.M0(2131747109, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = fi6.M0(2131747110, null);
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
                    AlertDialog$Builder w = dk.w(context, i, i3, i2, i4, i6, i5, M0, z, new wf(o98Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(fi6.M0(2131747107, null), new et6(o98Var, editTextBoldCursor, (byte) 15));
                    }
                    o98Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return true;
                }
            case 7:
                pjc pjcVar = (pjc) obj2;
                kdb kdbVar = (kdb) obj;
                if (motionEvent.getAction() == 0 && (w06Var = pjcVar.i3) != null) {
                    w06Var.s(pjcVar.V(kdbVar));
                }
                return false;
            default:
                return ((uob) obj2).g((dc9) obj, motionEvent);
        }
    }
}
