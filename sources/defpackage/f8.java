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
        pw5 pw5Var;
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
                    RectF rectF = hl.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        m8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                h20 h20Var = (h20) obj2;
                j20 j20Var = (j20) obj;
                if (motionEvent.getAction() == 0) {
                    i20 i20Var = h20Var.n;
                    i20Var.A1.s(i20Var.r1.U(j20Var));
                }
                return false;
            case 2:
                bv3 bv3Var = (bv3) obj2;
                df5 df5Var = (df5) obj;
                if (motionEvent.getAction() == 0) {
                    ev3 ev3Var = bv3Var.f;
                    ev3Var.c.s(ev3Var.b.U(df5Var));
                }
                return false;
            case 3:
                tw3 tw3Var = (tw3) obj2;
                cx2 e = cx2.e();
                fu fuVar = tw3Var.b;
                qw3 qw3Var = tw3Var.f;
                lx3 lx3Var = tw3Var.r;
                int i7 = lx3.C1;
                return e.i(motionEvent, fuVar, (u) obj, qw3Var, lx3Var.J0);
            case 4:
                xy3 xy3Var = (xy3) obj2;
                return cx2.e().i(motionEvent, xy3Var.q1, (o62) obj, xy3Var.H1, xy3Var.J0);
            case 5:
                mi4 mi4Var = (mi4) obj2;
                ii4 ii4Var = (ii4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = mi4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(ii4Var));
                }
                return false;
            case 6:
                g48 g48Var = (g48) obj2;
                Context context = (Context) obj;
                if (g48Var.getParentActivity() == null) {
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
                            M0 = xd6.M0(2131747186, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ed4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = xd6.M0(2131747187, null);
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
                    AlertDialog$Builder w = jj.w(context, i, i3, i2, i4, i6, i5, M0, z2, new bf(g48Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(xd6.M0(2131747184, null), new yo6(g48Var, editTextBoldCursor, (byte) 13));
                    }
                    g48Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                odc odcVar = (odc) obj2;
                l7b l7bVar = (l7b) obj;
                if (motionEvent.getAction() == 0 && (pw5Var = odcVar.h3) != null) {
                    pw5Var.s(odcVar.U(l7bVar));
                }
                return false;
            default:
                return ((xib) obj2).g((h79) obj, motionEvent);
        }
    }
}
