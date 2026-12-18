package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class b32 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public b32(KeyEvent.Callback callback, byte b) {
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
                d42 d42Var = (d42) callback;
                f6c f6cVar = d42Var.a;
                ko koVar = d42Var.E0;
                a32 a32Var = d42Var.Q1;
                ko koVar2 = d42Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    r32 r32Var = d42Var.K1;
                    if (r32Var != null) {
                        r32Var.O(r32Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    m14.l(editable, a32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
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
                int i2 = d42Var.O0;
                if (i2 > 0 && (i = i2 - d42Var.P0) <= 100) {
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
                    koVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fa1(this, (byte) 14));
                    koVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (d42Var.g2 != z2) {
                    d42Var.g2 = z2;
                    d42Var.U1.invalidate();
                }
                if (!d42Var.k1) {
                    if (a32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(a32Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    d42Var.Z0(z4);
                }
                d42Var.O(true);
                return;
            default:
                efd efdVar = (efd) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        efdVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                efdVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                efd efdVar = (efd) this.d;
                afd afdVar = efdVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && afdVar.getLayout() != null) {
                    efdVar.R = afdVar.getLayout().getLineLeft(0) - afdVar.getScrollX();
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
                d42 d42Var = (d42) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (d42Var.J4 == null) {
                    d42Var.T();
                }
                if (d42Var.J4.getAdapter() != null) {
                    d42Var.J4.setReversed(false);
                    d42Var.J4.getAdapter().U(charSequence, d42Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    d42Var.l1();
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
                efd efdVar = (efd) callback;
                if (!efdVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        add addVar = efdVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (addVar.y && addVar.r && addVar.H == -1) {
                            ei9 ei9Var = addVar.h;
                            if (ei9Var != null) {
                                if (!ei9Var.b()) {
                                    addVar.h.setProgress(0.0f);
                                    addVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = addVar.h0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            addVar.h0 = cyb.y(f2, f, 360.0f, -360.0f);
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
