package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bo6 extends axa {
    public GoogleSignInAccount H;
    public final kp6 I;
    public final w48 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final od6 d;
    public final TextView e;
    public final lp6 f;
    public final lc9 h;
    public Bundle n;
    public boolean r;
    public String s;
    public String w;
    public String x;
    public String y;

    public bo6(defpackage.kp6 r27, android.content.Context r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo6.<init>(kp6, android.content.Context):void");
    }

    @Override
    public final boolean b() {
        return !this.I.n0;
    }

    @Override
    public String getHeaderName() {
        return fj6.M0(2131754434, "AddEmailTitle");
    }

    @Override
    public final void h(String str) {
        String obj;
        int i;
        int i2;
        if (this.r) {
            return;
        }
        GoogleSignInAccount googleSignInAccount = this.H;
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
        GoogleSignInAccount googleSignInAccount2 = this.H;
        kp6 kp6Var = this.I;
        if (googleSignInAccount2 != null) {
            ?? tLMethod = new TLMethod();
            if (kp6Var.J == 3) {
                tLMethod.purpose = new p1c((byte) 0);
            } else {
                ?? tLObject = new TLObject();
                tLObject.phone_number = this.x;
                tLObject.phone_code_hash = this.y;
                tLMethod.purpose = tLObject;
            }
            ?? tLObject2 = new TLObject();
            tLObject2.token = this.H.b;
            tLMethod.verification = tLObject2;
            this.H = null;
            i2 = ((e) kp6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new oe5(this, bundle, tLMethod, (byte) 8), 10);
        } else if (TextUtils.isEmpty(obj)) {
            n();
        } else {
            this.r = true;
            kp6Var.R1(0, true);
            ?? tLMethod2 = new TLMethod();
            if (kp6Var.J == 3) {
                tLMethod2.purpose = new p1c((byte) 0);
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.phone_number = this.x;
                tLObject3.phone_code_hash = this.y;
                tLMethod2.purpose = tLObject3;
            }
            tLMethod2.email = obj;
            i = ((e) kp6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new oe5(this, bundle, tLMethod2, (byte) 9), 10);
        }
    }

    @Override
    public final void j() {
        nm.i3(new zn6(this, (byte) 0), kp6.G0);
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
        this.I.d2(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        w48 w48Var = this.a;
        if (this.I.getParentActivity() == null) {
            return;
        }
        try {
            w48Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        kp6.U1(w48Var, true);
        postDelayed(new zn6(this, (byte) 1), 300L);
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        this.c.setTextColor(yle.v0(null, i, false));
        int v0 = yle.v0(null, yle.x6, false);
        od6 od6Var = this.d;
        od6Var.setTextColor(v0);
        od6Var.setLinkTextColor(yle.v0(null, yle.Rc, false));
        this.b.setTextColor(yle.v0(null, i, false));
        this.e.setTextColor(yle.v0(null, yle.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
