package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class g5f {
    public static final zi6 j = new zi6("ApplicationAnalytics", null);
    public final jje a;
    public final ujd b;
    public final hdf c;
    public final SharedPreferences f;
    public p9f g;
    public se1 h;
    public boolean i;
    public final ag9 e = new ag9(Looper.getMainLooper(), (byte) 3);
    public final f1e d = new f1e(this, (byte) 2);

    public g5f(SharedPreferences sharedPreferences, jje jjeVar, ujd ujdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = jjeVar;
        this.b = ujdVar;
        this.c = new hdf(str, bundle);
    }

    public static void a(g5f g5fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        g5fVar.c();
        g5fVar.a.a(g5fVar.c.a(g5fVar.g, i), 228);
        g5fVar.e.removeCallbacks(g5fVar.d);
        if (!g5fVar.i) {
            g5fVar.g = null;
        }
    }

    public static void b(g5f g5fVar) {
        p9f p9fVar = g5fVar.g;
        SharedPreferences sharedPreferences = g5fVar.f;
        p9fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        p9f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", p9fVar.b);
        edit.putString("receiver_metrics_id", p9fVar.c);
        edit.putLong("analytics_session_id", p9fVar.d);
        edit.putInt("event_sequence_number", p9fVar.e);
        edit.putString("receiver_session_id", p9fVar.f);
        edit.putInt("device_capabilities", p9fVar.g);
        edit.putString("device_model_name", p9fVar.h);
        edit.putInt("analytics_session_start_type", p9fVar.j);
        edit.putBoolean("is_output_switcher_enabled", p9fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        p9f p9fVar;
        if (f()) {
            se1 se1Var = this.h;
            if (se1Var != null) {
                r4f.e("Must be called from the main thread.");
                castDevice = se1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (p9fVar = this.g) != null) {
                    p9fVar.c = str;
                    p9fVar.g = castDevice.r;
                    p9fVar.h = castDevice.e;
                }
            }
            r4f.h(this.g);
            return;
        }
        zi6 zi6Var = j;
        Log.w(zi6Var.a, zi6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        p9f p9fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        p9f p9fVar2 = new p9f(this.b);
        p9f.l++;
        this.g = p9fVar2;
        se1 se1Var = this.h;
        if (se1Var != null && se1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        p9fVar2.i = z;
        zi6 zi6Var = oe1.l;
        r4f.e("Must be called from the main thread.");
        oe1 oe1Var = oe1.n;
        r4f.h(oe1Var);
        r4f.e("Must be called from the main thread.");
        p9fVar2.b = oe1Var.e.a;
        se1 se1Var2 = this.h;
        if (se1Var2 == null) {
            castDevice = null;
        } else {
            r4f.e("Must be called from the main thread.");
            castDevice = se1Var2.k;
        }
        if (castDevice != null && (p9fVar = this.g) != null) {
            p9fVar.c = castDevice.x;
            p9fVar.g = castDevice.r;
            p9fVar.h = castDevice.e;
        }
        p9f p9fVar3 = this.g;
        r4f.h(p9fVar3);
        se1 se1Var3 = this.h;
        if (se1Var3 != null) {
            i = se1Var3.e();
        }
        p9fVar3.j = i;
        r4f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        zi6 zi6Var = j;
        if (this.g == null) {
            zi6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        zi6 zi6Var2 = oe1.l;
        r4f.e("Must be called from the main thread.");
        oe1 oe1Var = oe1.n;
        r4f.h(oe1Var);
        r4f.e("Must be called from the main thread.");
        String str2 = oe1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            r4f.h(this.g);
            return true;
        }
        zi6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        r4f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
