package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hhb implements View.OnClickListener {
    public final byte a = 0;
    public final boolean[] b;
    public final jhe c;
    public final z71 d;
    public final EditTextBoldCursor e;
    public final d01[] f;

    public hhb(boolean[] zArr, jhe jheVar, z71 z71Var, EditTextBoldCursor editTextBoldCursor, d01[] d01VarArr) {
        this.b = zArr;
        this.c = jheVar;
        this.d = z71Var;
        this.e = editTextBoldCursor;
        this.f = d01VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        d01[] d01VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        z71 z71Var = this.d;
        jhe jheVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    z71Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    jheVar.a(Long.valueOf(j), new jhb(editTextBoldCursor, d01VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    z71Var.setLoading(true);
                    jheVar.a(0L, new kta(zArr, editTextBoldCursor, d01VarArr, (byte) 22));
                    return;
                }
                return;
        }
    }

    public hhb(boolean[] zArr, jhe jheVar, EditTextBoldCursor editTextBoldCursor, z71 z71Var, d01[] d01VarArr) {
        this.b = zArr;
        this.c = jheVar;
        this.e = editTextBoldCursor;
        this.d = z71Var;
        this.f = d01VarArr;
    }
}
