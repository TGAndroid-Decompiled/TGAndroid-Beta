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
public final class h33 implements s23 {
    public final CredentialManager a;

    public h33(Context context) {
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
    public final void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        context.getClass();
        dig digVar = (dig) p23Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            digVar.f(new d13("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        g33 g33Var = new g33(digVar, (b23) k13Var, this);
        credentialManager.getClass();
        Bundle bundle = k13Var.a;
        i13 i13Var = k13Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", i13Var.b);
        String str = i13Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, k13Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, g33Var);
    }

    @Override
    public final void onGetCredential(Context context, dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            p23Var.f(new ay4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        g33 g33Var = new g33(p23Var, this);
        credentialManager.getClass();
        Bundle m = os2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", dy4Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (r23 r23Var : dy4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(r23Var.a, r23Var.b, r23Var.c).setIsSystemProviderRequired(false).setAllowedProviders(r23Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, g33Var);
    }
}
