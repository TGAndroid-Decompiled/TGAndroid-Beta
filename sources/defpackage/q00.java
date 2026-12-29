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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PasscodeActivity;
public final class q00 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public q00(yba ybaVar) {
        this.a = (byte) 14;
        this.c = ybaVar;
        this.b = new l8a(this, (byte) 5);
    }

    public final void E() {
        boolean z;
        boolean z2;
        ?? tLObject = new TLObject();
        yba ybaVar = (yba) this.c;
        String obj = ybaVar.W1.getText().toString();
        tLObject.q = obj;
        xba xbaVar = ybaVar.a2;
        vwb vwbVar = xbaVar.c;
        if (vwbVar instanceof axb) {
            z = !TextUtils.equals(vwbVar.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        xbaVar.c = tLObject;
        if (z) {
            if (z2) {
                xbaVar.r = false;
                if (xbaVar.n >= 0) {
                    ConnectionsManager.getInstance(xbaVar.a).cancelRequest(xbaVar.n, true);
                    xbaVar.n = -1;
                }
                xbaVar.f = false;
                xbaVar.d.clear();
                xbaVar.h = false;
            } else {
                xbaVar.r = true;
                xbaVar.h = false;
            }
            xbaVar.b();
        }
        f8f f8fVar = ybaVar.c2;
        if (f8fVar != null) {
            f8fVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        float f;
        int argb;
        byte b = this.a;
        ci9 ci9Var = null;
        String str = null;
        ci9 ci9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((t00) obj).f2.e()) {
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
                    ug4.g(th, true);
                    return;
                }
            case 1:
                p82 p82Var = (p82) ((n82) obj).e;
                l82 l82Var = (l82) this.b;
                if (l82Var.getTag() == null) {
                    ci9 N = p82Var.O.N(p82Var.E0);
                    if (N != null && p82Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        oz3.l(editable, l82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        p82Var.R.setDirection(1);
                        p82Var.R.setDelegate(l82Var);
                        p82Var.R.setTranslationY(N.a.getY());
                        p82Var.R.e();
                    }
                    p82Var.h0 = editable;
                    if (N != null) {
                        p82Var.x0(p82Var.E0, N.a);
                    }
                    p82Var.i0();
                    return;
                }
                return;
            case 2:
                p82 p82Var2 = (p82) ((n82) obj).e;
                ome omeVar = p82Var2.O;
                m82 m82Var = (m82) this.b;
                View I = omeVar.I(m82Var);
                if (I != null) {
                    ci9Var = omeVar.W(I);
                }
                if (ci9Var != null) {
                    View view = ci9Var.a;
                    int b2 = ci9Var.b();
                    int i = b2 - p82Var2.I0;
                    if (i >= 0 && i < p82Var2.c0.length) {
                        if (p82Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            oz3.l(editable, m82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - nm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                p82Var2.R.setDirection(0);
                                p82Var2.R.setTranslationY(y);
                            } else {
                                p82Var2.R.setDirection(1);
                                p82Var2.R.setTranslationY(view.getY());
                            }
                            p82Var2.R.setDelegate(m82Var);
                            p82Var2.R.e();
                        }
                        p82Var2.c0[i] = editable;
                        p82Var2.x0(b2, m82Var);
                        p82Var2.i0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((lp0) obj).run();
                return;
            case 4:
                no2 no2Var = (no2) obj;
                qo2 qo2Var = no2Var.f;
                if (!no2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = mvh.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = no2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(qo2Var.o1), b3, Color.green(qo2Var.o1), Color.blue(qo2Var.o1));
                        } else {
                            argb = Color.argb(Color.alpha(qo2Var.o1), Color.red(qo2Var.o1), Color.green(qo2Var.o1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(qo2Var.o1), Color.red(qo2Var.o1), b3, Color.blue(qo2Var.o1));
                    }
                    int i2 = qo2.s1;
                    qo2Var.A0(argb, 5);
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
                        nm.Y3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        nm.Y3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                as8 as8Var = ((yr8) obj).d;
                vr8 vr8Var = (vr8) this.b;
                if (vr8Var.getTag() == null) {
                    ci9 N2 = as8Var.c.N(as8Var.m0);
                    if (N2 != null && as8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        oz3.l(editable, vr8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        as8Var.U.setDirection(1);
                        as8Var.U.setDelegate(vr8Var);
                        as8Var.U.setTranslationY(N2.a.getY());
                        as8Var.U.e();
                    }
                    as8Var.I = editable;
                    if (N2 != null) {
                        as8Var.B0(as8Var.m0, N2.a);
                    }
                    as8Var.s0();
                    return;
                }
                return;
            case 8:
                as8 as8Var2 = ((yr8) obj).d;
                wr8 wr8Var = (wr8) this.b;
                if (wr8Var.getTag() == null) {
                    ci9 N3 = as8Var2.c.N(as8Var2.m0);
                    if (N3 != null && as8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        oz3.l(editable, wr8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        as8Var2.U.setDirection(1);
                        as8Var2.U.setDelegate(wr8Var);
                        as8Var2.U.setTranslationY(N3.a.getY());
                        as8Var2.U.e();
                    }
                    as8Var2.J = editable;
                    if (N3 != null) {
                        as8Var2.B0(as8Var2.n0, N3.a);
                    }
                    as8Var2.s0();
                    return;
                }
                return;
            case 9:
                as8 as8Var3 = ((yr8) obj).d;
                ome omeVar2 = as8Var3.c;
                xr8 xr8Var = (xr8) this.b;
                View I2 = omeVar2.I(xr8Var);
                if (I2 != null) {
                    ci9Var2 = omeVar2.W(I2);
                }
                if (ci9Var2 != null) {
                    View view2 = ci9Var2.a;
                    int b5 = ci9Var2.b() - as8Var3.r0;
                    if (b5 >= 0 && b5 < as8Var3.w.length) {
                        if (as8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            oz3.l(editable, xr8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - nm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                as8Var3.U.setDirection(0);
                                as8Var3.U.setTranslationY(y2);
                            } else {
                                as8Var3.U.setDirection(1);
                                as8Var3.U.setTranslationY(view2.getY());
                            }
                            as8Var3.U.setDelegate(xr8Var);
                            as8Var3.U.e();
                        }
                        as8Var3.w[b5] = editable;
                        as8Var3.B0(b5, xr8Var);
                        as8Var3.s0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    nm.r(runnableArr[0]);
                    nm.h3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((j64) obj).j3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((j64) obj).j3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((j64) obj).j3.O(true);
                return;
            case 14:
                int length = editable.length();
                l8a l8aVar = (l8a) this.b;
                if (length <= 0) {
                    nm.r(l8aVar);
                    E();
                    return;
                }
                nm.r(l8aVar);
                nm.i3(l8aVar, 300L);
                return;
            default:
                ((ufb) this.b).run();
                uib uibVar = (uib) obj;
                qx3 qx3Var = uibVar.S1;
                if (!uibVar.W1) {
                    if (uibVar.X1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        uibVar.W1 = true;
                        qx3Var.d.setText(substring);
                        px3 px3Var = qx3Var.d;
                        px3Var.setSelection(0, px3Var.getText().length());
                        uibVar.W1 = false;
                        uibVar.X1 = false;
                        uibVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    uibVar.U0(str);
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
                editText.post(new hz5(this, editText, (AtomicReference) this.c, (byte) 28));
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
                return;
            default:
                uib uibVar = (uib) this.c;
                if (!uibVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    uibVar.X1 = z;
                    return;
                }
                return;
        }
    }

    public q00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public q00(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public q00(no2 no2Var) {
        this.a = (byte) 4;
        this.c = no2Var;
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
