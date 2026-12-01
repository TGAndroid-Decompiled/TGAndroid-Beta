package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class lcc implements TextWatcher {
    public final byte a;
    public final pcc b;

    public lcc(pcc pccVar, byte b) {
        this.a = b;
        this.b = pccVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        o69 o69Var;
        byte b = this.a;
        pcc pccVar = this.b;
        switch (b) {
            case 0:
                if (!pccVar.N) {
                    byte b2 = pccVar.P;
                    if (b2 == 0) {
                        o69 animatedDrawable = pccVar.a.getAnimatedDrawable();
                        if (pccVar.n.length() > 0) {
                            TransformationMethod transformationMethod = pccVar.n.getTransformationMethod();
                            o69[] o69VarArr = pccVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != o69VarArr[3] && animatedDrawable != (o69Var = o69VarArr[5])) {
                                    pccVar.a.setAnimation(o69Var);
                                    pccVar.g0[5].O(false, 0.0f);
                                    pccVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != o69VarArr[3]) {
                                o69 o69Var2 = o69VarArr[2];
                                if (animatedDrawable != o69Var2) {
                                    pccVar.a.setAnimation(o69Var2);
                                    pccVar.g0[2].K(49);
                                    pccVar.g0[2].O(false, 0.0f);
                                    pccVar.a.d();
                                    return;
                                } else if (o69Var2.b0 < 49) {
                                    o69Var2.K(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != pccVar.g0[3] || pccVar.n.getTransformationMethod() != null) {
                            o69[] o69VarArr2 = pccVar.g0;
                            if (animatedDrawable != o69VarArr2[5]) {
                                o69VarArr2[2].K(-1);
                                o69 o69Var3 = pccVar.g0[2];
                                if (animatedDrawable != o69Var3) {
                                    pccVar.a.setAnimation(o69Var3);
                                    pccVar.g0[2].I(49, false, false);
                                }
                                pccVar.a.d();
                                return;
                            }
                        }
                        pccVar.a.setAnimation(pccVar.g0[4]);
                        pccVar.g0[4].O(false, 0.0f);
                        pccVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            pccVar.g0[6].K((int) ((Math.min(1.0f, pccVar.n.getLayout().getLineWidth(0) / pccVar.n.getWidth()) * 142.0f) + 18.0f));
                            pccVar.a.d();
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        pccVar.L0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (pccVar.G) {
                    if (pccVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(pccVar.F, true, 0.1f, true, true);
                        return;
                    } else if (pccVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(pccVar.F, false, 0.1f, true, true);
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
