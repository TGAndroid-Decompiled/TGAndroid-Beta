package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class nac implements TextWatcher {
    public final byte a;
    public final rac b;

    public nac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        q49 q49Var;
        byte b = this.a;
        rac racVar = this.b;
        switch (b) {
            case 0:
                if (!racVar.N) {
                    byte b2 = racVar.P;
                    if (b2 == 0) {
                        q49 animatedDrawable = racVar.a.getAnimatedDrawable();
                        if (racVar.n.length() > 0) {
                            TransformationMethod transformationMethod = racVar.n.getTransformationMethod();
                            q49[] q49VarArr = racVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != q49VarArr[3] && animatedDrawable != (q49Var = q49VarArr[5])) {
                                    racVar.a.setAnimation(q49Var);
                                    racVar.g0[5].O(false, 0.0f);
                                    racVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != q49VarArr[3]) {
                                q49 q49Var2 = q49VarArr[2];
                                if (animatedDrawable != q49Var2) {
                                    racVar.a.setAnimation(q49Var2);
                                    racVar.g0[2].K(49);
                                    racVar.g0[2].O(false, 0.0f);
                                    racVar.a.d();
                                    return;
                                } else if (q49Var2.b0 < 49) {
                                    q49Var2.K(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != racVar.g0[3] || racVar.n.getTransformationMethod() != null) {
                            q49[] q49VarArr2 = racVar.g0;
                            if (animatedDrawable != q49VarArr2[5]) {
                                q49VarArr2[2].K(-1);
                                q49 q49Var3 = racVar.g0[2];
                                if (animatedDrawable != q49Var3) {
                                    racVar.a.setAnimation(q49Var3);
                                    racVar.g0[2].I(49, false, false);
                                }
                                racVar.a.d();
                                return;
                            }
                        }
                        racVar.a.setAnimation(racVar.g0[4]);
                        racVar.g0[4].O(false, 0.0f);
                        racVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            racVar.g0[6].K((int) ((Math.min(1.0f, racVar.n.getLayout().getLineWidth(0) / racVar.n.getWidth()) * 142.0f) + 18.0f));
                            racVar.a.d();
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        racVar.M0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (racVar.G) {
                    if (racVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        hm.T3(racVar.F, true, 0.1f, true, true);
                        return;
                    } else if (racVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        hm.T3(racVar.F, false, 0.1f, true, true);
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
