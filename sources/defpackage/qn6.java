package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_sendVerifyEmailCode;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qn6 extends uya {
    public GoogleSignInAccount E;
    public final cp6 F;
    public final n48 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final ud6 d;
    public final TextView e;
    public final dp6 f;
    public final fd9 h;
    public Bundle n;
    public boolean r;
    public String s;
    public String w;
    public String x;
    public String y;

    public qn6(defpackage.cp6 r26, android.content.Context r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn6.<init>(cp6, android.content.Context):void");
    }

    @Override
    public final boolean b() {
        return !this.F.k0;
    }

    @Override
    public String getHeaderName() {
        return wi6.M0(2131754434, "AddEmailTitle");
    }

    @Override
    public final void h(String str) {
        String obj;
        int i;
        int i2;
        if (this.r) {
            return;
        }
        GoogleSignInAccount googleSignInAccount = this.E;
        if (googleSignInAccount != null) {
            obj = googleSignInAccount.c;
        } else {
            obj = this.b.getText().toString();
        }
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.s);
        bundle.putString("ephone", this.w);
        bundle.putString("phoneFormated", this.x);
        bundle.putString("phoneHash", this.y);
        bundle.putString("email", obj);
        bundle.putBoolean("setup", true);
        GoogleSignInAccount googleSignInAccount2 = this.E;
        cp6 cp6Var = this.F;
        if (googleSignInAccount2 != null) {
            TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
            if (cp6Var.G == 3) {
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.y;
                tLMethod_account_verifyEmail.purpose = tL_emailVerifyPurposeLoginSetup;
            }
            TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
            tL_emailVerificationGoogle.token = this.E.b;
            tLMethod_account_verifyEmail.verification = tL_emailVerificationGoogle;
            this.E = null;
            i2 = ((e) cp6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_verifyEmail, new jd5(this, bundle, tLMethod_account_verifyEmail, (byte) 8), 10);
        } else if (TextUtils.isEmpty(obj)) {
            n();
        } else {
            this.r = true;
            cp6Var.K1(0, true);
            TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = new TLMethod_account_sendVerifyEmailCode();
            if (cp6Var.G == 3) {
                tLMethod_account_sendVerifyEmailCode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
                tLMethod_account_sendVerifyEmailCode.purpose = tL_emailVerifyPurposeLoginSetup2;
            }
            tLMethod_account_sendVerifyEmailCode.email = obj;
            i = ((e) cp6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_sendVerifyEmailCode, new jd5(this, bundle, tLMethod_account_sendVerifyEmailCode, (byte) 9), 10);
        }
    }

    @Override
    public final void j() {
        bm.h3(new pn6(this, (byte) 0), cp6.D0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailsetup_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailsetup_email");
        if (string != null) {
            this.b.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.b.getText().toString();
        if (obj != null && obj.length() != 0) {
            bundle.putString("emailsetup_email", obj);
        }
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("emailsetup_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        if (bundle == null) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setText("");
        this.n = bundle;
        this.s = bundle.getString("phone");
        this.w = this.n.getString("ephone");
        this.x = this.n.getString("phoneFormated");
        this.y = this.n.getString("phoneHash");
        if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
            i = 0;
        } else {
            i = 8;
        }
        this.f.setVisibility(i);
        this.e.setVisibility(i);
        this.F.W1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        n48 n48Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            n48Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        cp6.N1(n48Var, true);
        postDelayed(new pn6(this, (byte) 1), 300L);
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        this.c.setTextColor(p0c.v0(null, i, false));
        int v0 = p0c.v0(null, p0c.x6, false);
        ud6 ud6Var = this.d;
        ud6Var.setTextColor(v0);
        ud6Var.setLinkTextColor(p0c.v0(null, p0c.Rc, false));
        this.b.setTextColor(p0c.v0(null, i, false));
        this.e.setTextColor(p0c.v0(null, p0c.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
