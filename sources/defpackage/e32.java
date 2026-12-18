package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class e32 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final d42 d;

    public e32(d42 d42Var, e eVar) {
        this.d = d42Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        d42 d42Var = this.d;
        f6c f6cVar = d42Var.a;
        ko koVar = d42Var.D0;
        d32 d32Var = d42Var.b2;
        int i2 = d42Var.Q2;
        ko koVar2 = d42Var.E0;
        if (this.b != TextUtils.isEmpty(editable)) {
            r32 r32Var = d42Var.K1;
            if (r32Var != null) {
                r32Var.O(r32Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            m14.l(editable, d32Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        d42Var.P0 = codePointCount;
        fo0 fo0Var = d42Var.y0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        int i3 = d42Var.O0;
        if (i3 > 0 && (i = i3 - d42Var.P0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = on6.E(j, ',');
            if (koVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            koVar2.c(E, z3, true);
            if (koVar2.getVisibility() != 0) {
                koVar2.setVisibility(0);
                koVar2.setAlpha(0.0f);
                koVar2.setScaleX(0.5f);
                koVar2.setScaleY(0.5f);
            }
            koVar2.animate().setListener(null).cancel();
            koVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                m7c.U(koVar2, j6c.j7, f6cVar);
                z2 = false;
            } else {
                m7c.U(koVar2, j6c.s6, f6cVar);
                z2 = true;
            }
            koVar.c(on6.E(j, ','), false, true);
            koVar.setAlpha(1.0f);
        } else {
            koVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fa1(this, (byte) 15));
            koVar.setAlpha(0.0f);
            z2 = true;
        }
        if (d42Var.g2 != z2) {
            d42Var.g2 = z2;
            d42Var.U1.invalidate();
        }
        if (!d42Var.l3 && !ep7.s1(i2).N3() && !ztc.h(i2).p() && d42Var.P0 > ep7.s1(i2).q4.q1.f() && d42Var.P0 < ep7.s1(i2).q4.r1.f()) {
            d42Var.l3 = true;
            d42Var.b1(this.c);
        }
        if (d42Var.k1) {
            if (d32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(d32Var.getText().toString().trim())) {
                z4 = true;
            }
            d42Var.Z0(z4);
        }
        d42Var.O(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        d42 d42Var = this.d;
        if (d42Var.J4 == null) {
            d42Var.T();
        }
        if (d42Var.J4.getAdapter() != null) {
            d42Var.J4.setReversed(true);
            d42Var.J4.getAdapter().U(charSequence, d42Var.b2.getEditText().getSelectionStart(), null, false, false);
            d42Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
