package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class n5i {
    public static final ii6 j = new ii6("ApplicationAnalytics", null);
    public final rjh a;
    public final hkg b;
    public final mdi c;
    public final SharedPreferences f;
    public w9i g;
    public oe1 h;
    public boolean i;
    public final od9 e = new od9(Looper.getMainLooper(), (byte) 3);
    public final cgg d = new cgg(this, (byte) 9);

    public n5i(SharedPreferences sharedPreferences, rjh rjhVar, hkg hkgVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = rjhVar;
        this.b = hkgVar;
        this.c = new mdi(str, bundle);
    }

    public static void a(n5i n5iVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        n5iVar.c();
        n5iVar.a.a(n5iVar.c.a(n5iVar.g, i), 228);
        n5iVar.e.removeCallbacks(n5iVar.d);
        if (!n5iVar.i) {
            n5iVar.g = null;
        }
    }

    public static void b(n5i n5iVar) {
        w9i w9iVar = n5iVar.g;
        SharedPreferences sharedPreferences = n5iVar.f;
        w9iVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        w9i.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", w9iVar.b);
        edit.putString("receiver_metrics_id", w9iVar.c);
        edit.putLong("analytics_session_id", w9iVar.d);
        edit.putInt("event_sequence_number", w9iVar.e);
        edit.putString("receiver_session_id", w9iVar.f);
        edit.putInt("device_capabilities", w9iVar.g);
        edit.putString("device_model_name", w9iVar.h);
        edit.putInt("analytics_session_start_type", w9iVar.j);
        edit.putBoolean("is_output_switcher_enabled", w9iVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        w9i w9iVar;
        if (f()) {
            oe1 oe1Var = this.h;
            if (oe1Var != null) {
                z6i.e("Must be called from the main thread.");
                castDevice = oe1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (w9iVar = this.g) != null) {
                    w9iVar.c = str;
                    w9iVar.g = castDevice.r;
                    w9iVar.h = castDevice.e;
                }
            }
            z6i.h(this.g);
            return;
        }
        ii6 ii6Var = j;
        Log.w(ii6Var.a, ii6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        w9i w9iVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        w9i w9iVar2 = new w9i(this.b);
        w9i.l++;
        this.g = w9iVar2;
        oe1 oe1Var = this.h;
        if (oe1Var != null && oe1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        w9iVar2.i = z;
        ii6 ii6Var = ke1.l;
        z6i.e("Must be called from the main thread.");
        ke1 ke1Var = ke1.n;
        z6i.h(ke1Var);
        z6i.e("Must be called from the main thread.");
        w9iVar2.b = ke1Var.e.a;
        oe1 oe1Var2 = this.h;
        if (oe1Var2 == null) {
            castDevice = null;
        } else {
            z6i.e("Must be called from the main thread.");
            castDevice = oe1Var2.k;
        }
        if (castDevice != null && (w9iVar = this.g) != null) {
            w9iVar.c = castDevice.x;
            w9iVar.g = castDevice.r;
            w9iVar.h = castDevice.e;
        }
        w9i w9iVar3 = this.g;
        z6i.h(w9iVar3);
        oe1 oe1Var3 = this.h;
        if (oe1Var3 != null) {
            i = oe1Var3.e();
        }
        w9iVar3.j = i;
        z6i.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ii6 ii6Var = j;
        if (this.g == null) {
            ii6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ii6 ii6Var2 = ke1.l;
        z6i.e("Must be called from the main thread.");
        ke1 ke1Var = ke1.n;
        z6i.h(ke1Var);
        z6i.e("Must be called from the main thread.");
        String str2 = ke1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            z6i.h(this.g);
            return true;
        }
        ii6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        z6i.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
