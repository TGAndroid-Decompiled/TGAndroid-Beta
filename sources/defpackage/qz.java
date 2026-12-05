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
public final class qz implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public qz(Object obj, Object obj2, byte b) {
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
        ue9 ue9Var = null;
        String str = null;
        ue9 ue9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((tz) obj).c2.e()) {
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
                    ef4.g(th, true);
                    return;
                }
            case 1:
                o82 o82Var = (o82) ((q30) obj).e;
                l82 l82Var = (l82) this.b;
                if (l82Var.getTag() == null) {
                    ue9 L = o82Var.L.L(o82Var.B0);
                    if (L != null && o82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        ux3.l(editable, l82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        o82Var.O.setDirection(1);
                        o82Var.O.setDelegate(l82Var);
                        o82Var.O.setTranslationY(L.a.getY());
                        o82Var.O.e();
                    }
                    o82Var.e0 = editable;
                    if (L != null) {
                        o82Var.w0(o82Var.B0, L.a);
                    }
                    o82Var.h0();
                    return;
                }
                return;
            case 2:
                o82 o82Var2 = (o82) ((q30) obj).e;
                bwb bwbVar = o82Var2.L;
                m82 m82Var = (m82) this.b;
                View G = bwbVar.G(m82Var);
                if (G != null) {
                    ue9Var = bwbVar.U(G);
                }
                if (ue9Var != null) {
                    View view = ue9Var.a;
                    int b2 = ue9Var.b();
                    int i = b2 - o82Var2.F0;
                    if (i >= 0 && i < o82Var2.W.length) {
                        if (o82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            ux3.l(editable, m82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - pl.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                o82Var2.O.setDirection(0);
                                o82Var2.O.setTranslationY(y);
                            } else {
                                o82Var2.O.setDirection(1);
                                o82Var2.O.setTranslationY(view.getY());
                            }
                            o82Var2.O.setDelegate(m82Var);
                            o82Var2.O.e();
                        }
                        o82Var2.W[i] = editable;
                        o82Var2.w0(b2, m82Var);
                        o82Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((lo0) obj).run();
                return;
            case 4:
                ho2 ho2Var = (ho2) obj;
                ko2 ko2Var = ho2Var.f;
                if (!ho2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = p1f.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = ho2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(ko2Var.l1), b3, Color.green(ko2Var.l1), Color.blue(ko2Var.l1));
                        } else {
                            argb = Color.argb(Color.alpha(ko2Var.l1), Color.red(ko2Var.l1), Color.green(ko2Var.l1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(ko2Var.l1), Color.red(ko2Var.l1), b3, Color.blue(ko2Var.l1));
                    }
                    int i2 = ko2.p1;
                    ko2Var.z0(argb, 5);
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
                        pl.V3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        pl.V3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                jo8 jo8Var = ((ho8) obj).d;
                eo8 eo8Var = (eo8) this.b;
                if (eo8Var.getTag() == null) {
                    ue9 L2 = jo8Var.c.L(jo8Var.j0);
                    if (L2 != null && jo8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        ux3.l(editable, eo8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        jo8Var.R.setDirection(1);
                        jo8Var.R.setDelegate(eo8Var);
                        jo8Var.R.setTranslationY(L2.a.getY());
                        jo8Var.R.e();
                    }
                    jo8Var.F = editable;
                    if (L2 != null) {
                        jo8Var.t0(jo8Var.j0, L2.a);
                    }
                    jo8Var.k0();
                    return;
                }
                return;
            case 8:
                jo8 jo8Var2 = ((ho8) obj).d;
                fo8 fo8Var = (fo8) this.b;
                if (fo8Var.getTag() == null) {
                    ue9 L3 = jo8Var2.c.L(jo8Var2.j0);
                    if (L3 != null && jo8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        ux3.l(editable, fo8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        jo8Var2.R.setDirection(1);
                        jo8Var2.R.setDelegate(fo8Var);
                        jo8Var2.R.setTranslationY(L3.a.getY());
                        jo8Var2.R.e();
                    }
                    jo8Var2.G = editable;
                    if (L3 != null) {
                        jo8Var2.t0(jo8Var2.k0, L3.a);
                    }
                    jo8Var2.k0();
                    return;
                }
                return;
            case 9:
                jo8 jo8Var3 = ((ho8) obj).d;
                bwb bwbVar2 = jo8Var3.c;
                go8 go8Var = (go8) this.b;
                View G2 = bwbVar2.G(go8Var);
                if (G2 != null) {
                    ue9Var2 = bwbVar2.U(G2);
                }
                if (ue9Var2 != null) {
                    View view2 = ue9Var2.a;
                    int b5 = ue9Var2.b() - jo8Var3.o0;
                    if (b5 >= 0 && b5 < jo8Var3.w.length) {
                        if (jo8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            ux3.l(editable, go8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - pl.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                jo8Var3.R.setDirection(0);
                                jo8Var3.R.setTranslationY(y2);
                            } else {
                                jo8Var3.R.setDirection(1);
                                jo8Var3.R.setTranslationY(view2.getY());
                            }
                            jo8Var3.R.setDelegate(go8Var);
                            jo8Var3.R.e();
                        }
                        jo8Var3.w[b5] = editable;
                        jo8Var3.t0(b5, go8Var);
                        jo8Var3.k0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    pl.r(runnableArr[0]);
                    pl.e3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((h54) obj).g3.O(true);
                return;
            default:
                ((xdb) this.b).run();
                agb agbVar = (agb) obj;
                dw3 dw3Var = agbVar.P1;
                if (!agbVar.T1) {
                    if (agbVar.U1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        agbVar.T1 = true;
                        dw3Var.d.setText(substring);
                        cw3 cw3Var = dw3Var.d;
                        cw3Var.setSelection(0, cw3Var.getText().length());
                        agbVar.T1 = false;
                        agbVar.U1 = false;
                        agbVar.T0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    agbVar.T0(str);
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
                editText.post(new yw5(this, editText, (AtomicReference) this.c, (byte) 23));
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
                agb agbVar = (agb) this.c;
                if (!agbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    agbVar.U1 = z;
                    return;
                }
                return;
        }
    }

    public qz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qz(ho2 ho2Var) {
        this.a = (byte) 4;
        this.c = ho2Var;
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
