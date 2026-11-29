package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class id1 {
    public final hd1 a;
    public final oab b;
    public je4 c;
    public Runnable d;
    public dd1 e;
    public md1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 13);

    public id1(File file, hd1 hd1Var) {
        this.a = hd1Var;
        this.b = new oab(new do4(file.getAbsolutePath(), file, (byte) 29), hd1Var.E(), hd1Var.A(), new vs0(this, (byte) 22));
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

    public static void g(md1 md1Var, float[] fArr) {
        float extendedPaddingTop;
        rv3 editText = md1Var.getEditText();
        Layout layout = editText.getLayout();
        if (layout != null && layout.getLineCount() > 0) {
            extendedPaddingTop = editText.getBaseline() - layout.getLineBaseline(0);
        } else {
            extendedPaddingTop = editText.getExtendedPaddingTop();
        }
        fArr[0] = ((editText.getCompoundPaddingLeft() + editText.getLeft()) - editText.getScrollX()) - (md1Var.getWidth() / 2.0f);
        fArr[1] = (editText.getTop() + extendedPaddingTop) - (md1Var.getHeight() / 2.0f);
        fArr[2] = (editText.getWidth() - editText.getCompoundPaddingLeft()) - editText.getCompoundPaddingRight();
    }

    public final void a() {
        String t;
        if (!c()) {
            return;
        }
        hd1 hd1Var = this.a;
        md1 q = hd1Var.q();
        q.setLoading(true);
        oab oabVar = this.b;
        Objects.requireNonNull(oabVar);
        q.setPendingProvider(new yc1(oabVar, (byte) 1));
        hd1Var.F(q);
        oabVar.i();
        oabVar.n = new fd1(hd1Var, (byte) 0);
        oabVar.u = new gd1(new TextPaint(q.getEditText().getPaint()), (byte) 0);
        oabVar.v = q.getLineWidth() * 0.96f;
        je4 je4Var = this.c;
        if (je4Var != null) {
            je4Var.f = null;
            v31 v31Var = (v31) je4Var.g;
            if (v31Var != null) {
                v31Var.b();
                je4Var.g = null;
            }
            this.c = null;
        }
        Context context = q.getContext();
        FrameLayout m = hd1Var.m();
        wqb n = hd1Var.n();
        wn3 wn3Var = oabVar.f;
        if (wn3Var == null) {
            t = "";
        } else {
            t = io3.t(wn3Var.t());
        }
        je4 je4Var2 = new je4(context, m, n, t, new z31(this, q, (byte) 16));
        this.c = je4Var2;
        this.b.h(hd1Var.E(), hd1Var.A(), new oz6(this, je4Var2, q, (byte) 14));
    }

    public final void b(md1 md1Var) {
        hd1 hd1Var = this.a;
        md1Var.setPositionProvider(new fd1(hd1Var, (byte) 1));
        md1Var.setOnEditing(new y0(this, md1Var, (byte) 13));
        md1Var.setOnSeek(new zf2(hd1Var, (byte) 13));
        md1Var.setRangeProvider(new jcd(this, (byte) 16));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.v() == null) {
            return true;
        }
        return false;
    }

    public final float d(md1 md1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(md1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(md1 md1Var) {
        dd1 dd1Var = this.e;
        p1 p1Var = this.j;
        if (dd1Var != null) {
            dd1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = md1Var;
        dd1 dd1Var2 = this.e;
        if (md1Var == null) {
            if (dd1Var2 != null) {
                dd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (dd1Var2 == null) {
            dd1 dd1Var3 = new dd1(md1Var.getContext());
            this.e = dd1Var3;
            dd1Var3.setOnClick(new rfc(this) {
                public final id1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    lab labVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    id1 id1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            md1 md1Var2 = id1Var.f;
                            if (md1Var2 != null && id1Var.e != null && md1Var2.x(intValue) != null) {
                                id1Var.e.b();
                                String charSequence2 = md1Var2.getText().toString();
                                id1Var.i = md1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                id1.g(md1Var2, fArr);
                                String str = null;
                                if (md1Var2.G0) {
                                    labVar = md1Var2.w(intValue);
                                } else {
                                    labVar = null;
                                }
                                if (labVar != null) {
                                    md1Var2.E0 = labVar;
                                    md1Var2.H0 = true;
                                    CharSequence charSequence3 = labVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    md1Var2.setText(charSequence3);
                                    md1Var2.H0 = false;
                                    md1Var2.getEditText().setSelection(md1Var2.getEditText().length());
                                    rfc rfcVar = md1Var2.M0;
                                    if (rfcVar != null) {
                                        ld1 ld1Var = md1Var2.O0;
                                        long j = labVar.a;
                                        if (ld1Var != null) {
                                            j = Math.max(j, ((id1) ((jcd) ld1Var).b).a.E());
                                        }
                                        rfcVar.a(Long.valueOf(j));
                                    }
                                    dd1 dd1Var4 = id1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = md1Var2.x(-1);
                                    CharSequence x2 = md1Var2.x(1);
                                    dd1Var4.b();
                                    dd1Var4.K = f;
                                    dd1Var4.L = f2;
                                    dd1Var4.M = f3;
                                    cd1[] cd1VarArr = dd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    cd1 cd1Var = cd1VarArr[c];
                                    for (cd1 cd1Var2 : cd1VarArr) {
                                        qnb qnbVar = cd1Var2.h;
                                        cd1Var2.i = qnbVar;
                                        if (qnbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        cd1Var2.k = z;
                                        cd1Var2.j = cd1Var2.e.c;
                                    }
                                    dd1Var4.S = cd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    dd1Var4.T = str2;
                                    cd1 cd1Var3 = cd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    cd1Var3.b(charSequence);
                                    cd1 cd1Var4 = cd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    cd1Var4.b(str);
                                    dd1Var4.R = cd1Var;
                                    dd1Var4.Q = SystemClock.elapsedRealtime();
                                    dd1Var4.invalidate();
                                    md1Var2.getEditText().setAlpha(0.0f);
                                    md1Var2.setSelectionWidth(id1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            md1 md1Var3 = id1Var.f;
                            if (md1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    md1Var3.getEditText().setAlpha(1.0f);
                                    md1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                md1Var3.setSelectionWidth(hm.R1(id1Var.i, md1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new rfc(this) {
                public final id1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    lab labVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    id1 id1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            md1 md1Var2 = id1Var.f;
                            if (md1Var2 != null && id1Var.e != null && md1Var2.x(intValue) != null) {
                                id1Var.e.b();
                                String charSequence2 = md1Var2.getText().toString();
                                id1Var.i = md1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                id1.g(md1Var2, fArr);
                                String str = null;
                                if (md1Var2.G0) {
                                    labVar = md1Var2.w(intValue);
                                } else {
                                    labVar = null;
                                }
                                if (labVar != null) {
                                    md1Var2.E0 = labVar;
                                    md1Var2.H0 = true;
                                    CharSequence charSequence3 = labVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    md1Var2.setText(charSequence3);
                                    md1Var2.H0 = false;
                                    md1Var2.getEditText().setSelection(md1Var2.getEditText().length());
                                    rfc rfcVar = md1Var2.M0;
                                    if (rfcVar != null) {
                                        ld1 ld1Var = md1Var2.O0;
                                        long j = labVar.a;
                                        if (ld1Var != null) {
                                            j = Math.max(j, ((id1) ((jcd) ld1Var).b).a.E());
                                        }
                                        rfcVar.a(Long.valueOf(j));
                                    }
                                    dd1 dd1Var4 = id1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = md1Var2.x(-1);
                                    CharSequence x2 = md1Var2.x(1);
                                    dd1Var4.b();
                                    dd1Var4.K = f;
                                    dd1Var4.L = f2;
                                    dd1Var4.M = f3;
                                    cd1[] cd1VarArr = dd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    cd1 cd1Var = cd1VarArr[c];
                                    for (cd1 cd1Var2 : cd1VarArr) {
                                        qnb qnbVar = cd1Var2.h;
                                        cd1Var2.i = qnbVar;
                                        if (qnbVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        cd1Var2.k = z;
                                        cd1Var2.j = cd1Var2.e.c;
                                    }
                                    dd1Var4.S = cd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    dd1Var4.T = str2;
                                    cd1 cd1Var3 = cd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    cd1Var3.b(charSequence);
                                    cd1 cd1Var4 = cd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    cd1Var4.b(str);
                                    dd1Var4.R = cd1Var;
                                    dd1Var4.Q = SystemClock.elapsedRealtime();
                                    dd1Var4.invalidate();
                                    md1Var2.getEditText().setAlpha(0.0f);
                                    md1Var2.setSelectionWidth(id1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            md1 md1Var3 = id1Var.f;
                            if (md1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    md1Var3.getEditText().setAlpha(1.0f);
                                    md1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                md1Var3.setSelectionWidth(hm.R1(id1Var.i, md1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.y().addView(this.e, dve.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
