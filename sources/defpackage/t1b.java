package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t1b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final ggc c;
    public final d51 d;
    public final EditTextBoldCursor e;
    public final nx0[] f;

    public t1b(boolean[] zArr, ggc ggcVar, d51 d51Var, EditTextBoldCursor editTextBoldCursor, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = ggcVar;
        this.d = d51Var;
        this.e = editTextBoldCursor;
        this.f = nx0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        nx0[] nx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        d51 d51Var = this.d;
        ggc ggcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    ggcVar.a(Long.valueOf(j), new v1b(editTextBoldCursor, nx0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    d51Var.setLoading(true);
                    ggcVar.a(0L, new lwa(zArr, editTextBoldCursor, nx0VarArr, (byte) 7));
                    return;
                }
                return;
        }
    }

    public t1b(boolean[] zArr, ggc ggcVar, EditTextBoldCursor editTextBoldCursor, d51 d51Var, nx0[] nx0VarArr) {
        this.b = zArr;
        this.c = ggcVar;
        this.e = editTextBoldCursor;
        this.d = d51Var;
        this.f = nx0VarArr;
    }
}
