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
public final class b53 implements m43 {
    public final CredentialManager a;

    public b53(Context context) {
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
    public final void onCreateCredential(Context context, d33 d33Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        context.getClass();
        v35 v35Var = (v35) j43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            v35Var.F(new w23("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        a53 a53Var = new a53(v35Var, (v33) d33Var, this);
        credentialManager.getClass();
        Bundle bundle = d33Var.a;
        b33 b33Var = d33Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", b33Var.a);
        String str = b33Var.b;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, d33Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, a53Var);
    }

    @Override
    public final void onGetCredential(Context context, yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            j43Var.F(new vy4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        a53 a53Var = new a53(j43Var, this);
        credentialManager.getClass();
        Bundle k = gu2.k("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        k.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", yy4Var.b);
        k.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(k);
        for (l43 l43Var : yy4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(l43Var.a, l43Var.b, l43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(l43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, a53Var);
    }
}
