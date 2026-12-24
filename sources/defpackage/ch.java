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
                bm.I3(hjVar);
                return;
            case 1:
                b00 b00Var = (b00) view;
                b00Var.requestFocus();
                bm.I3(b00Var);
                return;
            case 2:
                q51 q51Var = (q51) view;
                q51Var.requestFocus();
                bm.I3(q51Var);
                return;
            case 3:
                m52 m52Var = (m52) view;
                m52Var.requestFocus();
                bm.I3(m52Var);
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
                m52 m52Var2 = (m52) view;
                m52Var2.requestFocus();
                bm.I3(m52Var2);
                return;
        }
    }
}
