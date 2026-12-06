package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class ld1 {
    public final kd1 a;
    public final jfb b;
    public md1 c;
    public Runnable d;
    public gd1 e;
    public qd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public ld1(File file, kd1 kd1Var) {
        this.a = kd1Var;
        this.b = new jfb(new xp4(file.getAbsolutePath(), file, (byte) 27), kd1Var.M(), kd1Var.G(), new ys0(this, (byte) 22));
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

    public static void g(qd1 qd1Var, float[] fArr) {
        float extendedPaddingTop;
        uw3 editText = qd1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (qd1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (qd1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        kd1 kd1Var = this.a;
        qd1 o = kd1Var.o();
        o.setLoading(true);
        jfb jfbVar = this.b;
        Objects.requireNonNull(jfbVar);
        o.setPendingProvider(new wh0(jfbVar, (byte) 28));
        kd1Var.N(o);
        jfbVar.i();
        jfbVar.n = new id1(kd1Var, (byte) 0);
        jfbVar.u = new jd1(new TextPaint(o.getEditText().getPaint()), (byte) 0);
        jfbVar.v = o.getLineWidth() * 0.96f;
        md1 md1Var = this.c;
        if (md1Var != null) {
            md1Var.e();
            this.c = null;
        }
        Context context = o.getContext();
        FrameLayout k = kd1Var.k();
        nvb l = kd1Var.l();
        uo3 uo3Var = jfbVar.f;
        if (uo3Var == null) {
            t = "";
        } else {
            t = ip3.t(uo3Var.t());
        }
        md1 md1Var2 = new md1(context, k, l, t, new d41(this, o, (byte) 15));
        this.c = md1Var2;
        this.b.h(kd1Var.M(), kd1Var.G(), new f27(this, md1Var2, o, (byte) 14));
    }

    public final void b(qd1 qd1Var) {
        kd1 kd1Var = this.a;
        qd1Var.setPositionProvider(new id1(kd1Var, (byte) 1));
        qd1Var.setOnEditing(new y0(this, qd1Var, (byte) 12));
        qd1Var.setOnSeek(new og2(kd1Var, (byte) 13));
        qd1Var.setRangeProvider(new in6(this));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.u() == null) {
            return true;
        }
        return false;
    }

    public final float d(qd1 qd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(qd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(qd1 qd1Var) {
        gd1 gd1Var = this.e;
        p1 p1Var = this.j;
        if (gd1Var != null) {
            gd1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = qd1Var;
        gd1 gd1Var2 = this.e;
        if (qd1Var == null) {
            if (gd1Var2 != null) {
                gd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (gd1Var2 == null) {
            gd1 gd1Var3 = new gd1(qd1Var.getContext());
            this.e = gd1Var3;
            gd1Var3.setOnClick(new mkc(this) {
                public final ld1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    gfb gfbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ld1 ld1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            qd1 qd1Var2 = ld1Var.f;
                            if (qd1Var2 != null && ld1Var.e != null && qd1Var2.x(intValue) != null) {
                                ld1Var.e.b();
                                String charSequence2 = qd1Var2.getText().toString();
                                ld1Var.i = qd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ld1.g(qd1Var2, fArr);
                                String str = null;
                                if (qd1Var2.G0) {
                                    gfbVar = qd1Var2.w(intValue);
                                } else {
                                    gfbVar = null;
                                }
                                if (gfbVar != null) {
                                    qd1Var2.E0 = gfbVar;
                                    qd1Var2.H0 = true;
                                    CharSequence charSequence3 = gfbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    qd1Var2.setText(charSequence3);
                                    qd1Var2.H0 = false;
                                    qd1Var2.getEditText().setSelection(qd1Var2.getEditText().length());
                                    mkc mkcVar = qd1Var2.M0;
                                    if (mkcVar != null) {
                                        pd1 pd1Var = qd1Var2.O0;
                                        long j = gfbVar.a;
                                        if (pd1Var != null) {
                                            j = Math.max(j, ((ld1) ((in6) pd1Var).a).a.M());
                                        }
                                        mkcVar.a(Long.valueOf(j));
                                    }
                                    gd1 gd1Var4 = ld1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = qd1Var2.x(-1);
                                    CharSequence x2 = qd1Var2.x(1);
                                    gd1Var4.b();
                                    gd1Var4.K = f;
                                    gd1Var4.L = f2;
                                    gd1Var4.M = f3;
                                    fd1[] fd1VarArr = gd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    fd1 fd1Var = fd1VarArr[c];
                                    for (fd1 fd1Var2 : fd1VarArr) {
                                        hsb hsbVar = fd1Var2.h;
                                        fd1Var2.i = hsbVar;
                                        if (hsbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        fd1Var2.k = z;
                                        fd1Var2.j = fd1Var2.e.c;
                                    }
                                    gd1Var4.S = fd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    gd1Var4.T = str2;
                                    fd1 fd1Var3 = fd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    fd1Var3.b(charSequence);
                                    fd1 fd1Var4 = fd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    fd1Var4.b(str);
                                    gd1Var4.R = fd1Var;
                                    gd1Var4.Q = SystemClock.elapsedRealtime();
                                    gd1Var4.invalidate();
                                    qd1Var2.getEditText().setAlpha(0.0f);
                                    qd1Var2.setSelectionWidth(ld1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            qd1 qd1Var3 = ld1Var.f;
                            if (qd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    qd1Var3.getEditText().setAlpha(1.0f);
                                    qd1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                qd1Var3.setSelectionWidth(ul.T1(ld1Var.i, qd1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new mkc(this) {
                public final ld1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    gfb gfbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ld1 ld1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            qd1 qd1Var2 = ld1Var.f;
                            if (qd1Var2 != null && ld1Var.e != null && qd1Var2.x(intValue) != null) {
                                ld1Var.e.b();
                                String charSequence2 = qd1Var2.getText().toString();
                                ld1Var.i = qd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ld1.g(qd1Var2, fArr);
                                String str = null;
                                if (qd1Var2.G0) {
                                    gfbVar = qd1Var2.w(intValue);
                                } else {
                                    gfbVar = null;
                                }
                                if (gfbVar != null) {
                                    qd1Var2.E0 = gfbVar;
                                    qd1Var2.H0 = true;
                                    CharSequence charSequence3 = gfbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    qd1Var2.setText(charSequence3);
                                    qd1Var2.H0 = false;
                                    qd1Var2.getEditText().setSelection(qd1Var2.getEditText().length());
                                    mkc mkcVar = qd1Var2.M0;
                                    if (mkcVar != null) {
                                        pd1 pd1Var = qd1Var2.O0;
                                        long j = gfbVar.a;
                                        if (pd1Var != null) {
                                            j = Math.max(j, ((ld1) ((in6) pd1Var).a).a.M());
                                        }
                                        mkcVar.a(Long.valueOf(j));
                                    }
                                    gd1 gd1Var4 = ld1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = qd1Var2.x(-1);
                                    CharSequence x2 = qd1Var2.x(1);
                                    gd1Var4.b();
                                    gd1Var4.K = f;
                                    gd1Var4.L = f2;
                                    gd1Var4.M = f3;
                                    fd1[] fd1VarArr = gd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    fd1 fd1Var = fd1VarArr[c];
                                    for (fd1 fd1Var2 : fd1VarArr) {
                                        hsb hsbVar = fd1Var2.h;
                                        fd1Var2.i = hsbVar;
                                        if (hsbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        fd1Var2.k = z;
                                        fd1Var2.j = fd1Var2.e.c;
                                    }
                                    gd1Var4.S = fd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    gd1Var4.T = str2;
                                    fd1 fd1Var3 = fd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    fd1Var3.b(charSequence);
                                    fd1 fd1Var4 = fd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    fd1Var4.b(str);
                                    gd1Var4.R = fd1Var;
                                    gd1Var4.Q = SystemClock.elapsedRealtime();
                                    gd1Var4.invalidate();
                                    qd1Var2.getEditText().setAlpha(0.0f);
                                    qd1Var2.setSelectionWidth(ld1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            qd1 qd1Var3 = ld1Var.f;
                            if (qd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    qd1Var3.getEditText().setAlpha(1.0f);
                                    qd1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                qd1Var3.setSelectionWidth(ul.T1(ld1Var.i, qd1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.F().addView(this.e, n0f.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
