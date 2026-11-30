package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class ic1 {
    public final hc1 a;
    public final nbb b;
    public jc1 c;
    public Runnable d;
    public dc1 e;
    public nc1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 13);

    public ic1(File file, hc1 hc1Var) {
        this.a = hc1Var;
        this.b = new nbb(new gbb(file.getAbsolutePath(), file, (byte) 0), hc1Var.E(), hc1Var.D(), new fv0(this, (byte) 20));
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

    public static void g(nc1 nc1Var, float[] fArr) {
        float extendedPaddingTop;
        wu3 editText = nc1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (nc1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (nc1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        hc1 hc1Var = this.a;
        nc1 q = hc1Var.q();
        q.setLoading(true);
        nbb nbbVar = this.b;
        Objects.requireNonNull(nbbVar);
        q.setPendingProvider(new tg0(nbbVar, (byte) 28));
        hc1Var.F(q);
        nbbVar.i();
        nbbVar.n = new fc1(hc1Var, (byte) 0);
        nbbVar.u = new gc1(new TextPaint(q.getEditText().getPaint()), (byte) 0);
        nbbVar.v = q.getLineWidth() * 0.96f;
        jc1 jc1Var = this.c;
        if (jc1Var != null) {
            jc1Var.e();
            this.c = null;
        }
        Context context = q.getContext();
        FrameLayout m = hc1Var.m();
        trb n = hc1Var.n();
        cn3 cn3Var = nbbVar.f;
        if (cn3Var == null) {
            t = "";
        } else {
            t = on3.t(cn3Var.t());
        }
        jc1 jc1Var2 = new jc1(context, m, n, t, new a31(this, q, (byte) 15));
        this.c = jc1Var2;
        this.b.h(hc1Var.E(), hc1Var.D(), new wz6(this, jc1Var2, q, (byte) 14));
    }

    public final void b(nc1 nc1Var) {
        hc1 hc1Var = this.a;
        nc1Var.setPositionProvider(new fc1(hc1Var, (byte) 1));
        nc1Var.setOnEditing(new y0(this, nc1Var, (byte) 12));
        nc1Var.setOnSeek(new df2(hc1Var, (byte) 13));
        nc1Var.setRangeProvider(new pdd(this, (byte) 16));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.v() == null) {
            return true;
        }
        return false;
    }

    public final float d(nc1 nc1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(nc1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(nc1 nc1Var) {
        dc1 dc1Var = this.e;
        p1 p1Var = this.j;
        if (dc1Var != null) {
            dc1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = nc1Var;
        dc1 dc1Var2 = this.e;
        if (nc1Var == null) {
            if (dc1Var2 != null) {
                dc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (dc1Var2 == null) {
            dc1 dc1Var3 = new dc1(nc1Var.getContext());
            this.e = dc1Var3;
            dc1Var3.setOnClick(new ngc(this) {
                public final ic1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    kbb kbbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ic1 ic1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            nc1 nc1Var2 = ic1Var.f;
                            if (nc1Var2 != null && ic1Var.e != null && nc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence2 = nc1Var2.getText().toString();
                                ic1Var.i = nc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(nc1Var2, fArr);
                                String str = null;
                                if (nc1Var2.G0) {
                                    kbbVar = nc1Var2.w(intValue);
                                } else {
                                    kbbVar = null;
                                }
                                if (kbbVar != null) {
                                    nc1Var2.E0 = kbbVar;
                                    nc1Var2.H0 = true;
                                    CharSequence charSequence3 = kbbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    nc1Var2.setText(charSequence3);
                                    nc1Var2.H0 = false;
                                    nc1Var2.getEditText().setSelection(nc1Var2.getEditText().length());
                                    ngc ngcVar = nc1Var2.M0;
                                    if (ngcVar != null) {
                                        mc1 mc1Var = nc1Var2.O0;
                                        long j = kbbVar.a;
                                        if (mc1Var != null) {
                                            j = Math.max(j, ((ic1) ((pdd) mc1Var).b).a.E());
                                        }
                                        ngcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = nc1Var2.x(-1);
                                    CharSequence x2 = nc1Var2.x(1);
                                    dc1Var4.b();
                                    dc1Var4.K = f;
                                    dc1Var4.L = f2;
                                    dc1Var4.M = f3;
                                    cc1[] cc1VarArr = dc1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    cc1 cc1Var = cc1VarArr[c];
                                    for (cc1 cc1Var2 : cc1VarArr) {
                                        mob mobVar = cc1Var2.h;
                                        cc1Var2.i = mobVar;
                                        if (mobVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        cc1Var2.k = z;
                                        cc1Var2.j = cc1Var2.e.c;
                                    }
                                    dc1Var4.S = cc1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    dc1Var4.T = str2;
                                    cc1 cc1Var3 = cc1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    cc1Var3.b(charSequence);
                                    cc1 cc1Var4 = cc1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    cc1Var4.b(str);
                                    dc1Var4.R = cc1Var;
                                    dc1Var4.Q = SystemClock.elapsedRealtime();
                                    dc1Var4.invalidate();
                                    nc1Var2.getEditText().setAlpha(0.0f);
                                    nc1Var2.setSelectionWidth(ic1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            nc1 nc1Var3 = ic1Var.f;
                            if (nc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    nc1Var3.getEditText().setAlpha(1.0f);
                                    nc1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                nc1Var3.setSelectionWidth(hl.S1(ic1Var.i, nc1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new ngc(this) {
                public final ic1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    kbb kbbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ic1 ic1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            nc1 nc1Var2 = ic1Var.f;
                            if (nc1Var2 != null && ic1Var.e != null && nc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence2 = nc1Var2.getText().toString();
                                ic1Var.i = nc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(nc1Var2, fArr);
                                String str = null;
                                if (nc1Var2.G0) {
                                    kbbVar = nc1Var2.w(intValue);
                                } else {
                                    kbbVar = null;
                                }
                                if (kbbVar != null) {
                                    nc1Var2.E0 = kbbVar;
                                    nc1Var2.H0 = true;
                                    CharSequence charSequence3 = kbbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    nc1Var2.setText(charSequence3);
                                    nc1Var2.H0 = false;
                                    nc1Var2.getEditText().setSelection(nc1Var2.getEditText().length());
                                    ngc ngcVar = nc1Var2.M0;
                                    if (ngcVar != null) {
                                        mc1 mc1Var = nc1Var2.O0;
                                        long j = kbbVar.a;
                                        if (mc1Var != null) {
                                            j = Math.max(j, ((ic1) ((pdd) mc1Var).b).a.E());
                                        }
                                        ngcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = nc1Var2.x(-1);
                                    CharSequence x2 = nc1Var2.x(1);
                                    dc1Var4.b();
                                    dc1Var4.K = f;
                                    dc1Var4.L = f2;
                                    dc1Var4.M = f3;
                                    cc1[] cc1VarArr = dc1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    cc1 cc1Var = cc1VarArr[c];
                                    for (cc1 cc1Var2 : cc1VarArr) {
                                        mob mobVar = cc1Var2.h;
                                        cc1Var2.i = mobVar;
                                        if (mobVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        cc1Var2.k = z;
                                        cc1Var2.j = cc1Var2.e.c;
                                    }
                                    dc1Var4.S = cc1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    dc1Var4.T = str2;
                                    cc1 cc1Var3 = cc1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    cc1Var3.b(charSequence);
                                    cc1 cc1Var4 = cc1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    cc1Var4.b(str);
                                    dc1Var4.R = cc1Var;
                                    dc1Var4.Q = SystemClock.elapsedRealtime();
                                    dc1Var4.invalidate();
                                    nc1Var2.getEditText().setAlpha(0.0f);
                                    nc1Var2.setSelectionWidth(ic1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            nc1 nc1Var3 = ic1Var.f;
                            if (nc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    nc1Var3.getEditText().setAlpha(1.0f);
                                    nc1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                nc1Var3.setSelectionWidth(hl.S1(ic1Var.i, nc1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.y().addView(this.e, rwe.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
