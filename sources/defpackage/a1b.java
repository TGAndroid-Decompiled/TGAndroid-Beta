package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a1b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final rjf c;
    public final k61 d;
    public final EditTextBoldCursor e;
    public final sy0[] f;

    public a1b(boolean[] zArr, rjf rjfVar, k61 k61Var, EditTextBoldCursor editTextBoldCursor, sy0[] sy0VarArr) {
        this.b = zArr;
        this.c = rjfVar;
        this.d = k61Var;
        this.e = editTextBoldCursor;
        this.f = sy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        sy0[] sy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        k61 k61Var = this.d;
        rjf rjfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    k61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    rjfVar.a(Long.valueOf(j), new b1b(editTextBoldCursor, sy0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    k61Var.setLoading(true);
                    rjfVar.a(0L, new lea(zArr, editTextBoldCursor, sy0VarArr, (byte) 23));
                    return;
                }
                return;
        }
    }

    public a1b(boolean[] zArr, rjf rjfVar, EditTextBoldCursor editTextBoldCursor, k61 k61Var, sy0[] sy0VarArr) {
        this.b = zArr;
        this.c = rjfVar;
        this.e = editTextBoldCursor;
        this.d = k61Var;
        this.f = sy0VarArr;
    }
}
