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
public final class g8 implements View.OnTouchListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public g8(Object obj, Object obj2, byte b) {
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
        ty5 ty5Var;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                n8 n8Var = (n8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = pl.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        n8Var.dismiss();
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
                uw3 uw3Var = (uw3) obj2;
                dh5 dh5Var = (dh5) obj;
                if (motionEvent.getAction() == 0) {
                    xw3 xw3Var = uw3Var.f;
                    xw3Var.c.s(xw3Var.b.U(dh5Var));
                }
                return false;
            case 3:
                ny3 ny3Var = (ny3) obj2;
                oy2 e = oy2.e();
                su suVar = ny3Var.b;
                ky3 ky3Var = ny3Var.f;
                ez3 ez3Var = ny3Var.r;
                int i7 = ez3.y1;
                return e.i(motionEvent, suVar, (u) obj, ky3Var, ez3Var.H0);
            case 4:
                p04 p04Var = (p04) obj2;
                return oy2.e().i(motionEvent, p04Var.m1, (v72) obj, p04Var.D1, p04Var.H0);
            case 5:
                nk4 nk4Var = (nk4) obj2;
                jk4 jk4Var = (jk4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = nk4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(jk4Var));
                }
                return false;
            case 6:
                k78 k78Var = (k78) obj2;
                Context context = (Context) obj;
                if (k78Var.getParentActivity() == null) {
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
                            M0 = ag6.M0(2131747141, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ef4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = ag6.M0(2131747142, null);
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
                    AlertDialog$Builder w = rj.w(context, i, i3, i2, i4, i6, i5, M0, z2, new kf(k78Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(ag6.M0(2131747139, null), new cr6(k78Var, editTextBoldCursor, (byte) 13));
                    }
                    k78Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                fhc fhcVar = (fhc) obj2;
                xab xabVar = (xab) obj;
                if (motionEvent.getAction() == 0 && (ty5Var = fhcVar.h3) != null) {
                    ty5Var.s(fhcVar.U(xabVar));
                }
                return false;
            default:
                return ((jmb) obj2).g((la9) obj, motionEvent);
        }
    }
}
