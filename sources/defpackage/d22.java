package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class d22 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public d22(KeyEvent.Callback callback, byte b) {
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
                f32 f32Var = (f32) callback;
                iwb iwbVar = f32Var.a;
                io ioVar = f32Var.B0;
                c22 c22Var = f32Var.N1;
                io ioVar2 = f32Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    t22 t22Var = f32Var.H1;
                    if (t22Var != null) {
                        t22Var.P(t22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    dy3.l(editable, c22Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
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
                int i2 = f32Var.L0;
                if (i2 > 0 && (i = i2 - f32Var.M0) <= 100) {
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
                    ioVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91(this, (byte) 13));
                    ioVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (f32Var.d2 != z2) {
                    f32Var.d2 = z2;
                    f32Var.R1.invalidate();
                }
                if (!f32Var.h1) {
                    if (c22Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(c22Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    f32Var.Z0(z4);
                }
                f32Var.P(true);
                return;
            default:
                z2d z2dVar = (z2d) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        z2dVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                z2dVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                z2d z2dVar = (z2d) this.d;
                v2d v2dVar = z2dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && v2dVar.getLayout() != null) {
                    z2dVar.O = v2dVar.getLayout().getLineLeft(0) - v2dVar.getScrollX();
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
                f32 f32Var = (f32) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (f32Var.G4 == null) {
                    f32Var.U();
                }
                if (f32Var.G4.getAdapter() != null) {
                    f32Var.G4.setReversed(false);
                    f32Var.G4.getAdapter().U(charSequence, f32Var.N1.getEditText().getSelectionStart(), null, false, false);
                    f32Var.l1();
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
                z2d z2dVar = (z2d) callback;
                if (!z2dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        v0d v0dVar = z2dVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (v0dVar.y && v0dVar.r && v0dVar.E == -1) {
                            la9 la9Var = v0dVar.h;
                            if (la9Var != null) {
                                if (!la9Var.b()) {
                                    v0dVar.h.setProgress(0.0f);
                                    v0dVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = v0dVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            v0dVar.e0 = kwb.f(f2, f, 360.0f, -360.0f);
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
