package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class skf {
    public static final sr6 j = new sr6("ApplicationAnalytics", null);
    public final vye a;
    public final kzd b;
    public final rsf c;
    public final SharedPreferences f;
    public apf g;
    public rg1 h;
    public boolean i;
    public final rq9 e = new rq9(Looper.getMainLooper(), (byte) 3);
    public final f5e d = new f5e(this, (byte) 3);

    public skf(SharedPreferences sharedPreferences, vye vyeVar, kzd kzdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = vyeVar;
        this.b = kzdVar;
        this.c = new rsf(str, bundle);
    }

    public static void a(skf skfVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        skfVar.c();
        skfVar.a.a(skfVar.c.a(skfVar.g, i), 228);
        skfVar.e.removeCallbacks(skfVar.d);
        if (!skfVar.i) {
            skfVar.g = null;
        }
    }

    public static void b(skf skfVar) {
        apf apfVar = skfVar.g;
        SharedPreferences sharedPreferences = skfVar.f;
        apfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        apf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", apfVar.b);
        edit.putString("receiver_metrics_id", apfVar.c);
        edit.putLong("analytics_session_id", apfVar.d);
        edit.putInt("event_sequence_number", apfVar.e);
        edit.putString("receiver_session_id", apfVar.f);
        edit.putInt("device_capabilities", apfVar.g);
        edit.putString("device_model_name", apfVar.h);
        edit.putInt("analytics_session_start_type", apfVar.j);
        edit.putBoolean("is_output_switcher_enabled", apfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        apf apfVar;
        if (f()) {
            rg1 rg1Var = this.h;
            if (rg1Var != null) {
                zkf.e("Must be called from the main thread.");
                castDevice = rg1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (apfVar = this.g) != null) {
                    apfVar.c = str;
                    apfVar.g = castDevice.r;
                    apfVar.h = castDevice.e;
                }
            }
            zkf.h(this.g);
            return;
        }
        sr6 sr6Var = j;
        Log.w(sr6Var.a, sr6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        apf apfVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        apf apfVar2 = new apf(this.b);
        apf.l++;
        this.g = apfVar2;
        rg1 rg1Var = this.h;
        if (rg1Var != null && rg1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        apfVar2.i = z;
        sr6 sr6Var = ng1.l;
        zkf.e("Must be called from the main thread.");
        ng1 ng1Var = ng1.n;
        zkf.h(ng1Var);
        zkf.e("Must be called from the main thread.");
        apfVar2.b = ng1Var.e.a;
        rg1 rg1Var2 = this.h;
        if (rg1Var2 == null) {
            castDevice = null;
        } else {
            zkf.e("Must be called from the main thread.");
            castDevice = rg1Var2.k;
        }
        if (castDevice != null && (apfVar = this.g) != null) {
            apfVar.c = castDevice.x;
            apfVar.g = castDevice.r;
            apfVar.h = castDevice.e;
        }
        apf apfVar3 = this.g;
        zkf.h(apfVar3);
        rg1 rg1Var3 = this.h;
        if (rg1Var3 != null) {
            i = rg1Var3.e();
        }
        apfVar3.j = i;
        zkf.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        sr6 sr6Var = j;
        if (this.g == null) {
            sr6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        sr6 sr6Var2 = ng1.l;
        zkf.e("Must be called from the main thread.");
        ng1 ng1Var = ng1.n;
        zkf.h(ng1Var);
        zkf.e("Must be called from the main thread.");
        String str2 = ng1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            zkf.h(this.g);
            return true;
        }
        sr6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        zkf.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
