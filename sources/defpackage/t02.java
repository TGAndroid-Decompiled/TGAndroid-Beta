package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class t02 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public t02(KeyEvent.Callback callback, byte b) {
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
                s12 s12Var = (s12) callback;
                wue wueVar = s12Var.a;
                xo xoVar = s12Var.E0;
                s02 s02Var = s12Var.Q1;
                xo xoVar2 = s12Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    g12 g12Var = s12Var.K1;
                    if (g12Var != null) {
                        g12Var.N(g12Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    wx3.l(editable, s02Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                s12Var.P0 = codePointCount;
                zn0 zn0Var = s12Var.y0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                zn0Var.a(z, true);
                int i2 = s12Var.O0;
                if (i2 > 0 && (i = i2 - s12Var.P0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = rf6.E(j, ',');
                    if (xoVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    xoVar2.c(E, z3, true);
                    if (xoVar2.getVisibility() != 0) {
                        xoVar2.setVisibility(0);
                        xoVar2.setAlpha(0.0f);
                        xoVar2.setScaleX(0.5f);
                        xoVar2.setScaleY(0.5f);
                    }
                    xoVar2.animate().setListener(null).cancel();
                    xoVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        bwe.U(xoVar2, ave.j7, wueVar);
                        z2 = false;
                    } else {
                        bwe.U(xoVar2, ave.s6, wueVar);
                        z2 = true;
                    }
                    xoVar.c(rf6.E(j, ','), false, true);
                    xoVar.setAlpha(1.0f);
                } else {
                    xoVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new hz0(this, (byte) 15));
                    xoVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (s12Var.g2 != z2) {
                    s12Var.g2 = z2;
                    s12Var.U1.invalidate();
                }
                if (!s12Var.k1) {
                    if (s02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(s02Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    s12Var.Z0(z4);
                }
                s12Var.N(true);
                return;
            default:
                d3g d3gVar = (d3g) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        d3gVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                d3gVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                d3g d3gVar = (d3g) this.d;
                z2g z2gVar = d3gVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && z2gVar.getLayout() != null) {
                    d3gVar.R = z2gVar.getLayout().getLineLeft(0) - z2gVar.getScrollX();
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
                s12 s12Var = (s12) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (s12Var.J4 == null) {
                    s12Var.T();
                }
                if (s12Var.J4.getAdapter() != null) {
                    s12Var.J4.setReversed(false);
                    s12Var.J4.getAdapter().U(charSequence, s12Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    s12Var.l1();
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
                d3g d3gVar = (d3g) callback;
                if (!d3gVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        b1g b1gVar = d3gVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (b1gVar.y && b1gVar.r && b1gVar.H == -1) {
                            d79 d79Var = b1gVar.h;
                            if (d79Var != null) {
                                if (!d79Var.b()) {
                                    b1gVar.h.setProgress(0.0f);
                                    b1gVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = b1gVar.h0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            b1gVar.h0 = loa.y(f2, f, 360.0f, -360.0f);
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
