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
public final class f8 implements View.OnTouchListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public f8(Object obj, Object obj2, byte b) {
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
        m16 m16Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m8 m8Var = (m8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = nm.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        m8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                i40 i40Var = (i40) obj2;
                k40 k40Var = (k40) obj;
                if (motionEvent.getAction() == 0) {
                    j40 j40Var = i40Var.n;
                    j40Var.z1.s(j40Var.q1.W(k40Var));
                }
                return false;
            case 2:
                r82 r82Var = (r82) obj2;
                qj5 qj5Var = (qj5) obj;
                if (motionEvent.getAction() == 0) {
                    hy3 hy3Var = (hy3) r82Var.h;
                    hy3Var.c.s(hy3Var.b.W(qj5Var));
                }
                return false;
            case 3:
                e04 e04Var = (e04) obj2;
                my2 e = my2.e();
                ov ovVar = e04Var.b;
                kl2 kl2Var = e04Var.f;
                v04 v04Var = e04Var.r;
                int i7 = v04.B1;
                return e.i(motionEvent, ovVar, (t) obj, kl2Var, v04Var.K0);
            case 4:
                e24 e24Var = (e24) obj2;
                return my2.e().i(motionEvent, e24Var.p1, (u72) obj, e24Var.G1, e24Var.K0);
            case 5:
                dm4 dm4Var = (dm4) obj2;
                zl4 zl4Var = (zl4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = dm4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(zl4Var));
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
                        M0 = ki6.M0(2131747032, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = ki6.M0(2131747033, null);
                        i3 = 0;
                    }
                    String[] split = editTextBoldCursor.getText().toString().split("\\.");
                    if (split.length == 3) {
                        i4 = Utilities.A(split[0]).intValue();
                        i6 = Utilities.A(split[1]).intValue();
                        i5 = Utilities.A(split[2]).intValue();
                    } else {
                        i4 = -1;
                        i5 = -1;
                        i6 = -1;
                    }
                    if (intValue == 8) {
                        z = true;
                    }
                    AlertDialog$Builder w = qk.w(context, i, i3, i2, i4, i6, i5, M0, z, new tg(u98Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(ki6.M0(2131747030, null), new ln6(u98Var, editTextBoldCursor, (byte) 18));
                    }
                    u98Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return true;
                }
            case 7:
                t4f t4fVar = (t4f) obj2;
                rbb rbbVar = (rbb) obj;
                if (motionEvent.getAction() == 0 && (m16Var = t4fVar.k3) != null) {
                    m16Var.s(t4fVar.W(rbbVar));
                }
                return false;
            default:
                return ((enb) obj2).g((i79) obj, motionEvent);
        }
    }
}
