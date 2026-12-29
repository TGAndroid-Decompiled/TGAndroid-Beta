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
        int i;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        int i6;
        n16 n16Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m8 m8Var = (m8) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (motionEvent.getAction() == 0) {
                    Drawable backgroundDrawable = actionBarPopupWindow$ActionBarPopupWindowLayout.getBackgroundDrawable();
                    RectF rectF = nm.P;
                    rectF.set(backgroundDrawable.getBounds());
                    rectF.offset(actionBarPopupWindow$ActionBarPopupWindowLayout.getX(), actionBarPopupWindow$ActionBarPopupWindowLayout.getY());
                    if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        m8Var.dismiss();
                        return true;
                    }
                }
                return false;
            case 1:
                i40 i40Var = (i40) obj2;
                k40 k40Var = (k40) obj;
                if (motionEvent.getAction() == 0) {
                    j40 j40Var = i40Var.n;
                    j40Var.z1.s(j40Var.q1.W(k40Var));
                }
                return false;
            case 2:
                s82 s82Var = (s82) obj2;
                sj5 sj5Var = (sj5) obj;
                if (motionEvent.getAction() == 0) {
                    iy3 iy3Var = (iy3) s82Var.h;
                    iy3Var.c.s(iy3Var.b.W(sj5Var));
                }
                return false;
            case 3:
                f04 f04Var = (f04) obj2;
                oy2 e = oy2.e();
                ov ovVar = f04Var.b;
                ll2 ll2Var = f04Var.f;
                w04 w04Var = f04Var.r;
                int i7 = w04.B1;
                return e.i(motionEvent, ovVar, (t) obj, ll2Var, w04Var.K0);
            case 4:
                f24 f24Var = (f24) obj2;
                return oy2.e().i(motionEvent, f24Var.p1, (v72) obj, f24Var.G1, f24Var.K0);
            case 5:
                em4 em4Var = (em4) obj2;
                am4 am4Var = (am4) obj;
                if (motionEvent.getAction() == 0) {
                    FiltersSetupActivity filtersSetupActivity = em4Var.e;
                    filtersSetupActivity.c.s(filtersSetupActivity.a.W(am4Var));
                }
                return false;
            case 6:
                mb8 mb8Var = (mb8) obj2;
                Context context = (Context) obj;
                if (mb8Var.getParentActivity() == null) {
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
                        M0 = fj6.M0(2131746999, null);
                        i3 = 20;
                        i = 0;
                    } else {
                        i = -120;
                        i2 = -18;
                        M0 = fj6.M0(2131747000, null);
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
                    AlertDialog$Builder w = qk.w(context, i, i3, i2, i4, i6, i5, M0, z, new tg(mb8Var, intValue, editTextBoldCursor, (byte) 13));
                    if (intValue == 8) {
                        w.g(fj6.M0(2131746997, null), new ao6(mb8Var, editTextBoldCursor, (byte) 19));
                    }
                    mb8Var.showDialog(w.a);
                    return true;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return true;
                }
            case 7:
                l8f l8fVar = (l8f) obj2;
                kdb kdbVar = (kdb) obj;
                if (motionEvent.getAction() == 0 && (n16Var = l8fVar.k3) != null) {
                    n16Var.s(l8fVar.W(kdbVar));
                }
                return false;
            default:
                return ((mpb) obj2).g((c99) obj, motionEvent);
        }
    }
}
