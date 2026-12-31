package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class mef implements TextWatcher {
    public final byte a;
    public final nef b;

    public mef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        a79 a79Var;
        byte b = this.a;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                if (nefVar.L) {
                    if (nefVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        pm.Y3(nefVar.K, true, 0.1f, true, true);
                    } else if (nefVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pm.Y3(nefVar.K, false, 0.1f, true, true);
                    }
                }
                soa soaVar = nefVar.H;
                if (soaVar != null && nefVar.R != 2) {
                    soaVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!nefVar.P) {
                    byte b2 = nefVar.R;
                    if (b2 == 0) {
                        a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                        if (nefVar.n.length() > 0) {
                            TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                            a79[] a79VarArr = nefVar.f0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != a79VarArr[3] && animatedDrawable != (a79Var = a79VarArr[5])) {
                                    nefVar.a.setAnimation(a79Var);
                                    nefVar.f0[5].P(false, 0.0f);
                                    nefVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != a79VarArr[3]) {
                                a79 a79Var2 = a79VarArr[2];
                                if (animatedDrawable != a79Var2) {
                                    nefVar.a.setAnimation(a79Var2);
                                    nefVar.f0[2].L(49);
                                    nefVar.f0[2].P(false, 0.0f);
                                    nefVar.a.d();
                                    return;
                                } else if (a79Var2.e0 < 49) {
                                    a79Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != nefVar.f0[3] || nefVar.n.getTransformationMethod() != null) {
                            a79[] a79VarArr2 = nefVar.f0;
                            if (animatedDrawable != a79VarArr2[5]) {
                                a79VarArr2[2].L(-1);
                                a79 a79Var3 = nefVar.f0[2];
                                if (animatedDrawable != a79Var3) {
                                    nefVar.a.setAnimation(a79Var3);
                                    nefVar.f0[2].J(49, false, false);
                                }
                                nefVar.a.d();
                                return;
                            }
                        }
                        nefVar.a.setAnimation(nefVar.f0[4]);
                        nefVar.f0[4].P(false, 0.0f);
                        nefVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            nefVar.f0[6].L((int) ((Math.min(1.0f, nefVar.n.getLayout().getLineWidth(0) / nefVar.n.getWidth()) * 142.0f) + 18.0f));
                            nefVar.a.d();
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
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
