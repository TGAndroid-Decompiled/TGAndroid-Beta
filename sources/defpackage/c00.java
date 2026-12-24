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
public final class c00 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public c00(Object obj, Object obj2, byte b) {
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
        cj9 cj9Var = null;
        String str = null;
        cj9 cj9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((f00) obj).c2.e()) {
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
                    zf4.g(th, true);
                    return;
                }
            case 1:
                q82 q82Var = (q82) ((o82) obj).e;
                m82 m82Var = (m82) this.b;
                if (m82Var.getTag() == null) {
                    cj9 N = q82Var.L.N(q82Var.B0);
                    if (N != null && q82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        sy3.l(editable, m82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        q82Var.O.setDirection(1);
                        q82Var.O.setDelegate(m82Var);
                        q82Var.O.setTranslationY(N.a.getY());
                        q82Var.O.e();
                    }
                    q82Var.e0 = editable;
                    if (N != null) {
                        q82Var.x0(q82Var.B0, N.a);
                    }
                    q82Var.h0();
                    return;
                }
                return;
            case 2:
                q82 q82Var2 = (q82) ((o82) obj).e;
                f1c f1cVar = q82Var2.L;
                n82 n82Var = (n82) this.b;
                View I = f1cVar.I(n82Var);
                if (I != null) {
                    cj9Var = f1cVar.W(I);
                }
                if (cj9Var != null) {
                    View view = cj9Var.a;
                    int b2 = cj9Var.b();
                    int i = b2 - q82Var2.F0;
                    if (i >= 0 && i < q82Var2.W.length) {
                        if (q82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            sy3.l(editable, n82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - bm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                q82Var2.O.setDirection(0);
                                q82Var2.O.setTranslationY(y);
                            } else {
                                q82Var2.O.setDirection(1);
                                q82Var2.O.setTranslationY(view.getY());
                            }
                            q82Var2.O.setDelegate(n82Var);
                            q82Var2.O.e();
                        }
                        q82Var2.W[i] = editable;
                        q82Var2.x0(b2, n82Var);
                        q82Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((uo0) obj).run();
                return;
            case 4:
                ap2 ap2Var = (ap2) obj;
                dp2 dp2Var = ap2Var.f;
                if (!ap2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = u7f.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = ap2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(dp2Var.l1), b3, Color.green(dp2Var.l1), Color.blue(dp2Var.l1));
                        } else {
                            argb = Color.argb(Color.alpha(dp2Var.l1), Color.red(dp2Var.l1), Color.green(dp2Var.l1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(dp2Var.l1), Color.red(dp2Var.l1), b3, Color.blue(dp2Var.l1));
                    }
                    int i2 = dp2.p1;
                    dp2Var.A0(argb, 5);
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
                        bm.X3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        bm.X3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                js8 js8Var = ((hs8) obj).d;
                es8 es8Var = (es8) this.b;
                if (es8Var.getTag() == null) {
                    cj9 N2 = js8Var.c.N(js8Var.j0);
                    if (N2 != null && js8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        sy3.l(editable, es8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        js8Var.R.setDirection(1);
                        js8Var.R.setDelegate(es8Var);
                        js8Var.R.setTranslationY(N2.a.getY());
                        js8Var.R.e();
                    }
                    js8Var.F = editable;
                    if (N2 != null) {
                        js8Var.u0(js8Var.j0, N2.a);
                    }
                    js8Var.k0();
                    return;
                }
                return;
            case 8:
                js8 js8Var2 = ((hs8) obj).d;
                fs8 fs8Var = (fs8) this.b;
                if (fs8Var.getTag() == null) {
                    cj9 N3 = js8Var2.c.N(js8Var2.j0);
                    if (N3 != null && js8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        sy3.l(editable, fs8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        js8Var2.R.setDirection(1);
                        js8Var2.R.setDelegate(fs8Var);
                        js8Var2.R.setTranslationY(N3.a.getY());
                        js8Var2.R.e();
                    }
                    js8Var2.G = editable;
                    if (N3 != null) {
                        js8Var2.u0(js8Var2.k0, N3.a);
                    }
                    js8Var2.k0();
                    return;
                }
                return;
            case 9:
                js8 js8Var3 = ((hs8) obj).d;
                f1c f1cVar2 = js8Var3.c;
                gs8 gs8Var = (gs8) this.b;
                View I2 = f1cVar2.I(gs8Var);
                if (I2 != null) {
                    cj9Var2 = f1cVar2.W(I2);
                }
                if (cj9Var2 != null) {
                    View view2 = cj9Var2.a;
                    int b5 = cj9Var2.b() - js8Var3.o0;
                    if (b5 >= 0 && b5 < js8Var3.w.length) {
                        if (js8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            sy3.l(editable, gs8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - bm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                js8Var3.R.setDirection(0);
                                js8Var3.R.setTranslationY(y2);
                            } else {
                                js8Var3.R.setDirection(1);
                                js8Var3.R.setTranslationY(view2.getY());
                            }
                            js8Var3.R.setDelegate(gs8Var);
                            js8Var3.R.e();
                        }
                        js8Var3.w[b5] = editable;
                        js8Var3.u0(b5, gs8Var);
                        js8Var3.k0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    bm.r(runnableArr[0]);
                    bm.g3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((c64) obj).g3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((c64) obj).g3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((c64) obj).g3.O(true);
                return;
            default:
                ((ijb) this.b).run();
                vkb vkbVar = (vkb) obj;
                bx3 bx3Var = vkbVar.P1;
                if (!vkbVar.T1) {
                    if (vkbVar.U1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        vkbVar.T1 = true;
                        bx3Var.d.setText(substring);
                        ax3 ax3Var = bx3Var.d;
                        ax3Var.setSelection(0, ax3Var.getText().length());
                        vkbVar.T1 = false;
                        vkbVar.U1 = false;
                        vkbVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    vkbVar.U0(str);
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
                editText.post(new sz5(this, editText, (AtomicReference) this.c, (byte) 26));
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
                vkb vkbVar = (vkb) this.c;
                if (!vkbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    vkbVar.U1 = z;
                    return;
                }
                return;
        }
    }

    public c00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public c00(ap2 ap2Var) {
        this.a = (byte) 4;
        this.c = ap2Var;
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
