package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class lka implements TextWatcher {
    public final byte a;
    public final fla b;

    public lka(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                pl.e3(new ax9(this, (byte) 27));
                return;
            default:
                fla flaVar = this.b;
                yka ykaVar = flaVar.B1;
                gab gabVar = flaVar.H1;
                st4 st4Var = flaVar.p2;
                if (!TextUtils.isEmpty(st4Var.r.getText())) {
                    flaVar.y0(false);
                }
                if (flaVar.r2) {
                    String obj = st4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (gabVar != null) {
                            gabVar.d.setText(ag6.M0(2131747845, null));
                        }
                    } else if (flaVar.w1.getAdapter() != ykaVar) {
                        int C0 = flaVar.C0();
                        gabVar.d.setText(ag6.M0(2131747845, null));
                        gabVar.e(false, true);
                        flaVar.y0(false);
                        ykaVar.f();
                        if (C0 > 0) {
                            flaVar.y1.g1(0, -C0);
                        }
                    }
                    cla claVar = flaVar.D1;
                    if (claVar != null) {
                        claVar.E(obj);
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
