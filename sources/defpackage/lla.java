package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class lla implements TextWatcher {
    public final byte a;
    public final gma b;

    public lla(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                am.f3(new jia(this, (byte) 1));
                return;
            default:
                gma gmaVar = this.b;
                yla ylaVar = gmaVar.B1;
                gbb gbbVar = gmaVar.H1;
                zt4 zt4Var = gmaVar.p2;
                if (!TextUtils.isEmpty(zt4Var.r.getText())) {
                    gmaVar.y0(false);
                }
                if (gmaVar.r2) {
                    String obj = zt4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (gbbVar != null) {
                            gbbVar.d.setText(jh6.M0(2131747829, null));
                        }
                    } else if (gmaVar.w1.getAdapter() != ylaVar) {
                        int C0 = gmaVar.C0();
                        gbbVar.d.setText(jh6.M0(2131747829, null));
                        gbbVar.e(false, true);
                        gmaVar.y0(false);
                        ylaVar.f();
                        if (C0 > 0) {
                            gmaVar.y1.g1(0, -C0);
                        }
                    }
                    dma dmaVar = gmaVar.D1;
                    if (dmaVar != null) {
                        dmaVar.E(obj);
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
