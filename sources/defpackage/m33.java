package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class m33 implements Runnable {
    public final byte a;
    public final j43 b;

    public m33(j43 j43Var, byte b) {
        this.a = b;
        this.b = j43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j43 j43Var = this.b;
        switch (b) {
            case 0:
                j43Var.F(new w23((CharSequence) null, (byte) 2));
                return;
            case 1:
                j43Var.F(new w23((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(j43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(j43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(j43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(j43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m3$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(j43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(j43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(j43Var);
                return;
            case 9:
                j43Var.F(new vy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                j43Var.F(new vy4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
