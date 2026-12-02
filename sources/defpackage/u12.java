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
                stb stbVar = w22Var.a;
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
                    String E = pf6.E(j, ',');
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
                        vub.U(unVar2, xtb.p7, stbVar);
                        z2 = false;
                    } else {
                        vub.U(unVar2, xtb.y6, stbVar);
                        z2 = true;
                    }
                    unVar.c(pf6.E(j, ','), false, true);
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
                j0d j0dVar = (j0d) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        j0dVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                j0dVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                j0d j0dVar = (j0d) this.d;
                f0d f0dVar = j0dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && f0dVar.getLayout() != null) {
                    j0dVar.O = f0dVar.getLayout().getLineLeft(0) - f0dVar.getScrollX();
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
                j0d j0dVar = (j0d) callback;
                if (!j0dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        fyc fycVar = j0dVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (fycVar.y && fycVar.r && fycVar.E == -1) {
                            o79 o79Var = fycVar.h;
                            if (o79Var != null) {
                                if (!o79Var.b()) {
                                    fycVar.h.setProgress(0.0f);
                                    fycVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = fycVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            fycVar.e0 = utb.f(f2, f, 360.0f, -360.0f);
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
