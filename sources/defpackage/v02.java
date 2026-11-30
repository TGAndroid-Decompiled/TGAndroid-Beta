package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class v02 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public v02(KeyEvent.Callback callback, byte b) {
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
                hn hnVar = s12Var.u1;
                u02 u02Var = s12Var.B2;
                hn hnVar2 = s12Var.t1;
                if (this.c != TextUtils.isEmpty(editable)) {
                    k12 k12Var = s12Var.v2;
                    if (k12Var != null) {
                        k12Var.E(k12Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    yv3.l(editable, u02Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                s12Var.F1 = codePointCount;
                fm0 fm0Var = s12Var.o1;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                fm0Var.a(z, true);
                int i2 = s12Var.E1;
                if (i2 > 0 && (i = i2 - s12Var.F1) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = sc6.E(j, ',');
                    if (hnVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hnVar2.c(E, z3, true);
                    if (hnVar2.getVisibility() != 0) {
                        hnVar2.setVisibility(0);
                        hnVar2.setAlpha(0.0f);
                        hnVar2.setScaleX(0.5f);
                        hnVar2.setScaleY(0.5f);
                    }
                    hnVar2.animate().setListener(null).cancel();
                    hnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        nrb.U(hnVar2, pqb.p7, s12Var.J0);
                        z2 = false;
                    } else {
                        nrb.U(hnVar2, pqb.y6, s12Var.J0);
                        z2 = true;
                    }
                    hnVar.c(sc6.E(j, ','), false, true);
                    hnVar.setAlpha(1.0f);
                } else {
                    hnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new lb1(this, (byte) 11));
                    hnVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (s12Var.R2 != z2) {
                    s12Var.R2 = z2;
                    s12Var.F2.invalidate();
                }
                if (!s12Var.W1) {
                    if (u02Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(u02Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    s12Var.x1(z4);
                }
                s12Var.J0(true);
                return;
            default:
                ywc ywcVar = (ywc) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        ywcVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                ywcVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                ywc ywcVar = (ywc) this.d;
                twc twcVar = ywcVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && twcVar.getLayout() != null) {
                    ywcVar.O = twcVar.getLayout().getLineLeft(0) - twcVar.getScrollX();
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
                if (s12Var.B4 == null) {
                    s12Var.P0();
                }
                if (s12Var.B4.getAdapter() != null) {
                    s12Var.B4.setReversed(false);
                    s12Var.B4.getAdapter().U(charSequence, s12Var.B2.getEditText().getSelectionStart(), null, false, false);
                    s12Var.F1();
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
                ywc ywcVar = (ywc) callback;
                if (!ywcVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        uuc uucVar = ywcVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (uucVar.y && uucVar.r && uucVar.E == -1) {
                            m49 m49Var = uucVar.h;
                            if (m49Var != null) {
                                if (!m49Var.b()) {
                                    uucVar.h.setProgress(0.0f);
                                    uucVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = uucVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            uucVar.e0 = mqb.f(f2, f, 360.0f, -360.0f);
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
