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
        boolean z;
        int i;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        int i6;
        hy5 hy5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m8 m8Var = (m8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = ol.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        m8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                e30 e30Var = (e30) obj2;
                g30 g30Var = (g30) obj;
                if (motionEvent.getAction() == 0) {
                    f30 f30Var = e30Var.n;
                    f30Var.w1.s(f30Var.n1.U(g30Var));
                }
                return false;
            case 2:
                sw3 sw3Var = (sw3) obj2;
                ug5 ug5Var = (ug5) obj;
                if (motionEvent.getAction() == 0) {
                    vw3 vw3Var = sw3Var.f;
                    vw3Var.c.s(vw3Var.b.U(ug5Var));
                }
                return false;
            case 3:
                ly3 ly3Var = (ly3) obj2;
                oy2 e = oy2.e();
                ru ruVar = ly3Var.b;
                iy3 iy3Var = ly3Var.f;
                cz3 cz3Var = ly3Var.r;
                int i7 = cz3.y1;
                return e.i(motionEvent, ruVar, (u) obj, iy3Var, cz3Var.H0);
            case 4:
                o04 o04Var = (o04) obj2;
                return oy2.e().i(motionEvent, o04Var.m1, (v72) obj, o04Var.D1, o04Var.H0);
            case 5:
                ck4 ck4Var = (ck4) obj2;
                yj4 yj4Var = (yj4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = ck4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(yj4Var));
                }
                return false;
            case 6:
                a68 a68Var = (a68) obj2;
                Context context = (Context) obj;
                if (a68Var.getParentActivity() == null) {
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
                            M0 = of6.M0(2131747181, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ue4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = of6.M0(2131747182, null);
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
                    AlertDialog$Builder w = qj.w(context, i, i3, i2, i4, i6, i5, M0, z2, new jf(a68Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(of6.M0(2131747179, null), new pq6(a68Var, editTextBoldCursor, (byte) 13));
                    }
                    a68Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                pfc pfcVar = (pfc) obj2;
                j9b j9bVar = (j9b) obj;
                if (motionEvent.getAction() == 0 && (hy5Var = pfcVar.h3) != null) {
                    hy5Var.s(pfcVar.U(j9bVar));
                }
                return false;
            default:
                return ((vkb) obj2).g((c99) obj, motionEvent);
        }
    }
}
