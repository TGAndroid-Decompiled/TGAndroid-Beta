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
        cy5 cy5Var;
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
                    RectF rectF = pm.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        o8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                d40 d40Var = (d40) obj2;
                f40 f40Var = (f40) obj;
                if (motionEvent.getAction() == 0) {
                    e40 e40Var = d40Var.n;
                    e40Var.z1.s(e40Var.q1.W(f40Var));
                }
                return false;
            case 2:
                l72 l72Var = (l72) obj2;
                tg5 tg5Var = (tg5) obj;
                if (motionEvent.getAction() == 0) {
                    rw3 rw3Var = (rw3) l72Var.h;
                    rw3Var.c.s(rw3Var.b.W(tg5Var));
                }
                return false;
            case 3:
                oy3 oy3Var = (oy3) obj2;
                zw2 e = zw2.e();
                pv pvVar = oy3Var.b;
                yj2 yj2Var = oy3Var.f;
                fz3 fz3Var = oy3Var.r;
                int i7 = fz3.B1;
                return e.i(motionEvent, pvVar, (t) obj, yj2Var, fz3Var.K0);
            case 4:
                l04 l04Var = (l04) obj2;
                return zw2.e().i(motionEvent, l04Var.p1, (q62) obj, l04Var.G1, l04Var.K0);
            case 5:
                rj4 rj4Var = (rj4) obj2;
                nj4 nj4Var = (nj4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = rj4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(nj4Var));
                }
                return false;
            case 6:
                x68 x68Var = (x68) obj2;
                Context context = (Context) obj;
                if (x68Var.getParentActivity() == null) {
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
                        M0 = rf6.M0(2131746999, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = rf6.M0(2131747000, null);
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
                    AlertDialog$Builder w = sk.w(context, i, i3, i2, i4, i6, i5, M0, z, new ug(x68Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(rf6.M0(2131746997, null), new jk6(x68Var, editTextBoldCursor, (byte) 18));
                    }
                    x68Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return true;
                }
            case 7:
                pgf pgfVar = (pgf) obj2;
                j6b j6bVar = (j6b) obj;
                if (motionEvent.getAction() == 0 && (cy5Var = pgfVar.k3) != null) {
                    cy5Var.s(pgfVar.W(j6bVar));
                }
                return false;
            default:
                return ((bib) obj2).g((t39) obj, motionEvent);
        }
    }
}
