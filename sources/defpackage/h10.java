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
        vp9 vp9Var = null;
        String str = null;
        vp9 vp9Var2 = null;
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
                    tk4.g(th, true);
                    return;
                }
            case 1:
                va2 va2Var = (va2) ((ta2) obj).e;
                ra2 ra2Var = (ra2) this.b;
                if (ra2Var.getTag() == null) {
                    vp9 N = va2Var.O.N(va2Var.E0);
                    if (N != null && va2Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        u24.l(editable, ra2Var.getEditField().getPaint().getFontMetricsInt(), false);
                        va2Var.R.setDirection(1);
                        va2Var.R.setDelegate(ra2Var);
                        va2Var.R.setTranslationY(N.a.getY());
                        va2Var.R.e();
                    }
                    va2Var.h0 = editable;
                    if (N != null) {
                        va2Var.x0(va2Var.E0, N.a);
                    }
                    va2Var.h0();
                    return;
                }
                return;
            case 2:
                va2 va2Var2 = (va2) ((ta2) obj).e;
                b9c b9cVar = va2Var2.O;
                sa2 sa2Var = (sa2) this.b;
                View I = b9cVar.I(sa2Var);
                if (I != null) {
                    vp9Var = b9cVar.W(I);
                }
                if (vp9Var != null) {
                    View view = vp9Var.a;
                    int b2 = vp9Var.b();
                    int i = b2 - va2Var2.I0;
                    if (i >= 0 && i < va2Var2.c0.length) {
                        if (va2Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            u24.l(editable, sa2Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - cn.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                va2Var2.R.setDirection(0);
                                va2Var2.R.setTranslationY(y);
                            } else {
                                va2Var2.R.setDirection(1);
                                va2Var2.R.setTranslationY(view.getY());
                            }
                            va2Var2.R.setDelegate(sa2Var);
                            va2Var2.R.e();
                        }
                        va2Var2.c0[i] = editable;
                        va2Var2.x0(b2, sa2Var);
                        va2Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((mq0) obj).run();
                return;
            case 4:
                jr2 jr2Var = (jr2) obj;
                mr2 mr2Var = jr2Var.f;
                if (!jr2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = qhf.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = jr2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(mr2Var.o1), b3, Color.green(mr2Var.o1), Color.blue(mr2Var.o1));
                        } else {
                            argb = Color.argb(Color.alpha(mr2Var.o1), Color.red(mr2Var.o1), Color.green(mr2Var.o1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(mr2Var.o1), Color.red(mr2Var.o1), b3, Color.blue(mr2Var.o1));
                    }
                    int i2 = mr2.s1;
                    mr2Var.A0(argb, 5);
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
                xy8 xy8Var = ((vy8) obj).d;
                sy8 sy8Var = (sy8) this.b;
                if (sy8Var.getTag() == null) {
                    vp9 N2 = xy8Var.c.N(xy8Var.m0);
                    if (N2 != null && xy8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        u24.l(editable, sy8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        xy8Var.U.setDirection(1);
                        xy8Var.U.setDelegate(sy8Var);
                        xy8Var.U.setTranslationY(N2.a.getY());
                        xy8Var.U.e();
                    }
                    xy8Var.I = editable;
                    if (N2 != null) {
                        xy8Var.B0(xy8Var.m0, N2.a);
                    }
                    xy8Var.r0();
                    return;
                }
                return;
            case 8:
                xy8 xy8Var2 = ((vy8) obj).d;
                ty8 ty8Var = (ty8) this.b;
                if (ty8Var.getTag() == null) {
                    vp9 N3 = xy8Var2.c.N(xy8Var2.m0);
                    if (N3 != null && xy8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        u24.l(editable, ty8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        xy8Var2.U.setDirection(1);
                        xy8Var2.U.setDelegate(ty8Var);
                        xy8Var2.U.setTranslationY(N3.a.getY());
                        xy8Var2.U.e();
                    }
                    xy8Var2.J = editable;
                    if (N3 != null) {
                        xy8Var2.B0(xy8Var2.n0, N3.a);
                    }
                    xy8Var2.r0();
                    return;
                }
                return;
            case 9:
                xy8 xy8Var3 = ((vy8) obj).d;
                b9c b9cVar2 = xy8Var3.c;
                uy8 uy8Var = (uy8) this.b;
                View I2 = b9cVar2.I(uy8Var);
                if (I2 != null) {
                    vp9Var2 = b9cVar2.W(I2);
                }
                if (vp9Var2 != null) {
                    View view2 = vp9Var2.a;
                    int b5 = vp9Var2.b() - xy8Var3.r0;
                    if (b5 >= 0 && b5 < xy8Var3.w.length) {
                        if (xy8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            u24.l(editable, uy8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - cn.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                xy8Var3.U.setDirection(0);
                                xy8Var3.U.setTranslationY(y2);
                            } else {
                                xy8Var3.U.setDirection(1);
                                xy8Var3.U.setTranslationY(view2.getY());
                            }
                            xy8Var3.U.setDelegate(uy8Var);
                            xy8Var3.U.e();
                        }
                        xy8Var3.w[b5] = editable;
                        xy8Var3.B0(b5, uy8Var);
                        xy8Var3.r0();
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
                ((ea4) obj).j3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((ea4) obj).j3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((ea4) obj).j3.O(true);
                return;
            default:
                ((rpb) this.b).run();
                qsb qsbVar = (qsb) obj;
                v04 v04Var = qsbVar.S1;
                if (!qsbVar.W1) {
                    if (qsbVar.X1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        qsbVar.W1 = true;
                        v04Var.d.setText(substring);
                        u04 u04Var = v04Var.d;
                        u04Var.setSelection(0, u04Var.getText().length());
                        qsbVar.W1 = false;
                        qsbVar.X1 = false;
                        qsbVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    qsbVar.U0(str);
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
                editText.post(new k56(this, editText, (AtomicReference) this.c, (byte) 27));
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
                qsb qsbVar = (qsb) this.c;
                if (!qsbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    qsbVar.X1 = z;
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

    public h10(jr2 jr2Var) {
        this.a = (byte) 4;
        this.c = jr2Var;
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
