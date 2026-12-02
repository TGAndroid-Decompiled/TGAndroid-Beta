package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class h33 implements Runnable {
    public final byte a;
    public final e43 b;

    public h33(e43 e43Var, byte b) {
        this.a = b;
        this.b = e43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e43 e43Var = this.b;
        switch (b) {
            case 0:
                e43Var.a(new r23((CharSequence) null, (byte) 2));
                return;
            case 1:
                e43Var.a(new r23((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(e43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m0$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(e43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(e43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(e43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(e43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(e43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(e43Var);
                return;
            case 9:
                e43Var.a(new gy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                e43Var.a(new gy4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
