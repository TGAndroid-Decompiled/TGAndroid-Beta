package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class jjf {
    public static final pr6 j = new pr6("ApplicationAnalytics", null);
    public final mxe a;
    public final byd b;
    public final irf c;
    public final SharedPreferences f;
    public rnf g;
    public pg1 h;
    public boolean i;
    public final rp9 e = new rp9(Looper.getMainLooper(), (byte) 3);
    public final w3e d = new w3e(this, (byte) 3);

    public jjf(SharedPreferences sharedPreferences, mxe mxeVar, byd bydVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = mxeVar;
        this.b = bydVar;
        this.c = new irf(str, bundle);
    }

    public static void a(jjf jjfVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        jjfVar.c();
        jjfVar.a.a(jjfVar.c.a(jjfVar.g, i), 228);
        jjfVar.e.removeCallbacks(jjfVar.d);
        if (!jjfVar.i) {
            jjfVar.g = null;
        }
    }

    public static void b(jjf jjfVar) {
        rnf rnfVar = jjfVar.g;
        SharedPreferences sharedPreferences = jjfVar.f;
        rnfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        rnf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", rnfVar.b);
        edit.putString("receiver_metrics_id", rnfVar.c);
        edit.putLong("analytics_session_id", rnfVar.d);
        edit.putInt("event_sequence_number", rnfVar.e);
        edit.putString("receiver_session_id", rnfVar.f);
        edit.putInt("device_capabilities", rnfVar.g);
        edit.putString("device_model_name", rnfVar.h);
        edit.putInt("analytics_session_start_type", rnfVar.j);
        edit.putBoolean("is_output_switcher_enabled", rnfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        rnf rnfVar;
        if (f()) {
            pg1 pg1Var = this.h;
            if (pg1Var != null) {
                rjf.e("Must be called from the main thread.");
                castDevice = pg1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (rnfVar = this.g) != null) {
                    rnfVar.c = str;
                    rnfVar.g = castDevice.r;
                    rnfVar.h = castDevice.e;
                }
            }
            rjf.h(this.g);
            return;
        }
        pr6 pr6Var = j;
        Log.w(pr6Var.a, pr6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        rnf rnfVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        rnf rnfVar2 = new rnf(this.b);
        rnf.l++;
        this.g = rnfVar2;
        pg1 pg1Var = this.h;
        if (pg1Var != null && pg1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        rnfVar2.i = z;
        pr6 pr6Var = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        rjf.h(lg1Var);
        rjf.e("Must be called from the main thread.");
        rnfVar2.b = lg1Var.e.a;
        pg1 pg1Var2 = this.h;
        if (pg1Var2 == null) {
            castDevice = null;
        } else {
            rjf.e("Must be called from the main thread.");
            castDevice = pg1Var2.k;
        }
        if (castDevice != null && (rnfVar = this.g) != null) {
            rnfVar.c = castDevice.x;
            rnfVar.g = castDevice.r;
            rnfVar.h = castDevice.e;
        }
        rnf rnfVar3 = this.g;
        rjf.h(rnfVar3);
        pg1 pg1Var3 = this.h;
        if (pg1Var3 != null) {
            i = pg1Var3.e();
        }
        rnfVar3.j = i;
        rjf.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        pr6 pr6Var = j;
        if (this.g == null) {
            pr6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        pr6 pr6Var2 = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        rjf.h(lg1Var);
        rjf.e("Must be called from the main thread.");
        String str2 = lg1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            rjf.h(this.g);
            return true;
        }
        pr6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        rjf.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
