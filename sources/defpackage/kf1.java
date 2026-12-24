package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class kf1 {
    public final jf1 a;
    public final qrb b;
    public lf1 c;
    public Runnable d;
    public ff1 e;
    public pf1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public kf1(File file, jf1 jf1Var) {
        this.a = jf1Var;
        this.b = new qrb(file, jf1Var.k0(), jf1Var.X(), new qu0(this, (byte) 24));
    }

    public static void e(View view, float[] fArr) {
        while (view != null) {
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            if (view.getParent() instanceof View) {
                view = (View) view.getParent();
                fArr[0] = fArr[0] - view.getScrollX();
                fArr[1] = fArr[1] - view.getScrollY();
            } else {
                return;
            }
        }
    }

    public static void g(pf1 pf1Var, float[] fArr) {
        float extendedPaddingTop;
        h14 editText = pf1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (pf1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (pf1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        jf1 jf1Var = this.a;
        pf1 A = jf1Var.A();
        A.setLoading(true);
        qrb qrbVar = this.b;
        Objects.requireNonNull(qrbVar);
        A.setPendingProvider(new af1(qrbVar, (byte) 1));
        jf1Var.o0(A);
        qrbVar.u();
        qrbVar.y = new hf1(jf1Var, (byte) 0);
        qrbVar.r(new if1(new TextPaint(A.getEditText().getPaint()), (byte) 0), A.getLineWidth() * 0.96f, 1);
        lf1 lf1Var = this.c;
        if (lf1Var != null) {
            lf1Var.e();
            this.c = null;
        }
        Context context = A.getContext();
        FrameLayout t2 = jf1Var.t();
        h8c u = jf1Var.u();
        b73 b73Var = qrbVar.f;
        if (b73Var == null) {
            t = "";
        } else {
            t = ut3.t(b73Var.o());
        }
        lf1 lf1Var2 = new lf1(context, t2, u, t, new h31(this, A, (byte) 18));
        this.c = lf1Var2;
        this.b.t(jf1Var.k0(), jf1Var.X(), new bb7(this, lf1Var2, A, (byte) 14));
    }

    public final void b(pf1 pf1Var) {
        jf1 jf1Var = this.a;
        pf1Var.setPositionProvider(new hf1(jf1Var, (byte) 1));
        pf1Var.setOnEditing(new x0(this, pf1Var, (byte) 14));
        pf1Var.setOnSeek(new hj2(jf1Var, (byte) 12));
        pf1Var.setRangeProvider(new fxd(this, (byte) 15));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.F() == null) {
            return true;
        }
        return false;
    }

    public final float d(pf1 pf1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(pf1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(pf1 pf1Var) {
        ff1 ff1Var = this.e;
        o1 o1Var = this.j;
        if (ff1Var != null) {
            ff1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = pf1Var;
        ff1 ff1Var2 = this.e;
        if (pf1Var == null) {
            if (ff1Var2 != null) {
                ff1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (ff1Var2 == null) {
            ff1 ff1Var3 = new ff1(pf1Var.getContext());
            this.e = ff1Var3;
            ff1Var3.setOnClick(new kyc(this) {
                public final kf1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    nrb nrbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    kf1 kf1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            pf1 pf1Var2 = kf1Var.f;
                            if (pf1Var2 != null && kf1Var.e != null && pf1Var2.x(intValue) != null) {
                                kf1Var.e.b();
                                String charSequence2 = pf1Var2.getText().toString();
                                kf1Var.i = pf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                kf1.g(pf1Var2, fArr);
                                String str = null;
                                if (pf1Var2.J0) {
                                    nrbVar = pf1Var2.w(intValue);
                                } else {
                                    nrbVar = null;
                                }
                                if (nrbVar != null) {
                                    pf1Var2.H0 = nrbVar;
                                    pf1Var2.K0 = true;
                                    CharSequence charSequence3 = nrbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    pf1Var2.setText(charSequence3);
                                    pf1Var2.K0 = false;
                                    pf1Var2.getEditText().setSelection(pf1Var2.getEditText().length());
                                    kyc kycVar = pf1Var2.P0;
                                    if (kycVar != null) {
                                        of1 of1Var = pf1Var2.R0;
                                        long j = nrbVar.a;
                                        if (of1Var != null) {
                                            j = Math.max(j, ((kf1) ((fxd) of1Var).b).a.k0());
                                        }
                                        kycVar.a(Long.valueOf(j));
                                    }
                                    ff1 ff1Var4 = kf1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = pf1Var2.x(-1);
                                    CharSequence x2 = pf1Var2.x(1);
                                    ff1Var4.b();
                                    ff1Var4.N = f;
                                    ff1Var4.O = f2;
                                    ff1Var4.P = f3;
                                    ef1[] ef1VarArr = ff1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ef1 ef1Var = ef1VarArr[c];
                                    for (ef1 ef1Var2 : ef1VarArr) {
                                        z4c z4cVar = ef1Var2.h;
                                        ef1Var2.i = z4cVar;
                                        if (z4cVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ef1Var2.k = z;
                                        ef1Var2.j = ef1Var2.e.c;
                                    }
                                    ff1Var4.V = ef1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    ff1Var4.W = str2;
                                    ef1 ef1Var3 = ef1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ef1Var3.b(charSequence);
                                    ef1 ef1Var4 = ef1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ef1Var4.b(str);
                                    ff1Var4.U = ef1Var;
                                    ff1Var4.T = SystemClock.elapsedRealtime();
                                    ff1Var4.invalidate();
                                    pf1Var2.getEditText().setAlpha(0.0f);
                                    pf1Var2.setSelectionWidth(kf1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            pf1 pf1Var3 = kf1Var.f;
                            if (pf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    pf1Var3.getEditText().setAlpha(1.0f);
                                    pf1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                pf1Var3.setSelectionWidth(cn.V1(kf1Var.i, pf1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new kyc(this) {
                public final kf1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    nrb nrbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    kf1 kf1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            pf1 pf1Var2 = kf1Var.f;
                            if (pf1Var2 != null && kf1Var.e != null && pf1Var2.x(intValue) != null) {
                                kf1Var.e.b();
                                String charSequence2 = pf1Var2.getText().toString();
                                kf1Var.i = pf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                kf1.g(pf1Var2, fArr);
                                String str = null;
                                if (pf1Var2.J0) {
                                    nrbVar = pf1Var2.w(intValue);
                                } else {
                                    nrbVar = null;
                                }
                                if (nrbVar != null) {
                                    pf1Var2.H0 = nrbVar;
                                    pf1Var2.K0 = true;
                                    CharSequence charSequence3 = nrbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    pf1Var2.setText(charSequence3);
                                    pf1Var2.K0 = false;
                                    pf1Var2.getEditText().setSelection(pf1Var2.getEditText().length());
                                    kyc kycVar = pf1Var2.P0;
                                    if (kycVar != null) {
                                        of1 of1Var = pf1Var2.R0;
                                        long j = nrbVar.a;
                                        if (of1Var != null) {
                                            j = Math.max(j, ((kf1) ((fxd) of1Var).b).a.k0());
                                        }
                                        kycVar.a(Long.valueOf(j));
                                    }
                                    ff1 ff1Var4 = kf1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = pf1Var2.x(-1);
                                    CharSequence x2 = pf1Var2.x(1);
                                    ff1Var4.b();
                                    ff1Var4.N = f;
                                    ff1Var4.O = f2;
                                    ff1Var4.P = f3;
                                    ef1[] ef1VarArr = ff1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ef1 ef1Var = ef1VarArr[c];
                                    for (ef1 ef1Var2 : ef1VarArr) {
                                        z4c z4cVar = ef1Var2.h;
                                        ef1Var2.i = z4cVar;
                                        if (z4cVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ef1Var2.k = z;
                                        ef1Var2.j = ef1Var2.e.c;
                                    }
                                    ff1Var4.V = ef1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    ff1Var4.W = str2;
                                    ef1 ef1Var3 = ef1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ef1Var3.b(charSequence);
                                    ef1 ef1Var4 = ef1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ef1Var4.b(str);
                                    ff1Var4.U = ef1Var;
                                    ff1Var4.T = SystemClock.elapsedRealtime();
                                    ff1Var4.invalidate();
                                    pf1Var2.getEditText().setAlpha(0.0f);
                                    pf1Var2.setSelectionWidth(kf1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            pf1 pf1Var3 = kf1Var.f;
                            if (pf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    pf1Var3.getEditText().setAlpha(1.0f);
                                    pf1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                pf1Var3.setSelectionWidth(cn.V1(kf1Var.i, pf1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.V().addView(this.e, mgf.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
