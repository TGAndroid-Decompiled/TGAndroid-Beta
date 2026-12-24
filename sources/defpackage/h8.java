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
        m16 m16Var;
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
                    p30Var.w1.s(p30Var.n1.W(q30Var));
                }
                return false;
            case 2:
                sx3 sx3Var = (sx3) obj2;
                xj5 xj5Var = (xj5) obj;
                if (motionEvent.getAction() == 0) {
                    vx3 vx3Var = sx3Var.f;
                    vx3Var.c.s(vx3Var.b.W(xj5Var));
                }
                return false;
            case 3:
                jz3 jz3Var = (jz3) obj2;
                fz2 e = fz2.e();
                cv cvVar = jz3Var.b;
                gz3 gz3Var = jz3Var.f;
                b04 b04Var = jz3Var.r;
                int i7 = b04.y1;
                return e.i(motionEvent, cvVar, (u) obj, gz3Var, b04Var.H0);
            case 4:
                l14 l14Var = (l14) obj2;
                return fz2.e().i(motionEvent, l14Var.m1, (w72) obj, l14Var.D1, l14Var.H0);
            case 5:
                fl4 fl4Var = (fl4) obj2;
                bl4 bl4Var = (bl4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(bl4Var));
                }
                return false;
            case 6:
                jb8 jb8Var = (jb8) obj2;
                Context context = (Context) obj;
                if (jb8Var.getParentActivity() == null) {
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
                        M0 = wi6.M0(2131747060, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = wi6.M0(2131747061, null);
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
                    AlertDialog$Builder w = dk.w(context, i, i3, i2, i4, i6, i5, M0, z, new wf(jb8Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(wi6.M0(2131747058, null), new yo6(jb8Var, editTextBoldCursor, (byte) 16));
                    }
                    jb8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return true;
                }
            case 7:
                pmc pmcVar = (pmc) obj2;
                lfb lfbVar = (lfb) obj;
                if (motionEvent.getAction() == 0 && (m16Var = pmcVar.h3) != null) {
                    m16Var.s(pmcVar.W(lfbVar));
                }
                return false;
            default:
                return ((nrb) obj2).g((fe9) obj, motionEvent);
        }
    }
}
