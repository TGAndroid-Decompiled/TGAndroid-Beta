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
public final class nm6 extends uya {
    public Bundle E;
    public boolean F;
    public GoogleSignInAccount G;
    public int H;
    public int I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public boolean O;
    public int P;
    public final boolean Q;
    public final mm6 R;
    public boolean S;
    public final hm6 T;
    public final hm6 U;
    public final hm6 V;
    public boolean W;
    public final lm6 a;
    public final cp6 a0;
    public final TextView b;
    public final j1b c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final dp6 w;
    public final fd9 x;
    public boolean y;

    public nm6(defpackage.cp6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm6.<init>(cp6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.I != 0) {
            bm.r(this.V);
        }
    }

    @Override
    public String getHeaderName() {
        return wi6.M0(2131743096, null);
    }

    @Override
    public final void h(String str) {
        TLMethod_auth_signIn tLMethod_auth_signIn;
        int i;
        if (!this.F) {
            bm.r(this.U);
            lm6 lm6Var = this.a;
            lm6Var.e = true;
            ym2[] ym2VarArr = lm6Var.f;
            if (ym2VarArr != null) {
                for (ym2 ym2Var : ym2VarArr) {
                    ym2Var.C(0.0f);
                }
            }
            String code = lm6Var.getCode();
            int length = code.length();
            cp6 cp6Var = this.a0;
            if (length == 0 && this.G == null) {
                if (cp6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    lm6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (ym2 ym2Var2 : lm6Var.f) {
                    ym2Var2.B(1.0f);
                }
                lm6Var.f[0].requestFocus();
                bm.E3(10.0f, lm6Var, new hm6(this, (byte) 1));
                return;
            }
            this.F = true;
            cp6Var.K1(0, true);
            if (cp6Var.G == 3) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = code;
                tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
                tLMethod_auth_signIn = tLMethod_account_verifyEmail;
            } else if (this.O) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail2 = new TLMethod_account_verifyEmail();
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.M;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.N;
                tLMethod_account_verifyEmail2.purpose = tL_emailVerifyPurposeLoginSetup;
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode2.code = code;
                tLMethod_account_verifyEmail2.verification = tL_emailVerificationCode2;
                tLMethod_auth_signIn = tLMethod_account_verifyEmail2;
            } else {
                TLMethod_auth_signIn tLMethod_auth_signIn2 = new TLMethod_auth_signIn();
                tLMethod_auth_signIn2.phone_number = this.M;
                tLMethod_auth_signIn2.phone_code_hash = this.N;
                if (this.G != null) {
                    TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                    tL_emailVerificationGoogle.token = this.G.b;
                    tLMethod_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                    tLMethod_auth_signIn = tLMethod_auth_signIn2;
                } else {
                    TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                    tL_emailVerificationCode3.code = code;
                    tLMethod_auth_signIn2.email_verification = tL_emailVerificationCode3;
                    tLMethod_auth_signIn = tLMethod_auth_signIn2;
                }
            }
            lm6Var.e = true;
            ym2[] ym2VarArr2 = lm6Var.f;
            if (ym2VarArr2 != null) {
                for (ym2 ym2Var3 : ym2VarArr2) {
                    ym2Var3.C(0.0f);
                }
            }
            i = ((e) cp6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_signIn, new em6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            bm.h3(new hm6(this, (byte) 8), cp6.D0);
        }
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.E = bundle2;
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
        Bundle bundle2 = this.E;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        ym2[] ym2VarArr;
        if (bundle != null) {
            this.E = bundle;
            this.M = bundle.getString("phoneFormated");
            this.N = this.E.getString("phoneHash");
            this.J = this.E.getString("phone");
            this.K = this.E.getString("ephone");
            this.O = this.E.getBoolean("setup");
            this.P = this.E.getInt("length");
            this.L = this.E.getString("email");
            this.H = this.E.getInt("resetAvailablePeriod");
            this.I = this.E.getInt("resetPendingDate");
            cp6 cp6Var = this.a0;
            byte b = cp6Var.G;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            j1b j1bVar = this.c;
            if (b == 3) {
                j1bVar.setText(wi6.a0(null, null, 2131752098, this.L));
                bm.X3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                j1bVar.setText(wi6.a0(null, null, 2131743095, this.L));
                bm.X3(frameLayout, false, 1.0f, true, false);
            } else {
                bm.X3(frameLayout, true, 1.0f, true, false);
                if (this.I == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.n.setVisibility(i);
                if (this.I != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                this.r.setVisibility(i2);
                if (this.I != 0) {
                    q();
                }
            }
            int i4 = this.P;
            lm6 lm6Var = this.a;
            lm6Var.b(i4, 1);
            for (ym2 ym2Var : lm6Var.f) {
                ym2Var.setShowSoftInputOnFocusCompat(bm.E1());
                ym2Var.addTextChangedListener(new d7(this, (byte) 29));
                ym2Var.setOnFocusChangeListener(new yt0(this, (byte) 6));
            }
            lm6Var.setText("");
            if (!this.O && cp6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i5 = lastIndexOf + 1;
                    obj.c = i5;
                    spannableStringBuilder.setSpan(new hzb(obj, 0), indexOf, i5, 0);
                }
                j1bVar.setText(bm.n0(wi6.M0(2131752100, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            cp6Var.W1(lm6Var.f[0]);
            lm6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                bm.h3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                bm.h3(this.V, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.G != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lm6 lm6Var = this.a;
            ym2[] ym2VarArr = lm6Var.f;
            if (i < ym2VarArr.length) {
                lm6Var.postDelayed(new d33(this, i, (byte) 20), i * 75);
                i++;
            } else {
                lm6Var.postDelayed(new n86(this, runnable, (byte) 18), (ym2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    public final void o() {
        if (this.W) {
            return;
        }
        this.W = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.J);
        bundle.putString("ephone", this.K);
        bundle.putString("phoneFormated", this.M);
        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
        tLMethod_auth_resetLoginEmail.phone_number = this.M;
        tLMethod_auth_resetLoginEmail.phone_code_hash = this.N;
        this.a0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new fm6(this, bundle, tLMethod_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        bm.V3(this.f, z);
        if (!z && this.a0.G != 3 && !this.Q) {
            z2 = true;
        } else {
            z2 = false;
        }
        bm.V3(this.h, z2);
        dp6 dp6Var = this.w;
        if (dp6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            dp6Var.setLayoutParams(o6f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            dp6Var.requestLayout();
        }
    }

    public final void q() {
        String str;
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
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
                a0 = wi6.a0(null, null, 2131748403, wi6.G(i2, "Days", new Object[0]));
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
                a0 = wi6.a0(null, null, 2131748403, sb.toString());
            }
            String a02 = wi6.a0(null, null, 2131748402, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new fs4(p0c.k6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            acVar.setText(valueOf);
            bm.h3(this.V, 1000L);
            return;
        }
        acVar.setVisibility(0);
        acVar.setText(wi6.M0(2131748400, null));
        bm.h3(new hm6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(p0c.v0(null, p0c.A6, false));
        int i = p0c.x6;
        this.c.setTextColor(p0c.v0(null, i, false));
        int i2 = p0c.k6;
        this.d.setTextColor(p0c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(p0c.v0(null, i2, false));
        this.n.setTextColor(p0c.v0(null, i2, false));
        this.r.setTextColor(p0c.v0(null, i, false));
        this.s.setTextColor(p0c.v0(null, p0c.k7, false));
        this.a.invalidate();
    }
}
