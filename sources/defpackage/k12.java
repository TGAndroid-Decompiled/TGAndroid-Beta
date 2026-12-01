package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class k12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final j22 d;

    public k12(j22 j22Var, e eVar) {
        this.d = j22Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        j22 j22Var = this.d;
        ysb ysbVar = j22Var.a;
        hn hnVar = j22Var.A0;
        j12 j12Var = j22Var.Y1;
        int i2 = j22Var.N2;
        hn hnVar2 = j22Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            x12 x12Var = j22Var.H1;
            if (x12Var != null) {
                x12Var.P(x12Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            zw3.l(editable, j12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        j22Var.M0 = codePointCount;
        qm0 qm0Var = j22Var.v0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        qm0Var.a(z, true);
        int i3 = j22Var.L0;
        if (i3 > 0 && (i = i3 - j22Var.M0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = ve6.E(j, ',');
            if (hnVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            hnVar2.c(E, z3, true);
            if (hnVar2.getVisibility() != 0) {
                hnVar2.setVisibility(0);
                hnVar2.setAlpha(0.0f);
                hnVar2.setScaleX(0.5f);
                hnVar2.setScaleY(0.5f);
            }
            hnVar2.animate().setListener(null).cancel();
            hnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                aub.U(hnVar2, ctb.p7, ysbVar);
                z2 = false;
            } else {
                aub.U(hnVar2, ctb.y6, ysbVar);
                z2 = true;
            }
            hnVar.c(ve6.E(j, ','), false, true);
            hnVar.setAlpha(1.0f);
        } else {
            hnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new n81(this, (byte) 14));
            hnVar.setAlpha(0.0f);
            z2 = true;
        }
        if (j22Var.d2 != z2) {
            j22Var.d2 = z2;
            j22Var.R1.invalidate();
        }
        if (!j22Var.i3 && !fg7.s1(i2).M3() && !bgc.h(i2).p() && j22Var.M0 > fg7.s1(i2).l4.p1.f() && j22Var.M0 < fg7.s1(i2).l4.q1.f()) {
            j22Var.i3 = true;
            j22Var.b1(this.c);
        }
        if (j22Var.h1) {
            if (j12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(j12Var.getText().toString().trim())) {
                z4 = true;
            }
            j22Var.Z0(z4);
        }
        j22Var.P(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        j22 j22Var = this.d;
        if (j22Var.G4 == null) {
            j22Var.U();
        }
        if (j22Var.G4.getAdapter() != null) {
            j22Var.G4.setReversed(true);
            j22Var.G4.getAdapter().U(charSequence, j22Var.Y1.getEditText().getSelectionStart(), null, false, false);
            j22Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
