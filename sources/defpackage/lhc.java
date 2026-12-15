package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class lhc implements TextWatcher {
    public final byte a;
    public final mhc b;

    public lhc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ab9 ab9Var;
        byte b = this.a;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                if (mhcVar.I) {
                    if (mhcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(mhcVar.H, true, 0.1f, true, true);
                    } else if (mhcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(mhcVar.H, false, 0.1f, true, true);
                    }
                }
                bva bvaVar = mhcVar.E;
                if (bvaVar != null && mhcVar.O != 2) {
                    bvaVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!mhcVar.M) {
                    byte b2 = mhcVar.O;
                    if (b2 == 0) {
                        ab9 animatedDrawable = mhcVar.a.getAnimatedDrawable();
                        if (mhcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = mhcVar.n.getTransformationMethod();
                            ab9[] ab9VarArr = mhcVar.c0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != ab9VarArr[3] && animatedDrawable != (ab9Var = ab9VarArr[5])) {
                                    mhcVar.a.setAnimation(ab9Var);
                                    mhcVar.c0[5].P(false, 0.0f);
                                    mhcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != ab9VarArr[3]) {
                                ab9 ab9Var2 = ab9VarArr[2];
                                if (animatedDrawable != ab9Var2) {
                                    mhcVar.a.setAnimation(ab9Var2);
                                    mhcVar.c0[2].L(49);
                                    mhcVar.c0[2].P(false, 0.0f);
                                    mhcVar.a.d();
                                    return;
                                } else if (ab9Var2.b0 < 49) {
                                    ab9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != mhcVar.c0[3] || mhcVar.n.getTransformationMethod() != null) {
                            ab9[] ab9VarArr2 = mhcVar.c0;
                            if (animatedDrawable != ab9VarArr2[5]) {
                                ab9VarArr2[2].L(-1);
                                ab9 ab9Var3 = mhcVar.c0[2];
                                if (animatedDrawable != ab9Var3) {
                                    mhcVar.a.setAnimation(ab9Var3);
                                    mhcVar.c0[2].J(49, false, false);
                                }
                                mhcVar.a.d();
                                return;
                            }
                        }
                        mhcVar.a.setAnimation(mhcVar.c0[4]);
                        mhcVar.c0[4].P(false, 0.0f);
                        mhcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            mhcVar.c0[6].L((int) ((Math.min(1.0f, mhcVar.n.getLayout().getLineWidth(0) / mhcVar.n.getWidth()) * 142.0f) + 18.0f));
                            mhcVar.a.d();
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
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
