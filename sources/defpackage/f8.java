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
        ox5 ox5Var;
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
                r20 r20Var = (r20) obj2;
                t20 t20Var = (t20) obj;
                if (motionEvent.getAction() == 0) {
                    s20 s20Var = r20Var.n;
                    s20Var.w1.s(s20Var.n1.U(t20Var));
                }
                return false;
            case 2:
                zv3 zv3Var = (zv3) obj2;
                bg5 bg5Var = (bg5) obj;
                if (motionEvent.getAction() == 0) {
                    cw3 cw3Var = zv3Var.f;
                    cw3Var.c.s(cw3Var.b.U(bg5Var));
                }
                return false;
            case 3:
                sx3 sx3Var = (sx3) obj2;
                vx2 e = vx2.e();
                eu euVar = sx3Var.b;
                ox3 ox3Var = sx3Var.f;
                jy3 jy3Var = sx3Var.r;
                int i7 = jy3.y1;
                return e.i(motionEvent, euVar, (u) obj, ox3Var, jy3Var.H0);
            case 4:
                uz3 uz3Var = (uz3) obj2;
                return vx2.e().i(motionEvent, uz3Var.m1, (i72) obj, uz3Var.D1, uz3Var.H0);
            case 5:
                jj4 jj4Var = (jj4) obj2;
                fj4 fj4Var = (fj4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = jj4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.U(fj4Var));
                }
                return false;
            case 6:
                j58 j58Var = (j58) obj2;
                Context context = (Context) obj;
                if (j58Var.getParentActivity() == null) {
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
                            M0 = ve6.M0(2131747186, null);
                            i3 = 20;
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            ae4.g(e, z);
                            return z;
                        }
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = ve6.M0(2131747187, null);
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
                    AlertDialog$Builder w = ij.w(context, i, i3, i2, i4, i6, i5, M0, z2, new af(j58Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(ve6.M0(2131747184, null), new xp6(j58Var, editTextBoldCursor, (byte) 13));
                    }
                    j58Var.showDialog(w.a);
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
            case 7:
                tec tecVar = (tec) obj2;
                q8b q8bVar = (q8b) obj;
                if (motionEvent.getAction() == 0 && (ox5Var = tecVar.h3) != null) {
                    ox5Var.s(tecVar.U(q8bVar));
                }
                return false;
            default:
                return ((ckb) obj2).g((k89) obj, motionEvent);
        }
    }
}
