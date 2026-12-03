package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class u12 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public u12(KeyEvent.Callback callback, byte b) {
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
                w22 w22Var = (w22) callback;
                rtb rtbVar = w22Var.a;
                un unVar = w22Var.B0;
                t12 t12Var = w22Var.N1;
                un unVar2 = w22Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    k22 k22Var = w22Var.H1;
                    if (k22Var != null) {
                        k22Var.P(k22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    sx3.l(editable, t12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                w22Var.M0 = codePointCount;
                cn0 cn0Var = w22Var.v0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                cn0Var.a(z, true);
                int i2 = w22Var.L0;
                if (i2 > 0 && (i = i2 - w22Var.M0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = of6.E(j, ',');
                    if (unVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    unVar2.c(E, z3, true);
                    if (unVar2.getVisibility() != 0) {
                        unVar2.setVisibility(0);
                        unVar2.setAlpha(0.0f);
                        unVar2.setScaleX(0.5f);
                        unVar2.setScaleY(0.5f);
                    }
                    unVar2.animate().setListener(null).cancel();
                    unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        uub.U(unVar2, wtb.p7, rtbVar);
                        z2 = false;
                    } else {
                        uub.U(unVar2, wtb.y6, rtbVar);
                        z2 = true;
                    }
                    unVar.c(of6.E(j, ','), false, true);
                    unVar.setAlpha(1.0f);
                } else {
                    unVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new z81(this, (byte) 13));
                    unVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (w22Var.d2 != z2) {
                    w22Var.d2 = z2;
                    w22Var.R1.invalidate();
                }
                if (!w22Var.h1) {
                    if (t12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(t12Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    w22Var.Z0(z4);
                }
                w22Var.P(true);
                return;
            default:
                i0d i0dVar = (i0d) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        i0dVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                i0dVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                i0d i0dVar = (i0d) this.d;
                e0d e0dVar = i0dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && e0dVar.getLayout() != null) {
                    i0dVar.O = e0dVar.getLayout().getLineLeft(0) - e0dVar.getScrollX();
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
                w22 w22Var = (w22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (w22Var.G4 == null) {
                    w22Var.U();
                }
                if (w22Var.G4.getAdapter() != null) {
                    w22Var.G4.setReversed(false);
                    w22Var.G4.getAdapter().U(charSequence, w22Var.N1.getEditText().getSelectionStart(), null, false, false);
                    w22Var.l1();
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
                i0d i0dVar = (i0d) callback;
                if (!i0dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        eyc eycVar = i0dVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (eycVar.y && eycVar.r && eycVar.E == -1) {
                            n79 n79Var = eycVar.h;
                            if (n79Var != null) {
                                if (!n79Var.b()) {
                                    eycVar.h.setProgress(0.0f);
                                    eycVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = eycVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            eycVar.e0 = ttb.f(f2, f, 360.0f, -360.0f);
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
