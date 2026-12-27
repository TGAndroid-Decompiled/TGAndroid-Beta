package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class r32 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public r32(KeyEvent.Callback callback, byte b) {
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
                t42 t42Var = (t42) callback;
                krd krdVar = t42Var.a;
                ip ipVar = t42Var.E0;
                q32 q32Var = t42Var.Q1;
                ip ipVar2 = t42Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    h42 h42Var = t42Var.K1;
                    if (h42Var != null) {
                        h42Var.N(h42Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    p24.l(editable, q32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                t42Var.P0 = codePointCount;
                bp0 bp0Var = t42Var.y0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                bp0Var.a(z, true);
                int i2 = t42Var.O0;
                if (i2 > 0 && (i = i2 - t42Var.P0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = qo6.E(j, ',');
                    if (ipVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ipVar2.c(E, z3, true);
                    if (ipVar2.getVisibility() != 0) {
                        ipVar2.setVisibility(0);
                        ipVar2.setAlpha(0.0f);
                        ipVar2.setScaleX(0.5f);
                        ipVar2.setScaleY(0.5f);
                    }
                    ipVar2.animate().setListener(null).cancel();
                    ipVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        qsd.U(ipVar2, ord.j7, krdVar);
                        z2 = false;
                    } else {
                        qsd.U(ipVar2, ord.s6, krdVar);
                        z2 = true;
                    }
                    ipVar.c(qo6.E(j, ','), false, true);
                    ipVar.setAlpha(1.0f);
                } else {
                    ipVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new k01(this, (byte) 16));
                    ipVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (t42Var.g2 != z2) {
                    t42Var.g2 = z2;
                    t42Var.U1.invalidate();
                }
                if (!t42Var.k1) {
                    if (q32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(q32Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    t42Var.Z0(z4);
                }
                t42Var.N(true);
                return;
            default:
                b1f b1fVar = (b1f) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        b1fVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                b1fVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                b1f b1fVar = (b1f) this.d;
                x0f x0fVar = b1fVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && x0fVar.getLayout() != null) {
                    b1fVar.R = x0fVar.getLayout().getLineLeft(0) - x0fVar.getScrollX();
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
                t42 t42Var = (t42) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (t42Var.J4 == null) {
                    t42Var.T();
                }
                if (t42Var.J4.getAdapter() != null) {
                    t42Var.J4.setReversed(false);
                    t42Var.J4.getAdapter().U(charSequence, t42Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    t42Var.l1();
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
                b1f b1fVar = (b1f) callback;
                if (!b1fVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        vye vyeVar = b1fVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (vyeVar.y && vyeVar.r && vyeVar.H == -1) {
                            tj9 tj9Var = vyeVar.h;
                            if (tj9Var != null) {
                                if (!tj9Var.b()) {
                                    vyeVar.h.setProgress(0.0f);
                                    vyeVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = vyeVar.h0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            vyeVar.h0 = ayb.y(f2, f, 360.0f, -360.0f);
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
