package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class f33 implements Runnable {
    public final byte a;
    public final c43 b;

    public f33(c43 c43Var, byte b) {
        this.a = b;
        this.b = c43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                c43Var.r(new r23((CharSequence) null, (byte) 2));
                return;
            case 1:
                c43Var.r(new r23((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(c43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(c43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(c43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(c43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(c43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(c43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(c43Var);
                return;
            case 9:
                c43Var.r(new p05("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                c43Var.r(new p05("No provider data returned.", (byte) 2));
                return;
        }
    }
}
