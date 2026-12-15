package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class k7f {
    public static final zk6 j = new zk6("ApplicationAnalytics", null);
    public final nle a;
    public final zld b;
    public final kff c;
    public final SharedPreferences f;
    public tbf g;
    public af1 h;
    public boolean i;
    public final xh9 e = new xh9(Looper.getMainLooper(), (byte) 3);
    public final j3e d = new j3e(this, (byte) 1);

    public k7f(SharedPreferences sharedPreferences, nle nleVar, zld zldVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = nleVar;
        this.b = zldVar;
        this.c = new kff(str, bundle);
    }

    public static void a(k7f k7fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        k7fVar.c();
        k7fVar.a.a(k7fVar.c.a(k7fVar.g, i), 228);
        k7fVar.e.removeCallbacks(k7fVar.d);
        if (!k7fVar.i) {
            k7fVar.g = null;
        }
    }

    public static void b(k7f k7fVar) {
        tbf tbfVar = k7fVar.g;
        SharedPreferences sharedPreferences = k7fVar.f;
        tbfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        tbf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", tbfVar.b);
        edit.putString("receiver_metrics_id", tbfVar.c);
        edit.putLong("analytics_session_id", tbfVar.d);
        edit.putInt("event_sequence_number", tbfVar.e);
        edit.putString("receiver_session_id", tbfVar.f);
        edit.putInt("device_capabilities", tbfVar.g);
        edit.putString("device_model_name", tbfVar.h);
        edit.putInt("analytics_session_start_type", tbfVar.j);
        edit.putBoolean("is_output_switcher_enabled", tbfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        tbf tbfVar;
        if (f()) {
            af1 af1Var = this.h;
            if (af1Var != null) {
                z6f.e("Must be called from the main thread.");
                castDevice = af1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (tbfVar = this.g) != null) {
                    tbfVar.c = str;
                    tbfVar.g = castDevice.r;
                    tbfVar.h = castDevice.e;
                }
            }
            z6f.h(this.g);
            return;
        }
        zk6 zk6Var = j;
        Log.w(zk6Var.a, zk6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        tbf tbfVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        tbf tbfVar2 = new tbf(this.b);
        tbf.l++;
        this.g = tbfVar2;
        af1 af1Var = this.h;
        if (af1Var != null && af1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        tbfVar2.i = z;
        zk6 zk6Var = we1.l;
        z6f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        z6f.h(we1Var);
        z6f.e("Must be called from the main thread.");
        tbfVar2.b = we1Var.e.a;
        af1 af1Var2 = this.h;
        if (af1Var2 == null) {
            castDevice = null;
        } else {
            z6f.e("Must be called from the main thread.");
            castDevice = af1Var2.k;
        }
        if (castDevice != null && (tbfVar = this.g) != null) {
            tbfVar.c = castDevice.x;
            tbfVar.g = castDevice.r;
            tbfVar.h = castDevice.e;
        }
        tbf tbfVar3 = this.g;
        z6f.h(tbfVar3);
        af1 af1Var3 = this.h;
        if (af1Var3 != null) {
            i = af1Var3.e();
        }
        tbfVar3.j = i;
        z6f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        zk6 zk6Var = j;
        if (this.g == null) {
            zk6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        zk6 zk6Var2 = we1.l;
        z6f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        z6f.h(we1Var);
        z6f.e("Must be called from the main thread.");
        String str2 = we1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            z6f.h(this.g);
            return true;
        }
        zk6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        z6f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
