package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class g22 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final f32 d;

    public g22(f32 f32Var, e eVar) {
        this.d = f32Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        f32 f32Var = this.d;
        iwb iwbVar = f32Var.a;
        io ioVar = f32Var.A0;
        f22 f22Var = f32Var.Y1;
        int i2 = f32Var.N2;
        io ioVar2 = f32Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            t22 t22Var = f32Var.H1;
            if (t22Var != null) {
                t22Var.P(t22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            dy3.l(editable, f22Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        f32Var.M0 = codePointCount;
        nn0 nn0Var = f32Var.v0;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        nn0Var.a(z, true);
        int i3 = f32Var.L0;
        if (i3 > 0 && (i = i3 - f32Var.M0) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = kh6.E(j, ',');
            if (ioVar2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ioVar2.c(E, z3, true);
            if (ioVar2.getVisibility() != 0) {
                ioVar2.setVisibility(0);
                ioVar2.setAlpha(0.0f);
                ioVar2.setScaleX(0.5f);
                ioVar2.setScaleY(0.5f);
            }
            ioVar2.animate().setListener(null).cancel();
            ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                lxb.U(ioVar2, nwb.p7, iwbVar);
                z2 = false;
            } else {
                lxb.U(ioVar2, nwb.y6, iwbVar);
                z2 = true;
            }
            ioVar.c(kh6.E(j, ','), false, true);
            ioVar.setAlpha(1.0f);
        } else {
            ioVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91(this, (byte) 14));
            ioVar.setAlpha(0.0f);
            z2 = true;
        }
        if (f32Var.d2 != z2) {
            f32Var.d2 = z2;
            f32Var.R1.invalidate();
        }
        if (!f32Var.i3 && !xi7.s1(i2).N3() && !njc.h(i2).p() && f32Var.M0 > xi7.s1(i2).n4.r1.f() && f32Var.M0 < xi7.s1(i2).n4.s1.f()) {
            f32Var.i3 = true;
            f32Var.b1(this.c);
        }
        if (f32Var.h1) {
            if (f22Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(f22Var.getText().toString().trim())) {
                z4 = true;
            }
            f32Var.Z0(z4);
        }
        f32Var.P(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        f32 f32Var = this.d;
        if (f32Var.G4 == null) {
            f32Var.U();
        }
        if (f32Var.G4.getAdapter() != null) {
            f32Var.G4.setReversed(true);
            f32Var.G4.getAdapter().U(charSequence, f32Var.Y1.getEditText().getSelectionStart(), null, false, false);
            f32Var.l1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
