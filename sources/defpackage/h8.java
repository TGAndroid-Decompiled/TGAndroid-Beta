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
        a06 a06Var;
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
                    RectF rectF = am.P;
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
                    p30Var.w1.s(p30Var.n1.U(q30Var));
                }
                return false;
            case 2:
                ax3 ax3Var = (ax3) obj2;
                mi5 mi5Var = (mi5) obj;
                if (motionEvent.getAction() == 0) {
                    dx3 dx3Var = ax3Var.f;
                    dx3Var.c.s(dx3Var.b.U(mi5Var));
                }
                return false;
            case 3:
                ty3 ty3Var = (ty3) obj2;
                vy2 e = vy2.e();
                bv bvVar = ty3Var.b;
                qy3 qy3Var = ty3Var.f;
                kz3 kz3Var = ty3Var.r;
                int i7 = kz3.y1;
                return e.i(motionEvent, bvVar, (u) obj, qy3Var, kz3Var.H0);
            case 4:
                w04 w04Var = (w04) obj2;
                return vy2.e().i(motionEvent, w04Var.m1, (b82) obj, w04Var.D1, w04Var.H0);
            case 5:
                tk4 tk4Var = (tk4) obj2;
                pk4 pk4Var = (pk4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = tk4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(pk4Var));
                }
                return false;
            case 6:
                m88 m88Var = (m88) obj2;
                Context context = (Context) obj;
                if (m88Var.getParentActivity() == null) {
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
                        M0 = jh6.M0(2131747125, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = jh6.M0(2131747126, null);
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
                    AlertDialog$Builder w = ck.w(context, i, i3, i2, i4, i6, i5, M0, z, new vf(m88Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(jh6.M0(2131747123, null), new ms6(m88Var, editTextBoldCursor, (byte) 14));
                    }
                    m88Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return true;
                }
            case 7:
                whc whcVar = (whc) obj2;
                xbb xbbVar = (xbb) obj;
                if (motionEvent.getAction() == 0 && (a06Var = whcVar.i3) != null) {
                    a06Var.s(whcVar.U(xbbVar));
                }
                return false;
            default:
                return ((jnb) obj2).g((cb9) obj, motionEvent);
        }
    }
}
