package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class occ implements TextWatcher {
    public final byte a;
    public final scc b;

    public occ(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        r69 r69Var;
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                if (!sccVar.N) {
                    byte b2 = sccVar.P;
                    if (b2 == 0) {
                        r69 animatedDrawable = sccVar.a.getAnimatedDrawable();
                        if (sccVar.n.length() > 0) {
                            TransformationMethod transformationMethod = sccVar.n.getTransformationMethod();
                            r69[] r69VarArr = sccVar.g0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != r69VarArr[3] && animatedDrawable != (r69Var = r69VarArr[5])) {
                                    sccVar.a.setAnimation(r69Var);
                                    sccVar.g0[5].O(false, 0.0f);
                                    sccVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != r69VarArr[3]) {
                                r69 r69Var2 = r69VarArr[2];
                                if (animatedDrawable != r69Var2) {
                                    sccVar.a.setAnimation(r69Var2);
                                    sccVar.g0[2].K(49);
                                    sccVar.g0[2].O(false, 0.0f);
                                    sccVar.a.d();
                                    return;
                                } else if (r69Var2.b0 < 49) {
                                    r69Var2.K(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != sccVar.g0[3] || sccVar.n.getTransformationMethod() != null) {
                            r69[] r69VarArr2 = sccVar.g0;
                            if (animatedDrawable != r69VarArr2[5]) {
                                r69VarArr2[2].K(-1);
                                r69 r69Var3 = sccVar.g0[2];
                                if (animatedDrawable != r69Var3) {
                                    sccVar.a.setAnimation(r69Var3);
                                    sccVar.g0[2].I(49, false, false);
                                }
                                sccVar.a.d();
                                return;
                            }
                        }
                        sccVar.a.setAnimation(sccVar.g0[4]);
                        sccVar.g0[4].O(false, 0.0f);
                        sccVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            sccVar.g0[6].K((int) ((Math.min(1.0f, sccVar.n.getLayout().getLineWidth(0) / sccVar.n.getWidth()) * 142.0f) + 18.0f));
                            sccVar.a.d();
                            return;
                        } catch (Exception e) {
                            ae4.g(e, true);
                            return;
                        }
                    } else if (b2 == 8 && editable.length() > 0) {
                        sccVar.L0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (sccVar.G) {
                    if (sccVar.F.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        gl.U3(sccVar.F, true, 0.1f, true, true);
                        return;
                    } else if (sccVar.F.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        gl.U3(sccVar.F, false, 0.1f, true, true);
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
