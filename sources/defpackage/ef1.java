package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class ef1 {
    public final df1 a;
    public final jrb b;
    public ff1 c;
    public Runnable d;
    public ze1 e;
    public jf1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public ef1(File file, df1 df1Var) {
        this.a = df1Var;
        this.b = new jrb(file, df1Var.v0(), df1Var.a0(), new lu0(this, (byte) 24));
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

    public static void g(jf1 jf1Var, float[] fArr) {
        float extendedPaddingTop;
        c14 editText = jf1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (jf1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (jf1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        df1 df1Var = this.a;
        jf1 E = df1Var.E();
        E.setLoading(true);
        jrb jrbVar = this.b;
        Objects.requireNonNull(jrbVar);
        E.setPendingProvider(new ue1(jrbVar, (byte) 1));
        df1Var.y0(E);
        jrbVar.u();
        jrbVar.y = new bf1(df1Var, (byte) 0);
        jrbVar.r(new cf1(new TextPaint(E.getEditText().getPaint()), (byte) 0), E.getLineWidth() * 0.96f, 1);
        ff1 ff1Var = this.c;
        if (ff1Var != null) {
            ff1Var.e();
            this.c = null;
        }
        Context context = E.getContext();
        FrameLayout A = df1Var.A();
        krd B = df1Var.B();
        t63 t63Var = jrbVar.f;
        if (t63Var == null) {
            t = "";
        } else {
            t = nt3.t(t63Var.o());
        }
        ff1 ff1Var2 = new ff1(context, A, B, t, new b31(this, E, (byte) 18));
        this.c = ff1Var2;
        this.b.t(df1Var.v0(), df1Var.a0(), new ta7(this, ff1Var2, E, (byte) 14));
    }

    public final void b(jf1 jf1Var) {
        df1 df1Var = this.a;
        jf1Var.setPositionProvider(new bf1(df1Var, (byte) 1));
        jf1Var.setOnEditing(new x0(this, jf1Var, (byte) 14));
        jf1Var.setOnSeek(new yi2(df1Var, (byte) 12));
        jf1Var.setRangeProvider(new mgf(this, (byte) 15));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.N() == null) {
            return true;
        }
        return false;
    }

    public final float d(jf1 jf1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(jf1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(jf1 jf1Var) {
        ze1 ze1Var = this.e;
        o1 o1Var = this.j;
        if (ze1Var != null) {
            ze1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = jf1Var;
        ze1 ze1Var2 = this.e;
        if (jf1Var == null) {
            if (ze1Var2 != null) {
                ze1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (ze1Var2 == null) {
            ze1 ze1Var3 = new ze1(jf1Var.getContext());
            this.e = ze1Var3;
            ze1Var3.setOnClick(new qhe(this) {
                public final ef1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    grb grbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ef1 ef1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            jf1 jf1Var2 = ef1Var.f;
                            if (jf1Var2 != null && ef1Var.e != null && jf1Var2.x(intValue) != null) {
                                ef1Var.e.b();
                                String charSequence2 = jf1Var2.getText().toString();
                                ef1Var.i = jf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ef1.g(jf1Var2, fArr);
                                String str = null;
                                if (jf1Var2.J0) {
                                    grbVar = jf1Var2.w(intValue);
                                } else {
                                    grbVar = null;
                                }
                                if (grbVar != null) {
                                    jf1Var2.H0 = grbVar;
                                    jf1Var2.K0 = true;
                                    CharSequence charSequence3 = grbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    jf1Var2.setText(charSequence3);
                                    jf1Var2.K0 = false;
                                    jf1Var2.getEditText().setSelection(jf1Var2.getEditText().length());
                                    qhe qheVar = jf1Var2.P0;
                                    if (qheVar != null) {
                                        if1 if1Var = jf1Var2.R0;
                                        long j = grbVar.a;
                                        if (if1Var != null) {
                                            j = Math.max(j, ((ef1) ((mgf) if1Var).b).a.v0());
                                        }
                                        qheVar.a(Long.valueOf(j));
                                    }
                                    ze1 ze1Var4 = ef1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = jf1Var2.x(-1);
                                    CharSequence x2 = jf1Var2.x(1);
                                    ze1Var4.b();
                                    ze1Var4.N = f;
                                    ze1Var4.O = f2;
                                    ze1Var4.P = f3;
                                    ye1[] ye1VarArr = ze1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ye1 ye1Var = ye1VarArr[c];
                                    for (ye1 ye1Var2 : ye1VarArr) {
                                        eod eodVar = ye1Var2.h;
                                        ye1Var2.i = eodVar;
                                        if (eodVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ye1Var2.k = z;
                                        ye1Var2.j = ye1Var2.e.c;
                                    }
                                    ze1Var4.V = ye1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    ze1Var4.W = str2;
                                    ye1 ye1Var3 = ye1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ye1Var3.b(charSequence);
                                    ye1 ye1Var4 = ye1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ye1Var4.b(str);
                                    ze1Var4.U = ye1Var;
                                    ze1Var4.T = SystemClock.elapsedRealtime();
                                    ze1Var4.invalidate();
                                    jf1Var2.getEditText().setAlpha(0.0f);
                                    jf1Var2.setSelectionWidth(ef1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            jf1 jf1Var3 = ef1Var.f;
                            if (jf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    jf1Var3.getEditText().setAlpha(1.0f);
                                    jf1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                jf1Var3.setSelectionWidth(an.V1(ef1Var.i, jf1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new qhe(this) {
                public final ef1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    grb grbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ef1 ef1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            jf1 jf1Var2 = ef1Var.f;
                            if (jf1Var2 != null && ef1Var.e != null && jf1Var2.x(intValue) != null) {
                                ef1Var.e.b();
                                String charSequence2 = jf1Var2.getText().toString();
                                ef1Var.i = jf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ef1.g(jf1Var2, fArr);
                                String str = null;
                                if (jf1Var2.J0) {
                                    grbVar = jf1Var2.w(intValue);
                                } else {
                                    grbVar = null;
                                }
                                if (grbVar != null) {
                                    jf1Var2.H0 = grbVar;
                                    jf1Var2.K0 = true;
                                    CharSequence charSequence3 = grbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    jf1Var2.setText(charSequence3);
                                    jf1Var2.K0 = false;
                                    jf1Var2.getEditText().setSelection(jf1Var2.getEditText().length());
                                    qhe qheVar = jf1Var2.P0;
                                    if (qheVar != null) {
                                        if1 if1Var = jf1Var2.R0;
                                        long j = grbVar.a;
                                        if (if1Var != null) {
                                            j = Math.max(j, ((ef1) ((mgf) if1Var).b).a.v0());
                                        }
                                        qheVar.a(Long.valueOf(j));
                                    }
                                    ze1 ze1Var4 = ef1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = jf1Var2.x(-1);
                                    CharSequence x2 = jf1Var2.x(1);
                                    ze1Var4.b();
                                    ze1Var4.N = f;
                                    ze1Var4.O = f2;
                                    ze1Var4.P = f3;
                                    ye1[] ye1VarArr = ze1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ye1 ye1Var = ye1VarArr[c];
                                    for (ye1 ye1Var2 : ye1VarArr) {
                                        eod eodVar = ye1Var2.h;
                                        ye1Var2.i = eodVar;
                                        if (eodVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ye1Var2.k = z;
                                        ye1Var2.j = ye1Var2.e.c;
                                    }
                                    ze1Var4.V = ye1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    ze1Var4.W = str2;
                                    ye1 ye1Var3 = ye1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ye1Var3.b(charSequence);
                                    ye1 ye1Var4 = ye1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ye1Var4.b(str);
                                    ze1Var4.U = ye1Var;
                                    ze1Var4.T = SystemClock.elapsedRealtime();
                                    ze1Var4.invalidate();
                                    jf1Var2.getEditText().setAlpha(0.0f);
                                    jf1Var2.setSelectionWidth(ef1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            jf1 jf1Var3 = ef1Var.f;
                            if (jf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    jf1Var3.getEditText().setAlpha(1.0f);
                                    jf1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                jf1Var3.setSelectionWidth(an.V1(ef1Var.i, jf1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.W().addView(this.e, tzg.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
