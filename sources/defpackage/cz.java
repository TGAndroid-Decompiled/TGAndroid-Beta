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
public final class cz implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public cz(Object obj, Object obj2, byte b) {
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
        vc9 vc9Var = null;
        String str = null;
        vc9 vc9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((fz) obj).c2.e()) {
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
                    zd4.g(th, true);
                    return;
                }
            case 1:
                b82 b82Var = (b82) ((c30) obj).e;
                y72 y72Var = (y72) this.b;
                if (y72Var.getTag() == null) {
                    vc9 L = b82Var.L.L(b82Var.B0);
                    if (L != null && b82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        yw3.l(editable, y72Var.getEditField().getPaint().getFontMetricsInt(), false);
                        b82Var.O.setDirection(1);
                        b82Var.O.setDelegate(y72Var);
                        b82Var.O.setTranslationY(L.a.getY());
                        b82Var.O.e();
                    }
                    b82Var.e0 = editable;
                    if (L != null) {
                        b82Var.w0(b82Var.B0, L.a);
                    }
                    b82Var.h0();
                    return;
                }
                return;
            case 2:
                b82 b82Var2 = (b82) ((c30) obj).e;
                ptb ptbVar = b82Var2.L;
                z72 z72Var = (z72) this.b;
                View G = ptbVar.G(z72Var);
                if (G != null) {
                    vc9Var = ptbVar.U(G);
                }
                if (vc9Var != null) {
                    View view = vc9Var.a;
                    int b2 = vc9Var.b();
                    int i = b2 - b82Var2.F0;
                    if (i >= 0 && i < b82Var2.W.length) {
                        if (b82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            yw3.l(editable, z72Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - gl.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                b82Var2.O.setDirection(0);
                                b82Var2.O.setTranslationY(y);
                            } else {
                                b82Var2.O.setDirection(1);
                                b82Var2.O.setTranslationY(view.getY());
                            }
                            b82Var2.O.setDelegate(z72Var);
                            b82Var2.O.e();
                        }
                        b82Var2.W[i] = editable;
                        b82Var2.w0(b2, z72Var);
                        b82Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((yn0) obj).run();
                return;
            case 4:
                tn2 tn2Var = (tn2) obj;
                vn2 vn2Var = tn2Var.f;
                if (!tn2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = xye.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = tn2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(vn2Var.l1), b3, Color.green(vn2Var.l1), Color.blue(vn2Var.l1));
                        } else {
                            argb = Color.argb(Color.alpha(vn2Var.l1), Color.red(vn2Var.l1), Color.green(vn2Var.l1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(vn2Var.l1), Color.red(vn2Var.l1), b3, Color.blue(vn2Var.l1));
                    }
                    int i2 = vn2.p1;
                    vn2Var.z0(argb, 5);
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
                        gl.U3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        gl.U3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                im8 im8Var = ((gm8) obj).d;
                dm8 dm8Var = (dm8) this.b;
                if (dm8Var.getTag() == null) {
                    vc9 L2 = im8Var.c.L(im8Var.j0);
                    if (L2 != null && im8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        yw3.l(editable, dm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        im8Var.R.setDirection(1);
                        im8Var.R.setDelegate(dm8Var);
                        im8Var.R.setTranslationY(L2.a.getY());
                        im8Var.R.e();
                    }
                    im8Var.F = editable;
                    if (L2 != null) {
                        im8Var.s0(im8Var.j0, L2.a);
                    }
                    im8Var.j0();
                    return;
                }
                return;
            case 8:
                im8 im8Var2 = ((gm8) obj).d;
                em8 em8Var = (em8) this.b;
                if (em8Var.getTag() == null) {
                    vc9 L3 = im8Var2.c.L(im8Var2.j0);
                    if (L3 != null && im8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        yw3.l(editable, em8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        im8Var2.R.setDirection(1);
                        im8Var2.R.setDelegate(em8Var);
                        im8Var2.R.setTranslationY(L3.a.getY());
                        im8Var2.R.e();
                    }
                    im8Var2.G = editable;
                    if (L3 != null) {
                        im8Var2.s0(im8Var2.k0, L3.a);
                    }
                    im8Var2.j0();
                    return;
                }
                return;
            case 9:
                im8 im8Var3 = ((gm8) obj).d;
                ptb ptbVar2 = im8Var3.c;
                fm8 fm8Var = (fm8) this.b;
                View G2 = ptbVar2.G(fm8Var);
                if (G2 != null) {
                    vc9Var2 = ptbVar2.U(G2);
                }
                if (vc9Var2 != null) {
                    View view2 = vc9Var2.a;
                    int b5 = vc9Var2.b() - im8Var3.o0;
                    if (b5 >= 0 && b5 < im8Var3.w.length) {
                        if (im8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            yw3.l(editable, fm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - gl.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                im8Var3.R.setDirection(0);
                                im8Var3.R.setTranslationY(y2);
                            } else {
                                im8Var3.R.setDirection(1);
                                im8Var3.R.setTranslationY(view2.getY());
                            }
                            im8Var3.R.setDelegate(fm8Var);
                            im8Var3.R.e();
                        }
                        im8Var3.w[b5] = editable;
                        im8Var3.s0(b5, fm8Var);
                        im8Var3.j0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    gl.r(runnableArr[0]);
                    gl.d3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).g3.O(true);
                return;
            default:
                ((v1b) this.b).run();
                odb odbVar = (odb) obj;
                hv3 hv3Var = odbVar.P1;
                if (!odbVar.T1) {
                    if (odbVar.U1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        odbVar.T1 = true;
                        hv3Var.d.setText(substring);
                        gv3 gv3Var = hv3Var.d;
                        gv3Var.setSelection(0, gv3Var.getText().length());
                        odbVar.T1 = false;
                        odbVar.U1 = false;
                        odbVar.T0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    odbVar.T0(str);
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
                editText.post(new uv5(this, editText, (AtomicReference) this.c, (byte) 22));
                return;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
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
            case 14:
            case 15:
            case 16:
            case 17:
                return;
            default:
                odb odbVar = (odb) this.c;
                if (!odbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    odbVar.U1 = z;
                    return;
                }
                return;
        }
    }

    public cz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public cz(tn2 tn2Var) {
        this.a = (byte) 4;
        this.c = tn2Var;
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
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
