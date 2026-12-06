package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m5b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final fkc c;
    public final g61 d;
    public final EditTextBoldCursor e;
    public final qy0[] f;

    public m5b(boolean[] zArr, fkc fkcVar, g61 g61Var, EditTextBoldCursor editTextBoldCursor, qy0[] qy0VarArr) {
        this.b = zArr;
        this.c = fkcVar;
        this.d = g61Var;
        this.e = editTextBoldCursor;
        this.f = qy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        qy0[] qy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        g61 g61Var = this.d;
        fkc fkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    g61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    fkcVar.a(Long.valueOf(j), new o5b(editTextBoldCursor, qy0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    g61Var.setLoading(true);
                    fkcVar.a(0L, new vza(zArr, editTextBoldCursor, qy0VarArr, (byte) 9));
                    return;
                }
                return;
        }
    }

    public m5b(boolean[] zArr, fkc fkcVar, EditTextBoldCursor editTextBoldCursor, g61 g61Var, qy0[] qy0VarArr) {
        this.b = zArr;
        this.c = fkcVar;
        this.e = editTextBoldCursor;
        this.d = g61Var;
        this.f = qy0VarArr;
    }
}
