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
public final class f10 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public f10(Object obj, Object obj2, byte b) {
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
        pp9 pp9Var = null;
        String str = null;
        pp9 pp9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((i10) obj).f2.e()) {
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
                    mk4.g(th, true);
                    return;
                }
            case 1:
                oa2 oa2Var = (oa2) ((ma2) obj).e;
                ka2 ka2Var = (ka2) this.b;
                if (ka2Var.getTag() == null) {
                    pp9 N = oa2Var.O.N(oa2Var.E0);
                    if (N != null && oa2Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        p24.l(editable, ka2Var.getEditField().getPaint().getFontMetricsInt(), false);
                        oa2Var.R.setDirection(1);
                        oa2Var.R.setDelegate(ka2Var);
                        oa2Var.R.setTranslationY(N.a.getY());
                        oa2Var.R.e();
                    }
                    oa2Var.h0 = editable;
                    if (N != null) {
                        oa2Var.x0(oa2Var.E0, N.a);
                    }
                    oa2Var.i0();
                    return;
                }
                return;
            case 2:
                oa2 oa2Var2 = (oa2) ((ma2) obj).e;
                esd esdVar = oa2Var2.O;
                la2 la2Var = (la2) this.b;
                View I = esdVar.I(la2Var);
                if (I != null) {
                    pp9Var = esdVar.W(I);
                }
                if (pp9Var != null) {
                    View view = pp9Var.a;
                    int b2 = pp9Var.b();
                    int i = b2 - oa2Var2.I0;
                    if (i >= 0 && i < oa2Var2.c0.length) {
                        if (oa2Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            p24.l(editable, la2Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - an.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                oa2Var2.R.setDirection(0);
                                oa2Var2.R.setTranslationY(y);
                            } else {
                                oa2Var2.R.setDirection(1);
                                oa2Var2.R.setTranslationY(view.getY());
                            }
                            oa2Var2.R.setDelegate(la2Var);
                            oa2Var2.R.e();
                        }
                        oa2Var2.c0[i] = editable;
                        oa2Var2.x0(b2, la2Var);
                        oa2Var2.i0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((iq0) obj).run();
                return;
            case 4:
                br2 br2Var = (br2) obj;
                er2 er2Var = br2Var.f;
                if (!br2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = x0h.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = br2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(er2Var.o1), b3, Color.green(er2Var.o1), Color.blue(er2Var.o1));
                        } else {
                            argb = Color.argb(Color.alpha(er2Var.o1), Color.red(er2Var.o1), Color.green(er2Var.o1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(er2Var.o1), Color.red(er2Var.o1), b3, Color.blue(er2Var.o1));
                    }
                    int i2 = er2.s1;
                    er2Var.A0(argb, 5);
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
                        an.Y3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        an.Y3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                sy8 sy8Var = ((qy8) obj).d;
                ny8 ny8Var = (ny8) this.b;
                if (ny8Var.getTag() == null) {
                    pp9 N2 = sy8Var.c.N(sy8Var.m0);
                    if (N2 != null && sy8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        p24.l(editable, ny8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        sy8Var.U.setDirection(1);
                        sy8Var.U.setDelegate(ny8Var);
                        sy8Var.U.setTranslationY(N2.a.getY());
                        sy8Var.U.e();
                    }
                    sy8Var.I = editable;
                    if (N2 != null) {
                        sy8Var.B0(sy8Var.m0, N2.a);
                    }
                    sy8Var.s0();
                    return;
                }
                return;
            case 8:
                sy8 sy8Var2 = ((qy8) obj).d;
                oy8 oy8Var = (oy8) this.b;
                if (oy8Var.getTag() == null) {
                    pp9 N3 = sy8Var2.c.N(sy8Var2.m0);
                    if (N3 != null && sy8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        p24.l(editable, oy8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        sy8Var2.U.setDirection(1);
                        sy8Var2.U.setDelegate(oy8Var);
                        sy8Var2.U.setTranslationY(N3.a.getY());
                        sy8Var2.U.e();
                    }
                    sy8Var2.J = editable;
                    if (N3 != null) {
                        sy8Var2.B0(sy8Var2.n0, N3.a);
                    }
                    sy8Var2.s0();
                    return;
                }
                return;
            case 9:
                sy8 sy8Var3 = ((qy8) obj).d;
                esd esdVar2 = sy8Var3.c;
                py8 py8Var = (py8) this.b;
                View I2 = esdVar2.I(py8Var);
                if (I2 != null) {
                    pp9Var2 = esdVar2.W(I2);
                }
                if (pp9Var2 != null) {
                    View view2 = pp9Var2.a;
                    int b5 = pp9Var2.b() - sy8Var3.r0;
                    if (b5 >= 0 && b5 < sy8Var3.w.length) {
                        if (sy8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            p24.l(editable, py8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - an.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                sy8Var3.U.setDirection(0);
                                sy8Var3.U.setTranslationY(y2);
                            } else {
                                sy8Var3.U.setDirection(1);
                                sy8Var3.U.setTranslationY(view2.getY());
                            }
                            sy8Var3.U.setDelegate(py8Var);
                            sy8Var3.U.e();
                        }
                        sy8Var3.w[b5] = editable;
                        sy8Var3.B0(b5, py8Var);
                        sy8Var3.s0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    an.r(runnableArr[0]);
                    an.h3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((y94) obj).j3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((y94) obj).j3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((y94) obj).j3.O(true);
                return;
            default:
                ((lpb) this.b).run();
                ksb ksbVar = (ksb) obj;
                q04 q04Var = ksbVar.S1;
                if (!ksbVar.W1) {
                    if (ksbVar.X1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        ksbVar.W1 = true;
                        q04Var.d.setText(substring);
                        p04 p04Var = q04Var.d;
                        p04Var.setSelection(0, p04Var.getText().length());
                        ksbVar.W1 = false;
                        ksbVar.X1 = false;
                        ksbVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    ksbVar.U0(str);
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
                editText.post(new c56(this, editText, (AtomicReference) this.c, (byte) 27));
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
                ksb ksbVar = (ksb) this.c;
                if (!ksbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    ksbVar.X1 = z;
                    return;
                }
                return;
        }
    }

    public f10(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public f10(br2 br2Var) {
        this.a = (byte) 4;
        this.c = br2Var;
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
