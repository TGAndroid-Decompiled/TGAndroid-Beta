package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class bh implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public bh(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                gj gjVar = (gj) view;
                gjVar.requestFocus();
                am.H3(gjVar);
                return;
            case 1:
                zz zzVar = (zz) view;
                zzVar.requestFocus();
                am.H3(zzVar);
                return;
            case 2:
                t51 t51Var = (t51) view;
                t51Var.requestFocus();
                am.H3(t51Var);
                return;
            case 3:
                s52 s52Var = (s52) view;
                s52Var.requestFocus();
                am.H3(s52Var);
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
                s52 s52Var2 = (s52) view;
                s52Var2.requestFocus();
                am.H3(s52Var2);
                return;
        }
    }
}
