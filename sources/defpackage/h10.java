package defpackage;

import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.PasscodeActivity;
public final class h10 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public h10(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        float f;
        int argb;
        byte b = this.a;
        vo9 vo9Var = null;
        String str = null;
        vo9 vo9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((k10) obj).f2.e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ViewPropertyAnimator animate = viewArr[0].animate();
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    animate.alpha(f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            case 1:
                ta2 ta2Var = (ta2) ((ra2) obj).e;
                pa2 pa2Var = (pa2) this.b;
                if (pa2Var.getTag() == null) {
                    vo9 N = ta2Var.O.N(ta2Var.E0);
                    if (N != null && ta2Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        s24.l(editable, pa2Var.getEditField().getPaint().getFontMetricsInt(), false);
                        ta2Var.R.setDirection(1);
                        ta2Var.R.setDelegate(pa2Var);
                        ta2Var.R.setTranslationY(N.a.getY());
                        ta2Var.R.e();
                    }
                    ta2Var.h0 = editable;
                    if (N != null) {
                        ta2Var.x0(ta2Var.E0, N.a);
                    }
                    ta2Var.h0();
                    return;
                }
                return;
            case 2:
                ta2 ta2Var2 = (ta2) ((ra2) obj).e;
                t7c t7cVar = ta2Var2.O;
                qa2 qa2Var = (qa2) this.b;
                View I = t7cVar.I(qa2Var);
                if (I != null) {
                    vo9Var = t7cVar.W(I);
                }
                if (vo9Var != null) {
                    View view = vo9Var.a;
                    int b2 = vo9Var.b();
                    int i = b2 - ta2Var2.I0;
                    if (i >= 0 && i < ta2Var2.c0.length) {
                        if (ta2Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            s24.l(editable, qa2Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - cn.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                ta2Var2.R.setDirection(0);
                                ta2Var2.R.setTranslationY(y);
                            } else {
                                ta2Var2.R.setDirection(1);
                                ta2Var2.R.setTranslationY(view.getY());
                            }
                            ta2Var2.R.setDelegate(qa2Var);
                            ta2Var2.R.e();
                        }
                        ta2Var2.c0[i] = editable;
                        ta2Var2.x0(b2, qa2Var);
                        ta2Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((lq0) obj).run();
                return;
            case 4:
                hr2 hr2Var = (hr2) obj;
                kr2 kr2Var = hr2Var.f;
                if (!hr2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = igf.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = hr2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(kr2Var.o1), b3, Color.green(kr2Var.o1), Color.blue(kr2Var.o1));
                        } else {
                            argb = Color.argb(Color.alpha(kr2Var.o1), Color.red(kr2Var.o1), Color.green(kr2Var.o1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(kr2Var.o1), Color.red(kr2Var.o1), b3, Color.blue(kr2Var.o1));
                    }
                    int i2 = kr2.s1;
                    kr2Var.A0(argb, 5);
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.y == 1 && !passcodeActivity.I) {
                    if (TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 8) {
                        if (((AtomicBoolean) this.b).get()) {
                            passcodeActivity.s.callOnClick();
                        }
                        cn.X3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        cn.X3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                xx8 xx8Var = ((vx8) obj).d;
                sx8 sx8Var = (sx8) this.b;
                if (sx8Var.getTag() == null) {
                    vo9 N2 = xx8Var.c.N(xx8Var.m0);
                    if (N2 != null && xx8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        s24.l(editable, sx8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        xx8Var.U.setDirection(1);
                        xx8Var.U.setDelegate(sx8Var);
                        xx8Var.U.setTranslationY(N2.a.getY());
                        xx8Var.U.e();
                    }
                    xx8Var.I = editable;
                    if (N2 != null) {
                        xx8Var.B0(xx8Var.m0, N2.a);
                    }
                    xx8Var.r0();
                    return;
                }
                return;
            case 8:
                xx8 xx8Var2 = ((vx8) obj).d;
                tx8 tx8Var = (tx8) this.b;
                if (tx8Var.getTag() == null) {
                    vo9 N3 = xx8Var2.c.N(xx8Var2.m0);
                    if (N3 != null && xx8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        s24.l(editable, tx8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        xx8Var2.U.setDirection(1);
                        xx8Var2.U.setDelegate(tx8Var);
                        xx8Var2.U.setTranslationY(N3.a.getY());
                        xx8Var2.U.e();
                    }
                    xx8Var2.J = editable;
                    if (N3 != null) {
                        xx8Var2.B0(xx8Var2.n0, N3.a);
                    }
                    xx8Var2.r0();
                    return;
                }
                return;
            case 9:
                xx8 xx8Var3 = ((vx8) obj).d;
                t7c t7cVar2 = xx8Var3.c;
                ux8 ux8Var = (ux8) this.b;
                View I2 = t7cVar2.I(ux8Var);
                if (I2 != null) {
                    vo9Var2 = t7cVar2.W(I2);
                }
                if (vo9Var2 != null) {
                    View view2 = vo9Var2.a;
                    int b5 = vo9Var2.b() - xx8Var3.r0;
                    if (b5 >= 0 && b5 < xx8Var3.w.length) {
                        if (xx8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            s24.l(editable, ux8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - cn.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                xx8Var3.U.setDirection(0);
                                xx8Var3.U.setTranslationY(y2);
                            } else {
                                xx8Var3.U.setDirection(1);
                                xx8Var3.U.setTranslationY(view2.getY());
                            }
                            xx8Var3.U.setDelegate(ux8Var);
                            xx8Var3.U.e();
                        }
                        xx8Var3.w[b5] = editable;
                        xx8Var3.B0(b5, ux8Var);
                        xx8Var3.r0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    cn.r(runnableArr[0]);
                    cn.g3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((ca4) obj).j3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((ca4) obj).j3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((ca4) obj).j3.O(true);
                return;
            default:
                ((epb) this.b).run();
                srb srbVar = (srb) obj;
                t04 t04Var = srbVar.S1;
                if (!srbVar.W1) {
                    if (srbVar.X1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        srbVar.W1 = true;
                        t04Var.d.setText(substring);
                        s04 s04Var = t04Var.d;
                        s04Var.setSelection(0, s04Var.getText().length());
                        srbVar.W1 = false;
                        srbVar.X1 = false;
                        srbVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    srbVar.U0(str);
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            case 4:
                this.b = charSequence.toString();
                return;
            case 5:
                EditText editText = (EditText) this.b;
                editText.post(new h56(this, editText, (AtomicReference) this.c, (byte) 27));
                return;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            default:
                srb srbVar = (srb) this.c;
                if (!srbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    srbVar.X1 = z;
                    return;
                }
                return;
        }
    }

    public h10(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public h10(hr2 hr2Var) {
        this.a = (byte) 4;
        this.c = hr2Var;
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
