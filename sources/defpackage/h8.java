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
        yy5 yy5Var;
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
                    RectF rectF = ul.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                k30 k30Var = (k30) obj2;
                m30 m30Var = (m30) obj;
                if (motionEvent.getAction() == 0) {
                    l30 l30Var = k30Var.n;
                    l30Var.w1.s(l30Var.n1.U(m30Var));
                }
                return false;
            case 2:
                yw3 yw3Var = (yw3) obj2;
                jh5 jh5Var = (jh5) obj;
                if (motionEvent.getAction() == 0) {
                    bx3 bx3Var = yw3Var.f;
                    bx3Var.c.s(bx3Var.b.U(jh5Var));
                }
                return false;
            case 3:
                ry3 ry3Var = (ry3) obj2;
                ty2 e = ty2.e();
                xu xuVar = ry3Var.b;
                oy3 oy3Var = ry3Var.f;
                iz3 iz3Var = ry3Var.r;
                int i7 = iz3.y1;
                return e.i(motionEvent, xuVar, (u) obj, oy3Var, iz3Var.H0);
            case 4:
                t04 t04Var = (t04) obj2;
                return ty2.e().i(motionEvent, t04Var.m1, (a82) obj, t04Var.D1, t04Var.H0);
            case 5:
                pk4 pk4Var = (pk4) obj2;
                lk4 lk4Var = (lk4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = pk4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(lk4Var));
                }
                return false;
            case 6:
                r78 r78Var = (r78) obj2;
                Context context = (Context) obj;
                if (r78Var.getParentActivity() == null) {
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
                            M0 = fg6.M0(2131747142, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            if4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = fg6.M0(2131747143, null);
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
                    AlertDialog$Builder w = xj.w(context, i, i3, i2, i4, i6, i5, M0, z2, new qf(r78Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(fg6.M0(2131747140, null), new ir6(r78Var, editTextBoldCursor, (byte) 13));
                    }
                    r78Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                mhc mhcVar = (mhc) obj2;
                gbb gbbVar = (gbb) obj;
                if (motionEvent.getAction() == 0 && (yy5Var = mhcVar.i3) != null) {
                    yy5Var.s(mhcVar.U(gbbVar));
                }
                return false;
            default:
                return ((rmb) obj2).g((ua9) obj, motionEvent);
        }
    }
}
