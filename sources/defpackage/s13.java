package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class s13 implements Runnable {
    public final byte a;
    public final p23 b;

    public s13(p23 p23Var, byte b) {
        this.a = b;
        this.b = p23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p23 p23Var = this.b;
        switch (b) {
            case 0:
                p23Var.f(new d13((CharSequence) null, (byte) 2));
                return;
            case 1:
                p23Var.f(new d13((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(p23Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(p23Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(p23Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(p23Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(p23Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(p23Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(p23Var);
                return;
            case 9:
                p23Var.f(new ay4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                p23Var.f(new ay4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
