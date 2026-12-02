package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class pia implements TextWatcher {
    public final byte a;
    public final jja b;

    public pia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                gl.d3(new n0a(this, (byte) 23));
                return;
            default:
                jja jjaVar = this.b;
                cja cjaVar = jjaVar.B1;
                a8b a8bVar = jjaVar.H1;
                ps4 ps4Var = jjaVar.p2;
                if (!TextUtils.isEmpty(ps4Var.r.getText())) {
                    jjaVar.y0(false);
                }
                if (jjaVar.r2) {
                    String obj = ps4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (a8bVar != null) {
                            a8bVar.d.setText(ue6.M0(2131747885, null));
                        }
                    } else if (jjaVar.w1.getAdapter() != cjaVar) {
                        int C0 = jjaVar.C0();
                        a8bVar.d.setText(ue6.M0(2131747885, null));
                        a8bVar.e(false, true);
                        jjaVar.y0(false);
                        cjaVar.f();
                        if (C0 > 0) {
                            jjaVar.y1.g1(0, -C0);
                        }
                    }
                    gja gjaVar = jjaVar.D1;
                    if (gjaVar != null) {
                        gjaVar.E(obj);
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
