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
                hk hkVar = (hk) view;
                hkVar.requestFocus();
                an.J3(hkVar);
                return;
            case 1:
                e10 e10Var = (e10) view;
                e10Var.requestFocus();
                an.J3(e10Var);
                return;
            case 2:
                e71 e71Var = (e71) view;
                e71Var.requestFocus();
                an.J3(e71Var);
                return;
            case 3:
                k72 k72Var = (k72) view;
                k72Var.requestFocus();
                an.J3(k72Var);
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
                k72 k72Var2 = (k72) view;
                k72Var2.requestFocus();
                an.J3(k72Var2);
                return;
        }
    }
}
