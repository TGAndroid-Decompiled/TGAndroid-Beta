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
        m76 m76Var;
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
                    RectF rectF = cn.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                z40 z40Var = (z40) obj2;
                b50 b50Var = (b50) obj;
                if (motionEvent.getAction() == 0) {
                    a50 a50Var = z40Var.n;
                    a50Var.z1.s(a50Var.q1.W(b50Var));
                }
                return false;
            case 2:
                l14 l14Var = (l14) obj2;
                mp5 mp5Var = (mp5) obj;
                if (motionEvent.getAction() == 0) {
                    o14 o14Var = l14Var.f;
                    o14Var.c.s(o14Var.b.W(mp5Var));
                }
                return false;
            case 3:
                m34 m34Var = (m34) obj2;
                p13 e = p13.e();
                ew ewVar = m34Var.b;
                i34 i34Var = m34Var.f;
                d44 d44Var = m34Var.r;
                int i7 = d44.B1;
                return e.i(motionEvent, ewVar, (t) obj, i34Var, d44Var.K0);
            case 4:
                o54 o54Var = (o54) obj2;
                return p13.e().i(motionEvent, o54Var.p1, (ba2) obj, o54Var.G1, o54Var.K0);
            case 5:
                gq4 gq4Var = (gq4) obj2;
                cq4 cq4Var = (cq4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = gq4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(cq4Var));
                }
                return false;
            case 6:
                wh8 wh8Var = (wh8) obj2;
                Context context = (Context) obj;
                if (wh8Var.getParentActivity() == null) {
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
                        M0 = xo6.M0(2131747029, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = xo6.M0(2131747030, null);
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
                    AlertDialog$Builder w = el.w(context, i, i3, i2, i4, i6, i5, M0, z, new xg(wh8Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(xo6.M0(2131747027, null), new wu6(wh8Var, editTextBoldCursor, (byte) 17));
                    }
                    wh8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return true;
                }
            case 7:
                yuc yucVar = (yuc) obj2;
                gnb gnbVar = (gnb) obj;
                if (motionEvent.getAction() == 0 && (m76Var = yucVar.k3) != null) {
                    m76Var.s(yucVar.W(gnbVar));
                }
                return false;
            default:
                return ((izb) obj2).g((ng9) obj, motionEvent);
        }
    }
}
