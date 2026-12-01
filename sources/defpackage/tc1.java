package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class tc1 {
    public final sc1 a;
    public final rcb b;
    public uc1 c;
    public Runnable d;
    public oc1 e;
    public yc1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public tc1(File file, sc1 sc1Var) {
        this.a = sc1Var;
        this.b = new rcb(new ap4(file.getAbsolutePath(), file, (byte) 29), sc1Var.D(), sc1Var.y(), new gs0(this, (byte) 22));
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

    public static void g(yc1 yc1Var, float[] fArr) {
        float extendedPaddingTop;
        vv3 editText = yc1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (yc1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (yc1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        sc1 sc1Var = this.a;
        yc1 m = sc1Var.m();
        m.setLoading(true);
        rcb rcbVar = this.b;
        Objects.requireNonNull(rcbVar);
        m.setPendingProvider(new ng0(rcbVar, (byte) 29));
        sc1Var.F(m);
        rcbVar.i();
        rcbVar.n = new qc1(sc1Var, (byte) 0);
        rcbVar.u = new rc1(new TextPaint(m.getEditText().getPaint()), (byte) 0);
        rcbVar.v = m.getLineWidth() * 0.96f;
        uc1 uc1Var = this.c;
        if (uc1Var != null) {
            uc1Var.e();
            this.c = null;
        }
        Context context = m.getContext();
        FrameLayout j = sc1Var.j();
        ysb l = sc1Var.l();
        vn3 vn3Var = rcbVar.f;
        if (vn3Var == null) {
            t = "";
        } else {
            t = io3.t(vn3Var.u());
        }
        uc1 uc1Var2 = new uc1(context, j, l, t, new l31(this, m, (byte) 15));
        this.c = uc1Var2;
        this.b.h(sc1Var.D(), sc1Var.y(), new v07(this, uc1Var2, m, (byte) 14));
    }

    public final void b(yc1 yc1Var) {
        sc1 sc1Var = this.a;
        yc1Var.setPositionProvider(new qc1(sc1Var, (byte) 1));
        yc1Var.setOnEditing(new y0(this, yc1Var, (byte) 12));
        yc1Var.setOnSeek(new wf2(sc1Var, (byte) 13));
        yc1Var.setRangeProvider(new red(this));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.p() == null) {
            return true;
        }
        return false;
    }

    public final float d(yc1 yc1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(yc1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(yc1 yc1Var) {
        oc1 oc1Var = this.e;
        p1 p1Var = this.j;
        if (oc1Var != null) {
            oc1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = yc1Var;
        oc1 oc1Var2 = this.e;
        if (yc1Var == null) {
            if (oc1Var2 != null) {
                oc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (oc1Var2 == null) {
            oc1 oc1Var3 = new oc1(yc1Var.getContext());
            this.e = oc1Var3;
            oc1Var3.setOnClick(new shc(this) {
                public final tc1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    ocb ocbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    tc1 tc1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yc1 yc1Var2 = tc1Var.f;
                            if (yc1Var2 != null && tc1Var.e != null && yc1Var2.x(intValue) != null) {
                                tc1Var.e.b();
                                String charSequence2 = yc1Var2.getText().toString();
                                tc1Var.i = yc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                tc1.g(yc1Var2, fArr);
                                String str = null;
                                if (yc1Var2.G0) {
                                    ocbVar = yc1Var2.w(intValue);
                                } else {
                                    ocbVar = null;
                                }
                                if (ocbVar != null) {
                                    yc1Var2.E0 = ocbVar;
                                    yc1Var2.H0 = true;
                                    CharSequence charSequence3 = ocbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    yc1Var2.setText(charSequence3);
                                    yc1Var2.H0 = false;
                                    yc1Var2.getEditText().setSelection(yc1Var2.getEditText().length());
                                    shc shcVar = yc1Var2.M0;
                                    if (shcVar != null) {
                                        xc1 xc1Var = yc1Var2.O0;
                                        long j = ocbVar.a;
                                        if (xc1Var != null) {
                                            j = Math.max(j, ((tc1) ((red) xc1Var).a).a.D());
                                        }
                                        shcVar.a(Long.valueOf(j));
                                    }
                                    oc1 oc1Var4 = tc1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yc1Var2.x(-1);
                                    CharSequence x2 = yc1Var2.x(1);
                                    oc1Var4.b();
                                    oc1Var4.K = f;
                                    oc1Var4.L = f2;
                                    oc1Var4.M = f3;
                                    nc1[] nc1VarArr = oc1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    nc1 nc1Var = nc1VarArr[c];
                                    for (nc1 nc1Var2 : nc1VarArr) {
                                        spb spbVar = nc1Var2.h;
                                        nc1Var2.i = spbVar;
                                        if (spbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        nc1Var2.k = z;
                                        nc1Var2.j = nc1Var2.e.c;
                                    }
                                    oc1Var4.S = nc1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    oc1Var4.T = str2;
                                    nc1 nc1Var3 = nc1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    nc1Var3.b(charSequence);
                                    nc1 nc1Var4 = nc1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    nc1Var4.b(str);
                                    oc1Var4.R = nc1Var;
                                    oc1Var4.Q = SystemClock.elapsedRealtime();
                                    oc1Var4.invalidate();
                                    yc1Var2.getEditText().setAlpha(0.0f);
                                    yc1Var2.setSelectionWidth(tc1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            yc1 yc1Var3 = tc1Var.f;
                            if (yc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yc1Var3.getEditText().setAlpha(1.0f);
                                    yc1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                yc1Var3.setSelectionWidth(gl.S1(tc1Var.i, yc1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new shc(this) {
                public final tc1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    ocb ocbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    tc1 tc1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yc1 yc1Var2 = tc1Var.f;
                            if (yc1Var2 != null && tc1Var.e != null && yc1Var2.x(intValue) != null) {
                                tc1Var.e.b();
                                String charSequence2 = yc1Var2.getText().toString();
                                tc1Var.i = yc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                tc1.g(yc1Var2, fArr);
                                String str = null;
                                if (yc1Var2.G0) {
                                    ocbVar = yc1Var2.w(intValue);
                                } else {
                                    ocbVar = null;
                                }
                                if (ocbVar != null) {
                                    yc1Var2.E0 = ocbVar;
                                    yc1Var2.H0 = true;
                                    CharSequence charSequence3 = ocbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    yc1Var2.setText(charSequence3);
                                    yc1Var2.H0 = false;
                                    yc1Var2.getEditText().setSelection(yc1Var2.getEditText().length());
                                    shc shcVar = yc1Var2.M0;
                                    if (shcVar != null) {
                                        xc1 xc1Var = yc1Var2.O0;
                                        long j = ocbVar.a;
                                        if (xc1Var != null) {
                                            j = Math.max(j, ((tc1) ((red) xc1Var).a).a.D());
                                        }
                                        shcVar.a(Long.valueOf(j));
                                    }
                                    oc1 oc1Var4 = tc1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yc1Var2.x(-1);
                                    CharSequence x2 = yc1Var2.x(1);
                                    oc1Var4.b();
                                    oc1Var4.K = f;
                                    oc1Var4.L = f2;
                                    oc1Var4.M = f3;
                                    nc1[] nc1VarArr = oc1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    nc1 nc1Var = nc1VarArr[c];
                                    for (nc1 nc1Var2 : nc1VarArr) {
                                        spb spbVar = nc1Var2.h;
                                        nc1Var2.i = spbVar;
                                        if (spbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        nc1Var2.k = z;
                                        nc1Var2.j = nc1Var2.e.c;
                                    }
                                    oc1Var4.S = nc1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    oc1Var4.T = str2;
                                    nc1 nc1Var3 = nc1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    nc1Var3.b(charSequence);
                                    nc1 nc1Var4 = nc1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    nc1Var4.b(str);
                                    oc1Var4.R = nc1Var;
                                    oc1Var4.Q = SystemClock.elapsedRealtime();
                                    oc1Var4.invalidate();
                                    yc1Var2.getEditText().setAlpha(0.0f);
                                    yc1Var2.setSelectionWidth(tc1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            yc1 yc1Var3 = tc1Var.f;
                            if (yc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yc1Var3.getEditText().setAlpha(1.0f);
                                    yc1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                yc1Var3.setSelectionWidth(gl.S1(tc1Var.i, yc1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.t().addView(this.e, uxe.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
