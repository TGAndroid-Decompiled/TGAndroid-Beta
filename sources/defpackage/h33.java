package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class h33 implements Runnable {
    public final byte a;
    public final f43 b;

    public h33(f43 f43Var, byte b) {
        this.a = b;
        this.b = f43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f43 f43Var = this.b;
        switch (b) {
            case 0:
                f43Var.a(new r23((CharSequence) null, (byte) 2));
                return;
            case 1:
                f43Var.a(new r23((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(f43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(f43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(f43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(f43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(f43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(f43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(f43Var);
                return;
            case 9:
                f43Var.a(new py4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                f43Var.a(new py4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
