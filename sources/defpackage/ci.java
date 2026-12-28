package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class ci implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public ci(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                xj xjVar = (xj) view;
                xjVar.requestFocus();
                nm.J3(xjVar);
                return;
            case 1:
                p00 p00Var = (p00) view;
                p00Var.requestFocus();
                nm.J3(p00Var);
                return;
            case 2:
                b61 b61Var = (b61) view;
                b61Var.requestFocus();
                nm.J3(b61Var);
                return;
            case 3:
                k52 k52Var = (k52) view;
                k52Var.requestFocus();
                nm.J3(k52Var);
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
                k52 k52Var2 = (k52) view;
                k52Var2.requestFocus();
                nm.J3(k52Var2);
                return;
        }
    }
}
