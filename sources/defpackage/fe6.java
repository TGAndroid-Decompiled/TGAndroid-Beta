package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class fe6 implements uga {
    public final Bundle a;

    public fe6(Context context) {
        context.getClass();
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override
    public final Object a(dy2 dy2Var) {
        return gec.a;
    }

    @Override
    public final Boolean b() {
        Bundle bundle = this.a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override
    public final jt3 c() {
        Bundle bundle = this.a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new jt3(jpe.c(bundle.getInt("firebase_sessions_sessions_restart_timeout"), nt3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        Bundle bundle = this.a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }
}
