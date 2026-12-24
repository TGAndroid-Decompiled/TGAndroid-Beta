package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class hbf {
    public static final ql6 j = new ql6("ApplicationAnalytics", null);
    public final jpe a;
    public final upd b;
    public final hjf c;
    public final SharedPreferences f;
    public qff g;
    public we1 h;
    public boolean i;
    public final yj9 e = new yj9(Looper.getMainLooper(), (byte) 3);
    public final uvd d = new uvd(this, (byte) 3);

    public hbf(SharedPreferences sharedPreferences, jpe jpeVar, upd updVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = jpeVar;
        this.b = updVar;
        this.c = new hjf(str, bundle);
    }

    public static void a(hbf hbfVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        hbfVar.c();
        hbfVar.a.a(hbfVar.c.a(hbfVar.g, i), 228);
        hbfVar.e.removeCallbacks(hbfVar.d);
        if (!hbfVar.i) {
            hbfVar.g = null;
        }
    }

    public static void b(hbf hbfVar) {
        qff qffVar = hbfVar.g;
        SharedPreferences sharedPreferences = hbfVar.f;
        qffVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        qff.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", qffVar.b);
        edit.putString("receiver_metrics_id", qffVar.c);
        edit.putLong("analytics_session_id", qffVar.d);
        edit.putInt("event_sequence_number", qffVar.e);
        edit.putString("receiver_session_id", qffVar.f);
        edit.putInt("device_capabilities", qffVar.g);
        edit.putString("device_model_name", qffVar.h);
        edit.putInt("analytics_session_start_type", qffVar.j);
        edit.putBoolean("is_output_switcher_enabled", qffVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        qff qffVar;
        if (f()) {
            we1 we1Var = this.h;
            if (we1Var != null) {
                saf.e("Must be called from the main thread.");
                castDevice = we1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (qffVar = this.g) != null) {
                    qffVar.c = str;
                    qffVar.g = castDevice.r;
                    qffVar.h = castDevice.e;
                }
            }
            saf.h(this.g);
            return;
        }
        ql6 ql6Var = j;
        Log.w(ql6Var.a, ql6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        qff qffVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        qff qffVar2 = new qff(this.b);
        qff.l++;
        this.g = qffVar2;
        we1 we1Var = this.h;
        if (we1Var != null && we1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        qffVar2.i = z;
        ql6 ql6Var = se1.l;
        saf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        saf.h(se1Var);
        saf.e("Must be called from the main thread.");
        qffVar2.b = se1Var.e.a;
        we1 we1Var2 = this.h;
        if (we1Var2 == null) {
            castDevice = null;
        } else {
            saf.e("Must be called from the main thread.");
            castDevice = we1Var2.k;
        }
        if (castDevice != null && (qffVar = this.g) != null) {
            qffVar.c = castDevice.x;
            qffVar.g = castDevice.r;
            qffVar.h = castDevice.e;
        }
        qff qffVar3 = this.g;
        saf.h(qffVar3);
        we1 we1Var3 = this.h;
        if (we1Var3 != null) {
            i = we1Var3.e();
        }
        qffVar3.j = i;
        saf.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ql6 ql6Var = j;
        if (this.g == null) {
            ql6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ql6 ql6Var2 = se1.l;
        saf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        saf.h(se1Var);
        saf.e("Must be called from the main thread.");
        String str2 = se1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            saf.h(this.g);
            return true;
        }
        ql6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        saf.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
