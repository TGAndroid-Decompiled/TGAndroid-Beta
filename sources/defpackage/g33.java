package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class g33 implements Runnable {
    public final byte a;
    public final d43 b;

    public g33(d43 d43Var, byte b) {
        this.a = b;
        this.b = d43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d43 d43Var = this.b;
        switch (b) {
            case 0:
                d43Var.r(new s23((CharSequence) null, (byte) 2));
                return;
            case 1:
                d43Var.r(new s23((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(d43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(d43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(d43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(d43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(d43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(d43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(d43Var);
                return;
            case 9:
                d43Var.r(new q05("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                d43Var.r(new q05("No provider data returned.", (byte) 2));
                return;
        }
    }
}
