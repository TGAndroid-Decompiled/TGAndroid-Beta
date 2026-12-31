package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
public final class hd1 {
    public final gd1 a;
    public final qab b;
    public id1 c;
    public Runnable d;
    public cd1 e;
    public md1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 15);

    public hd1(File file, gd1 gd1Var) {
        this.a = gd1Var;
        this.b = new qab(file, gd1Var.j0(), gd1Var.W(), new ct0(this, (byte) 24));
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
        kw3 editText = md1Var.getEditText();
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
        String u;
        if (!c()) {
            return;
        }
        gd1 gd1Var = this.a;
        md1 w = gd1Var.w();
        w.setLoading(true);
        qab qabVar = this.b;
        Objects.requireNonNull(qabVar);
        w.setPendingProvider(new xc1(qabVar, (byte) 1));
        gd1Var.l0(w);
        qabVar.A();
        qabVar.y = new ed1(gd1Var, (byte) 0);
        qabVar.w(new fd1(new TextPaint(w.getEditText().getPaint()), (byte) 0), w.getLineWidth() * 0.96f, 1);
        id1 id1Var = this.c;
        if (id1Var != null) {
            id1Var.b();
            this.c = null;
        }
        Context context = w.getContext();
        FrameLayout s = gd1Var.s();
        wue u2 = gd1Var.u();
        oh2 oh2Var = qabVar.f;
        if (oh2Var == null) {
            u = "";
        } else {
            u = xo3.u(oh2Var.o());
        }
        id1 id1Var2 = new id1(context, s, u2, u, new p11(this, w, (byte) 18));
        this.c = id1Var2;
        this.b.z(gd1Var.j0(), gd1Var.W(), new f17(this, id1Var2, w, (byte) 16));
    }

    public final void b(md1 md1Var) {
        gd1 gd1Var = this.a;
        md1Var.setPositionProvider(new ed1(gd1Var, (byte) 1));
        md1Var.setOnEditing(new x0(this, md1Var, (byte) 14));
        md1Var.setOnSeek(new af2(gd1Var, (byte) 12));
        md1Var.setRangeProvider(new jt2(this, (byte) 16));
    }

    public final boolean c() {
        if (this.b.f != null && this.a.A() == null) {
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
        cd1 cd1Var = this.e;
        o1 o1Var = this.j;
        if (cd1Var != null) {
            cd1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = md1Var;
        cd1 cd1Var2 = this.e;
        if (md1Var == null) {
            if (cd1Var2 != null) {
                cd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        if (cd1Var2 == null) {
            cd1 cd1Var3 = new cd1(md1Var.getContext());
            this.e = cd1Var3;
            cd1Var3.setOnClick(new yjf(this) {
                public final hd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    mab mabVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    hd1 hd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            md1 md1Var2 = hd1Var.f;
                            if (md1Var2 != null && hd1Var.e != null && md1Var2.x(intValue) != null) {
                                hd1Var.e.b();
                                String charSequence2 = md1Var2.getText().toString();
                                hd1Var.i = md1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                hd1.g(md1Var2, fArr);
                                String str = null;
                                if (md1Var2.J0) {
                                    mabVar = md1Var2.w(intValue);
                                } else {
                                    mabVar = null;
                                }
                                if (mabVar != null) {
                                    md1Var2.H0 = mabVar;
                                    md1Var2.K0 = true;
                                    CharSequence charSequence3 = mabVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    md1Var2.setText(charSequence3);
                                    md1Var2.K0 = false;
                                    md1Var2.getEditText().setSelection(md1Var2.getEditText().length());
                                    yjf yjfVar = md1Var2.P0;
                                    if (yjfVar != null) {
                                        ld1 ld1Var = md1Var2.R0;
                                        long j = mabVar.a;
                                        if (ld1Var != null) {
                                            j = Math.max(j, ((hd1) ((jt2) ld1Var).b).a.j0());
                                        }
                                        yjfVar.a(Long.valueOf(j));
                                    }
                                    cd1 cd1Var4 = hd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = md1Var2.x(-1);
                                    CharSequence x2 = md1Var2.x(1);
                                    cd1Var4.b();
                                    cd1Var4.N = f;
                                    cd1Var4.O = f2;
                                    cd1Var4.P = f3;
                                    bd1[] bd1VarArr = cd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    bd1 bd1Var = bd1VarArr[c];
                                    for (bd1 bd1Var2 : bd1VarArr) {
                                        ore oreVar = bd1Var2.h;
                                        bd1Var2.i = oreVar;
                                        if (oreVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        bd1Var2.k = z;
                                        bd1Var2.j = bd1Var2.e.c;
                                    }
                                    cd1Var4.V = bd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    cd1Var4.W = str2;
                                    bd1 bd1Var3 = bd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    bd1Var3.b(charSequence);
                                    bd1 bd1Var4 = bd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    bd1Var4.b(str);
                                    cd1Var4.U = bd1Var;
                                    cd1Var4.T = SystemClock.elapsedRealtime();
                                    cd1Var4.invalidate();
                                    md1Var2.getEditText().setAlpha(0.0f);
                                    md1Var2.setSelectionWidth(hd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            md1 md1Var3 = hd1Var.f;
                            if (md1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    md1Var3.getEditText().setAlpha(1.0f);
                                    md1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                md1Var3.setSelectionWidth(pm.V1(hd1Var.i, md1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.e.setOnSwitchProgress(new yjf(this) {
                public final hd1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    mab mabVar;
                    char c;
                    String charSequence;
                    boolean z;
                    byte b = r2;
                    hd1 hd1Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            md1 md1Var2 = hd1Var.f;
                            if (md1Var2 != null && hd1Var.e != null && md1Var2.x(intValue) != null) {
                                hd1Var.e.b();
                                String charSequence2 = md1Var2.getText().toString();
                                hd1Var.i = md1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                hd1.g(md1Var2, fArr);
                                String str = null;
                                if (md1Var2.J0) {
                                    mabVar = md1Var2.w(intValue);
                                } else {
                                    mabVar = null;
                                }
                                if (mabVar != null) {
                                    md1Var2.H0 = mabVar;
                                    md1Var2.K0 = true;
                                    CharSequence charSequence3 = mabVar.c;
                                    String str2 = "";
                                    if (charSequence3 == null) {
                                        charSequence3 = "";
                                    }
                                    md1Var2.setText(charSequence3);
                                    md1Var2.K0 = false;
                                    md1Var2.getEditText().setSelection(md1Var2.getEditText().length());
                                    yjf yjfVar = md1Var2.P0;
                                    if (yjfVar != null) {
                                        ld1 ld1Var = md1Var2.R0;
                                        long j = mabVar.a;
                                        if (ld1Var != null) {
                                            j = Math.max(j, ((hd1) ((jt2) ld1Var).b).a.j0());
                                        }
                                        yjfVar.a(Long.valueOf(j));
                                    }
                                    cd1 cd1Var4 = hd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = md1Var2.x(-1);
                                    CharSequence x2 = md1Var2.x(1);
                                    cd1Var4.b();
                                    cd1Var4.N = f;
                                    cd1Var4.O = f2;
                                    cd1Var4.P = f3;
                                    bd1[] bd1VarArr = cd1Var4.a;
                                    if (intValue < 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    bd1 bd1Var = bd1VarArr[c];
                                    for (bd1 bd1Var2 : bd1VarArr) {
                                        ore oreVar = bd1Var2.h;
                                        bd1Var2.i = oreVar;
                                        if (oreVar != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        bd1Var2.k = z;
                                        bd1Var2.j = bd1Var2.e.c;
                                    }
                                    cd1Var4.V = bd1Var.g;
                                    if (charSequence2 != null) {
                                        str2 = charSequence2.toString();
                                    }
                                    cd1Var4.W = str2;
                                    bd1 bd1Var3 = bd1VarArr[0];
                                    if (x == null) {
                                        charSequence = null;
                                    } else {
                                        charSequence = x.toString();
                                    }
                                    bd1Var3.b(charSequence);
                                    bd1 bd1Var4 = bd1VarArr[1];
                                    if (x2 != null) {
                                        str = x2.toString();
                                    }
                                    bd1Var4.b(str);
                                    cd1Var4.U = bd1Var;
                                    cd1Var4.T = SystemClock.elapsedRealtime();
                                    cd1Var4.invalidate();
                                    md1Var2.getEditText().setAlpha(0.0f);
                                    md1Var2.setSelectionWidth(hd1Var.i);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            Float f4 = (Float) obj;
                            md1 md1Var3 = hd1Var.f;
                            if (md1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    md1Var3.getEditText().setAlpha(1.0f);
                                    md1Var3.setSelectionWidth(-1.0f);
                                    return;
                                }
                                md1Var3.setSelectionWidth(pm.V1(hd1Var.i, md1Var3.getMeasuredWidth(), f4.floatValue()));
                                return;
                            }
                            return;
                    }
                }
            });
            this.a.T().addView(this.e, g2i.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
