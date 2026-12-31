package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class iha implements TextWatcher {
    public final byte a;
    public final bia b;

    public iha(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                pm.h3(new d5a(this, (byte) 15));
                return;
            default:
                bia biaVar = this.b;
                l72 l72Var = biaVar.E1;
                r5b r5bVar = biaVar.K1;
                vs4 vs4Var = biaVar.s2;
                if (!TextUtils.isEmpty(vs4Var.r.getText())) {
                    biaVar.y0(false);
                }
                if (biaVar.u2) {
                    String obj = vs4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (r5bVar != null) {
                            r5bVar.d.setText(rf6.M0(2131747703, null));
                        }
                    } else if (biaVar.z1.getAdapter() != l72Var) {
                        int C0 = biaVar.C0();
                        r5bVar.d.setText(rf6.M0(2131747703, null));
                        r5bVar.e(false, true);
                        biaVar.y0(false);
                        l72Var.f();
                        if (C0 > 0) {
                            biaVar.B1.g1(0, -C0);
                        }
                    }
                    yha yhaVar = biaVar.G1;
                    if (yhaVar != null) {
                        yhaVar.E(obj);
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
