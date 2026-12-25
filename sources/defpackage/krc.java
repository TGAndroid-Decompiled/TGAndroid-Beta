package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class krc implements TextWatcher {
    public final byte a;
    public final lrc b;

    public krc(lrc lrcVar, byte b) {
        this.a = b;
        this.b = lrcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        vi9 vi9Var;
        byte b = this.a;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                if (lrcVar.L) {
                    if (lrcVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        cn.X3(lrcVar.K, true, 0.1f, true, true);
                    } else if (lrcVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        cn.X3(lrcVar.K, false, 0.1f, true, true);
                    }
                }
                y3b y3bVar = lrcVar.H;
                if (y3bVar != null && lrcVar.R != 2) {
                    y3bVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!lrcVar.P) {
                    byte b2 = lrcVar.R;
                    if (b2 == 0) {
                        vi9 animatedDrawable = lrcVar.a.getAnimatedDrawable();
                        if (lrcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = lrcVar.n.getTransformationMethod();
                            vi9[] vi9VarArr = lrcVar.f0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != vi9VarArr[3] && animatedDrawable != (vi9Var = vi9VarArr[5])) {
                                    lrcVar.a.setAnimation(vi9Var);
                                    lrcVar.f0[5].P(false, 0.0f);
                                    lrcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != vi9VarArr[3]) {
                                vi9 vi9Var2 = vi9VarArr[2];
                                if (animatedDrawable != vi9Var2) {
                                    lrcVar.a.setAnimation(vi9Var2);
                                    lrcVar.f0[2].L(49);
                                    lrcVar.f0[2].P(false, 0.0f);
                                    lrcVar.a.d();
                                    return;
                                } else if (vi9Var2.e0 < 49) {
                                    vi9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != lrcVar.f0[3] || lrcVar.n.getTransformationMethod() != null) {
                            vi9[] vi9VarArr2 = lrcVar.f0;
                            if (animatedDrawable != vi9VarArr2[5]) {
                                vi9VarArr2[2].L(-1);
                                vi9 vi9Var3 = lrcVar.f0[2];
                                if (animatedDrawable != vi9Var3) {
                                    lrcVar.a.setAnimation(vi9Var3);
                                    lrcVar.f0[2].J(49, false, false);
                                }
                                lrcVar.a.d();
                                return;
                            }
                        }
                        lrcVar.a.setAnimation(lrcVar.f0[4]);
                        lrcVar.f0[4].P(false, 0.0f);
                        lrcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            lrcVar.f0[6].L((int) ((Math.min(1.0f, lrcVar.n.getLayout().getLineWidth(0) / lrcVar.n.getWidth()) * 142.0f) + 18.0f));
                            lrcVar.a.d();
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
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
