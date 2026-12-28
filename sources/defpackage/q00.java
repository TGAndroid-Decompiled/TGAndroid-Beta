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

    public q00(daa daaVar) {
        this.a = (byte) 14;
        this.c = daaVar;
        this.b = new i7a(this, (byte) 3);
    }

    public final void E() {
        boolean z;
        boolean z2;
        ?? tLObject = new TLObject();
        daa daaVar = (daa) this.c;
        String obj = daaVar.W1.getText().toString();
        tLObject.q = obj;
        caa caaVar = daaVar.a2;
        nub nubVar = caaVar.c;
        if (nubVar instanceof sub) {
            z = !TextUtils.equals(nubVar.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        caaVar.c = tLObject;
        if (z) {
            if (z2) {
                caaVar.r = false;
                if (caaVar.n >= 0) {
                    ConnectionsManager.getInstance(caaVar.a).cancelRequest(caaVar.n, true);
                    caaVar.n = -1;
                }
                caaVar.f = false;
                caaVar.d.clear();
                caaVar.h = false;
            } else {
                caaVar.r = true;
                caaVar.h = false;
            }
            caaVar.b();
        }
        o4f o4fVar = daaVar.c2;
        if (o4fVar != null) {
            o4fVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        float f;
        int argb;
        byte b = this.a;
        kg9 kg9Var = null;
        String str = null;
        kg9 kg9Var2 = null;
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
                    tg4.g(th, true);
                    return;
                }
            case 1:
                o82 o82Var = (o82) ((m82) obj).e;
                k82 k82Var = (k82) this.b;
                if (k82Var.getTag() == null) {
                    kg9 N = o82Var.O.N(o82Var.E0);
                    if (N != null && o82Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        nz3.l(editable, k82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        o82Var.R.setDirection(1);
                        o82Var.R.setDelegate(k82Var);
                        o82Var.R.setTranslationY(N.a.getY());
                        o82Var.R.e();
                    }
                    o82Var.h0 = editable;
                    if (N != null) {
                        o82Var.x0(o82Var.E0, N.a);
                    }
                    o82Var.i0();
                    return;
                }
                return;
            case 2:
                o82 o82Var2 = (o82) ((m82) obj).e;
                qje qjeVar = o82Var2.O;
                l82 l82Var = (l82) this.b;
                View I = qjeVar.I(l82Var);
                if (I != null) {
                    kg9Var = qjeVar.W(I);
                }
                if (kg9Var != null) {
                    View view = kg9Var.a;
                    int b2 = kg9Var.b();
                    int i = b2 - o82Var2.I0;
                    if (i >= 0 && i < o82Var2.c0.length) {
                        if (o82Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            nz3.l(editable, l82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - nm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                o82Var2.R.setDirection(0);
                                o82Var2.R.setTranslationY(y);
                            } else {
                                o82Var2.R.setDirection(1);
                                o82Var2.R.setTranslationY(view.getY());
                            }
                            o82Var2.R.setDelegate(l82Var);
                            o82Var2.R.e();
                        }
                        o82Var2.c0[i] = editable;
                        o82Var2.x0(b2, l82Var);
                        o82Var2.i0();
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
                mo2 mo2Var = (mo2) obj;
                po2 po2Var = mo2Var.f;
                if (!mo2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = trh.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = mo2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(po2Var.o1), b3, Color.green(po2Var.o1), Color.blue(po2Var.o1));
                        } else {
                            argb = Color.argb(Color.alpha(po2Var.o1), Color.red(po2Var.o1), Color.green(po2Var.o1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(po2Var.o1), Color.red(po2Var.o1), b3, Color.blue(po2Var.o1));
                    }
                    int i2 = po2.s1;
                    po2Var.A0(argb, 5);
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
                iq8 iq8Var = ((gq8) obj).d;
                dq8 dq8Var = (dq8) this.b;
                if (dq8Var.getTag() == null) {
                    kg9 N2 = iq8Var.c.N(iq8Var.m0);
                    if (N2 != null && iq8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        nz3.l(editable, dq8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        iq8Var.U.setDirection(1);
                        iq8Var.U.setDelegate(dq8Var);
                        iq8Var.U.setTranslationY(N2.a.getY());
                        iq8Var.U.e();
                    }
                    iq8Var.I = editable;
                    if (N2 != null) {
                        iq8Var.B0(iq8Var.m0, N2.a);
                    }
                    iq8Var.s0();
                    return;
                }
                return;
            case 8:
                iq8 iq8Var2 = ((gq8) obj).d;
                eq8 eq8Var = (eq8) this.b;
                if (eq8Var.getTag() == null) {
                    kg9 N3 = iq8Var2.c.N(iq8Var2.m0);
                    if (N3 != null && iq8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        nz3.l(editable, eq8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        iq8Var2.U.setDirection(1);
                        iq8Var2.U.setDelegate(eq8Var);
                        iq8Var2.U.setTranslationY(N3.a.getY());
                        iq8Var2.U.e();
                    }
                    iq8Var2.J = editable;
                    if (N3 != null) {
                        iq8Var2.B0(iq8Var2.n0, N3.a);
                    }
                    iq8Var2.s0();
                    return;
                }
                return;
            case 9:
                iq8 iq8Var3 = ((gq8) obj).d;
                qje qjeVar2 = iq8Var3.c;
                fq8 fq8Var = (fq8) this.b;
                View I2 = qjeVar2.I(fq8Var);
                if (I2 != null) {
                    kg9Var2 = qjeVar2.W(I2);
                }
                if (kg9Var2 != null) {
                    View view2 = kg9Var2.a;
                    int b5 = kg9Var2.b() - iq8Var3.r0;
                    if (b5 >= 0 && b5 < iq8Var3.w.length) {
                        if (iq8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            nz3.l(editable, fq8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - nm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                iq8Var3.U.setDirection(0);
                                iq8Var3.U.setTranslationY(y2);
                            } else {
                                iq8Var3.U.setDirection(1);
                                iq8Var3.U.setTranslationY(view2.getY());
                            }
                            iq8Var3.U.setDelegate(fq8Var);
                            iq8Var3.U.e();
                        }
                        iq8Var3.w[b5] = editable;
                        iq8Var3.B0(b5, fq8Var);
                        iq8Var3.s0();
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
                ((i64) obj).j3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((i64) obj).j3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((i64) obj).j3.O(true);
                return;
            case 14:
                int length = editable.length();
                i7a i7aVar = (i7a) this.b;
                if (length <= 0) {
                    nm.r(i7aVar);
                    E();
                    return;
                }
                nm.r(i7aVar);
                nm.i3(i7aVar, 300L);
                return;
            default:
                ((oeb) this.b).run();
                zgb zgbVar = (zgb) obj;
                px3 px3Var = zgbVar.S1;
                if (!zgbVar.W1) {
                    if (zgbVar.X1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        zgbVar.W1 = true;
                        px3Var.d.setText(substring);
                        ox3 ox3Var = px3Var.d;
                        ox3Var.setSelection(0, ox3Var.getText().length());
                        zgbVar.W1 = false;
                        zgbVar.X1 = false;
                        zgbVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    zgbVar.U0(str);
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
                editText.post(new oz5(this, editText, (AtomicReference) this.c, (byte) 27));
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
                zgb zgbVar = (zgb) this.c;
                if (!zgbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    zgbVar.X1 = z;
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

    public q00(mo2 mo2Var) {
        this.a = (byte) 4;
        this.c = mo2Var;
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
