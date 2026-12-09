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
        boolean z;
        int i;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        int i6;
        c06 c06Var;
        byte b = this.a;
        boolean z2 = false;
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
                p30 p30Var = (p30) obj2;
                r30 r30Var = (r30) obj;
                if (motionEvent.getAction() == 0) {
                    q30 q30Var = p30Var.n;
                    q30Var.w1.s(q30Var.n1.U(r30Var));
                }
                return false;
            case 2:
                cx3 cx3Var = (cx3) obj2;
                ni5 ni5Var = (ni5) obj;
                if (motionEvent.getAction() == 0) {
                    fx3 fx3Var = cx3Var.f;
                    fx3Var.c.s(fx3Var.b.U(ni5Var));
                }
                return false;
            case 3:
                vy3 vy3Var = (vy3) obj2;
                yy2 e = yy2.e();
                cv cvVar = vy3Var.b;
                sy3 sy3Var = vy3Var.f;
                mz3 mz3Var = vy3Var.r;
                int i7 = mz3.y1;
                return e.i(motionEvent, cvVar, (u) obj, sy3Var, mz3Var.H0);
            case 4:
                y04 y04Var = (y04) obj2;
                return yy2.e().i(motionEvent, y04Var.m1, (e82) obj, y04Var.D1, y04Var.H0);
            case 5:
                uk4 uk4Var = (uk4) obj2;
                qk4 qk4Var = (qk4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = uk4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(qk4Var));
                }
                return false;
            case 6:
                w88 w88Var = (w88) obj2;
                Context context = (Context) obj;
                if (w88Var.getParentActivity() == null) {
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
                        try {
                            i2 = 0;
                            M0 = kh6.M0(2131747133, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            mf4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = kh6.M0(2131747134, null);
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
                        z2 = true;
                    }
                    AlertDialog$Builder w = dk.w(context, i, i3, i2, i4, i6, i5, M0, z2, new wf(w88Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(kh6.M0(2131747131, null), new ns6(w88Var, editTextBoldCursor, (byte) 13));
                    }
                    w88Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                gic gicVar = (gic) obj2;
                bcb bcbVar = (bcb) obj;
                if (motionEvent.getAction() == 0 && (c06Var = gicVar.i3) != null) {
                    c06Var.s(gicVar.U(bcbVar));
                }
                return false;
            default:
                return ((nnb) obj2).g((lb9) obj, motionEvent);
        }
    }
}
