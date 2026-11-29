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
public final class f43 implements r33 {
    public final CredentialManager a;

    public f43(Context context) {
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
    public final void onCreateCredential(Context context, h23 h23Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        context.getClass();
        n33 n33Var = (n33) o33Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            n33Var.a(new a23("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        e43 e43Var = new e43(n33Var, (z23) h23Var, this);
        credentialManager.getClass();
        Bundle bundle = h23Var.a;
        f23 f23Var = h23Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", f23Var.b);
        String str = f23Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230865));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, h23Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, e43Var);
    }

    @Override
    public final void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var) {
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            o33Var.a(new pw4("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        e43 e43Var = new e43(o33Var, this);
        credentialManager.getClass();
        Bundle l = ht2.l("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        l.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", sw4Var.b);
        l.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(l);
        for (q33 q33Var : sw4Var.a) {
            builder.addCredentialOption(new CredentialOption.Builder(q33Var.a, q33Var.b, q33Var.c).setIsSystemProviderRequired(false).setAllowedProviders(q33Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, e43Var);
    }
}
