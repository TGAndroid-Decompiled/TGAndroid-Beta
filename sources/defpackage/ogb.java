package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ogb implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final vwc c;
    public final d81 d;
    public final EditTextBoldCursor e;
    public final h01[] f;

    public ogb(boolean[] zArr, vwc vwcVar, d81 d81Var, EditTextBoldCursor editTextBoldCursor, h01[] h01VarArr) {
        this.b = zArr;
        this.c = vwcVar;
        this.d = d81Var;
        this.e = editTextBoldCursor;
        this.f = h01VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        h01[] h01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        d81 d81Var = this.d;
        vwc vwcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    d81Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    vwcVar.a(Long.valueOf(j), new qgb(editTextBoldCursor, h01VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    d81Var.setLoading(true);
                    vwcVar.a(0L, new pxa(zArr, editTextBoldCursor, h01VarArr, (byte) 21));
                    return;
                }
                return;
        }
    }

    public ogb(boolean[] zArr, vwc vwcVar, EditTextBoldCursor editTextBoldCursor, d81 d81Var, h01[] h01VarArr) {
        this.b = zArr;
        this.c = vwcVar;
        this.e = editTextBoldCursor;
        this.d = d81Var;
        this.f = h01VarArr;
    }
}
