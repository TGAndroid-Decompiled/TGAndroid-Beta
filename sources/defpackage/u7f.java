package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class u7f {
    public static final bl6 j = new bl6("ApplicationAnalytics", null);
    public final xle a;
    public final imd b;
    public final uff c;
    public final SharedPreferences f;
    public dcf g;
    public af1 h;
    public boolean i;
    public final ai9 e = new ai9(Looper.getMainLooper(), (byte) 3);
    public final t3e d = new t3e(this, (byte) 2);

    public u7f(SharedPreferences sharedPreferences, xle xleVar, imd imdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = xleVar;
        this.b = imdVar;
        this.c = new uff(str, bundle);
    }

    public static void a(u7f u7fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        u7fVar.c();
        u7fVar.a.a(u7fVar.c.a(u7fVar.g, i), 228);
        u7fVar.e.removeCallbacks(u7fVar.d);
        if (!u7fVar.i) {
            u7fVar.g = null;
        }
    }

    public static void b(u7f u7fVar) {
        dcf dcfVar = u7fVar.g;
        SharedPreferences sharedPreferences = u7fVar.f;
        dcfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        dcf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", dcfVar.b);
        edit.putString("receiver_metrics_id", dcfVar.c);
        edit.putLong("analytics_session_id", dcfVar.d);
        edit.putInt("event_sequence_number", dcfVar.e);
        edit.putString("receiver_session_id", dcfVar.f);
        edit.putInt("device_capabilities", dcfVar.g);
        edit.putString("device_model_name", dcfVar.h);
        edit.putInt("analytics_session_start_type", dcfVar.j);
        edit.putBoolean("is_output_switcher_enabled", dcfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        dcf dcfVar;
        if (f()) {
            af1 af1Var = this.h;
            if (af1Var != null) {
                j7f.e("Must be called from the main thread.");
                castDevice = af1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (dcfVar = this.g) != null) {
                    dcfVar.c = str;
                    dcfVar.g = castDevice.r;
                    dcfVar.h = castDevice.e;
                }
            }
            j7f.h(this.g);
            return;
        }
        bl6 bl6Var = j;
        Log.w(bl6Var.a, bl6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        dcf dcfVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        dcf dcfVar2 = new dcf(this.b);
        dcf.l++;
        this.g = dcfVar2;
        af1 af1Var = this.h;
        if (af1Var != null && af1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        dcfVar2.i = z;
        bl6 bl6Var = we1.l;
        j7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        j7f.h(we1Var);
        j7f.e("Must be called from the main thread.");
        dcfVar2.b = we1Var.e.a;
        af1 af1Var2 = this.h;
        if (af1Var2 == null) {
            castDevice = null;
        } else {
            j7f.e("Must be called from the main thread.");
            castDevice = af1Var2.k;
        }
        if (castDevice != null && (dcfVar = this.g) != null) {
            dcfVar.c = castDevice.x;
            dcfVar.g = castDevice.r;
            dcfVar.h = castDevice.e;
        }
        dcf dcfVar3 = this.g;
        j7f.h(dcfVar3);
        af1 af1Var3 = this.h;
        if (af1Var3 != null) {
            i = af1Var3.e();
        }
        dcfVar3.j = i;
        j7f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        bl6 bl6Var = j;
        if (this.g == null) {
            bl6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        bl6 bl6Var2 = we1.l;
        j7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        j7f.h(we1Var);
        j7f.e("Must be called from the main thread.");
        String str2 = we1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            j7f.h(this.g);
            return true;
        }
        bl6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        j7f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
