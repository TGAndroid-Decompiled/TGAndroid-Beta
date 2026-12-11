package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class q33 implements Runnable {
    public final byte a;
    public final n43 b;

    public q33(n43 n43Var, byte b) {
        this.a = b;
        this.b = n43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                n43Var.D(new a33((CharSequence) null, (byte) 2));
                return;
            case 1:
                n43Var.D(new a33((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(n43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(n43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(n43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(n43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(n43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(n43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(n43Var);
                return;
            case 9:
                n43Var.D(new xy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                n43Var.D(new xy4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
