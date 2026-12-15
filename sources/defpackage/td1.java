package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class td1 {
    public final sd1 a;
    public final lhb b;
    public ud1 c;
    public Runnable d;
    public od1 e;
    public yd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public td1(File file, sd1 sd1Var) {
        this.a = sd1Var;
        this.b = new lhb(new oq4(file.getAbsolutePath(), file, (byte) 27), sd1Var.T(), sd1Var.K(), new ct0(this, (byte) 23));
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

    public static void g(yd1 yd1Var, float[] fArr) {
        float extendedPaddingTop;
        kx3 editText = yd1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (yd1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (yd1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        sd1 sd1Var = this.a;
        yd1 r = sd1Var.r();
        r.setLoading(true);
        lhb lhbVar = this.b;
        Objects.requireNonNull(lhbVar);
        r.setPendingProvider(new mh0(lhbVar, (byte) 29));
        sd1Var.W(r);
        lhbVar.i();
        lhbVar.n = new qd1(sd1Var, (byte) 0);
        lhbVar.u = new rd1(new TextPaint(r.getEditText().getPaint()), (byte) 0);
        lhbVar.v = r.getLineWidth() * 0.96f;
        ud1 ud1Var = this.c;
        if (ud1Var != null) {
            ud1Var.e();
            this.c = null;
        }
        Context context = r.getContext();
        FrameLayout o = sd1Var.o();
        rxb q = sd1Var.q();
        jp3 jp3Var = lhbVar.f;
        if (jp3Var == null) {
            t = "";
        } else {
            t = xp3.t(jp3Var.s());
        }
        ud1 ud1Var2 = new ud1(context, o, q, t, new i41(this, r, (byte) 16));
        this.c = ud1Var2;
        this.b.h(sd1Var.T(), sd1Var.K(), new s37(this, ud1Var2, r, (byte) 14));
    }

    public final void b(yd1 yd1Var) {
        sd1 sd1Var = this.a;
        yd1Var.setPositionProvider(new qd1(sd1Var, (byte) 1));
        yd1Var.setOnEditing(new y0(this, yd1Var, (byte) 13));
        yd1Var.setOnSeek(new ah2(sd1Var, (byte) 13));
        yd1Var.setRangeProvider(new rjd(this));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.x() == null) {
            return true;
        }
        return false;
    }

    public final float d(yd1 yd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(yd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(yd1 yd1Var) {
        od1 od1Var = this.e;
        p1 p1Var = this.j;
        if (od1Var != null) {
            od1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = yd1Var;
        od1 od1Var2 = this.e;
        if (yd1Var == null) {
            if (od1Var2 != null) {
                od1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (od1Var2 == null) {
            od1 od1Var3 = new od1(yd1Var.getContext());
            this.e = od1Var3;
            od1Var3.setOnClick(new qmc(this) {
                public final td1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    ihb ihbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    td1 td1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yd1 yd1Var2 = td1Var.f;
                            if (yd1Var2 != null && td1Var.e != null && yd1Var2.x(intValue) != null) {
                                td1Var.e.b();
                                String charSequence2 = yd1Var2.getText().toString();
                                td1Var.i = yd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                td1.g(yd1Var2, fArr);
                                String str = null;
                                if (yd1Var2.G0) {
                                    ihbVar = yd1Var2.w(intValue);
                                } else {
                                    ihbVar = null;
                                }
                                if (ihbVar != null) {
                                    yd1Var2.E0 = ihbVar;
                                    yd1Var2.H0 = true;
                                    CharSequence charSequence3 = ihbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    yd1Var2.setText(charSequence3);
                                    yd1Var2.H0 = false;
                                    yd1Var2.getEditText().setSelection(yd1Var2.getEditText().length());
                                    qmc qmcVar = yd1Var2.M0;
                                    if (qmcVar != null) {
                                        xd1 xd1Var = yd1Var2.O0;
                                        long j = ihbVar.a;
                                        if (xd1Var != null) {
                                            j = Math.max(j, ((td1) ((rjd) xd1Var).a).a.T());
                                        }
                                        qmcVar.a(Long.valueOf(j));
                                    }
                                    od1 od1Var4 = td1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yd1Var2.x(-1);
                                    CharSequence x2 = yd1Var2.x(1);
                                    od1Var4.b();
                                    od1Var4.K = f;
                                    od1Var4.L = f2;
                                    od1Var4.M = f3;
                                    nd1[] nd1VarArr = od1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    nd1 nd1Var = nd1VarArr[c];
                                    for (nd1 nd1Var2 : nd1VarArr) {
                                        mub mubVar = nd1Var2.h;
                                        nd1Var2.i = mubVar;
                                        if (mubVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        nd1Var2.k = z;
                                        nd1Var2.j = nd1Var2.e.c;
                                    }
                                    od1Var4.S = nd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    od1Var4.T = str2;
                                    nd1 nd1Var3 = nd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    nd1Var3.b(charSequence);
                                    nd1 nd1Var4 = nd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    nd1Var4.b(str);
                                    od1Var4.R = nd1Var;
                                    od1Var4.Q = SystemClock.elapsedRealtime();
                                    od1Var4.invalidate();
                                    yd1Var2.getEditText().setAlpha(0.0f);
                                    yd1Var2.setSelectionWidth(td1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            yd1 yd1Var3 = td1Var.f;
                            if (yd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yd1Var3.getEditText().setAlpha(1.0f);
                                    yd1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                yd1Var3.setSelectionWidth(bm.U1(td1Var.i, yd1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new qmc(this) {
                public final td1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    ihb ihbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    td1 td1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yd1 yd1Var2 = td1Var.f;
                            if (yd1Var2 != null && td1Var.e != null && yd1Var2.x(intValue) != null) {
                                td1Var.e.b();
                                String charSequence2 = yd1Var2.getText().toString();
                                td1Var.i = yd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                td1.g(yd1Var2, fArr);
                                String str = null;
                                if (yd1Var2.G0) {
                                    ihbVar = yd1Var2.w(intValue);
                                } else {
                                    ihbVar = null;
                                }
                                if (ihbVar != null) {
                                    yd1Var2.E0 = ihbVar;
                                    yd1Var2.H0 = true;
                                    CharSequence charSequence3 = ihbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    yd1Var2.setText(charSequence3);
                                    yd1Var2.H0 = false;
                                    yd1Var2.getEditText().setSelection(yd1Var2.getEditText().length());
                                    qmc qmcVar = yd1Var2.M0;
                                    if (qmcVar != null) {
                                        xd1 xd1Var = yd1Var2.O0;
                                        long j = ihbVar.a;
                                        if (xd1Var != null) {
                                            j = Math.max(j, ((td1) ((rjd) xd1Var).a).a.T());
                                        }
                                        qmcVar.a(Long.valueOf(j));
                                    }
                                    od1 od1Var4 = td1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yd1Var2.x(-1);
                                    CharSequence x2 = yd1Var2.x(1);
                                    od1Var4.b();
                                    od1Var4.K = f;
                                    od1Var4.L = f2;
                                    od1Var4.M = f3;
                                    nd1[] nd1VarArr = od1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    nd1 nd1Var = nd1VarArr[c];
                                    for (nd1 nd1Var2 : nd1VarArr) {
                                        mub mubVar = nd1Var2.h;
                                        nd1Var2.i = mubVar;
                                        if (mubVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        nd1Var2.k = z;
                                        nd1Var2.j = nd1Var2.e.c;
                                    }
                                    od1Var4.S = nd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    od1Var4.T = str2;
                                    nd1 nd1Var3 = nd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    nd1Var3.b(charSequence);
                                    nd1 nd1Var4 = nd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    nd1Var4.b(str);
                                    od1Var4.R = nd1Var;
                                    od1Var4.Q = SystemClock.elapsedRealtime();
                                    od1Var4.invalidate();
                                    yd1Var2.getEditText().setAlpha(0.0f);
                                    yd1Var2.setSelectionWidth(td1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            yd1 yd1Var3 = td1Var.f;
                            if (yd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yd1Var3.getEditText().setAlpha(1.0f);
                                    yd1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                yd1Var3.setSelectionWidth(bm.U1(td1Var.i, yd1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.J().addView(this.e, x2f.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
