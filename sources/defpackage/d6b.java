package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d6b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final qkc c;
    public final l61 d;
    public final EditTextBoldCursor e;
    public final vy0[] f;

    public d6b(boolean[] zArr, qkc qkcVar, l61 l61Var, EditTextBoldCursor editTextBoldCursor, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = qkcVar;
        this.d = l61Var;
        this.e = editTextBoldCursor;
        this.f = vy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        vy0[] vy0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        l61 l61Var = this.d;
        qkc qkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    qkcVar.a(Long.valueOf(j), new f6b(editTextBoldCursor, vy0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    l61Var.setLoading(true);
                    qkcVar.a(0L, new j0b(zArr, editTextBoldCursor, vy0VarArr, (byte) 10));
                    return;
                }
                return;
        }
    }

    public d6b(boolean[] zArr, qkc qkcVar, EditTextBoldCursor editTextBoldCursor, l61 l61Var, vy0[] vy0VarArr) {
        this.b = zArr;
        this.c = qkcVar;
        this.e = editTextBoldCursor;
        this.d = l61Var;
        this.f = vy0VarArr;
    }
}
