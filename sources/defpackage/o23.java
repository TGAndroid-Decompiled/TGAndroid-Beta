package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class o23 implements Runnable {
    public final byte a;
    public final l33 b;

    public o23(l33 l33Var, byte b) {
        this.a = b;
        this.b = l33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l33 l33Var = this.b;
        switch (b) {
            case 0:
                l33Var.a(new y13((CharSequence) null, (byte) 2));
                return;
            case 1:
                l33Var.a(new y13((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(l33Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(l33Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(l33Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(l33Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(l33Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(l33Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(l33Var);
                return;
            case 9:
                l33Var.a(new lx4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                l33Var.a(new lx4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
