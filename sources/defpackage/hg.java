package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class hg implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public hg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                mi miVar = (mi) view;
                miVar.requestFocus();
                gl.F3(miVar);
                return;
            case 1:
                bz bzVar = (bz) view;
                bzVar.requestFocus();
                gl.F3(bzVar);
                return;
            case 2:
                w41 w41Var = (w41) view;
                w41Var.requestFocus();
                gl.F3(w41Var);
                return;
            case 3:
                a52 a52Var = (a52) view;
                a52Var.requestFocus();
                gl.F3(a52Var);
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
            case 5:
                iy8 iy8Var = (iy8) view;
                iy8Var.requestFocus();
                gl.F3(iy8Var);
                return;
            default:
                a52 a52Var2 = (a52) view;
                a52Var2.requestFocus();
                gl.F3(a52Var2);
                return;
        }
    }
}
