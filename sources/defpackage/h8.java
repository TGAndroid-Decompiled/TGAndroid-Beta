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
        e66 e66Var;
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
                    RectF rectF = cm.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                y30 y30Var = (y30) obj2;
                a40 a40Var = (a40) obj;
                if (motionEvent.getAction() == 0) {
                    z30 z30Var = y30Var.n;
                    z30Var.z1.s(z30Var.q1.W(a40Var));
                }
                return false;
            case 2:
                e04 e04Var = (e04) obj2;
                fo5 fo5Var = (fo5) obj;
                if (motionEvent.getAction() == 0) {
                    h04 h04Var = e04Var.f;
                    h04Var.c.s(h04Var.b.W(fo5Var));
                }
                return false;
            case 3:
                e24 e24Var = (e24) obj2;
                n03 e = n03.e();
                ev evVar = e24Var.b;
                a24 a24Var = e24Var.f;
                v24 v24Var = e24Var.r;
                int i7 = v24.B1;
                return e.i(motionEvent, evVar, (t) obj, a24Var, v24Var.K0);
            case 4:
                h44 h44Var = (h44) obj2;
                return n03.e().i(motionEvent, h44Var.p1, (e92) obj, h44Var.G1, h44Var.K0);
            case 5:
                zo4 zo4Var = (zo4) obj2;
                vo4 vo4Var = (vo4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = zo4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(vo4Var));
                }
                return false;
            case 6:
                lg8 lg8Var = (lg8) obj2;
                Context context = (Context) obj;
                if (lg8Var.getParentActivity() == null) {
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
                        M0 = on6.M0(2131747073, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = on6.M0(2131747074, null);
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
                    AlertDialog$Builder w = ek.w(context, i, i3, i2, i4, i6, i5, M0, z, new xf(lg8Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(on6.M0(2131747071, null), new mt6(lg8Var, editTextBoldCursor, (byte) 16));
                    }
                    lg8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return true;
                }
            case 7:
                qsc qscVar = (qsc) obj2;
                ilb ilbVar = (ilb) obj;
                if (motionEvent.getAction() == 0 && (e66Var = qscVar.l3) != null) {
                    e66Var.s(qscVar.W(ilbVar));
                }
                return false;
            default:
                return ((gxb) obj2).g((fj9) obj, motionEvent);
        }
    }
}
