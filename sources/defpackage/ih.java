package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class ih implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public ih(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                nj njVar = (nj) view;
                njVar.requestFocus();
                hm.E3(njVar);
                return;
            case 1:
                pz pzVar = (pz) view;
                pzVar.requestFocus();
                hm.E3(pzVar);
                return;
            case 2:
                k51 k51Var = (k51) view;
                k51Var.requestFocus();
                hm.E3(k51Var);
                return;
            case 3:
                g52 g52Var = (g52) view;
                g52Var.requestFocus();
                hm.E3(g52Var);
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
                ew8 ew8Var = (ew8) view;
                ew8Var.requestFocus();
                hm.E3(ew8Var);
                return;
            default:
                g52 g52Var2 = (g52) view;
                g52Var2.requestFocus();
                hm.E3(g52Var2);
                return;
        }
    }
}
