package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r3b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final jic c;
    public final b61 d;
    public final EditTextBoldCursor e;
    public final ly0[] f;

    public r3b(boolean[] zArr, jic jicVar, b61 b61Var, EditTextBoldCursor editTextBoldCursor, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = jicVar;
        this.d = b61Var;
        this.e = editTextBoldCursor;
        this.f = ly0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        ly0[] ly0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        b61 b61Var = this.d;
        jic jicVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    jicVar.a(Long.valueOf(j), new t3b(editTextBoldCursor, ly0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    b61Var.setLoading(true);
                    jicVar.a(0L, new jya(zArr, editTextBoldCursor, ly0VarArr, (byte) 7));
                    return;
                }
                return;
        }
    }

    public r3b(boolean[] zArr, jic jicVar, EditTextBoldCursor editTextBoldCursor, b61 b61Var, ly0[] ly0VarArr) {
        this.b = zArr;
        this.c = jicVar;
        this.e = editTextBoldCursor;
        this.d = b61Var;
        this.f = ly0VarArr;
    }
}
