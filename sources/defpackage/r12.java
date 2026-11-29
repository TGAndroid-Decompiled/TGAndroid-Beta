package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class r12 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public r12(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.d = callback;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        byte b = this.a;
        boolean z4 = false;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                o22 o22Var = (o22) callback;
                jo joVar = o22Var.u1;
                q12 q12Var = o22Var.B2;
                jo joVar2 = o22Var.t1;
                if (this.c != TextUtils.isEmpty(editable)) {
                    g22 g22Var = o22Var.v2;
                    if (g22Var != null) {
                        g22Var.E(g22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    uw3.l(editable, q12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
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
                int i2 = o22Var.E1;
                if (i2 > 0 && (i = i2 - o22Var.F1) <= 100) {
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
                    joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new c91(this, (byte) 13));
                    joVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (o22Var.R2 != z2) {
                    o22Var.R2 = z2;
                    o22Var.F2.invalidate();
                }
                if (!o22Var.W1) {
                    if (q12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(q12Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    o22Var.x1(z4);
                }
                o22Var.J0(true);
                return;
            default:
                ixc ixcVar = (ixc) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        ixcVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                ixcVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                ixc ixcVar = (ixc) this.d;
                exc excVar = ixcVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && excVar.getLayout() != null) {
                    ixcVar.O = excVar.getLayout().getLineLeft(0) - excVar.getScrollX();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        float f;
        byte b = this.a;
        KeyEvent.Callback callback = this.d;
        boolean z2 = true;
        switch (b) {
            case 0:
                o22 o22Var = (o22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (o22Var.B4 == null) {
                    o22Var.P0();
                }
                if (o22Var.B4.getAdapter() != null) {
                    o22Var.B4.setReversed(false);
                    o22Var.B4.getAdapter().U(charSequence, o22Var.B2.getEditText().getSelectionStart(), null, false, false);
                    o22Var.F1();
                    return;
                }
                return;
            default:
                if (i3 > 0 && TextUtils.equals(charSequence, "0")) {
                    z = true;
                } else {
                    z = false;
                }
                this.b = z;
                ixc ixcVar = (ixc) callback;
                if (!ixcVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        evc evcVar = ixcVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (evcVar.y && evcVar.r && evcVar.E == -1) {
                            t49 t49Var = evcVar.h;
                            if (t49Var != null) {
                                if (!t49Var.b()) {
                                    evcVar.h.setProgress(0.0f);
                                    evcVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = evcVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            evcVar.e0 = yqb.f(f2, f, 360.0f, -360.0f);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }
}
