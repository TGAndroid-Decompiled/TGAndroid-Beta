package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class ch implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public ch(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                hj hjVar = (hj) view;
                hjVar.requestFocus();
                bm.H3(hjVar);
                return;
            case 1:
                a00 a00Var = (a00) view;
                a00Var.requestFocus();
                bm.H3(a00Var);
                return;
            case 2:
                t51 t51Var = (t51) view;
                t51Var.requestFocus();
                bm.H3(t51Var);
                return;
            case 3:
                w52 w52Var = (w52) view;
                w52Var.requestFocus();
                bm.H3(w52Var);
                return;
            case 4:
                DatePicker datePicker = (DatePicker) view;
                int childCount = datePicker.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = datePicker.getChildAt(i);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = -1;
                    childAt.setLayoutParams(layoutParams);
                }
                return;
            default:
                w52 w52Var2 = (w52) view;
                w52Var2.requestFocus();
                bm.H3(w52Var2);
                return;
        }
    }
}
