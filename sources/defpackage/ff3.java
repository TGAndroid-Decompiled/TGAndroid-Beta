package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
public final class ff3 {
    public String a;
    public String b;

    public ff3(uy6 uy6Var) {
        Context context = (Context) uy6Var.b;
        int e = sn2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.a = "Unity";
            String string = context.getResources().getString(e);
            this.b = string;
            String i = b00.i("Unity Editor version is: ", string);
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
                this.a = "Flutter";
                this.b = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.a = null;
        this.b = null;
    }

    public final s29 a() {
        if (!"first_party".equals(this.b)) {
            if (this.a != null) {
                if (this.b != null) {
                    return new s29(this);
                }
                kr5.i("Product type must be provided.");
                return null;
            }
            kr5.i("Product id must be provided.");
            return null;
        }
        kr5.i("Serialized doc id must be provided for first party products.");
        return null;
    }

    public ff3(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
