package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class k2f {
    public static final oh6 j = new oh6("ApplicationAnalytics", null);
    public final mge a;
    public final xgd b;
    public final jaf c;
    public final SharedPreferences f;
    public s6f g;
    public ae1 h;
    public boolean i;
    public final rd9 e = new rd9(Looper.getMainLooper(), (byte) 3);
    public final wmd d = new wmd(this, (byte) 3);

    public k2f(SharedPreferences sharedPreferences, mge mgeVar, xgd xgdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = mgeVar;
        this.b = xgdVar;
        this.c = new jaf(str, bundle);
    }

    public static void a(k2f k2fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        k2fVar.c();
        k2fVar.a.a(k2fVar.c.a(k2fVar.g, i), 228);
        k2fVar.e.removeCallbacks(k2fVar.d);
        if (!k2fVar.i) {
            k2fVar.g = null;
        }
    }

    public static void b(k2f k2fVar) {
        s6f s6fVar = k2fVar.g;
        SharedPreferences sharedPreferences = k2fVar.f;
        s6fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        s6f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", s6fVar.b);
        edit.putString("receiver_metrics_id", s6fVar.c);
        edit.putLong("analytics_session_id", s6fVar.d);
        edit.putInt("event_sequence_number", s6fVar.e);
        edit.putString("receiver_session_id", s6fVar.f);
        edit.putInt("device_capabilities", s6fVar.g);
        edit.putString("device_model_name", s6fVar.h);
        edit.putInt("analytics_session_start_type", s6fVar.j);
        edit.putBoolean("is_output_switcher_enabled", s6fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        s6f s6fVar;
        if (f()) {
            ae1 ae1Var = this.h;
            if (ae1Var != null) {
                t1f.e("Must be called from the main thread.");
                castDevice = ae1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (s6fVar = this.g) != null) {
                    s6fVar.c = str;
                    s6fVar.g = castDevice.r;
                    s6fVar.h = castDevice.e;
                }
            }
            t1f.h(this.g);
            return;
        }
        oh6 oh6Var = j;
        Log.w(oh6Var.a, oh6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        s6f s6fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        s6f s6fVar2 = new s6f(this.b);
        s6f.l++;
        this.g = s6fVar2;
        ae1 ae1Var = this.h;
        if (ae1Var != null && ae1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        s6fVar2.i = z;
        oh6 oh6Var = wd1.l;
        t1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        t1f.h(wd1Var);
        t1f.e("Must be called from the main thread.");
        s6fVar2.b = wd1Var.e.a;
        ae1 ae1Var2 = this.h;
        if (ae1Var2 == null) {
            castDevice = null;
        } else {
            t1f.e("Must be called from the main thread.");
            castDevice = ae1Var2.k;
        }
        if (castDevice != null && (s6fVar = this.g) != null) {
            s6fVar.c = castDevice.x;
            s6fVar.g = castDevice.r;
            s6fVar.h = castDevice.e;
        }
        s6f s6fVar3 = this.g;
        t1f.h(s6fVar3);
        ae1 ae1Var3 = this.h;
        if (ae1Var3 != null) {
            i = ae1Var3.e();
        }
        s6fVar3.j = i;
        t1f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        oh6 oh6Var = j;
        if (this.g == null) {
            oh6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        oh6 oh6Var2 = wd1.l;
        t1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        t1f.h(wd1Var);
        t1f.e("Must be called from the main thread.");
        String str2 = wd1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            t1f.h(this.g);
            return true;
        }
        oh6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        t1f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
