package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class fi implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public fi(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                zj zjVar = (zj) view;
                zjVar.requestFocus();
                pm.J3(zjVar);
                return;
            case 1:
                l00 l00Var = (l00) view;
                l00Var.requestFocus();
                pm.J3(l00Var);
                return;
            case 2:
                q51 q51Var = (q51) view;
                q51Var.requestFocus();
                pm.J3(q51Var);
                return;
            case 3:
                h42 h42Var = (h42) view;
                h42Var.requestFocus();
                pm.J3(h42Var);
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
                h42 h42Var2 = (h42) view;
                h42Var2.requestFocus();
                pm.J3(h42Var2);
                return;
        }
    }
}
