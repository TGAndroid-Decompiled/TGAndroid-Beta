package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class u13 implements Runnable {
    public final byte a;
    public final s23 b;

    public u13(s23 s23Var, byte b) {
        this.a = b;
        this.b = s23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s23 s23Var = this.b;
        switch (b) {
            case 0:
                s23Var.a(new f13((CharSequence) null, (byte) 2));
                return;
            case 1:
                s23Var.a(new f13((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(s23Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(s23Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(s23Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(s23Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(s23Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(s23Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(s23Var);
                return;
            case 9:
                s23Var.a(new pw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                s23Var.a(new pw4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
