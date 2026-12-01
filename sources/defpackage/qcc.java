package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class qcc implements TextWatcher {
    public final byte a;
    public final ucc b;

    public qcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        t69 t69Var;
        byte b = this.a;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                if (!uccVar.N) {
                    byte b2 = uccVar.P;
                    if (b2 == 0) {
                        t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                        if (uccVar.n.length() > 0) {
                            TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                            t69[] t69VarArr = uccVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != t69VarArr[3] && animatedDrawable != (t69Var = t69VarArr[5])) {
                                    uccVar.a.setAnimation(t69Var);
                                    uccVar.g0[5].O(false, 0.0f);
                                    uccVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != t69VarArr[3]) {
                                t69 t69Var2 = t69VarArr[2];
                                if (animatedDrawable != t69Var2) {
                                    uccVar.a.setAnimation(t69Var2);
                                    uccVar.g0[2].K(49);
                                    uccVar.g0[2].O(false, 0.0f);
                                    uccVar.a.d();
                                    return;
                                } else if (t69Var2.b0 < 49) {
                                    t69Var2.K(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != uccVar.g0[3] || uccVar.n.getTransformationMethod() != null) {
                            t69[] t69VarArr2 = uccVar.g0;
                            if (animatedDrawable != t69VarArr2[5]) {
                                t69VarArr2[2].K(-1);
                                t69 t69Var3 = uccVar.g0[2];
                                if (animatedDrawable != t69Var3) {
                                    uccVar.a.setAnimation(t69Var3);
                                    uccVar.g0[2].I(49, false, false);
                                }
                                uccVar.a.d();
                                return;
                            }
                        }
                        uccVar.a.setAnimation(uccVar.g0[4]);
                        uccVar.g0[4].O(false, 0.0f);
                        uccVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            uccVar.g0[6].K((int) ((Math.min(1.0f, uccVar.n.getLayout().getLineWidth(0) / uccVar.n.getWidth()) * 142.0f) + 18.0f));
                            uccVar.a.d();
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        uccVar.M0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (uccVar.G) {
                    if (uccVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(uccVar.F, true, 0.1f, true, true);
                        return;
                    } else if (uccVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(uccVar.F, false, 0.1f, true, true);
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
