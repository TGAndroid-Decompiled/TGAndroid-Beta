package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class if1 {
    public final hf1 a;
    public final rqb b;
    public jf1 c;
    public Runnable d;
    public df1 e;
    public nf1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public if1(File file, hf1 hf1Var) {
        this.a = hf1Var;
        this.b = new rqb(file, hf1Var.m0(), hf1Var.X(), new pu0(this, (byte) 24));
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

    public static void g(nf1 nf1Var, float[] fArr) {
        float extendedPaddingTop;
        f14 editText = nf1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (nf1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (nf1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        hf1 hf1Var = this.a;
        nf1 A = hf1Var.A();
        A.setLoading(true);
        rqb rqbVar = this.b;
        Objects.requireNonNull(rqbVar);
        A.setPendingProvider(new ye1(rqbVar, (byte) 1));
        hf1Var.o0(A);
        rqbVar.u();
        rqbVar.y = new ff1(hf1Var, (byte) 0);
        rqbVar.r(new gf1(new TextPaint(A.getEditText().getPaint()), (byte) 0), A.getLineWidth() * 0.96f, 1);
        jf1 jf1Var = this.c;
        if (jf1Var != null) {
            jf1Var.e();
            this.c = null;
        }
        Context context = A.getContext();
        FrameLayout t2 = hf1Var.t();
        z6c u = hf1Var.u();
        z63 z63Var = rqbVar.f;
        if (z63Var == null) {
            t = "";
        } else {
            t = st3.t(z63Var.o());
        }
        jf1 jf1Var2 = new jf1(context, t2, u, t, new f31(this, A, (byte) 18));
        this.c = jf1Var2;
        this.b.t(hf1Var.m0(), hf1Var.X(), new ma7(this, jf1Var2, A, (byte) 14));
    }

    public final void b(nf1 nf1Var) {
        hf1 hf1Var = this.a;
        nf1Var.setPositionProvider(new ff1(hf1Var, (byte) 1));
        nf1Var.setOnEditing(new x0(this, nf1Var, (byte) 14));
        nf1Var.setOnSeek(new fj2(hf1Var, (byte) 12));
        nf1Var.setRangeProvider(new wvd(this, (byte) 15));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.F() == null) {
            return true;
        }
        return false;
    }

    public final float d(nf1 nf1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(nf1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(nf1 nf1Var) {
        df1 df1Var = this.e;
        o1 o1Var = this.j;
        if (df1Var != null) {
            df1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = nf1Var;
        df1 df1Var2 = this.e;
        if (nf1Var == null) {
            if (df1Var2 != null) {
                df1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (df1Var2 == null) {
            df1 df1Var3 = new df1(nf1Var.getContext());
            this.e = df1Var3;
            df1Var3.setOnClick(new cxc(this) {
                public final if1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    oqb oqbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    if1 if1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            nf1 nf1Var2 = if1Var.f;
                            if (nf1Var2 != null && if1Var.e != null && nf1Var2.x(intValue) != null) {
                                if1Var.e.b();
                                String charSequence2 = nf1Var2.getText().toString();
                                if1Var.i = nf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                if1.g(nf1Var2, fArr);
                                String str = null;
                                if (nf1Var2.J0) {
                                    oqbVar = nf1Var2.w(intValue);
                                } else {
                                    oqbVar = null;
                                }
                                if (oqbVar != null) {
                                    nf1Var2.H0 = oqbVar;
                                    nf1Var2.K0 = true;
                                    CharSequence charSequence3 = oqbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    nf1Var2.setText(charSequence3);
                                    nf1Var2.K0 = false;
                                    nf1Var2.getEditText().setSelection(nf1Var2.getEditText().length());
                                    cxc cxcVar = nf1Var2.P0;
                                    if (cxcVar != null) {
                                        mf1 mf1Var = nf1Var2.R0;
                                        long j = oqbVar.a;
                                        if (mf1Var != null) {
                                            j = Math.max(j, ((if1) ((wvd) mf1Var).b).a.m0());
                                        }
                                        cxcVar.a(Long.valueOf(j));
                                    }
                                    df1 df1Var4 = if1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = nf1Var2.x(-1);
                                    CharSequence x2 = nf1Var2.x(1);
                                    df1Var4.b();
                                    df1Var4.N = f;
                                    df1Var4.O = f2;
                                    df1Var4.P = f3;
                                    cf1[] cf1VarArr = df1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    cf1 cf1Var = cf1VarArr[c];
                                    for (cf1 cf1Var2 : cf1VarArr) {
                                        t3c t3cVar = cf1Var2.h;
                                        cf1Var2.i = t3cVar;
                                        if (t3cVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        cf1Var2.k = z;
                                        cf1Var2.j = cf1Var2.e.c;
                                    }
                                    df1Var4.V = cf1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    df1Var4.W = str2;
                                    cf1 cf1Var3 = cf1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    cf1Var3.b(charSequence);
                                    cf1 cf1Var4 = cf1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    cf1Var4.b(str);
                                    df1Var4.U = cf1Var;
                                    df1Var4.T = SystemClock.elapsedRealtime();
                                    df1Var4.invalidate();
                                    nf1Var2.getEditText().setAlpha(0.0f);
                                    nf1Var2.setSelectionWidth(if1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            nf1 nf1Var3 = if1Var.f;
                            if (nf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    nf1Var3.getEditText().setAlpha(1.0f);
                                    nf1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                nf1Var3.setSelectionWidth(cn.V1(if1Var.i, nf1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new cxc(this) {
                public final if1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    oqb oqbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    if1 if1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            nf1 nf1Var2 = if1Var.f;
                            if (nf1Var2 != null && if1Var.e != null && nf1Var2.x(intValue) != null) {
                                if1Var.e.b();
                                String charSequence2 = nf1Var2.getText().toString();
                                if1Var.i = nf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                if1.g(nf1Var2, fArr);
                                String str = null;
                                if (nf1Var2.J0) {
                                    oqbVar = nf1Var2.w(intValue);
                                } else {
                                    oqbVar = null;
                                }
                                if (oqbVar != null) {
                                    nf1Var2.H0 = oqbVar;
                                    nf1Var2.K0 = true;
                                    CharSequence charSequence3 = oqbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    nf1Var2.setText(charSequence3);
                                    nf1Var2.K0 = false;
                                    nf1Var2.getEditText().setSelection(nf1Var2.getEditText().length());
                                    cxc cxcVar = nf1Var2.P0;
                                    if (cxcVar != null) {
                                        mf1 mf1Var = nf1Var2.R0;
                                        long j = oqbVar.a;
                                        if (mf1Var != null) {
                                            j = Math.max(j, ((if1) ((wvd) mf1Var).b).a.m0());
                                        }
                                        cxcVar.a(Long.valueOf(j));
                                    }
                                    df1 df1Var4 = if1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = nf1Var2.x(-1);
                                    CharSequence x2 = nf1Var2.x(1);
                                    df1Var4.b();
                                    df1Var4.N = f;
                                    df1Var4.O = f2;
                                    df1Var4.P = f3;
                                    cf1[] cf1VarArr = df1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    cf1 cf1Var = cf1VarArr[c];
                                    for (cf1 cf1Var2 : cf1VarArr) {
                                        t3c t3cVar = cf1Var2.h;
                                        cf1Var2.i = t3cVar;
                                        if (t3cVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        cf1Var2.k = z;
                                        cf1Var2.j = cf1Var2.e.c;
                                    }
                                    df1Var4.V = cf1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    df1Var4.W = str2;
                                    cf1 cf1Var3 = cf1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    cf1Var3.b(charSequence);
                                    cf1 cf1Var4 = cf1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    cf1Var4.b(str);
                                    df1Var4.U = cf1Var;
                                    df1Var4.T = SystemClock.elapsedRealtime();
                                    df1Var4.invalidate();
                                    nf1Var2.getEditText().setAlpha(0.0f);
                                    nf1Var2.setSelectionWidth(if1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            nf1 nf1Var3 = if1Var.f;
                            if (nf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    nf1Var3.getEditText().setAlpha(1.0f);
                                    nf1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                nf1Var3.setSelectionWidth(cn.V1(if1Var.i, nf1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.V().addView(this.e, eff.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
