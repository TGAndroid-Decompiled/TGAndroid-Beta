package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class pg implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public pg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ui uiVar = (ui) view;
                uiVar.requestFocus();
                ol.F3(uiVar);
                return;
            case 1:
                oz ozVar = (oz) view;
                ozVar.requestFocus();
                ol.F3(ozVar);
                return;
            case 2:
                i51 i51Var = (i51) view;
                i51Var.requestFocus();
                ol.F3(i51Var);
                return;
            case 3:
                n52 n52Var = (n52) view;
                n52Var.requestFocus();
                ol.F3(n52Var);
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
                zy8 zy8Var = (zy8) view;
                zy8Var.requestFocus();
                ol.F3(zy8Var);
                return;
            default:
                n52 n52Var2 = (n52) view;
                n52Var2.requestFocus();
                ol.F3(n52Var2);
                return;
        }
    }
}
