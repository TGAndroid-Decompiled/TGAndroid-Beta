package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t7b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final smc c;
    public final o61 d;
    public final EditTextBoldCursor e;
    public final vy0[] f;

    public t7b(boolean[] zArr, smc smcVar, o61 o61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = smcVar;
        this.d = o61Var;
        this.e = editTextBoldCursor;
        this.f = vy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        vy0[] vy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        o61 o61Var = this.d;
        smc smcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    smcVar.a(Long.valueOf(j), new v7b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o61Var.setLoading(true);
                    smcVar.a(0L, new kza(zArr, editTextBoldCursor, vy0VarArr, (byte) 12));
                    return;
                }
                return;
        }
    }

    public t7b(boolean[] zArr, smc smcVar, EditTextBoldCursor editTextBoldCursor, o61 o61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = smcVar;
        this.e = editTextBoldCursor;
        this.d = o61Var;
        this.f = vy0VarArr;
    }
}
