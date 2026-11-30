package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class ig implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public ig(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ni niVar = (ni) view;
                niVar.requestFocus();
                hl.F3(niVar);
                return;
            case 1:
                py pyVar = (py) view;
                pyVar.requestFocus();
                hl.F3(pyVar);
                return;
            case 2:
                l41 l41Var = (l41) view;
                l41Var.requestFocus();
                hl.F3(l41Var);
                return;
            case 3:
                k42 k42Var = (k42) view;
                k42Var.requestFocus();
                hl.F3(k42Var);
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
                ex8 ex8Var = (ex8) view;
                ex8Var.requestFocus();
                hl.F3(ex8Var);
                return;
            default:
                k42 k42Var2 = (k42) view;
                k42Var2.requestFocus();
                hl.F3(k42Var2);
                return;
        }
    }
}
