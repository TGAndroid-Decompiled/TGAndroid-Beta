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
public final class a83 implements m73 {
    public final CredentialManager a;

    public a83(Context context) {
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
    public final void onCreateCredential(Context context, b63 b63Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        context.getClass();
        n4a n4aVar = (n4a) i73Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            n4aVar.b(new u53("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        z73 z73Var = new z73(n4aVar, (t63) b63Var, this);
        credentialManager.getClass();
        Bundle bundle = b63Var.a;
        z53 z53Var = b63Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", z53Var.b);
        String str = z53Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, b63Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, z73Var);
    }

    @Override
    public final void onGetCredential(Context context, y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            i73Var.b(new v45("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        z73 z73Var = new z73(i73Var, this);
        credentialManager.getClass();
        Bundle m = ax2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", y45Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (l73 l73Var : y45Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(l73Var.a, l73Var.b, l73Var.c).setIsSystemProviderRequired(false).setAllowedProviders(l73Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, z73Var);
    }
}
