package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class cac implements TextWatcher {
    public final byte a;
    public final gac b;

    public cac(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        j49 j49Var;
        byte b = this.a;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                if (!gacVar.N) {
                    byte b2 = gacVar.P;
                    if (b2 == 0) {
                        j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                        if (gacVar.n.length() > 0) {
                            TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                            j49[] j49VarArr = gacVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != j49VarArr[3] && animatedDrawable != (j49Var = j49VarArr[5])) {
                                    gacVar.a.setAnimation(j49Var);
                                    gacVar.g0[5].O(false, 0.0f);
                                    gacVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != j49VarArr[3]) {
                                j49 j49Var2 = j49VarArr[2];
                                if (animatedDrawable != j49Var2) {
                                    gacVar.a.setAnimation(j49Var2);
                                    gacVar.g0[2].K(49);
                                    gacVar.g0[2].O(false, 0.0f);
                                    gacVar.a.d();
                                    return;
                                } else if (j49Var2.b0 < 49) {
                                    j49Var2.K(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != gacVar.g0[3] || gacVar.n.getTransformationMethod() != null) {
                            j49[] j49VarArr2 = gacVar.g0;
                            if (animatedDrawable != j49VarArr2[5]) {
                                j49VarArr2[2].K(-1);
                                j49 j49Var3 = gacVar.g0[2];
                                if (animatedDrawable != j49Var3) {
                                    gacVar.a.setAnimation(j49Var3);
                                    gacVar.g0[2].I(49, false, false);
                                }
                                gacVar.a.d();
                                return;
                            }
                        }
                        gacVar.a.setAnimation(gacVar.g0[4]);
                        gacVar.g0[4].O(false, 0.0f);
                        gacVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            gacVar.g0[6].K((int) ((Math.min(1.0f, gacVar.n.getLayout().getLineWidth(0) / gacVar.n.getWidth()) * 142.0f) + 18.0f));
                            gacVar.a.d();
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        gacVar.L0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (gacVar.G) {
                    if (gacVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(gacVar.F, true, 0.1f, true, true);
                        return;
                    } else if (gacVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(gacVar.F, false, 0.1f, true, true);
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
