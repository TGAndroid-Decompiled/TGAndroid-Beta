package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class di implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public di(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ik ikVar = (ik) view;
                ikVar.requestFocus();
                cn.I3(ikVar);
                return;
            case 1:
                g10 g10Var = (g10) view;
                g10Var.requestFocus();
                cn.I3(g10Var);
                return;
            case 2:
                k71 k71Var = (k71) view;
                k71Var.requestFocus();
                cn.I3(k71Var);
                return;
            case 3:
                r72 r72Var = (r72) view;
                r72Var.requestFocus();
                cn.I3(r72Var);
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
                r72 r72Var2 = (r72) view;
                r72Var2.requestFocus();
                cn.I3(r72Var2);
                return;
        }
    }
}
