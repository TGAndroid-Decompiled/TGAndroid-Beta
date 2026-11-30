package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class t13 implements Runnable {
    public final byte a;
    public final q23 b;

    public t13(q23 q23Var, byte b) {
        this.a = b;
        this.b = q23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q23 q23Var = this.b;
        switch (b) {
            case 0:
                q23Var.B(new e13((CharSequence) null, (byte) 2));
                return;
            case 1:
                q23Var.B(new e13((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(q23Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(q23Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(q23Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(q23Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(q23Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(q23Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(q23Var);
                return;
            case 9:
                q23Var.B(new uv4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                q23Var.B(new uv4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
