package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class h53 implements Runnable {
    public final byte a;
    public final e63 b;

    public h53(e63 e63Var, byte b) {
        this.a = b;
        this.b = e63Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                e63Var.b(new s43((CharSequence) null, (byte) 2));
                return;
            case 1:
                e63Var.b(new s43((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(e63Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(e63Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(e63Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(e63Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(e63Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(e63Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(e63Var);
                return;
            case 9:
                e63Var.b(new r35("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                e63Var.b(new r35("No provider data returned.", (byte) 2));
                return;
        }
    }
}
