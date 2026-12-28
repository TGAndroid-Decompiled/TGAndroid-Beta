package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d6b implements View.OnClickListener {
    public final byte a = 0;
    public final boolean[] b;
    public final w7f c;
    public final v61 d;
    public final EditTextBoldCursor e;
    public final dz0[] f;

    public d6b(boolean[] zArr, w7f w7fVar, v61 v61Var, EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = w7fVar;
        this.d = v61Var;
        this.e = editTextBoldCursor;
        this.f = dz0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        dz0[] dz0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        v61 v61Var = this.d;
        w7f w7fVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    v61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    w7fVar.a(Long.valueOf(j), new f6b(editTextBoldCursor, dz0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    v61Var.setLoading(true);
                    w7fVar.a(0L, new xna(zArr, editTextBoldCursor, dz0VarArr, (byte) 21));
                    return;
                }
                return;
        }
    }

    public d6b(boolean[] zArr, w7f w7fVar, EditTextBoldCursor editTextBoldCursor, v61 v61Var, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = w7fVar;
        this.e = editTextBoldCursor;
        this.d = v61Var;
        this.f = dz0VarArr;
    }
}
