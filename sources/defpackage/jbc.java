package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class jbc implements TextWatcher {
    public final byte a;
    public final nbc b;

    public jbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        p59 p59Var;
        byte b = this.a;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                if (!nbcVar.N) {
                    byte b2 = nbcVar.P;
                    if (b2 == 0) {
                        p59 animatedDrawable = nbcVar.a.getAnimatedDrawable();
                        if (nbcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = nbcVar.n.getTransformationMethod();
                            p59[] p59VarArr = nbcVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != p59VarArr[3] && animatedDrawable != (p59Var = p59VarArr[5])) {
                                    nbcVar.a.setAnimation(p59Var);
                                    nbcVar.g0[5].O(false, 0.0f);
                                    nbcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != p59VarArr[3]) {
                                p59 p59Var2 = p59VarArr[2];
                                if (animatedDrawable != p59Var2) {
                                    nbcVar.a.setAnimation(p59Var2);
                                    nbcVar.g0[2].K(49);
                                    nbcVar.g0[2].O(false, 0.0f);
                                    nbcVar.a.d();
                                    return;
                                } else if (p59Var2.b0 < 49) {
                                    p59Var2.K(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != nbcVar.g0[3] || nbcVar.n.getTransformationMethod() != null) {
                            p59[] p59VarArr2 = nbcVar.g0;
                            if (animatedDrawable != p59VarArr2[5]) {
                                p59VarArr2[2].K(-1);
                                p59 p59Var3 = nbcVar.g0[2];
                                if (animatedDrawable != p59Var3) {
                                    nbcVar.a.setAnimation(p59Var3);
                                    nbcVar.g0[2].I(49, false, false);
                                }
                                nbcVar.a.d();
                                return;
                            }
                        }
                        nbcVar.a.setAnimation(nbcVar.g0[4]);
                        nbcVar.g0[4].O(false, 0.0f);
                        nbcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            nbcVar.g0[6].K((int) ((Math.min(1.0f, nbcVar.n.getLayout().getLineWidth(0) / nbcVar.n.getWidth()) * 142.0f) + 18.0f));
                            nbcVar.a.d();
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        nbcVar.L0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (nbcVar.G) {
                    if (nbcVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        hl.U3(nbcVar.F, true, 0.1f, true, true);
                        return;
                    } else if (nbcVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        hl.U3(nbcVar.F, false, 0.1f, true, true);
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
