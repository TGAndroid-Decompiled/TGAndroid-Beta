package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class lqc implements TextWatcher {
    public final byte a;
    public final mqc b;

    public lqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        bi9 bi9Var;
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                if (mqcVar.L) {
                    if (mqcVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        cm.W3(mqcVar.K, true, 0.1f, true, true);
                    } else if (mqcVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        cm.W3(mqcVar.K, false, 0.1f, true, true);
                    }
                }
                c3b c3bVar = mqcVar.H;
                if (c3bVar != null && mqcVar.R != 2) {
                    c3bVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!mqcVar.P) {
                    byte b2 = mqcVar.R;
                    if (b2 == 0) {
                        bi9 animatedDrawable = mqcVar.a.getAnimatedDrawable();
                        if (mqcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = mqcVar.n.getTransformationMethod();
                            bi9[] bi9VarArr = mqcVar.f0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != bi9VarArr[3] && animatedDrawable != (bi9Var = bi9VarArr[5])) {
                                    mqcVar.a.setAnimation(bi9Var);
                                    mqcVar.f0[5].P(false, 0.0f);
                                    mqcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != bi9VarArr[3]) {
                                bi9 bi9Var2 = bi9VarArr[2];
                                if (animatedDrawable != bi9Var2) {
                                    mqcVar.a.setAnimation(bi9Var2);
                                    mqcVar.f0[2].L(49);
                                    mqcVar.f0[2].P(false, 0.0f);
                                    mqcVar.a.d();
                                    return;
                                } else if (bi9Var2.e0 < 49) {
                                    bi9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != mqcVar.f0[3] || mqcVar.n.getTransformationMethod() != null) {
                            bi9[] bi9VarArr2 = mqcVar.f0;
                            if (animatedDrawable != bi9VarArr2[5]) {
                                bi9VarArr2[2].L(-1);
                                bi9 bi9Var3 = mqcVar.f0[2];
                                if (animatedDrawable != bi9Var3) {
                                    mqcVar.a.setAnimation(bi9Var3);
                                    mqcVar.f0[2].J(49, false, false);
                                }
                                mqcVar.a.d();
                                return;
                            }
                        }
                        mqcVar.a.setAnimation(mqcVar.f0[4]);
                        mqcVar.f0[4].P(false, 0.0f);
                        mqcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            mqcVar.f0[6].L((int) ((Math.min(1.0f, mqcVar.n.getLayout().getLineWidth(0) / mqcVar.n.getWidth()) * 142.0f) + 18.0f));
                            mqcVar.a.d();
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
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
