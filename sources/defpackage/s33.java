package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
public final class s33 implements Runnable {
    public final byte a;
    public final p43 b;

    public s33(p43 p43Var, byte b) {
        this.a = b;
        this.b = p43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                p43Var.F(new c33((CharSequence) null, (byte) 2));
                return;
            case 1:
                p43Var.F(new c33((CharSequence) null, (byte) 2));
                return;
            case 2:
                CredentialProviderPlayServicesImpl.$r8$lambda$33t67ADGbdHQ3I8DmDG2pssxk8c(p43Var);
                return;
            case 3:
                CredentialProviderPlayServicesImpl.m1$r8$lambda$AHEPAGD45gIS5fVQxoF8ULIdY(p43Var);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.m2$r8$lambda$CzTvhVIglA1BRk85Mc5RmIPn9A(p43Var);
                return;
            case 5:
                CredentialProviderPlayServicesImpl.$r8$lambda$5b_NZniORttBMkbFQZx_nT7Z9tM(p43Var);
                return;
            case 6:
                CredentialProviderPlayServicesImpl.m3$r8$lambda$VaWGKHMq8i7ItapkClFK107fk(p43Var);
                return;
            case 7:
                CredentialProviderPlayServicesImpl.$r8$lambda$DfT1zIu2fR0eiSNwtnuBSJy7kq8(p43Var);
                return;
            case 8:
                CredentialProviderPlayServicesImpl.$r8$lambda$4jXvrTRoERmCISXRfwXYkLdVeEA(p43Var);
                return;
            case 9:
                p43Var.F(new zy4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                return;
            default:
                p43Var.F(new zy4("No provider data returned.", (byte) 2));
                return;
        }
    }
}
