package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class l1f {
    public static final rg6 j = new rg6("ApplicationAnalytics", null);
    public final mfe a;
    public final xfd b;
    public final k9f c;
    public final SharedPreferences f;
    public t5f g;
    public od1 h;
    public boolean i;
    public final qc9 e = new qc9(Looper.getMainLooper(), (byte) 3);
    public final ixd d = new ixd(this, (byte) 1);

    public l1f(SharedPreferences sharedPreferences, mfe mfeVar, xfd xfdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = mfeVar;
        this.b = xfdVar;
        this.c = new k9f(str, bundle);
    }

    public static void a(l1f l1fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        l1fVar.c();
        l1fVar.a.a(l1fVar.c.a(l1fVar.g, i), 228);
        l1fVar.e.removeCallbacks(l1fVar.d);
        if (!l1fVar.i) {
            l1fVar.g = null;
        }
    }

    public static void b(l1f l1fVar) {
        t5f t5fVar = l1fVar.g;
        SharedPreferences sharedPreferences = l1fVar.f;
        t5fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        t5f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", t5fVar.b);
        edit.putString("receiver_metrics_id", t5fVar.c);
        edit.putLong("analytics_session_id", t5fVar.d);
        edit.putInt("event_sequence_number", t5fVar.e);
        edit.putString("receiver_session_id", t5fVar.f);
        edit.putInt("device_capabilities", t5fVar.g);
        edit.putString("device_model_name", t5fVar.h);
        edit.putInt("analytics_session_start_type", t5fVar.j);
        edit.putBoolean("is_output_switcher_enabled", t5fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        t5f t5fVar;
        if (f()) {
            od1 od1Var = this.h;
            if (od1Var != null) {
                r0f.e("Must be called from the main thread.");
                castDevice = od1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (t5fVar = this.g) != null) {
                    t5fVar.c = str;
                    t5fVar.g = castDevice.r;
                    t5fVar.h = castDevice.e;
                }
            }
            r0f.h(this.g);
            return;
        }
        rg6 rg6Var = j;
        Log.w(rg6Var.a, rg6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        t5f t5fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        t5f t5fVar2 = new t5f(this.b);
        t5f.l++;
        this.g = t5fVar2;
        od1 od1Var = this.h;
        if (od1Var != null && od1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        t5fVar2.i = z;
        rg6 rg6Var = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        r0f.h(kd1Var);
        r0f.e("Must be called from the main thread.");
        t5fVar2.b = kd1Var.e.a;
        od1 od1Var2 = this.h;
        if (od1Var2 == null) {
            castDevice = null;
        } else {
            r0f.e("Must be called from the main thread.");
            castDevice = od1Var2.k;
        }
        if (castDevice != null && (t5fVar = this.g) != null) {
            t5fVar.c = castDevice.x;
            t5fVar.g = castDevice.r;
            t5fVar.h = castDevice.e;
        }
        t5f t5fVar3 = this.g;
        r0f.h(t5fVar3);
        od1 od1Var3 = this.h;
        if (od1Var3 != null) {
            i = od1Var3.e();
        }
        t5fVar3.j = i;
        r0f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        rg6 rg6Var = j;
        if (this.g == null) {
            rg6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        rg6 rg6Var2 = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        r0f.h(kd1Var);
        r0f.e("Must be called from the main thread.");
        String str2 = kd1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            r0f.h(this.g);
            return true;
        }
        rg6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        r0f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
