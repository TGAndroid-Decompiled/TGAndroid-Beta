package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class i63 implements Runnable {
    public final byte a;
    public final g73 b;

    public i63(g73 g73Var, byte b) {
        this.a = b;
        this.b = g73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g73 g73Var = this.b;
        switch (b) {
            case 0:
                g73Var.b(new s53((CharSequence) null, (byte) 2));
                return;
            case 1:
                g73Var.b(new s53((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(g73Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(g73Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(g73Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(g73Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(g73Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(g73Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(g73Var);
                return;
            case 9:
                g73Var.b(new t45("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                g73Var.b(new t45("No provider data returned.", (byte) 2));
                return;
        }
    }
}
