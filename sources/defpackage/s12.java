package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class s12 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public s12(KeyEvent.Callback callback, byte b) {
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
                u22 u22Var = (u22) callback;
                k0c k0cVar = u22Var.a;
                jo joVar = u22Var.B0;
                r12 r12Var = u22Var.N1;
                jo joVar2 = u22Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    i22 i22Var = u22Var.H1;
                    if (i22Var != null) {
                        i22Var.P(i22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    sy3.l(editable, r12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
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
                int i2 = u22Var.L0;
                if (i2 > 0 && (i = i2 - u22Var.M0) <= 100) {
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
                    joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91(this, (byte) 13));
                    joVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (u22Var.d2 != z2) {
                    u22Var.d2 = z2;
                    u22Var.R1.invalidate();
                }
                if (!u22Var.h1) {
                    if (r12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(r12Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    u22Var.Z0(z4);
                }
                u22Var.O(true);
                return;
            default:
                d8d d8dVar = (d8d) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        d8dVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                d8dVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                d8d d8dVar = (d8d) this.d;
                z7d z7dVar = d8dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && z7dVar.getLayout() != null) {
                    d8dVar.O = z7dVar.getLayout().getLineLeft(0) - z7dVar.getScrollX();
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
                u22 u22Var = (u22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (u22Var.G4 == null) {
                    u22Var.T();
                }
                if (u22Var.G4.getAdapter() != null) {
                    u22Var.G4.setReversed(false);
                    u22Var.G4.getAdapter().U(charSequence, u22Var.N1.getEditText().getSelectionStart(), null, false, false);
                    u22Var.l1();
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
                d8d d8dVar = (d8d) callback;
                if (!d8dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        y5d y5dVar = d8dVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (y5dVar.y && y5dVar.r && y5dVar.E == -1) {
                            fd9 fd9Var = y5dVar.h;
                            if (fd9Var != null) {
                                if (!fd9Var.b()) {
                                    y5dVar.h.setProgress(0.0f);
                                    y5dVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = y5dVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            y5dVar.e0 = m0c.f(f2, f, 360.0f, -360.0f);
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
