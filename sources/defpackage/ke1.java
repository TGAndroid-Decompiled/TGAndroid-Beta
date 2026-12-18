package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class ke1 {
    public final je1 a;
    public final ppb b;
    public le1 c;
    public Runnable d;
    public fe1 e;
    public pe1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public ke1(File file, je1 je1Var) {
        this.a = je1Var;
        this.b = new ppb(file, je1Var.m0(), je1Var.U(), new rt0(this, (byte) 22));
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

    public static void g(pe1 pe1Var, float[] fArr) {
        float extendedPaddingTop;
        zz3 editText = pe1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (pe1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (pe1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        je1 je1Var = this.a;
        pe1 B = je1Var.B();
        B.setLoading(true);
        ppb ppbVar = this.b;
        Objects.requireNonNull(ppbVar);
        B.setPendingProvider(new xh0(ppbVar, (byte) 29));
        je1Var.n0(B);
        ppbVar.r();
        ppbVar.x = new he1(je1Var, (byte) 0);
        ppbVar.p(new ie1(new TextPaint(B.getEditText().getPaint()), (byte) 0), B.getLineWidth() * 0.96f, 1);
        le1 le1Var = this.c;
        if (le1Var != null) {
            le1Var.e();
            this.c = null;
        }
        Context context = B.getContext();
        FrameLayout u = je1Var.u();
        f6c z = je1Var.z();
        re3 re3Var = ppbVar.f;
        if (re3Var == null) {
            t = "";
        } else {
            t = ns3.t(re3Var.q());
        }
        le1 le1Var2 = new le1(context, u, z, t, new m21(this, B, (byte) 17));
        this.c = le1Var2;
        this.b.q(je1Var.m0(), je1Var.U(), new p97(this, le1Var2, B, (byte) 14));
    }

    public final void b(pe1 pe1Var) {
        je1 je1Var = this.a;
        pe1Var.setPositionProvider(new he1(je1Var, (byte) 1));
        pe1Var.setOnEditing(new x0(this, pe1Var, (byte) 13));
        pe1Var.setOnSeek(new di2(je1Var, (byte) 12));
        pe1Var.setRangeProvider(new sud(this, (byte) 15));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.F() == null) {
            return true;
        }
        return false;
    }

    public final float d(pe1 pe1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(pe1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(pe1 pe1Var) {
        fe1 fe1Var = this.e;
        o1 o1Var = this.j;
        if (fe1Var != null) {
            fe1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = pe1Var;
        fe1 fe1Var2 = this.e;
        if (pe1Var == null) {
            if (fe1Var2 != null) {
                fe1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (fe1Var2 == null) {
            fe1 fe1Var3 = new fe1(pe1Var.getContext());
            this.e = fe1Var3;
            fe1Var3.setOnClick(new yvc(this) {
                public final ke1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    mpb mpbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ke1 ke1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            pe1 pe1Var2 = ke1Var.f;
                            if (pe1Var2 != null && ke1Var.e != null && pe1Var2.x(intValue) != null) {
                                ke1Var.e.b();
                                String charSequence2 = pe1Var2.getText().toString();
                                ke1Var.i = pe1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ke1.g(pe1Var2, fArr);
                                String str = null;
                                if (pe1Var2.J0) {
                                    mpbVar = pe1Var2.w(intValue);
                                } else {
                                    mpbVar = null;
                                }
                                if (mpbVar != null) {
                                    pe1Var2.H0 = mpbVar;
                                    pe1Var2.K0 = true;
                                    CharSequence charSequence3 = mpbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    pe1Var2.setText(charSequence3);
                                    pe1Var2.K0 = false;
                                    pe1Var2.getEditText().setSelection(pe1Var2.getEditText().length());
                                    yvc yvcVar = pe1Var2.P0;
                                    if (yvcVar != null) {
                                        oe1 oe1Var = pe1Var2.R0;
                                        long j = mpbVar.a;
                                        if (oe1Var != null) {
                                            j = Math.max(j, ((ke1) ((sud) oe1Var).b).a.m0());
                                        }
                                        yvcVar.a(Long.valueOf(j));
                                    }
                                    fe1 fe1Var4 = ke1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = pe1Var2.x(-1);
                                    CharSequence x2 = pe1Var2.x(1);
                                    fe1Var4.b();
                                    fe1Var4.N = f;
                                    fe1Var4.O = f2;
                                    fe1Var4.P = f3;
                                    ee1[] ee1VarArr = fe1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ee1 ee1Var = ee1VarArr[c];
                                    for (ee1 ee1Var2 : ee1VarArr) {
                                        y2c y2cVar = ee1Var2.h;
                                        ee1Var2.i = y2cVar;
                                        if (y2cVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ee1Var2.k = z;
                                        ee1Var2.j = ee1Var2.e.c;
                                    }
                                    fe1Var4.V = ee1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    fe1Var4.W = str2;
                                    ee1 ee1Var3 = ee1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ee1Var3.b(charSequence);
                                    ee1 ee1Var4 = ee1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ee1Var4.b(str);
                                    fe1Var4.U = ee1Var;
                                    fe1Var4.T = SystemClock.elapsedRealtime();
                                    fe1Var4.invalidate();
                                    pe1Var2.getEditText().setAlpha(0.0f);
                                    pe1Var2.setSelectionWidth(ke1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            pe1 pe1Var3 = ke1Var.f;
                            if (pe1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    pe1Var3.getEditText().setAlpha(1.0f);
                                    pe1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                pe1Var3.setSelectionWidth(cm.U1(ke1Var.i, pe1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new yvc(this) {
                public final ke1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    mpb mpbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    ke1 ke1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            pe1 pe1Var2 = ke1Var.f;
                            if (pe1Var2 != null && ke1Var.e != null && pe1Var2.x(intValue) != null) {
                                ke1Var.e.b();
                                String charSequence2 = pe1Var2.getText().toString();
                                ke1Var.i = pe1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ke1.g(pe1Var2, fArr);
                                String str = null;
                                if (pe1Var2.J0) {
                                    mpbVar = pe1Var2.w(intValue);
                                } else {
                                    mpbVar = null;
                                }
                                if (mpbVar != null) {
                                    pe1Var2.H0 = mpbVar;
                                    pe1Var2.K0 = true;
                                    CharSequence charSequence3 = mpbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    pe1Var2.setText(charSequence3);
                                    pe1Var2.K0 = false;
                                    pe1Var2.getEditText().setSelection(pe1Var2.getEditText().length());
                                    yvc yvcVar = pe1Var2.P0;
                                    if (yvcVar != null) {
                                        oe1 oe1Var = pe1Var2.R0;
                                        long j = mpbVar.a;
                                        if (oe1Var != null) {
                                            j = Math.max(j, ((ke1) ((sud) oe1Var).b).a.m0());
                                        }
                                        yvcVar.a(Long.valueOf(j));
                                    }
                                    fe1 fe1Var4 = ke1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = pe1Var2.x(-1);
                                    CharSequence x2 = pe1Var2.x(1);
                                    fe1Var4.b();
                                    fe1Var4.N = f;
                                    fe1Var4.O = f2;
                                    fe1Var4.P = f3;
                                    ee1[] ee1VarArr = fe1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ee1 ee1Var = ee1VarArr[c];
                                    for (ee1 ee1Var2 : ee1VarArr) {
                                        y2c y2cVar = ee1Var2.h;
                                        ee1Var2.i = y2cVar;
                                        if (y2cVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ee1Var2.k = z;
                                        ee1Var2.j = ee1Var2.e.c;
                                    }
                                    fe1Var4.V = ee1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    fe1Var4.W = str2;
                                    ee1 ee1Var3 = ee1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ee1Var3.b(charSequence);
                                    ee1 ee1Var4 = ee1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ee1Var4.b(str);
                                    fe1Var4.U = ee1Var;
                                    fe1Var4.T = SystemClock.elapsedRealtime();
                                    fe1Var4.invalidate();
                                    pe1Var2.getEditText().setAlpha(0.0f);
                                    pe1Var2.setSelectionWidth(ke1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            pe1 pe1Var3 = ke1Var.f;
                            if (pe1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    pe1Var3.getEditText().setAlpha(1.0f);
                                    pe1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                pe1Var3.setSelectionWidth(cm.U1(ke1Var.i, pe1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.S().addView(this.e, zdf.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
