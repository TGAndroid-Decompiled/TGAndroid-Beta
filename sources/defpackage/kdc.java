package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class kdc implements TextWatcher {
    public final byte a;
    public final odc b;

    public kdc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        k79 k79Var;
        byte b = this.a;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                if (!odcVar.N) {
                    byte b2 = odcVar.P;
                    if (b2 == 0) {
                        k79 animatedDrawable = odcVar.a.getAnimatedDrawable();
                        if (odcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = odcVar.n.getTransformationMethod();
                            k79[] k79VarArr = odcVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != k79VarArr[3] && animatedDrawable != (k79Var = k79VarArr[5])) {
                                    odcVar.a.setAnimation(k79Var);
                                    odcVar.g0[5].P(false, 0.0f);
                                    odcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != k79VarArr[3]) {
                                k79 k79Var2 = k79VarArr[2];
                                if (animatedDrawable != k79Var2) {
                                    odcVar.a.setAnimation(k79Var2);
                                    odcVar.g0[2].L(49);
                                    odcVar.g0[2].P(false, 0.0f);
                                    odcVar.a.d();
                                    return;
                                } else if (k79Var2.b0 < 49) {
                                    k79Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != odcVar.g0[3] || odcVar.n.getTransformationMethod() != null) {
                            k79[] k79VarArr2 = odcVar.g0;
                            if (animatedDrawable != k79VarArr2[5]) {
                                k79VarArr2[2].L(-1);
                                k79 k79Var3 = odcVar.g0[2];
                                if (animatedDrawable != k79Var3) {
                                    odcVar.a.setAnimation(k79Var3);
                                    odcVar.g0[2].J(49, false, false);
                                }
                                odcVar.a.d();
                                return;
                            }
                        }
                        odcVar.a.setAnimation(odcVar.g0[4]);
                        odcVar.g0[4].P(false, 0.0f);
                        odcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            odcVar.g0[6].L((int) ((Math.min(1.0f, odcVar.n.getLayout().getLineWidth(0) / odcVar.n.getWidth()) * 142.0f) + 18.0f));
                            odcVar.a.d();
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        odcVar.M0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (odcVar.G) {
                    if (odcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        ol.U3(odcVar.F, true, 0.1f, true, true);
                        return;
                    } else if (odcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        ol.U3(odcVar.F, false, 0.1f, true, true);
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
