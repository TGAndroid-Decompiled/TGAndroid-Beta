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
        jy5 jy5Var;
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
                    RectF rectF = pl.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        m8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                f30 f30Var = (f30) obj2;
                h30 h30Var = (h30) obj;
                if (motionEvent.getAction() == 0) {
                    g30 g30Var = f30Var.n;
                    g30Var.w1.s(g30Var.n1.U(h30Var));
                }
                return false;
            case 2:
                tw3 tw3Var = (tw3) obj2;
                wg5 wg5Var = (wg5) obj;
                if (motionEvent.getAction() == 0) {
                    ww3 ww3Var = tw3Var.f;
                    ww3Var.c.s(ww3Var.b.U(wg5Var));
                }
                return false;
            case 3:
                my3 my3Var = (my3) obj2;
                py2 e = py2.e();
                su suVar = my3Var.b;
                jy3 jy3Var = my3Var.f;
                dz3 dz3Var = my3Var.r;
                int i7 = dz3.y1;
                return e.i(motionEvent, suVar, (u) obj, jy3Var, dz3Var.H0);
            case 4:
                p04 p04Var = (p04) obj2;
                return py2.e().i(motionEvent, p04Var.m1, (w72) obj, p04Var.D1, p04Var.H0);
            case 5:
                dk4 dk4Var = (dk4) obj2;
                zj4 zj4Var = (zj4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = dk4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(zj4Var));
                }
                return false;
            case 6:
                b68 b68Var = (b68) obj2;
                Context context = (Context) obj;
                if (b68Var.getParentActivity() == null) {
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
                            M0 = qf6.M0(2131747181, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ve4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = qf6.M0(2131747182, null);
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
                    AlertDialog$Builder w = rj.w(context, i, i3, i2, i4, i6, i5, M0, z2, new kf(b68Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(qf6.M0(2131747179, null), new rq6(b68Var, editTextBoldCursor, (byte) 13));
                    }
                    b68Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                qfc qfcVar = (qfc) obj2;
                k9b k9bVar = (k9b) obj;
                if (motionEvent.getAction() == 0 && (jy5Var = qfcVar.h3) != null) {
                    jy5Var.s(qfcVar.U(k9bVar));
                }
                return false;
            default:
                return ((wkb) obj2).g((d99) obj, motionEvent);
        }
    }
}
