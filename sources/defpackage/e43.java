package defpackage;

import android.content.Context;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.concurrent.Executor;
public final class e43 implements p33 {
    public final CredentialManager a;

    public e43(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override
    public final boolean isAvailableOnDevice() {
        if (Build.VERSION.SDK_INT >= 34 && this.a != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void onCreateCredential(Context context, f23 f23Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        context.getClass();
        xl6 xl6Var = (xl6) l33Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            xl6Var.a(new y13("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        d43 d43Var = new d43(xl6Var, (x23) f23Var, this);
        credentialManager.getClass();
        Bundle bundle = f23Var.a;
        d23 d23Var = f23Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", d23Var.b);
        String str = d23Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, f23Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, d43Var);
    }

    @Override
    public final void onGetCredential(Context context, ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            l33Var.a(new lx4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        d43 d43Var = new d43(l33Var, this);
        credentialManager.getClass();
        Bundle l = et2.l("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        l.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", ox4Var.b);
        l.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(l);
        for (o33 o33Var : ox4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(o33Var.a, o33Var.b, o33Var.c).setIsSystemProviderRequired(false).setAllowedProviders(o33Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, d43Var);
    }
}
