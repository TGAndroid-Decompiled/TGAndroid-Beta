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
        mv5 mv5Var;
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
                    RectF rectF = gl.P;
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
                xu3 xu3Var = (xu3) obj2;
                zd5 zd5Var = (zd5) obj;
                if (motionEvent.getAction() == 0) {
                    av3 av3Var = xu3Var.f;
                    av3Var.c.s(av3Var.b.U(zd5Var));
                }
                return false;
            case 3:
                qw3 qw3Var = (qw3) obj2;
                ax2 e = ax2.e();
                fu fuVar = qw3Var.b;
                nw3 nw3Var = qw3Var.f;
                ix3 ix3Var = qw3Var.r;
                int i7 = ix3.C1;
                return e.i(motionEvent, fuVar, (u) obj, nw3Var, ix3Var.J0);
            case 4:
                uy3 uy3Var = (uy3) obj2;
                return ax2.e().i(motionEvent, uy3Var.q1, (n62) obj, uy3Var.H1, uy3Var.J0);
            case 5:
                fi4 fi4Var = (fi4) obj2;
                bi4 bi4Var = (bi4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = fi4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(bi4Var));
                }
                return false;
            case 6:
                z28 z28Var = (z28) obj2;
                Context context = (Context) obj;
                if (z28Var.getParentActivity() == null) {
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
                            M0 = sc6.M0(2131747186, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            yc4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = sc6.M0(2131747187, null);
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
                    AlertDialog$Builder w = ij.w(context, i, i3, i2, i4, i6, i5, M0, z2, new af(z28Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(sc6.M0(2131747184, null), new wn6(z28Var, editTextBoldCursor, (byte) 13));
                    }
                    z28Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                hcc hccVar = (hcc) obj2;
                f6b f6bVar = (f6b) obj;
                if (motionEvent.getAction() == 0 && (mv5Var = hccVar.h3) != null) {
                    mv5Var.s(hccVar.U(f6bVar));
                }
                return false;
            default:
                return ((qhb) obj2).g((b69) obj, motionEvent);
        }
    }
}
