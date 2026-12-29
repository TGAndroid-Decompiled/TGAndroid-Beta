package defpackage;

import android.content.ClipboardManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.tgnet.TLMethod;
public final class mn6 extends axa {
    public boolean H;
    public int I;
    public int J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public Bundle P;
    public boolean Q;
    public Timer R;
    public final Object S;
    public int T;
    public double U;
    public boolean V;
    public Bundle W;
    public final byte a;
    public y8d a0;
    public final w48 b;
    public final in6 b0;
    public final l7 c;
    public final in6 c0;
    public final lm6 d;
    public float d0;
    public final TextView e;
    public final kp6 e0;
    public final TextView f;
    public final lc9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final no6 w;
    public boolean x;
    public boolean y;

    public mn6(defpackage.kp6 r28, android.content.Context r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn6.<init>(kp6, android.content.Context, int):void");
    }

    public static String t(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        if (i <= 0 && length >= str.length()) {
            return str;
        }
        return str.substring(i, length);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        kp6 kp6Var = this.e0;
        kp6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            kp6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override
    public final void e() {
        this.V = false;
    }

    @Override
    public final void g() {
        nm.r(this.b0);
    }

    @Override
    public String getHeaderName() {
        return fj6.M0(2131747867, "NewPassword");
    }

    @Override
    public final void h(String str) {
        if (this.V) {
            return;
        }
        String obj = this.c.getText().toString();
        if (obj.length() == 0) {
            s(false);
        } else if (!o(obj)) {
            s(true);
        } else {
            this.V = true;
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = this.K;
            tLMethod.phone_code = obj;
            tLMethod.phone_code_hash = this.L;
            kp6 kp6Var = this.e0;
            kp6Var.R1(kp6Var.getConnectionsManager().sendRequest(tLMethod, new fn6(this, tLMethod, (byte) 0), 10), true);
            kp6Var.b2(true, true);
        }
    }

    @Override
    public final void i() {
        q(true);
    }

    @Override
    public final void j() {
        nm.i3(new in6(this, (byte) 3), kp6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        no6 no6Var = this.w;
        if (bundle == null) {
            if (this.W != null && this.a0 != null) {
                ane.X(no6Var, yle.C6, null);
                int i4 = this.I;
                if (i4 == 17) {
                    i3 = 2131745578;
                } else if (i4 == 16) {
                    i3 = 2131745576;
                } else if (i4 == 3) {
                    i3 = 2131745575;
                } else {
                    i3 = 2131745577;
                }
                no6Var.setText(nm.J2(fj6.M0(i3, null), true, nm.M(1.0f), nm.M(1.0f)));
                return;
            }
            return;
        }
        l7 l7Var = this.c;
        l7Var.setText("");
        this.P = bundle;
        this.O = null;
        this.I = bundle.getInt("nextType");
        this.J = bundle.getInt("prevType", 0);
        this.M = bundle.getString("ephone");
        if (this.P.containsKey("beginning")) {
            this.O = this.P.getString("beginning");
        }
        this.K = bundle.getString("phoneFormated");
        this.L = bundle.getString("phoneHash");
        this.N = this.P.getString("phone");
        this.T = bundle.getInt("timeout");
        int i5 = this.J;
        lm6 lm6Var = this.d;
        if (i5 == 17) {
            lm6Var.setVisibility(0);
            lm6Var.setText(nm.J2(fj6.M0(2131753708, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i5 == 16) {
            lm6Var.setVisibility(0);
            lm6Var.setText(nm.J2(fj6.M0(2131753707, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i5 != 1 && i5 != 2 && i5 != 4 && i5 != 3 && i5 != 15) {
            lm6Var.setVisibility(8);
        } else {
            lm6Var.setVisibility(0);
            lm6Var.setText(nm.J2(fj6.M0(2131753709, null), true, nm.M(-1.0f), nm.M(1.0f)));
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        kp6 kp6Var = this.e0;
        kp6Var.x0 = false;
        no6Var.invalidate();
        if (this.a == 16) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str = "+" + kh8.g().f(kh8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            if (!z2) {
                i2 = 2131745480;
            } else {
                i2 = 2131745488;
            }
            y69.q(null, null, i2, new Object[]{str}, textView);
        } else {
            if (!z2) {
                i = 2131745484;
            } else {
                i = 2131745492;
            }
            y69.q(null, null, i, new Object[]{str, str2}, textView);
        }
        kp6Var.d2(l7Var);
        l7Var.requestFocus();
        lc9 lc9Var = this.h;
        if (lc9Var.getAnimatedDrawable() != null) {
            lc9Var.getAnimatedDrawable().J(0, false, false);
        }
        nm.i3(new yy5(lc9Var, (byte) 22), 500L);
        q(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i6 = yle.s6;
        ane.X(no6Var, i6, null);
        int i7 = this.I;
        if (i7 != 2 && i7 != 4 && i7 != 3) {
            no6Var.setVisibility(8);
        } else if (this.R != null) {
        } else {
            ane.X(no6Var, i6, null);
            no6Var.setTag(2131296388, Integer.valueOf(i6));
            Timer timer = new Timer();
            this.R = timer;
            timer.schedule(new s04(this, (byte) 1), 0L, 1000L);
        }
    }

    public final void n(boolean z) {
        float f;
        this.y = z;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.b.a(f);
        float f3 = (f * 0.1f) + 0.9f;
        float f4 = -5.0f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f).translationY((1.0f - f) * nm.M(-5.0f));
        i63 i63Var = i63.h;
        nu8.u(translationY, i63Var, 290L);
        if (this.x && !this.y) {
            f2 = 1.0f;
        }
        float f5 = (0.1f * f2) + 0.9f;
        ViewPropertyAnimator alpha = this.f.animate().scaleX(f5).scaleY(f5).alpha(f2);
        float f6 = 1.0f - f2;
        if (this.y) {
            f4 = 5.0f;
        }
        alpha.translationY(f6 * nm.M(f4)).setInterpolator(i63Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.O != null) {
            String lowerCase = t(str).toLowerCase();
            String lowerCase2 = this.O.toLowerCase();
            int min = Math.min(lowerCase.length(), lowerCase2.length());
            if (min <= 0) {
                return true;
            }
            return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
        }
        return true;
    }

    public final void q(boolean z) {
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        in6 in6Var = this.b0;
        nm.r(in6Var);
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (TextUtils.isEmpty(this.c.getText()) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.x != z2) {
            this.x = z2;
            float f7 = -5.0f;
            TextView textView = this.s;
            float f8 = 0.9f;
            float f9 = 0.7f;
            TextView textView2 = this.f;
            float f10 = 0.0f;
            float f11 = 1.0f;
            if (z) {
                ViewPropertyAnimator animate = textView.animate();
                if (z2) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f4);
                if (z2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.7f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f5);
                if (z2) {
                    f9 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f9);
                i63 i63Var = i63.h;
                scaleY.setInterpolator(i63Var).setDuration(300L).start();
                ViewPropertyAnimator animate2 = textView2.animate();
                if (this.x && !this.y) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.9f;
                }
                ViewPropertyAnimator scaleX2 = animate2.scaleX(f6);
                if (this.x && !this.y) {
                    f8 = 1.0f;
                }
                ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f8);
                if (!this.x || this.y) {
                    f11 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = scaleY2.alpha(f11);
                if (!this.x || this.y) {
                    if (this.y) {
                        f7 = 5.0f;
                    }
                    f10 = nm.M(f7);
                }
                alpha2.translationY(f10).setInterpolator(i63Var).setDuration(300L).start();
            } else {
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                textView.setAlpha(f);
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.7f;
                }
                textView.setScaleX(f2);
                if (z2) {
                    f9 = 1.0f;
                }
                textView.setScaleY(f9);
                if (this.x && !this.y) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.9f;
                }
                textView2.setScaleX(f3);
                if (this.x && !this.y) {
                    f8 = 1.0f;
                }
                textView2.setScaleY(f8);
                if (!this.x || this.y) {
                    f11 = 0.0f;
                }
                textView2.setAlpha(f11);
                if (!this.x || this.y) {
                    if (this.y) {
                        f7 = 5.0f;
                    }
                    f10 = nm.M(f7);
                }
                textView2.setTranslationY(f10);
            }
        }
        nm.i3(in6Var, 5000L);
    }

    public final void r() {
        no6 no6Var = this.w;
        int i = yle.s6;
        ane.X(no6Var, i, null);
        this.w.setTag(2131296388, Integer.valueOf(i));
        try {
            synchronized (this.S) {
                Timer timer = this.R;
                if (timer != null) {
                    timer.cancel();
                    this.R = null;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        int i;
        int i2;
        l7 l7Var = this.c;
        if (this.e0.getParentActivity() == null) {
            return;
        }
        try {
            l7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.a == 16) {
            z2 = false;
        } else {
            z2 = true;
        }
        TextView textView = this.e;
        if (z) {
            if (!z2) {
                i2 = 2131745485;
            } else {
                i2 = 2131745493;
            }
            textView.setText(fj6.M0(i2, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            if (!z2) {
                i = 2131745483;
            } else {
                i = 2131745491;
            }
            textView.setText(fj6.M0(i, null));
        }
        if (!this.y && !this.H) {
            nm.F3(this.d0, l7Var, null);
            nm.F3(this.d0, textView, null);
        }
        in6 in6Var = this.c0;
        nm.r(in6Var);
        n(true);
        nm.i3(in6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        kp6 kp6Var = this.e0;
        this.n.setTextColor(kp6Var.getThemedColor(i));
        this.r.setTextColor(kp6Var.getThemedColor(yle.x6));
        int themedColor = kp6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(kp6Var.getThemedColor(yle.f6));
        l7Var.setHintTextColor(kp6Var.getThemedColor(yle.B6));
        this.b.f();
    }
}
