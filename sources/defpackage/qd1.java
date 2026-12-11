package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class qd1 {
    public final pd1 a;
    public final zfb b;
    public rd1 c;
    public Runnable d;
    public ld1 e;
    public vd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public qd1(File file, pd1 pd1Var) {
        this.a = pd1Var;
        this.b = new zfb(new bq4(file.getAbsolutePath(), file, (byte) 27), pd1Var.M(), pd1Var.J(), new ct0(this, (byte) 23));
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

    public static void g(vd1 vd1Var, float[] fArr) {
        float extendedPaddingTop;
        ww3 editText = vd1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (vd1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (vd1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        pd1 pd1Var = this.a;
        vd1 r = pd1Var.r();
        r.setLoading(true);
        zfb zfbVar = this.b;
        Objects.requireNonNull(zfbVar);
        r.setPendingProvider(new mh0(zfbVar, (byte) 29));
        pd1Var.N(r);
        zfbVar.i();
        zfbVar.n = new nd1(pd1Var, (byte) 0);
        zfbVar.u = new od1(new TextPaint(r.getEditText().getPaint()), (byte) 0);
        zfbVar.v = r.getLineWidth() * 0.96f;
        rd1 rd1Var = this.c;
        if (rd1Var != null) {
            rd1Var.e();
            this.c = null;
        }
        Context context = r.getContext();
        FrameLayout l = pd1Var.l();
        ewb o = pd1Var.o();
        wo3 wo3Var = zfbVar.f;
        if (wo3Var == null) {
            t = "";
        } else {
            t = kp3.t(wo3Var.t());
        }
        rd1 rd1Var2 = new rd1(context, l, o, t, new i41(this, r, (byte) 16));
        this.c = rd1Var2;
        this.b.h(pd1Var.M(), pd1Var.J(), new x27(this, rd1Var2, r, (byte) 14));
    }

    public final void b(vd1 vd1Var) {
        pd1 pd1Var = this.a;
        vd1Var.setPositionProvider(new nd1(pd1Var, (byte) 1));
        vd1Var.setOnEditing(new y0(this, vd1Var, (byte) 13));
        vd1Var.setOnSeek(new rg2(pd1Var, (byte) 13));
        vd1Var.setRangeProvider(new xhd(this));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.z() == null) {
            return true;
        }
        return false;
    }

    public final float d(vd1 vd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(vd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(vd1 vd1Var) {
        ld1 ld1Var = this.e;
        p1 p1Var = this.j;
        if (ld1Var != null) {
            ld1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = vd1Var;
        ld1 ld1Var2 = this.e;
        if (vd1Var == null) {
            if (ld1Var2 != null) {
                ld1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (ld1Var2 == null) {
            ld1 ld1Var3 = new ld1(vd1Var.getContext());
            this.e = ld1Var3;
            ld1Var3.setOnClick(new xkc(this) {
                public final qd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    wfb wfbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    qd1 qd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            vd1 vd1Var2 = qd1Var.f;
                            if (vd1Var2 != null && qd1Var.e != null && vd1Var2.x(intValue) != null) {
                                qd1Var.e.b();
                                String charSequence2 = vd1Var2.getText().toString();
                                qd1Var.i = vd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                qd1.g(vd1Var2, fArr);
                                String str = null;
                                if (vd1Var2.G0) {
                                    wfbVar = vd1Var2.w(intValue);
                                } else {
                                    wfbVar = null;
                                }
                                if (wfbVar != null) {
                                    vd1Var2.E0 = wfbVar;
                                    vd1Var2.H0 = true;
                                    CharSequence charSequence3 = wfbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    vd1Var2.setText(charSequence3);
                                    vd1Var2.H0 = false;
                                    vd1Var2.getEditText().setSelection(vd1Var2.getEditText().length());
                                    xkc xkcVar = vd1Var2.M0;
                                    if (xkcVar != null) {
                                        ud1 ud1Var = vd1Var2.O0;
                                        long j = wfbVar.a;
                                        if (ud1Var != null) {
                                            j = Math.max(j, ((qd1) ((xhd) ud1Var).a).a.M());
                                        }
                                        xkcVar.a(Long.valueOf(j));
                                    }
                                    ld1 ld1Var4 = qd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = vd1Var2.x(-1);
                                    CharSequence x2 = vd1Var2.x(1);
                                    ld1Var4.b();
                                    ld1Var4.K = f;
                                    ld1Var4.L = f2;
                                    ld1Var4.M = f3;
                                    kd1[] kd1VarArr = ld1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    kd1 kd1Var = kd1VarArr[c];
                                    for (kd1 kd1Var2 : kd1VarArr) {
                                        ysb ysbVar = kd1Var2.h;
                                        kd1Var2.i = ysbVar;
                                        if (ysbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        kd1Var2.k = z;
                                        kd1Var2.j = kd1Var2.e.c;
                                    }
                                    ld1Var4.S = kd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    ld1Var4.T = str2;
                                    kd1 kd1Var3 = kd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    kd1Var3.b(charSequence);
                                    kd1 kd1Var4 = kd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    kd1Var4.b(str);
                                    ld1Var4.R = kd1Var;
                                    ld1Var4.Q = SystemClock.elapsedRealtime();
                                    ld1Var4.invalidate();
                                    vd1Var2.getEditText().setAlpha(0.0f);
                                    vd1Var2.setSelectionWidth(qd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            vd1 vd1Var3 = qd1Var.f;
                            if (vd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    vd1Var3.getEditText().setAlpha(1.0f);
                                    vd1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                vd1Var3.setSelectionWidth(am.U1(qd1Var.i, vd1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new xkc(this) {
                public final qd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    wfb wfbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    qd1 qd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            vd1 vd1Var2 = qd1Var.f;
                            if (vd1Var2 != null && qd1Var.e != null && vd1Var2.x(intValue) != null) {
                                qd1Var.e.b();
                                String charSequence2 = vd1Var2.getText().toString();
                                qd1Var.i = vd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                qd1.g(vd1Var2, fArr);
                                String str = null;
                                if (vd1Var2.G0) {
                                    wfbVar = vd1Var2.w(intValue);
                                } else {
                                    wfbVar = null;
                                }
                                if (wfbVar != null) {
                                    vd1Var2.E0 = wfbVar;
                                    vd1Var2.H0 = true;
                                    CharSequence charSequence3 = wfbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    vd1Var2.setText(charSequence3);
                                    vd1Var2.H0 = false;
                                    vd1Var2.getEditText().setSelection(vd1Var2.getEditText().length());
                                    xkc xkcVar = vd1Var2.M0;
                                    if (xkcVar != null) {
                                        ud1 ud1Var = vd1Var2.O0;
                                        long j = wfbVar.a;
                                        if (ud1Var != null) {
                                            j = Math.max(j, ((qd1) ((xhd) ud1Var).a).a.M());
                                        }
                                        xkcVar.a(Long.valueOf(j));
                                    }
                                    ld1 ld1Var4 = qd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = vd1Var2.x(-1);
                                    CharSequence x2 = vd1Var2.x(1);
                                    ld1Var4.b();
                                    ld1Var4.K = f;
                                    ld1Var4.L = f2;
                                    ld1Var4.M = f3;
                                    kd1[] kd1VarArr = ld1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    kd1 kd1Var = kd1VarArr[c];
                                    for (kd1 kd1Var2 : kd1VarArr) {
                                        ysb ysbVar = kd1Var2.h;
                                        kd1Var2.i = ysbVar;
                                        if (ysbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        kd1Var2.k = z;
                                        kd1Var2.j = kd1Var2.e.c;
                                    }
                                    ld1Var4.S = kd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    ld1Var4.T = str2;
                                    kd1 kd1Var3 = kd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    kd1Var3.b(charSequence);
                                    kd1 kd1Var4 = kd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    kd1Var4.b(str);
                                    ld1Var4.R = kd1Var;
                                    ld1Var4.Q = SystemClock.elapsedRealtime();
                                    ld1Var4.invalidate();
                                    vd1Var2.getEditText().setAlpha(0.0f);
                                    vd1Var2.setSelectionWidth(qd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            vd1 vd1Var3 = qd1Var.f;
                            if (vd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    vd1Var3.getEditText().setAlpha(1.0f);
                                    vd1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                vd1Var3.setSelectionWidth(am.U1(qd1Var.i, vd1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.G().addView(this.e, b1f.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
