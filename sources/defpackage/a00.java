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
public final class a00 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public a00(Object obj, Object obj2, byte b) {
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
        zf9 zf9Var = null;
        String str = null;
        zf9 zf9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((d00) obj).c2.e()) {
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
                    lf4.g(th, true);
                    return;
                }
            case 1:
                v82 v82Var = (v82) ((t82) obj).e;
                r82 r82Var = (r82) this.b;
                if (r82Var.getTag() == null) {
                    zf9 L = v82Var.L.L(v82Var.B0);
                    if (L != null && v82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        ay3.l(editable, r82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        v82Var.O.setDirection(1);
                        v82Var.O.setDelegate(r82Var);
                        v82Var.O.setTranslationY(L.a.getY());
                        v82Var.O.e();
                    }
                    v82Var.e0 = editable;
                    if (L != null) {
                        v82Var.w0(v82Var.B0, L.a);
                    }
                    v82Var.h0();
                    return;
                }
                return;
            case 2:
                v82 v82Var2 = (v82) ((t82) obj).e;
                zwb zwbVar = v82Var2.L;
                s82 s82Var = (s82) this.b;
                View G = zwbVar.G(s82Var);
                if (G != null) {
                    zf9Var = zwbVar.U(G);
                }
                if (zf9Var != null) {
                    View view = zf9Var.a;
                    int b2 = zf9Var.b();
                    int i = b2 - v82Var2.F0;
                    if (i >= 0 && i < v82Var2.W.length) {
                        if (v82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            ay3.l(editable, s82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - am.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                v82Var2.O.setDirection(0);
                                v82Var2.O.setTranslationY(y);
                            } else {
                                v82Var2.O.setDirection(1);
                                v82Var2.O.setTranslationY(view.getY());
                            }
                            v82Var2.O.setDelegate(s82Var);
                            v82Var2.O.e();
                        }
                        v82Var2.W[i] = editable;
                        v82Var2.w0(b2, s82Var);
                        v82Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((wo0) obj).run();
                return;
            case 4:
                qo2 qo2Var = (qo2) obj;
                to2 to2Var = qo2Var.f;
                if (!qo2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = i2f.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = qo2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(to2Var.l1), b3, Color.green(to2Var.l1), Color.blue(to2Var.l1));
                        } else {
                            argb = Color.argb(Color.alpha(to2Var.l1), Color.red(to2Var.l1), Color.green(to2Var.l1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(to2Var.l1), Color.red(to2Var.l1), b3, Color.blue(to2Var.l1));
                    }
                    int i2 = to2.p1;
                    to2Var.z0(argb, 5);
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.y == 1 && !passcodeActivity.F) {
                    if (TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 8) {
                        if (((AtomicBoolean) this.b).get()) {
                            passcodeActivity.s.callOnClick();
                        }
                        am.W3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        am.W3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                np8 np8Var = ((lp8) obj).d;
                ip8 ip8Var = (ip8) this.b;
                if (ip8Var.getTag() == null) {
                    zf9 L2 = np8Var.c.L(np8Var.j0);
                    if (L2 != null && np8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        ay3.l(editable, ip8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        np8Var.R.setDirection(1);
                        np8Var.R.setDelegate(ip8Var);
                        np8Var.R.setTranslationY(L2.a.getY());
                        np8Var.R.e();
                    }
                    np8Var.F = editable;
                    if (L2 != null) {
                        np8Var.u0(np8Var.j0, L2.a);
                    }
                    np8Var.l0();
                    return;
                }
                return;
            case 8:
                np8 np8Var2 = ((lp8) obj).d;
                jp8 jp8Var = (jp8) this.b;
                if (jp8Var.getTag() == null) {
                    zf9 L3 = np8Var2.c.L(np8Var2.j0);
                    if (L3 != null && np8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        ay3.l(editable, jp8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        np8Var2.R.setDirection(1);
                        np8Var2.R.setDelegate(jp8Var);
                        np8Var2.R.setTranslationY(L3.a.getY());
                        np8Var2.R.e();
                    }
                    np8Var2.G = editable;
                    if (L3 != null) {
                        np8Var2.u0(np8Var2.k0, L3.a);
                    }
                    np8Var2.l0();
                    return;
                }
                return;
            case 9:
                np8 np8Var3 = ((lp8) obj).d;
                zwb zwbVar2 = np8Var3.c;
                kp8 kp8Var = (kp8) this.b;
                View G2 = zwbVar2.G(kp8Var);
                if (G2 != null) {
                    zf9Var2 = zwbVar2.U(G2);
                }
                if (zf9Var2 != null) {
                    View view2 = zf9Var2.a;
                    int b5 = zf9Var2.b() - np8Var3.o0;
                    if (b5 >= 0 && b5 < np8Var3.w.length) {
                        if (np8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            ay3.l(editable, kp8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - am.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                np8Var3.R.setDirection(0);
                                np8Var3.R.setTranslationY(y2);
                            } else {
                                np8Var3.R.setDirection(1);
                                np8Var3.R.setTranslationY(view2.getY());
                            }
                            np8Var3.R.setDelegate(kp8Var);
                            np8Var3.R.e();
                        }
                        np8Var3.w[b5] = editable;
                        np8Var3.u0(b5, kp8Var);
                        np8Var3.l0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    am.r(runnableArr[0]);
                    am.f3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((n54) obj).h3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((n54) obj).h3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((n54) obj).h3.O(true);
                return;
            default:
                ((sdb) this.b).run();
                zgb zgbVar = (zgb) obj;
                jw3 jw3Var = zgbVar.P1;
                if (!zgbVar.T1) {
                    if (zgbVar.U1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        zgbVar.T1 = true;
                        jw3Var.d.setText(substring);
                        iw3 iw3Var = jw3Var.d;
                        iw3Var.setSelection(0, iw3Var.getText().length());
                        zgbVar.T1 = false;
                        zgbVar.U1 = false;
                        zgbVar.T0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    zgbVar.T0(str);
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
                editText.post(new ty5(this, editText, (AtomicReference) this.c, (byte) 24));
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
                zgb zgbVar = (zgb) this.c;
                if (!zgbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    zgbVar.U1 = z;
                    return;
                }
                return;
        }
    }

    public a00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public a00(qo2 qo2Var) {
        this.a = (byte) 4;
        this.c = qo2Var;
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
