package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class dh implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public dh(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ij ijVar = (ij) view;
                ijVar.requestFocus();
                cm.H3(ijVar);
                return;
            case 1:
                g00 g00Var = (g00) view;
                g00Var.requestFocus();
                cm.H3(g00Var);
                return;
            case 2:
                k61 k61Var = (k61) view;
                k61Var.requestFocus();
                cm.H3(k61Var);
                return;
            case 3:
                u62 u62Var = (u62) view;
                u62Var.requestFocus();
                cm.H3(u62Var);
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
                u62 u62Var2 = (u62) view;
                u62Var2.requestFocus();
                cm.H3(u62Var2);
                return;
        }
    }
}
