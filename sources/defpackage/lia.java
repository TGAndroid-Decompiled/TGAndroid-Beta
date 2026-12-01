package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class lia implements TextWatcher {
    public final byte a;
    public final fja b;

    public lia(fja fjaVar, byte b) {
        this.a = b;
        this.b = fjaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                gl.d3(new j0a(this, (byte) 23));
                return;
            default:
                fja fjaVar = this.b;
                yia yiaVar = fjaVar.B1;
                w7b w7bVar = fjaVar.H1;
                ps4 ps4Var = fjaVar.p2;
                if (!TextUtils.isEmpty(ps4Var.r.getText())) {
                    fjaVar.y0(false);
                }
                if (fjaVar.r2) {
                    String obj = ps4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (w7bVar != null) {
                            w7bVar.d.setText(ue6.M0(2131747890, null));
                        }
                    } else if (fjaVar.w1.getAdapter() != yiaVar) {
                        int C0 = fjaVar.C0();
                        w7bVar.d.setText(ue6.M0(2131747890, null));
                        w7bVar.e(false, true);
                        fjaVar.y0(false);
                        yiaVar.f();
                        if (C0 > 0) {
                            fjaVar.y1.g1(0, -C0);
                        }
                    }
                    cja cjaVar = fjaVar.D1;
                    if (cjaVar != null) {
                        cjaVar.E(obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
