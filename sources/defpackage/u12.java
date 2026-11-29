package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;
public final class u12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final e c;
    public final o22 d;

    public u12(o22 o22Var, e eVar) {
        this.d = o22Var;
        this.c = eVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        o22 o22Var = this.d;
        jo joVar = o22Var.t1;
        s12 s12Var = o22Var.M2;
        int i2 = o22Var.G3;
        jo joVar2 = o22Var.u1;
        if (this.b != TextUtils.isEmpty(editable)) {
            g22 g22Var = o22Var.v2;
            if (g22Var != null) {
                g22Var.E(g22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z4 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            uw3.l(editable, s12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        o22Var.F1 = codePointCount;
        fn0 fn0Var = o22Var.o1;
        if (codePointCount > 0) {
            z = true;
        } else {
            z = false;
        }
        fn0Var.a(z, true);
        int i3 = o22Var.E1;
        if (i3 > 0 && (i = i3 - o22Var.F1) <= 100) {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            String E = nd6.E(j, ',');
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
                asb.U(joVar2, brb.p7, o22Var.J0);
                z2 = false;
            } else {
                asb.U(joVar2, brb.y6, o22Var.J0);
                z2 = true;
            }
            joVar.c(nd6.E(j, ','), false, true);
            joVar.setAlpha(1.0f);
        } else {
            joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new c91(this, (byte) 14));
            joVar.setAlpha(0.0f);
            z2 = true;
        }
        if (o22Var.R2 != z2) {
            o22Var.R2 = z2;
            o22Var.F2.invalidate();
        }
        if (!o22Var.f4 && !ye7.t1(i2).N3() && !aec.h(i2).p() && o22Var.F1 > ye7.t1(i2).m4.o1.f() && o22Var.F1 < ye7.t1(i2).m4.p1.f()) {
            o22Var.f4 = true;
            o22Var.z1(this.c);
        }
        if (o22Var.W1) {
            if (s12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(s12Var.getText().toString().trim())) {
                z4 = true;
            }
            o22Var.x1(z4);
        }
        o22Var.J0(true);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        o22 o22Var = this.d;
        if (o22Var.B4 == null) {
            o22Var.P0();
        }
        if (o22Var.B4.getAdapter() != null) {
            o22Var.B4.setReversed(true);
            o22Var.B4.getAdapter().U(charSequence, o22Var.M2.getEditText().getSelectionStart(), null, false, false);
            o22Var.F1();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
