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
public final class v43 implements g43 {
    public final CredentialManager a;

    public v43(Context context) {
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
    public final void onCreateCredential(Context context, x23 x23Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        context.getClass();
        yu9 yu9Var = (yu9) c43Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            yu9Var.r(new r23("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        u43 u43Var = new u43(yu9Var, (o33) x23Var, this);
        credentialManager.getClass();
        Bundle bundle = x23Var.a;
        i5 i5Var = x23Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", i5Var.b);
        String str = i5Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230868));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, x23Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, u43Var);
    }

    @Override
    public final void onGetCredential(Context context, s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            c43Var.r(new p05("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        u43 u43Var = new u43(c43Var, this);
        credentialManager.getClass();
        Bundle m = du2.m("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        m.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", s05Var.b);
        m.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(m);
        for (f43 f43Var : s05Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(f43Var.a, f43Var.b, f43Var.c).setIsSystemProviderRequired(false).setAllowedProviders(f43Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, u43Var);
    }
}
