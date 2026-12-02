package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class fja implements TextWatcher {
    public final byte a;
    public final zja b;

    public fja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                ol.d3(new f1a(this, (byte) 22));
                return;
            default:
                zja zjaVar = this.b;
                sja sjaVar = zjaVar.B1;
                t8b t8bVar = zjaVar.H1;
                jt4 jt4Var = zjaVar.p2;
                if (!TextUtils.isEmpty(jt4Var.r.getText())) {
                    zjaVar.y0(false);
                }
                if (zjaVar.r2) {
                    String obj = jt4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (t8bVar != null) {
                            t8bVar.d.setText(pf6.M0(2131747885, null));
                        }
                    } else if (zjaVar.w1.getAdapter() != sjaVar) {
                        int C0 = zjaVar.C0();
                        t8bVar.d.setText(pf6.M0(2131747885, null));
                        t8bVar.e(false, true);
                        zjaVar.y0(false);
                        sjaVar.f();
                        if (C0 > 0) {
                            zjaVar.y1.g1(0, -C0);
                        }
                    }
                    wja wjaVar = zjaVar.D1;
                    if (wjaVar != null) {
                        wjaVar.E(obj);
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
