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
public final class pz implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public pz(Object obj, Object obj2, byte b) {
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
        od9 od9Var = null;
        String str = null;
        od9 od9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((sz) obj).c2.e()) {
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
                    ue4.g(th, true);
                    return;
                }
            case 1:
                o82 o82Var = (o82) ((p30) obj).e;
                l82 l82Var = (l82) this.b;
                if (l82Var.getTag() == null) {
                    od9 L = o82Var.L.L(o82Var.B0);
                    if (L != null && o82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        sx3.l(editable, l82Var.getEditField().getPaint().getFontMetricsInt(), false);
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
                o82 o82Var2 = (o82) ((p30) obj).e;
                mub mubVar = o82Var2.L;
                m82 m82Var = (m82) this.b;
                View G = mubVar.G(m82Var);
                if (G != null) {
                    od9Var = mubVar.U(G);
                }
                if (od9Var != null) {
                    View view = od9Var.a;
                    int b2 = od9Var.b();
                    int i = b2 - o82Var2.F0;
                    if (i >= 0 && i < o82Var2.W.length) {
                        if (o82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            sx3.l(editable, m82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - ol.M(166.0f)) + view.getMeasuredHeight();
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
                ((ko0) obj).run();
                return;
            case 4:
                ho2 ho2Var = (ho2) obj;
                jo2 jo2Var = ho2Var.f;
                if (!ho2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = yze.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = ho2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(jo2Var.l1), b3, Color.green(jo2Var.l1), Color.blue(jo2Var.l1));
                        } else {
                            argb = Color.argb(Color.alpha(jo2Var.l1), Color.red(jo2Var.l1), Color.green(jo2Var.l1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(jo2Var.l1), Color.red(jo2Var.l1), b3, Color.blue(jo2Var.l1));
                    }
                    int i2 = jo2.p1;
                    jo2Var.z0(argb, 5);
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
                        ol.U3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        ol.U3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                bn8 bn8Var = ((zm8) obj).d;
                wm8 wm8Var = (wm8) this.b;
                if (wm8Var.getTag() == null) {
                    od9 L2 = bn8Var.c.L(bn8Var.j0);
                    if (L2 != null && bn8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        sx3.l(editable, wm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        bn8Var.R.setDirection(1);
                        bn8Var.R.setDelegate(wm8Var);
                        bn8Var.R.setTranslationY(L2.a.getY());
                        bn8Var.R.e();
                    }
                    bn8Var.F = editable;
                    if (L2 != null) {
                        bn8Var.t0(bn8Var.j0, L2.a);
                    }
                    bn8Var.k0();
                    return;
                }
                return;
            case 8:
                bn8 bn8Var2 = ((zm8) obj).d;
                xm8 xm8Var = (xm8) this.b;
                if (xm8Var.getTag() == null) {
                    od9 L3 = bn8Var2.c.L(bn8Var2.j0);
                    if (L3 != null && bn8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        sx3.l(editable, xm8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        bn8Var2.R.setDirection(1);
                        bn8Var2.R.setDelegate(xm8Var);
                        bn8Var2.R.setTranslationY(L3.a.getY());
                        bn8Var2.R.e();
                    }
                    bn8Var2.G = editable;
                    if (L3 != null) {
                        bn8Var2.t0(bn8Var2.k0, L3.a);
                    }
                    bn8Var2.k0();
                    return;
                }
                return;
            case 9:
                bn8 bn8Var3 = ((zm8) obj).d;
                mub mubVar2 = bn8Var3.c;
                ym8 ym8Var = (ym8) this.b;
                View G2 = mubVar2.G(ym8Var);
                if (G2 != null) {
                    od9Var2 = mubVar2.U(G2);
                }
                if (od9Var2 != null) {
                    View view2 = od9Var2.a;
                    int b5 = od9Var2.b() - bn8Var3.o0;
                    if (b5 >= 0 && b5 < bn8Var3.w.length) {
                        if (bn8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            sx3.l(editable, ym8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - ol.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                bn8Var3.R.setDirection(0);
                                bn8Var3.R.setTranslationY(y2);
                            } else {
                                bn8Var3.R.setDirection(1);
                                bn8Var3.R.setTranslationY(view2.getY());
                            }
                            bn8Var3.R.setDelegate(ym8Var);
                            bn8Var3.R.e();
                        }
                        bn8Var3.w[b5] = editable;
                        bn8Var3.t0(b5, ym8Var);
                        bn8Var3.k0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    ol.r(runnableArr[0]);
                    ol.d3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((g54) obj).g3.O(true);
                return;
            default:
                ((heb) this.b).run();
                leb lebVar = (leb) obj;
                bw3 bw3Var = lebVar.P1;
                if (!lebVar.T1) {
                    if (lebVar.U1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        lebVar.T1 = true;
                        bw3Var.d.setText(substring);
                        aw3 aw3Var = bw3Var.d;
                        aw3Var.setSelection(0, aw3Var.getText().length());
                        lebVar.T1 = false;
                        lebVar.U1 = false;
                        lebVar.T0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    lebVar.T0(str);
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
                editText.post(new ow5(this, editText, (AtomicReference) this.c, (byte) 22));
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
                leb lebVar = (leb) this.c;
                if (!lebVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    lebVar.U1 = z;
                    return;
                }
                return;
        }
    }

    public pz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public pz(ho2 ho2Var) {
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
