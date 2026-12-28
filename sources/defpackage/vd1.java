package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class vd1 {
    public final ud1 a;
    public final zfb b;
    public wd1 c;
    public Runnable d;
    public qd1 e;
    public ae1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 15);

    public vd1(File file, ud1 ud1Var) {
        this.a = ud1Var;
        this.b = new zfb(file, ud1Var.E0(), ud1Var.g0(), new nt0(this, (byte) 24));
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

    public static void g(ae1 ae1Var, float[] fArr) {
        float extendedPaddingTop;
        ay3 editText = ae1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (ae1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (ae1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String r;
        if (!c()) {
            return;
        }
        ud1 ud1Var = this.a;
        ae1 y = ud1Var.y();
        y.setLoading(true);
        zfb zfbVar = this.b;
        Objects.requireNonNull(zfbVar);
        y.setPendingProvider(new ld1(zfbVar, (byte) 1));
        ud1Var.F0(y);
        zfbVar.u();
        zfbVar.y = new sd1(ud1Var, (byte) 0);
        zfbVar.r(new td1(new TextPaint(y.getEditText().getPaint()), (byte) 0), y.getLineWidth() * 0.96f, 1);
        wd1 wd1Var = this.c;
        if (wd1Var != null) {
            wd1Var.e();
            this.c = null;
        }
        Context context = y.getContext();
        FrameLayout o = ud1Var.o();
        wie x = ud1Var.x();
        bl2 bl2Var = zfbVar.f;
        if (bl2Var == null) {
            r = "";
        } else {
            r = mq3.r(bl2Var.o());
        }
        wd1 wd1Var2 = new wd1(context, o, x, r, new z11(this, y, (byte) 18));
        this.c = wd1Var2;
        this.b.t(ud1Var.E0(), ud1Var.g0(), new w37(this, wd1Var2, y, (byte) 15));
    }

    public final void b(ae1 ae1Var) {
        ud1 ud1Var = this.a;
        ae1Var.setPositionProvider(new sd1(ud1Var, (byte) 1));
        ae1Var.setOnEditing(new x0(this, ae1Var, (byte) 14));
        ae1Var.setOnSeek(new mg2(ud1Var, (byte) 12));
        ae1Var.setRangeProvider(new i75(this, (byte) 17));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.I() == null) {
            return true;
        }
        return false;
    }

    public final float d(ae1 ae1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(ae1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(ae1 ae1Var) {
        qd1 qd1Var = this.e;
        o1 o1Var = this.j;
        if (qd1Var != null) {
            qd1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = ae1Var;
        qd1 qd1Var2 = this.e;
        if (ae1Var == null) {
            if (qd1Var2 != null) {
                qd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (qd1Var2 == null) {
            qd1 qd1Var3 = new qd1(ae1Var.getContext());
            this.e = qd1Var3;
            qd1Var3.setOnClick(new d8f(this) {
                public final vd1 b;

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
                    vd1 vd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            ae1 ae1Var2 = vd1Var.f;
                            if (ae1Var2 != null && vd1Var.e != null && ae1Var2.x(intValue) != null) {
                                vd1Var.e.b();
                                String charSequence2 = ae1Var2.getText().toString();
                                vd1Var.i = ae1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                vd1.g(ae1Var2, fArr);
                                String str = null;
                                if (ae1Var2.J0) {
                                    wfbVar = ae1Var2.w(intValue);
                                } else {
                                    wfbVar = null;
                                }
                                if (wfbVar != null) {
                                    ae1Var2.H0 = wfbVar;
                                    ae1Var2.K0 = true;
                                    CharSequence charSequence3 = wfbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    ae1Var2.setText(charSequence3);
                                    ae1Var2.K0 = false;
                                    ae1Var2.getEditText().setSelection(ae1Var2.getEditText().length());
                                    d8f d8fVar = ae1Var2.P0;
                                    if (d8fVar != null) {
                                        zd1 zd1Var = ae1Var2.R0;
                                        long j = wfbVar.a;
                                        if (zd1Var != null) {
                                            j = Math.max(j, ((vd1) ((i75) zd1Var).b).a.E0());
                                        }
                                        d8fVar.a(Long.valueOf(j));
                                    }
                                    qd1 qd1Var4 = vd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = ae1Var2.x(-1);
                                    CharSequence x2 = ae1Var2.x(1);
                                    qd1Var4.b();
                                    qd1Var4.N = f;
                                    qd1Var4.O = f2;
                                    qd1Var4.P = f3;
                                    pd1[] pd1VarArr = qd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    pd1 pd1Var = pd1VarArr[c];
                                    for (pd1 pd1Var2 : pd1VarArr) {
                                        qfe qfeVar = pd1Var2.h;
                                        pd1Var2.i = qfeVar;
                                        if (qfeVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        pd1Var2.k = z;
                                        pd1Var2.j = pd1Var2.e.c;
                                    }
                                    qd1Var4.V = pd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    qd1Var4.W = str2;
                                    pd1 pd1Var3 = pd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    pd1Var3.b(charSequence);
                                    pd1 pd1Var4 = pd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    pd1Var4.b(str);
                                    qd1Var4.U = pd1Var;
                                    qd1Var4.T = SystemClock.elapsedRealtime();
                                    qd1Var4.invalidate();
                                    ae1Var2.getEditText().setAlpha(0.0f);
                                    ae1Var2.setSelectionWidth(vd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            ae1 ae1Var3 = vd1Var.f;
                            if (ae1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    ae1Var3.getEditText().setAlpha(1.0f);
                                    ae1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                ae1Var3.setSelectionWidth(nm.V1(vd1Var.i, ae1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new d8f(this) {
                public final vd1 b;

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
                    vd1 vd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            ae1 ae1Var2 = vd1Var.f;
                            if (ae1Var2 != null && vd1Var.e != null && ae1Var2.x(intValue) != null) {
                                vd1Var.e.b();
                                String charSequence2 = ae1Var2.getText().toString();
                                vd1Var.i = ae1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                vd1.g(ae1Var2, fArr);
                                String str = null;
                                if (ae1Var2.J0) {
                                    wfbVar = ae1Var2.w(intValue);
                                } else {
                                    wfbVar = null;
                                }
                                if (wfbVar != null) {
                                    ae1Var2.H0 = wfbVar;
                                    ae1Var2.K0 = true;
                                    CharSequence charSequence3 = wfbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    ae1Var2.setText(charSequence3);
                                    ae1Var2.K0 = false;
                                    ae1Var2.getEditText().setSelection(ae1Var2.getEditText().length());
                                    d8f d8fVar = ae1Var2.P0;
                                    if (d8fVar != null) {
                                        zd1 zd1Var = ae1Var2.R0;
                                        long j = wfbVar.a;
                                        if (zd1Var != null) {
                                            j = Math.max(j, ((vd1) ((i75) zd1Var).b).a.E0());
                                        }
                                        d8fVar.a(Long.valueOf(j));
                                    }
                                    qd1 qd1Var4 = vd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = ae1Var2.x(-1);
                                    CharSequence x2 = ae1Var2.x(1);
                                    qd1Var4.b();
                                    qd1Var4.N = f;
                                    qd1Var4.O = f2;
                                    qd1Var4.P = f3;
                                    pd1[] pd1VarArr = qd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    pd1 pd1Var = pd1VarArr[c];
                                    for (pd1 pd1Var2 : pd1VarArr) {
                                        qfe qfeVar = pd1Var2.h;
                                        pd1Var2.i = qfeVar;
                                        if (qfeVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        pd1Var2.k = z;
                                        pd1Var2.j = pd1Var2.e.c;
                                    }
                                    qd1Var4.V = pd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    qd1Var4.W = str2;
                                    pd1 pd1Var3 = pd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    pd1Var3.b(charSequence);
                                    pd1 pd1Var4 = pd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    pd1Var4.b(str);
                                    qd1Var4.U = pd1Var;
                                    qd1Var4.T = SystemClock.elapsedRealtime();
                                    qd1Var4.invalidate();
                                    ae1Var2.getEditText().setAlpha(0.0f);
                                    ae1Var2.setSelectionWidth(vd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            ae1 ae1Var3 = vd1Var.f;
                            if (ae1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    ae1Var3.getEditText().setAlpha(1.0f);
                                    ae1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                ae1Var3.setSelectionWidth(nm.V1(vd1Var.i, ae1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.V().addView(this.e, nqh.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
