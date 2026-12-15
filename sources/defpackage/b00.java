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
public final class b00 implements TextWatcher {
    public final byte a;
    public Object b;
    public final Object c;

    public b00(Object obj, Object obj2, byte b) {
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
        fh9 fh9Var = null;
        String str = null;
        fh9 fh9Var2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    if (Integer.parseInt(editable.toString()) >= ((e00) obj).c2.e()) {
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
                    cg4.g(th, true);
                    return;
                }
            case 1:
                v82 v82Var = (v82) ((t82) obj).e;
                r82 r82Var = (r82) this.b;
                if (r82Var.getTag() == null) {
                    fh9 M = v82Var.L.M(v82Var.B0);
                    if (M != null && v82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        ry3.l(editable, r82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        v82Var.O.setDirection(1);
                        v82Var.O.setDelegate(r82Var);
                        v82Var.O.setTranslationY(M.a.getY());
                        v82Var.O.e();
                    }
                    v82Var.e0 = editable;
                    if (M != null) {
                        v82Var.x0(v82Var.B0, M.a);
                    }
                    v82Var.i0();
                    return;
                }
                return;
            case 2:
                v82 v82Var2 = (v82) ((t82) obj).e;
                uyb uybVar = v82Var2.L;
                s82 s82Var = (s82) this.b;
                View H = uybVar.H(s82Var);
                if (H != null) {
                    fh9Var = uybVar.V(H);
                }
                if (fh9Var != null) {
                    View view = fh9Var.a;
                    int b2 = fh9Var.b();
                    int i = b2 - v82Var2.F0;
                    if (i >= 0 && i < v82Var2.W.length) {
                        if (v82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            ry3.l(editable, s82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - bm.M(166.0f)) + view.getMeasuredHeight();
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
                        v82Var2.x0(b2, s82Var);
                        v82Var2.i0();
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
                cp2 cp2Var = (cp2) obj;
                fp2 fp2Var = cp2Var.f;
                if (!cp2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = o4f.b(Integer.parseInt(editable.toString()), 0, 255);
                    byte b4 = cp2Var.d;
                    if (b4 != 1) {
                        if (b4 != 2) {
                            argb = Color.argb(Color.alpha(fp2Var.l1), b3, Color.green(fp2Var.l1), Color.blue(fp2Var.l1));
                        } else {
                            argb = Color.argb(Color.alpha(fp2Var.l1), Color.red(fp2Var.l1), Color.green(fp2Var.l1), b3);
                        }
                    } else {
                        argb = Color.argb(Color.alpha(fp2Var.l1), Color.red(fp2Var.l1), b3, Color.blue(fp2Var.l1));
                    }
                    int i2 = fp2.p1;
                    fp2Var.z0(argb, 5);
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
                        bm.W3(passcodeActivity.s, false, 0.1f, true, true);
                        return;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        bm.W3(passcodeActivity.s, true, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 7:
                rq8 rq8Var = ((pq8) obj).d;
                mq8 mq8Var = (mq8) this.b;
                if (mq8Var.getTag() == null) {
                    fh9 M2 = rq8Var.c.M(rq8Var.j0);
                    if (M2 != null && rq8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        ry3.l(editable, mq8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        rq8Var.R.setDirection(1);
                        rq8Var.R.setDelegate(mq8Var);
                        rq8Var.R.setTranslationY(M2.a.getY());
                        rq8Var.R.e();
                    }
                    rq8Var.F = editable;
                    if (M2 != null) {
                        rq8Var.u0(rq8Var.j0, M2.a);
                    }
                    rq8Var.l0();
                    return;
                }
                return;
            case 8:
                rq8 rq8Var2 = ((pq8) obj).d;
                nq8 nq8Var = (nq8) this.b;
                if (nq8Var.getTag() == null) {
                    fh9 M3 = rq8Var2.c.M(rq8Var2.j0);
                    if (M3 != null && rq8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        ry3.l(editable, nq8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        rq8Var2.R.setDirection(1);
                        rq8Var2.R.setDelegate(nq8Var);
                        rq8Var2.R.setTranslationY(M3.a.getY());
                        rq8Var2.R.e();
                    }
                    rq8Var2.G = editable;
                    if (M3 != null) {
                        rq8Var2.u0(rq8Var2.k0, M3.a);
                    }
                    rq8Var2.l0();
                    return;
                }
                return;
            case 9:
                rq8 rq8Var3 = ((pq8) obj).d;
                uyb uybVar2 = rq8Var3.c;
                oq8 oq8Var = (oq8) this.b;
                View H2 = uybVar2.H(oq8Var);
                if (H2 != null) {
                    fh9Var2 = uybVar2.V(H2);
                }
                if (fh9Var2 != null) {
                    View view2 = fh9Var2.a;
                    int b5 = fh9Var2.b() - rq8Var3.o0;
                    if (b5 >= 0 && b5 < rq8Var3.w.length) {
                        if (rq8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            ry3.l(editable, oq8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - bm.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                rq8Var3.R.setDirection(0);
                                rq8Var3.R.setTranslationY(y2);
                            } else {
                                rq8Var3.R.setDirection(1);
                                rq8Var3.R.setTranslationY(view2.getY());
                            }
                            rq8Var3.R.setDelegate(oq8Var);
                            rq8Var3.R.e();
                        }
                        rq8Var3.w[b5] = editable;
                        rq8Var3.u0(b5, oq8Var);
                        rq8Var3.l0();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    bm.r(runnableArr[0]);
                    bm.f3(runnableArr[0]);
                    return;
                }
                return;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((e64) obj).h3.O(true);
                return;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((e64) obj).h3.O(true);
                return;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((e64) obj).h3.O(true);
                return;
            default:
                ((teb) this.b).run();
                vib vibVar = (vib) obj;
                ax3 ax3Var = vibVar.P1;
                if (!vibVar.T1) {
                    if (vibVar.U1 && editable != null) {
                        String substring = editable.toString().substring(8);
                        vibVar.T1 = true;
                        ax3Var.d.setText(substring);
                        zw3 zw3Var = ax3Var.d;
                        zw3Var.setSelection(0, zw3Var.getText().length());
                        vibVar.T1 = false;
                        vibVar.U1 = false;
                        vibVar.T0(substring);
                        return;
                    }
                    if (editable != null) {
                        str = editable.toString();
                    }
                    vibVar.T0(str);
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
                editText.post(new sz5(this, editText, (AtomicReference) this.c, (byte) 24));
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
                vib vibVar = (vib) this.c;
                if (!vibVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    vibVar.U1 = z;
                    return;
                }
                return;
        }
    }

    public b00(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public b00(cp2 cp2Var) {
        this.a = (byte) 4;
        this.c = cp2Var;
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
