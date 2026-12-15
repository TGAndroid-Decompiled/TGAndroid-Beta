package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class bna implements TextWatcher {
    public final byte a;
    public final wna b;

    public bna(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                bm.f3(new bfa(this, (byte) 5));
                return;
            default:
                wna wnaVar = this.b;
                ona onaVar = wnaVar.B1;
                zcb zcbVar = wnaVar.H1;
                pu4 pu4Var = wnaVar.p2;
                if (!TextUtils.isEmpty(pu4Var.r.getText())) {
                    wnaVar.y0(false);
                }
                if (wnaVar.r2) {
                    String obj = pu4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (zcbVar != null) {
                            zcbVar.d.setText(ki6.M0(2131747813, null));
                        }
                    } else if (wnaVar.w1.getAdapter() != onaVar) {
                        int C0 = wnaVar.C0();
                        zcbVar.d.setText(ki6.M0(2131747813, null));
                        zcbVar.e(false, true);
                        wnaVar.y0(false);
                        onaVar.f();
                        if (C0 > 0) {
                            wnaVar.y1.g1(0, -C0);
                        }
                    }
                    tna tnaVar = wnaVar.D1;
                    if (tnaVar != null) {
                        tnaVar.E(obj);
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
