package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class bgc implements TextWatcher {
    public final byte a;
    public final fgc b;

    public bgc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ia9 ia9Var;
        byte b = this.a;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                if (!fgcVar.N) {
                    byte b2 = fgcVar.P;
                    if (b2 == 0) {
                        ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                        if (fgcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                            ia9[] ia9VarArr = fgcVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != ia9VarArr[3] && animatedDrawable != (ia9Var = ia9VarArr[5])) {
                                    fgcVar.a.setAnimation(ia9Var);
                                    fgcVar.g0[5].P(false, 0.0f);
                                    fgcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != ia9VarArr[3]) {
                                ia9 ia9Var2 = ia9VarArr[2];
                                if (animatedDrawable != ia9Var2) {
                                    fgcVar.a.setAnimation(ia9Var2);
                                    fgcVar.g0[2].L(49);
                                    fgcVar.g0[2].P(false, 0.0f);
                                    fgcVar.a.d();
                                    return;
                                } else if (ia9Var2.b0 < 49) {
                                    ia9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != fgcVar.g0[3] || fgcVar.n.getTransformationMethod() != null) {
                            ia9[] ia9VarArr2 = fgcVar.g0;
                            if (animatedDrawable != ia9VarArr2[5]) {
                                ia9VarArr2[2].L(-1);
                                ia9 ia9Var3 = fgcVar.g0[2];
                                if (animatedDrawable != ia9Var3) {
                                    fgcVar.a.setAnimation(ia9Var3);
                                    fgcVar.g0[2].J(49, false, false);
                                }
                                fgcVar.a.d();
                                return;
                            }
                        }
                        fgcVar.a.setAnimation(fgcVar.g0[4]);
                        fgcVar.g0[4].P(false, 0.0f);
                        fgcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            fgcVar.g0[6].L((int) ((Math.min(1.0f, fgcVar.n.getLayout().getLineWidth(0) / fgcVar.n.getWidth()) * 142.0f) + 18.0f));
                            fgcVar.a.d();
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        fgcVar.M0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (fgcVar.G) {
                    if (fgcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(fgcVar.F, true, 0.1f, true, true);
                        return;
                    } else if (fgcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(fgcVar.F, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
