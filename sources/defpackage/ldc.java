package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class ldc implements TextWatcher {
    public final byte a;
    public final pdc b;

    public ldc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        l79 l79Var;
        byte b = this.a;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                if (!pdcVar.N) {
                    byte b2 = pdcVar.P;
                    if (b2 == 0) {
                        l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                        if (pdcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                            l79[] l79VarArr = pdcVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != l79VarArr[3] && animatedDrawable != (l79Var = l79VarArr[5])) {
                                    pdcVar.a.setAnimation(l79Var);
                                    pdcVar.g0[5].P(false, 0.0f);
                                    pdcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != l79VarArr[3]) {
                                l79 l79Var2 = l79VarArr[2];
                                if (animatedDrawable != l79Var2) {
                                    pdcVar.a.setAnimation(l79Var2);
                                    pdcVar.g0[2].L(49);
                                    pdcVar.g0[2].P(false, 0.0f);
                                    pdcVar.a.d();
                                    return;
                                } else if (l79Var2.b0 < 49) {
                                    l79Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != pdcVar.g0[3] || pdcVar.n.getTransformationMethod() != null) {
                            l79[] l79VarArr2 = pdcVar.g0;
                            if (animatedDrawable != l79VarArr2[5]) {
                                l79VarArr2[2].L(-1);
                                l79 l79Var3 = pdcVar.g0[2];
                                if (animatedDrawable != l79Var3) {
                                    pdcVar.a.setAnimation(l79Var3);
                                    pdcVar.g0[2].J(49, false, false);
                                }
                                pdcVar.a.d();
                                return;
                            }
                        }
                        pdcVar.a.setAnimation(pdcVar.g0[4]);
                        pdcVar.g0[4].P(false, 0.0f);
                        pdcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            pdcVar.g0[6].L((int) ((Math.min(1.0f, pdcVar.n.getLayout().getLineWidth(0) / pdcVar.n.getWidth()) * 142.0f) + 18.0f));
                            pdcVar.a.d();
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        pdcVar.M0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (pdcVar.G) {
                    if (pdcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        pl.V3(pdcVar.F, true, 0.1f, true, true);
                        return;
                    } else if (pdcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pl.V3(pdcVar.F, false, 0.1f, true, true);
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
