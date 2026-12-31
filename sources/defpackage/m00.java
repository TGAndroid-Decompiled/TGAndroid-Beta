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
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.PasscodeActivity;
public final class m00 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public m00(y5a y5aVar) {
        this.a = (byte) 14;
        this.c = y5aVar;
        this.b = new d5a(this, (byte) 2);
    }

    public final void G() {
        boolean z;
        boolean z2;
        ?? tLObject = new TLObject();
        y5a y5aVar = (y5a) this.c;
        String obj = y5aVar.W1.getText().toString();
        tLObject.q = obj;
        x5a x5aVar = y5aVar.a2;
        cqb cqbVar = x5aVar.c;
        if (cqbVar instanceof hqb) {
            z = !TextUtils.equals(cqbVar.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        x5aVar.c = tLObject;
        if (z) {
            if (z2) {
                x5aVar.r = false;
                if (x5aVar.n >= 0) {
                    ConnectionsManager.getInstance(x5aVar.a).cancelRequest(x5aVar.n, true);
                    x5aVar.n = -1;
                }
                x5aVar.f = false;
                x5aVar.d.clear();
                x5aVar.h = false;
            } else {
                x5aVar.r = true;
                x5aVar.h = false;
            }
            x5aVar.b();
        }
        kgf kgfVar = y5aVar.c2;
        if (kgfVar != null) {
            kgfVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        float f;
        int argb;
        byte b = this.a;
        rc9 rc9Var = null;
        String str = null;
        rc9 rc9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((p00) obj).f2.e()) {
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
                    qe4.g(th, true);
                    return;
                }
            case 1:
                i72 i72Var = (i72) ((st) obj).e;
                f72 f72Var = (f72) this.b;
                if (f72Var.getTag() == null) {
                    rc9 N = i72Var.O.N(i72Var.E0);
                    if (N != null && i72Var.R != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        wx3.l(editable, f72Var.getEditField().getPaint().getFontMetricsInt(), false);
                        i72Var.R.setDirection(1);
                        i72Var.R.setDelegate(f72Var);
                        i72Var.R.setTranslationY(N.a.getY());
                        i72Var.R.e();
                    }
                    i72Var.h0 = editable;
                    if (N != null) {
                        i72Var.w0(i72Var.E0, N.a);
                    }
                    i72Var.h0();
                    return;
                }
                return;
            case 2:
                i72 i72Var2 = (i72) ((st) obj).e;
                pve pveVar = i72Var2.O;
                g72 g72Var = (g72) this.b;
                View I = pveVar.I(g72Var);
                if (I != null) {
                    rc9Var = pveVar.W(I);
                }
                if (rc9Var != null) {
                    View view = rc9Var.a;
                    int b2 = rc9Var.b();
                    int i = b2 - i72Var2.I0;
                    if (i >= 0 && i < i72Var2.c0.length) {
                        if (i72Var2.R != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            wx3.l(editable, g72Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - pm.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                i72Var2.R.setDirection(0);
                                i72Var2.R.setTranslationY(y);
                            } else {
                                i72Var2.R.setDirection(1);
                                i72Var2.R.setTranslationY(view.getY());
                            }
                            i72Var2.R.setDelegate(g72Var);
                            i72Var2.R.e();
                        }
                        i72Var2.c0[i] = editable;
                        i72Var2.w0(b2, g72Var);
                        i72Var2.h0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((ep0) obj).run();
                return;
            case 4:
                zm2 zm2Var = (zm2) obj;
                cn2 cn2Var = zm2Var.f;
                if (!zm2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = o3i.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = zm2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(cn2Var.o1), b3, Color.green(cn2Var.o1), Color.blue(cn2Var.o1));
                        } else {
                            argb = Color.argb(Color.alpha(cn2Var.o1), Color.red(cn2Var.o1), Color.green(cn2Var.o1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(cn2Var.o1), Color.red(cn2Var.o1), b3, Color.blue(cn2Var.o1));
                    }
                    int i2 = cn2.s1;
                    cn2Var.z0(argb, 5);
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
                        pm.Y3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        pm.Y3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                fn8 fn8Var = (fn8) ((st) obj).e;
                bn8 bn8Var = (bn8) this.b;
                if (bn8Var.getTag() == null) {
                    rc9 N2 = fn8Var.c.N(fn8Var.m0);
                    if (N2 != null && fn8Var.U != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        wx3.l(editable, bn8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        fn8Var.U.setDirection(1);
                        fn8Var.U.setDelegate(bn8Var);
                        fn8Var.U.setTranslationY(N2.a.getY());
                        fn8Var.U.e();
                    }
                    fn8Var.I = editable;
                    if (N2 != null) {
                        fn8Var.A0(fn8Var.m0, N2.a);
                    }
                    fn8Var.r0();
                    return;
                }
                return;
            case 8:
                fn8 fn8Var2 = (fn8) ((st) obj).e;
                cn8 cn8Var = (cn8) this.b;
                if (cn8Var.getTag() == null) {
                    rc9 N3 = fn8Var2.c.N(fn8Var2.m0);
                    if (N3 != null && fn8Var2.U != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        wx3.l(editable, cn8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        fn8Var2.U.setDirection(1);
                        fn8Var2.U.setDelegate(cn8Var);
                        fn8Var2.U.setTranslationY(N3.a.getY());
                        fn8Var2.U.e();
                    }
                    fn8Var2.J = editable;
                    if (N3 != null) {
                        fn8Var2.A0(fn8Var2.n0, N3.a);
                    }
                    fn8Var2.r0();
                    return;
                }
                return;
            case 9:
                fn8 fn8Var3 = (fn8) ((st) obj).e;
                pve pveVar2 = fn8Var3.c;
                dn8 dn8Var = (dn8) this.b;
                View I2 = pveVar2.I(dn8Var);
                if (I2 != null) {
                    rc9Var2 = pveVar2.W(I2);
                }
                if (rc9Var2 != null) {
                    View view2 = rc9Var2.a;
                    int b5 = rc9Var2.b() - fn8Var3.r0;
                    if (b5 >= 0 && b5 < fn8Var3.w.length) {
                        if (fn8Var3.U != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            wx3.l(editable, dn8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - pm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                fn8Var3.U.setDirection(0);
                                fn8Var3.U.setTranslationY(y2);
                            } else {
                                fn8Var3.U.setDirection(1);
                                fn8Var3.U.setTranslationY(view2.getY());
                            }
                            fn8Var3.U.setDelegate(dn8Var);
                            fn8Var3.U.e();
                        }
                        fn8Var3.w[b5] = editable;
                        fn8Var3.A0(b5, dn8Var);
                        fn8Var3.r0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    pm.r(runnableArr[0]);
                    pm.h3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).j3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).j3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((l44) obj).j3.O(true);
                return;
            case 14:
                int length = editable.length();
                d5a d5aVar = (d5a) this.b;
                if (length <= 0) {
                    pm.r(d5aVar);
                    G();
                    return;
                }
                pm.r(d5aVar);
                pm.i3(d5aVar, 300L);
                return;
            case 15:
                ((NumberTextView) this.b).a(50 - Character.codePointCount(editable, 0, editable.length()), true);
                ((yc) obj).setErrorText(null);
                return;
            default:
                ((q8b) this.b).run();
                qbb qbbVar = (qbb) obj;
                zv3 zv3Var = qbbVar.S1;
                if (!qbbVar.W1) {
                    if (qbbVar.X1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        qbbVar.W1 = true;
                        zv3Var.d.setText(substring);
                        yv3 yv3Var = zv3Var.d;
                        yv3Var.setSelection(0, yv3Var.getText().length());
                        qbbVar.W1 = false;
                        qbbVar.X1 = false;
                        qbbVar.U0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    qbbVar.U0(str);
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
                editText.post(new vv5(this, editText, (AtomicReference) this.c, (byte) 28));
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
                return;
            default:
                qbb qbbVar = (qbb) this.c;
                if (!qbbVar.W1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    qbbVar.X1 = z;
                    return;
                }
                return;
        }
    }

    public m00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public m00(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public m00(zm2 zm2Var) {
        this.a = (byte) 4;
        this.c = zm2Var;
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
