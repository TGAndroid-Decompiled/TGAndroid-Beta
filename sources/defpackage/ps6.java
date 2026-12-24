package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Locale;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;
public final class ps6 extends o6b {
    public Bundle H;
    public boolean I;
    public GoogleSignInAccount J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public int S;
    public final boolean T;
    public final ns6 U;
    public boolean V;
    public final is6 W;
    public final ms6 a;
    public final is6 a0;
    public final TextView b;
    public final is6 b0;
    public final e9b c;
    public boolean c0;
    public final TextView d;
    public final ev6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final fv6 w;
    public final yj9 x;
    public boolean y;

    public ps6(defpackage.ev6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps6.<init>(ev6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.L != 0) {
            cn.r(this.b0);
        }
    }

    @Override
    public String getHeaderName() {
        return xo6.M0(2131743065, null);
    }

    @Override
    public final void h(String str) {
        TLMethod_auth_signIn tLMethod_auth_signIn;
        int i;
        if (!this.I) {
            cn.r(this.a0);
            ms6 ms6Var = this.a;
            ms6Var.e = true;
            ep2[] ep2VarArr = ms6Var.f;
            if (ep2VarArr != null) {
                for (ep2 ep2Var : ep2VarArr) {
                    ep2Var.C(0.0f);
                }
            }
            String code = ms6Var.getCode();
            int length = code.length();
            ev6 ev6Var = this.d0;
            if (length == 0 && this.J == null) {
                if (ev6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    ms6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (ep2 ep2Var2 : ms6Var.f) {
                    ep2Var2.B(1.0f);
                }
                ms6Var.f[0].requestFocus();
                cn.E3(10.0f, ms6Var, new is6(this, (byte) 1));
                return;
            }
            this.I = true;
            ev6Var.R1(0, true);
            if (ev6Var.J == 3) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = code;
                tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
                tLMethod_auth_signIn = tLMethod_account_verifyEmail;
            } else if (this.R) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail2 = new TLMethod_account_verifyEmail();
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.P;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.Q;
                tLMethod_account_verifyEmail2.purpose = tL_emailVerifyPurposeLoginSetup;
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode2.code = code;
                tLMethod_account_verifyEmail2.verification = tL_emailVerificationCode2;
                tLMethod_auth_signIn = tLMethod_account_verifyEmail2;
            } else {
                TLMethod_auth_signIn tLMethod_auth_signIn2 = new TLMethod_auth_signIn();
                tLMethod_auth_signIn2.phone_number = this.P;
                tLMethod_auth_signIn2.phone_code_hash = this.Q;
                if (this.J != null) {
                    TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                    tL_emailVerificationGoogle.token = this.J.b;
                    tLMethod_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                    tLMethod_auth_signIn = tLMethod_auth_signIn2;
                } else {
                    TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                    tL_emailVerificationCode3.code = code;
                    tLMethod_auth_signIn2.email_verification = tL_emailVerificationCode3;
                    tLMethod_auth_signIn = tLMethod_auth_signIn2;
                }
            }
            ms6Var.e = true;
            ep2[] ep2VarArr2 = ms6Var.f;
            if (ep2VarArr2 != null) {
                for (ep2 ep2Var3 : ep2VarArr2) {
                    ep2Var3.C(0.0f);
                }
            }
            i = ((e) ev6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_signIn, new fs6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            cn.h3(new is6(this, (byte) 8), ev6.G0);
        }
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.H = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.H;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        ep2[] ep2VarArr;
        if (bundle != null) {
            this.H = bundle;
            this.P = bundle.getString("phoneFormated");
            this.Q = this.H.getString("phoneHash");
            this.M = this.H.getString("phone");
            this.N = this.H.getString("ephone");
            this.R = this.H.getBoolean("setup");
            this.S = this.H.getInt("length");
            this.O = this.H.getString("email");
            this.K = this.H.getInt("resetAvailablePeriod");
            this.L = this.H.getInt("resetPendingDate");
            ev6 ev6Var = this.d0;
            byte b = ev6Var.J;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            e9b e9bVar = this.c;
            if (b == 3) {
                e9bVar.setText(xo6.a0(null, null, 2131752065, this.O));
                cn.X3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                e9bVar.setText(xo6.a0(null, null, 2131743064, this.O));
                cn.X3(frameLayout, false, 1.0f, true, false);
            } else {
                cn.X3(frameLayout, true, 1.0f, true, false);
                if (this.L == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.n.setVisibility(i);
                if (this.L != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                this.r.setVisibility(i2);
                if (this.L != 0) {
                    q();
                }
            }
            int i4 = this.S;
            ms6 ms6Var = this.a;
            ms6Var.b(i4, 1);
            for (ep2 ep2Var : ms6Var.f) {
                ep2Var.setShowSoftInputOnFocusCompat(cn.E1());
                ep2Var.addTextChangedListener(new os6(this, (byte) 0));
                ep2Var.setOnFocusChangeListener(new qv0(this, (byte) 6));
            }
            ms6Var.setText("");
            if (!this.R && ev6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i5 = lastIndexOf + 1;
                    obj.c = i5;
                    spannableStringBuilder.setSpan(new d7c(obj, 0), indexOf, i5, 0);
                }
                e9bVar.setText(cn.n0(xo6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            ev6Var.d2(ms6Var.f[0]);
            ms6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                cn.h3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                cn.h3(this.b0, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.J != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ms6 ms6Var = this.a;
            ep2[] ep2VarArr = ms6Var.f;
            if (i < ep2VarArr.length) {
                ms6Var.postDelayed(new n53(this, i, (byte) 20), i * 75);
                i++;
            } else {
                ms6Var.postDelayed(new pc6(this, runnable, (byte) 26), (ep2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    public final void o() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.M);
        bundle.putString("ephone", this.N);
        bundle.putString("phoneFormated", this.P);
        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
        tLMethod_auth_resetLoginEmail.phone_number = this.P;
        tLMethod_auth_resetLoginEmail.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new gs6(this, bundle, tLMethod_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        cn.V3(this.f, z);
        if (!z && this.d0.J != 3 && !this.T) {
            z2 = true;
        } else {
            z2 = false;
        }
        cn.V3(this.h, z2);
        fv6 fv6Var = this.w;
        if (fv6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            fv6Var.setLayoutParams(mgf.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            fv6Var.requestLayout();
        }
    }

    public final void q() {
        String str;
        String a0;
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() / 1000));
        int i = this.L;
        ac acVar = this.r;
        if (i > 0 && currentTimeMillis > 0) {
            int i2 = currentTimeMillis / 86400;
            int i3 = currentTimeMillis % 86400;
            int i4 = i3 / 3600;
            int i5 = i3 % 3600;
            int i6 = i5 / 60;
            int i7 = i5 % 60;
            if (i4 >= 16) {
                i2++;
            }
            if (i2 != 0) {
                a0 = xo6.a0(null, null, 2131748370, xo6.G(i2, "Days", new Object[0]));
            } else {
                if (i4 == 0) {
                    str = "";
                } else {
                    str = String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4));
                }
                StringBuilder sb = new StringBuilder(str);
                Locale locale = Locale.ROOT;
                sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
                sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
                a0 = xo6.a0(null, null, 2131748370, sb.toString());
            }
            String a02 = xo6.a0(null, null, 2131748369, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new fx4(l8c.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            acVar.setText(valueOf);
            cn.h3(this.b0, 1000L);
            return;
        }
        acVar.setVisibility(0);
        acVar.setText(xo6.M0(2131748367, null));
        cn.h3(new is6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(l8c.v0(null, l8c.A6, false));
        int i = l8c.x6;
        this.c.setTextColor(l8c.v0(null, i, false));
        int i2 = l8c.k6;
        this.d.setTextColor(l8c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(l8c.v0(null, i2, false));
        this.n.setTextColor(l8c.v0(null, i2, false));
        this.r.setTextColor(l8c.v0(null, i, false));
        this.s.setTextColor(l8c.v0(null, l8c.k7, false));
        this.a.invalidate();
    }
}
