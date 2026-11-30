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
    public final gab b;
    public ce4 c;
    public Runnable d;
    public dc1 e;
    public mc1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 13);

    public ic1(File file, hc1 hc1Var) {
        this.a = hc1Var;
        this.b = new gab(new z9b(file.getAbsolutePath(), file, (byte) 0), hc1Var.J(), hc1Var.G(), new fv0(this, (byte) 20));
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

    public static void g(mc1 mc1Var, float[] fArr) {
        float extendedPaddingTop;
        tu3 editText = mc1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (mc1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (mc1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        hc1 hc1Var = this.a;
        mc1 t2 = hc1Var.t();
        t2.setLoading(true);
        gab gabVar = this.b;
        Objects.requireNonNull(gabVar);
        t2.setPendingProvider(new tg0(gabVar, (byte) 29));
        hc1Var.K(t2);
        gabVar.i();
        gabVar.n = new fc1(hc1Var, (byte) 0);
        gabVar.u = new gc1(new TextPaint(t2.getEditText().getPaint()), (byte) 0);
        gabVar.v = t2.getLineWidth() * 0.96f;
        ce4 ce4Var = this.c;
        if (ce4Var != null) {
            ce4Var.f = null;
            w21 w21Var = (w21) ce4Var.g;
            if (w21Var != null) {
                w21Var.b();
                ce4Var.g = null;
            }
            this.c = null;
        }
        Context context = t2.getContext();
        FrameLayout m = hc1Var.m();
        kqb r = hc1Var.r();
        zm3 zm3Var = gabVar.f;
        if (zm3Var == null) {
            t = "";
        } else {
            t = ln3.t(zm3Var.t());
        }
        ce4 ce4Var2 = new ce4(context, m, r, t, new a31(this, t2, (byte) 15));
        this.c = ce4Var2;
        this.b.h(hc1Var.J(), hc1Var.G(), new vy6(this, ce4Var2, t2, (byte) 14));
    }

    public final void b(mc1 mc1Var) {
        hc1 hc1Var = this.a;
        mc1Var.setPositionProvider(new fc1(hc1Var, (byte) 1));
        mc1Var.setOnEditing(new y0(this, mc1Var, (byte) 12));
        mc1Var.setOnSeek(new cf2(hc1Var, (byte) 13));
        mc1Var.setRangeProvider(new wbd(this, (byte) 16));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.w() == null) {
            return true;
        }
        return false;
    }

    public final float d(mc1 mc1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(mc1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(mc1 mc1Var) {
        dc1 dc1Var = this.e;
        p1 p1Var = this.j;
        if (dc1Var != null) {
            dc1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = mc1Var;
        dc1 dc1Var2 = this.e;
        if (mc1Var == null) {
            if (dc1Var2 != null) {
                dc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (dc1Var2 == null) {
            dc1 dc1Var3 = new dc1(mc1Var.getContext());
            this.e = dc1Var3;
            dc1Var3.setOnClick(new gfc(this) {
                public final ic1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    dab dabVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ic1 ic1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            mc1 mc1Var2 = ic1Var.f;
                            if (mc1Var2 != null && ic1Var.e != null && mc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence2 = mc1Var2.getText().toString();
                                ic1Var.i = mc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(mc1Var2, fArr);
                                String str = null;
                                if (mc1Var2.G0) {
                                    dabVar = mc1Var2.w(intValue);
                                } else {
                                    dabVar = null;
                                }
                                if (dabVar != null) {
                                    mc1Var2.E0 = dabVar;
                                    mc1Var2.H0 = true;
                                    CharSequence charSequence3 = dabVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    mc1Var2.setText(charSequence3);
                                    mc1Var2.H0 = false;
                                    mc1Var2.getEditText().setSelection(mc1Var2.getEditText().length());
                                    gfc gfcVar = mc1Var2.M0;
                                    if (gfcVar != null) {
                                        lc1 lc1Var = mc1Var2.O0;
                                        long j = dabVar.a;
                                        if (lc1Var != null) {
                                            j = Math.max(j, ((ic1) ((wbd) lc1Var).b).a.J());
                                        }
                                        gfcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = mc1Var2.x(-1);
                                    CharSequence x2 = mc1Var2.x(1);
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
                                        enb enbVar = cc1Var2.h;
                                        cc1Var2.i = enbVar;
                                        if (enbVar != null) {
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
                                    mc1Var2.getEditText().setAlpha(0.0f);
                                    mc1Var2.setSelectionWidth(ic1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            mc1 mc1Var3 = ic1Var.f;
                            if (mc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    mc1Var3.getEditText().setAlpha(1.0f);
                                    mc1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                mc1Var3.setSelectionWidth(gl.S1(ic1Var.i, mc1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new gfc(this) {
                public final ic1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    dab dabVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ic1 ic1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            mc1 mc1Var2 = ic1Var.f;
                            if (mc1Var2 != null && ic1Var.e != null && mc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence2 = mc1Var2.getText().toString();
                                ic1Var.i = mc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(mc1Var2, fArr);
                                String str = null;
                                if (mc1Var2.G0) {
                                    dabVar = mc1Var2.w(intValue);
                                } else {
                                    dabVar = null;
                                }
                                if (dabVar != null) {
                                    mc1Var2.E0 = dabVar;
                                    mc1Var2.H0 = true;
                                    CharSequence charSequence3 = dabVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    mc1Var2.setText(charSequence3);
                                    mc1Var2.H0 = false;
                                    mc1Var2.getEditText().setSelection(mc1Var2.getEditText().length());
                                    gfc gfcVar = mc1Var2.M0;
                                    if (gfcVar != null) {
                                        lc1 lc1Var = mc1Var2.O0;
                                        long j = dabVar.a;
                                        if (lc1Var != null) {
                                            j = Math.max(j, ((ic1) ((wbd) lc1Var).b).a.J());
                                        }
                                        gfcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = mc1Var2.x(-1);
                                    CharSequence x2 = mc1Var2.x(1);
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
                                        enb enbVar = cc1Var2.h;
                                        cc1Var2.i = enbVar;
                                        if (enbVar != null) {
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
                                    mc1Var2.getEditText().setAlpha(0.0f);
                                    mc1Var2.setSelectionWidth(ic1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            mc1 mc1Var3 = ic1Var.f;
                            if (mc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    mc1Var3.getEditText().setAlpha(1.0f);
                                    mc1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                mc1Var3.setSelectionWidth(gl.S1(ic1Var.i, mc1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.D().addView(this.e, que.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
