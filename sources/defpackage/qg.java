package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class qg implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public qg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                vi viVar = (vi) view;
                viVar.requestFocus();
                pl.G3(viVar);
                return;
            case 1:
                pz pzVar = (pz) view;
                pzVar.requestFocus();
                pl.G3(pzVar);
                return;
            case 2:
                j51 j51Var = (j51) view;
                j51Var.requestFocus();
                pl.G3(j51Var);
                return;
            case 3:
                o52 o52Var = (o52) view;
                o52Var.requestFocus();
                pl.G3(o52Var);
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
                az8 az8Var = (az8) view;
                az8Var.requestFocus();
                pl.G3(az8Var);
                return;
            default:
                o52 o52Var2 = (o52) view;
                o52Var2.requestFocus();
                pl.G3(o52Var2);
                return;
        }
    }
}
