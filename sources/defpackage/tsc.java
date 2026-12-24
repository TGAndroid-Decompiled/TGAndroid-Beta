package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class tsc implements TextWatcher {
    public final byte a;
    public final usc b;

    public tsc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        vj9 vj9Var;
        byte b = this.a;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                if (uscVar.L) {
                    if (uscVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        cn.X3(uscVar.K, true, 0.1f, true, true);
                    } else if (uscVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        cn.X3(uscVar.K, false, 0.1f, true, true);
                    }
                }
                y4b y4bVar = uscVar.H;
                if (y4bVar != null && uscVar.R != 2) {
                    y4bVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!uscVar.P) {
                    byte b2 = uscVar.R;
                    if (b2 == 0) {
                        vj9 animatedDrawable = uscVar.a.getAnimatedDrawable();
                        if (uscVar.n.length() > 0) {
                            TransformationMethod transformationMethod = uscVar.n.getTransformationMethod();
                            vj9[] vj9VarArr = uscVar.f0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != vj9VarArr[3] && animatedDrawable != (vj9Var = vj9VarArr[5])) {
                                    uscVar.a.setAnimation(vj9Var);
                                    uscVar.f0[5].P(false, 0.0f);
                                    uscVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != vj9VarArr[3]) {
                                vj9 vj9Var2 = vj9VarArr[2];
                                if (animatedDrawable != vj9Var2) {
                                    uscVar.a.setAnimation(vj9Var2);
                                    uscVar.f0[2].L(49);
                                    uscVar.f0[2].P(false, 0.0f);
                                    uscVar.a.d();
                                    return;
                                } else if (vj9Var2.e0 < 49) {
                                    vj9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != uscVar.f0[3] || uscVar.n.getTransformationMethod() != null) {
                            vj9[] vj9VarArr2 = uscVar.f0;
                            if (animatedDrawable != vj9VarArr2[5]) {
                                vj9VarArr2[2].L(-1);
                                vj9 vj9Var3 = uscVar.f0[2];
                                if (animatedDrawable != vj9Var3) {
                                    uscVar.a.setAnimation(vj9Var3);
                                    uscVar.f0[2].J(49, false, false);
                                }
                                uscVar.a.d();
                                return;
                            }
                        }
                        uscVar.a.setAnimation(uscVar.f0[4]);
                        uscVar.f0[4].P(false, 0.0f);
                        uscVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            uscVar.f0[6].L((int) ((Math.min(1.0f, uscVar.n.getLayout().getLineWidth(0) / uscVar.n.getWidth()) * 142.0f) + 18.0f));
                            uscVar.a.d();
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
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
