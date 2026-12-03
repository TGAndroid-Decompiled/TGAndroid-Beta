package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class gd1 {
    public final fd1 a;
    public final ldb b;
    public hd1 c;
    public Runnable d;
    public bd1 e;
    public ld1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public gd1(File file, fd1 fd1Var) {
        this.a = fd1Var;
        this.b = new ldb(new up4(file.getAbsolutePath(), file, (byte) 29), fd1Var.G(), fd1Var.z(), new ts0(this, (byte) 22));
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

    public static void g(ld1 ld1Var, float[] fArr) {
        float extendedPaddingTop;
        pw3 editText = ld1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (ld1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (ld1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        fd1 fd1Var = this.a;
        ld1 m = fd1Var.m();
        m.setLoading(true);
        ldb ldbVar = this.b;
        Objects.requireNonNull(ldbVar);
        m.setPendingProvider(new bh0(ldbVar, (byte) 29));
        fd1Var.H(m);
        ldbVar.i();
        ldbVar.n = new dd1(fd1Var, (byte) 0);
        ldbVar.u = new ed1(new TextPaint(m.getEditText().getPaint()), (byte) 0);
        ldbVar.v = m.getLineWidth() * 0.96f;
        hd1 hd1Var = this.c;
        if (hd1Var != null) {
            hd1Var.e();
            this.c = null;
        }
        Context context = m.getContext();
        FrameLayout k = fd1Var.k();
        stb l = fd1Var.l();
        oo3 oo3Var = ldbVar.f;
        if (oo3Var == null) {
            t = "";
        } else {
            t = dp3.t(oo3Var.t());
        }
        hd1 hd1Var2 = new hd1(context, k, l, t, new y31(this, m, (byte) 15));
        this.c = hd1Var2;
        this.b.h(fd1Var.G(), fd1Var.z(), new p17(this, hd1Var2, m, (byte) 14));
    }

    public final void b(ld1 ld1Var) {
        fd1 fd1Var = this.a;
        ld1Var.setPositionProvider(new dd1(fd1Var, (byte) 1));
        ld1Var.setOnEditing(new y0(this, ld1Var, (byte) 12));
        ld1Var.setOnSeek(new kg2(fd1Var, (byte) 13));
        ld1Var.setRangeProvider(new rfd(this));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.p() == null) {
            return true;
        }
        return false;
    }

    public final float d(ld1 ld1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(ld1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(ld1 ld1Var) {
        bd1 bd1Var = this.e;
        p1 p1Var = this.j;
        if (bd1Var != null) {
            bd1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = ld1Var;
        bd1 bd1Var2 = this.e;
        if (ld1Var == null) {
            if (bd1Var2 != null) {
                bd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (bd1Var2 == null) {
            bd1 bd1Var3 = new bd1(ld1Var.getContext());
            this.e = bd1Var3;
            bd1Var3.setOnClick(new qic(this) {
                public final gd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    idb idbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    gd1 gd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            ld1 ld1Var2 = gd1Var.f;
                            if (ld1Var2 != null && gd1Var.e != null && ld1Var2.x(intValue) != null) {
                                gd1Var.e.b();
                                String charSequence2 = ld1Var2.getText().toString();
                                gd1Var.i = ld1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                gd1.g(ld1Var2, fArr);
                                String str = null;
                                if (ld1Var2.G0) {
                                    idbVar = ld1Var2.w(intValue);
                                } else {
                                    idbVar = null;
                                }
                                if (idbVar != null) {
                                    ld1Var2.E0 = idbVar;
                                    ld1Var2.H0 = true;
                                    CharSequence charSequence3 = idbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    ld1Var2.setText(charSequence3);
                                    ld1Var2.H0 = false;
                                    ld1Var2.getEditText().setSelection(ld1Var2.getEditText().length());
                                    qic qicVar = ld1Var2.M0;
                                    if (qicVar != null) {
                                        kd1 kd1Var = ld1Var2.O0;
                                        long j = idbVar.a;
                                        if (kd1Var != null) {
                                            j = Math.max(j, ((gd1) ((rfd) kd1Var).a).a.G());
                                        }
                                        qicVar.a(Long.valueOf(j));
                                    }
                                    bd1 bd1Var4 = gd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = ld1Var2.x(-1);
                                    CharSequence x2 = ld1Var2.x(1);
                                    bd1Var4.b();
                                    bd1Var4.K = f;
                                    bd1Var4.L = f2;
                                    bd1Var4.M = f3;
                                    ad1[] ad1VarArr = bd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ad1 ad1Var = ad1VarArr[c];
                                    for (ad1 ad1Var2 : ad1VarArr) {
                                        nqb nqbVar = ad1Var2.h;
                                        ad1Var2.i = nqbVar;
                                        if (nqbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ad1Var2.k = z;
                                        ad1Var2.j = ad1Var2.e.c;
                                    }
                                    bd1Var4.S = ad1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    bd1Var4.T = str2;
                                    ad1 ad1Var3 = ad1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ad1Var3.b(charSequence);
                                    ad1 ad1Var4 = ad1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ad1Var4.b(str);
                                    bd1Var4.R = ad1Var;
                                    bd1Var4.Q = SystemClock.elapsedRealtime();
                                    bd1Var4.invalidate();
                                    ld1Var2.getEditText().setAlpha(0.0f);
                                    ld1Var2.setSelectionWidth(gd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            ld1 ld1Var3 = gd1Var.f;
                            if (ld1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    ld1Var3.getEditText().setAlpha(1.0f);
                                    ld1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                ld1Var3.setSelectionWidth(pl.T1(gd1Var.i, ld1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new qic(this) {
                public final gd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    idb idbVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    gd1 gd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            ld1 ld1Var2 = gd1Var.f;
                            if (ld1Var2 != null && gd1Var.e != null && ld1Var2.x(intValue) != null) {
                                gd1Var.e.b();
                                String charSequence2 = ld1Var2.getText().toString();
                                gd1Var.i = ld1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                gd1.g(ld1Var2, fArr);
                                String str = null;
                                if (ld1Var2.G0) {
                                    idbVar = ld1Var2.w(intValue);
                                } else {
                                    idbVar = null;
                                }
                                if (idbVar != null) {
                                    ld1Var2.E0 = idbVar;
                                    ld1Var2.H0 = true;
                                    CharSequence charSequence3 = idbVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    ld1Var2.setText(charSequence3);
                                    ld1Var2.H0 = false;
                                    ld1Var2.getEditText().setSelection(ld1Var2.getEditText().length());
                                    qic qicVar = ld1Var2.M0;
                                    if (qicVar != null) {
                                        kd1 kd1Var = ld1Var2.O0;
                                        long j = idbVar.a;
                                        if (kd1Var != null) {
                                            j = Math.max(j, ((gd1) ((rfd) kd1Var).a).a.G());
                                        }
                                        qicVar.a(Long.valueOf(j));
                                    }
                                    bd1 bd1Var4 = gd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = ld1Var2.x(-1);
                                    CharSequence x2 = ld1Var2.x(1);
                                    bd1Var4.b();
                                    bd1Var4.K = f;
                                    bd1Var4.L = f2;
                                    bd1Var4.M = f3;
                                    ad1[] ad1VarArr = bd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    ad1 ad1Var = ad1VarArr[c];
                                    for (ad1 ad1Var2 : ad1VarArr) {
                                        nqb nqbVar = ad1Var2.h;
                                        ad1Var2.i = nqbVar;
                                        if (nqbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ad1Var2.k = z;
                                        ad1Var2.j = ad1Var2.e.c;
                                    }
                                    bd1Var4.S = ad1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    bd1Var4.T = str2;
                                    ad1 ad1Var3 = ad1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    ad1Var3.b(charSequence);
                                    ad1 ad1Var4 = ad1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    ad1Var4.b(str);
                                    bd1Var4.R = ad1Var;
                                    bd1Var4.Q = SystemClock.elapsedRealtime();
                                    bd1Var4.invalidate();
                                    ld1Var2.getEditText().setAlpha(0.0f);
                                    ld1Var2.setSelectionWidth(gd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            ld1 ld1Var3 = gd1Var.f;
                            if (ld1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    ld1Var3.getEditText().setAlpha(1.0f);
                                    ld1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                ld1Var3.setSelectionWidth(pl.T1(gd1Var.i, ld1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.y().addView(this.e, sye.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
