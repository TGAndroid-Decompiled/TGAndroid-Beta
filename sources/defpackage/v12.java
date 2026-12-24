package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class v12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final u22 d;

    public v12(u22 u22Var, e eVar) {
        this.d = u22Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        u22 u22Var = this.d;
        k0c k0cVar = u22Var.a;
        jo joVar = u22Var.A0;
        u12 u12Var = u22Var.Y1;
        int i2 = u22Var.N2;
        jo joVar2 = u22Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            i22 i22Var = u22Var.H1;
            if (i22Var != null) {
                i22Var.P(i22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            sy3.l(editable, u12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        u22Var.M0 = codePointCount;
        mn0 mn0Var = u22Var.v0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        mn0Var.a(z, true);
        int i3 = u22Var.L0;
        if (i3 > 0 && (i = i3 - u22Var.M0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = wi6.E(j, ',');
            if (joVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            joVar2.c(E, z3, true);
            if (joVar2.getVisibility() != 0) {
                joVar2.setVisibility(0);
                joVar2.setAlpha(0.0f);
                joVar2.setScaleX(0.5f);
                joVar2.setScaleY(0.5f);
            }
            joVar2.animate().setListener(null).cancel();
            joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                r1c.U(joVar2, p0c.j7, k0cVar);
                z2 = false;
            } else {
                r1c.U(joVar2, p0c.s6, k0cVar);
                z2 = true;
            }
            joVar.c(wi6.E(j, ','), false, true);
            joVar.setAlpha(1.0f);
        } else {
            joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91(this, (byte) 14));
            joVar.setAlpha(0.0f);
            z2 = true;
        }
        if (u22Var.d2 != z2) {
            u22Var.d2 = z2;
            u22Var.R1.invalidate();
        }
        if (!u22Var.i3 && !pk7.u1(i2).P3() && !znc.h(i2).p() && u22Var.M0 > pk7.u1(i2).n4.v1.f() && u22Var.M0 < pk7.u1(i2).n4.w1.f()) {
            u22Var.i3 = true;
            u22Var.b1(this.c);
        }
        if (u22Var.h1) {
            if (u12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(u12Var.getText().toString().trim())) {
                z4 = true;
            }
            u22Var.Z0(z4);
        }
        u22Var.O(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        u22 u22Var = this.d;
        if (u22Var.G4 == null) {
            u22Var.T();
        }
        if (u22Var.G4.getAdapter() != null) {
            u22Var.G4.setReversed(true);
            u22Var.G4.getAdapter().U(charSequence, u22Var.Y1.getEditText().getSelectionStart(), null, false, false);
            u22Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
