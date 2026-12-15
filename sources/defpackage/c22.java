package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class c22 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final b32 d;

    public c22(b32 b32Var, e eVar) {
        this.d = b32Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        b32 b32Var = this.d;
        ayb aybVar = b32Var.a;
        jo joVar = b32Var.A0;
        b22 b22Var = b32Var.Y1;
        int i2 = b32Var.N2;
        jo joVar2 = b32Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            p22 p22Var = b32Var.H1;
            if (p22Var != null) {
                p22Var.Q(p22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            ry3.l(editable, b22Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        b32Var.M0 = codePointCount;
        on0 on0Var = b32Var.v0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        on0Var.a(z, true);
        int i3 = b32Var.L0;
        if (i3 > 0 && (i = i3 - b32Var.M0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = ii6.E(j, ',');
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
                gzb.U(joVar2, eyb.j7, aybVar);
                z2 = false;
            } else {
                gzb.U(joVar2, eyb.s6, aybVar);
                z2 = true;
            }
            joVar.c(ii6.E(j, ','), false, true);
            joVar.setAlpha(1.0f);
        } else {
            joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new o91(this, (byte) 14));
            joVar.setAlpha(0.0f);
            z2 = true;
        }
        if (b32Var.d2 != z2) {
            b32Var.d2 = z2;
            b32Var.R1.invalidate();
        }
        if (!b32Var.i3 && !mj7.s1(i2).N3() && !glc.h(i2).p() && b32Var.M0 > mj7.s1(i2).n4.p1.f() && b32Var.M0 < mj7.s1(i2).n4.q1.f()) {
            b32Var.i3 = true;
            b32Var.b1(this.c);
        }
        if (b32Var.h1) {
            if (b22Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(b22Var.getText().toString().trim())) {
                z4 = true;
            }
            b32Var.Z0(z4);
        }
        b32Var.P(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        b32 b32Var = this.d;
        if (b32Var.G4 == null) {
            b32Var.U();
        }
        if (b32Var.G4.getAdapter() != null) {
            b32Var.G4.setReversed(true);
            b32Var.G4.getAdapter().U(charSequence, b32Var.Y1.getEditText().getSelectionStart(), null, false, false);
            b32Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
