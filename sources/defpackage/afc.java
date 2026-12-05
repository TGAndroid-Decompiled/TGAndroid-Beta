package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class afc implements TextWatcher {
    public final byte a;
    public final efc b;

    public afc(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        u89 u89Var;
        byte b = this.a;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                if (!efcVar.N) {
                    byte b2 = efcVar.P;
                    if (b2 == 0) {
                        u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                        if (efcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                            u89[] u89VarArr = efcVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != u89VarArr[3] && animatedDrawable != (u89Var = u89VarArr[5])) {
                                    efcVar.a.setAnimation(u89Var);
                                    efcVar.g0[5].P(false, 0.0f);
                                    efcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != u89VarArr[3]) {
                                u89 u89Var2 = u89VarArr[2];
                                if (animatedDrawable != u89Var2) {
                                    efcVar.a.setAnimation(u89Var2);
                                    efcVar.g0[2].L(49);
                                    efcVar.g0[2].P(false, 0.0f);
                                    efcVar.a.d();
                                    return;
                                } else if (u89Var2.b0 < 49) {
                                    u89Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != efcVar.g0[3] || efcVar.n.getTransformationMethod() != null) {
                            u89[] u89VarArr2 = efcVar.g0;
                            if (animatedDrawable != u89VarArr2[5]) {
                                u89VarArr2[2].L(-1);
                                u89 u89Var3 = efcVar.g0[2];
                                if (animatedDrawable != u89Var3) {
                                    efcVar.a.setAnimation(u89Var3);
                                    efcVar.g0[2].J(49, false, false);
                                }
                                efcVar.a.d();
                                return;
                            }
                        }
                        efcVar.a.setAnimation(efcVar.g0[4]);
                        efcVar.g0[4].P(false, 0.0f);
                        efcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            efcVar.g0[6].L((int) ((Math.min(1.0f, efcVar.n.getLayout().getLineWidth(0) / efcVar.n.getWidth()) * 142.0f) + 18.0f));
                            efcVar.a.d();
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        efcVar.M0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (efcVar.G) {
                    if (efcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        pl.V3(efcVar.F, true, 0.1f, true, true);
                        return;
                    } else if (efcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pl.V3(efcVar.F, false, 0.1f, true, true);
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
