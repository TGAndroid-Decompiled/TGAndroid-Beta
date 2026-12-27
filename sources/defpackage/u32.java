package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class u32 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final t42 d;

    public u32(t42 t42Var, e eVar) {
        this.d = t42Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        t42 t42Var = this.d;
        krd krdVar = t42Var.a;
        ip ipVar = t42Var.D0;
        t32 t32Var = t42Var.b2;
        int i2 = t42Var.Q2;
        ip ipVar2 = t42Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            h42 h42Var = t42Var.K1;
            if (h42Var != null) {
                h42Var.N(h42Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            p24.l(editable, t32Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        t42Var.P0 = codePointCount;
        bp0 bp0Var = t42Var.y0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        bp0Var.a(z, true);
        int i3 = t42Var.O0;
        if (i3 > 0 && (i = i3 - t42Var.P0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = qo6.E(j, ',');
            if (ipVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ipVar2.c(E, z3, true);
            if (ipVar2.getVisibility() != 0) {
                ipVar2.setVisibility(0);
                ipVar2.setAlpha(0.0f);
                ipVar2.setScaleX(0.5f);
                ipVar2.setScaleY(0.5f);
            }
            ipVar2.animate().setListener(null).cancel();
            ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                qsd.U(ipVar2, ord.j7, krdVar);
                z2 = false;
            } else {
                qsd.U(ipVar2, ord.s6, krdVar);
                z2 = true;
            }
            ipVar.c(qo6.E(j, ','), false, true);
            ipVar.setAlpha(1.0f);
        } else {
            ipVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new k01(this, (byte) 17));
            ipVar.setAlpha(0.0f);
            z2 = true;
        }
        if (t42Var.g2 != z2) {
            t42Var.g2 = z2;
            t42Var.U1.invalidate();
        }
        if (!t42Var.l3 && !kq7.w1(i2).T3() && !mfe.h(i2).p() && t42Var.P0 > kq7.w1(i2).r4.x1.f() && t42Var.P0 < kq7.w1(i2).r4.y1.f()) {
            t42Var.l3 = true;
            t42Var.b1(this.c);
        }
        if (t42Var.k1) {
            if (t32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(t32Var.getText().toString().trim())) {
                z4 = true;
            }
            t42Var.Z0(z4);
        }
        t42Var.N(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        t42 t42Var = this.d;
        if (t42Var.J4 == null) {
            t42Var.T();
        }
        if (t42Var.J4.getAdapter() != null) {
            t42Var.J4.setReversed(true);
            t42Var.J4.getAdapter().U(charSequence, t42Var.b2.getEditText().getSelectionStart(), null, false, false);
            t42Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
