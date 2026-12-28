package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
public final class i5 {
    public final byte a;
    public final String b;
    public final String c;

    public i5(fj2 fj2Var) {
        this.a = (byte) 2;
        Context context = (Context) fj2Var.b;
        int e = ep2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.b = "Unity";
            String string = context.getResources().getString(e);
            this.c = string;
            String i = h50.i("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream open = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (open != null) {
                    open.close();
                }
                this.b = "Flutter";
                this.c = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.b = null;
        this.c = null;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public i5(String str, String str2) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        if (str.length() > 0) {
            return;
        }
        ji6.l("userId should not be empty");
        throw null;
    }

    public i5(String str, String str2, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }
}
