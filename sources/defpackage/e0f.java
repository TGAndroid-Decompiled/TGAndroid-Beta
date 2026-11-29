package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class e0f {
    public static final hg6 j = new hg6("ApplicationAnalytics", null);
    public final gee a;
    public final red b;
    public final e8f c;
    public final SharedPreferences f;
    public n4f g;
    public ne1 h;
    public boolean i;
    public final tb9 e = new tb9(Looper.getMainLooper(), (byte) 3);
    public final cwd d = new cwd(this, (byte) 1);

    public e0f(SharedPreferences sharedPreferences, gee geeVar, red redVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = geeVar;
        this.b = redVar;
        this.c = new e8f(str, bundle);
    }

    public static void a(e0f e0fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        e0fVar.c();
        e0fVar.a.a(e0fVar.c.a(e0fVar.g, i), 228);
        e0fVar.e.removeCallbacks(e0fVar.d);
        if (!e0fVar.i) {
            e0fVar.g = null;
        }
    }

    public static void b(e0f e0fVar) {
        n4f n4fVar = e0fVar.g;
        SharedPreferences sharedPreferences = e0fVar.f;
        n4fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        n4f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", n4fVar.b);
        edit.putString("receiver_metrics_id", n4fVar.c);
        edit.putLong("analytics_session_id", n4fVar.d);
        edit.putInt("event_sequence_number", n4fVar.e);
        edit.putString("receiver_session_id", n4fVar.f);
        edit.putInt("device_capabilities", n4fVar.g);
        edit.putString("device_model_name", n4fVar.h);
        edit.putInt("analytics_session_start_type", n4fVar.j);
        edit.putBoolean("is_output_switcher_enabled", n4fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        n4f n4fVar;
        if (f()) {
            ne1 ne1Var = this.h;
            if (ne1Var != null) {
                hze.e("Must be called from the main thread.");
                castDevice = ne1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (n4fVar = this.g) != null) {
                    n4fVar.c = str;
                    n4fVar.g = castDevice.r;
                    n4fVar.h = castDevice.e;
                }
            }
            hze.h(this.g);
            return;
        }
        hg6 hg6Var = j;
        Log.w(hg6Var.a, hg6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        n4f n4fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        n4f n4fVar2 = new n4f(this.b);
        n4f.l++;
        this.g = n4fVar2;
        ne1 ne1Var = this.h;
        if (ne1Var != null && ne1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        n4fVar2.i = z;
        hg6 hg6Var = je1.l;
        hze.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        hze.h(je1Var);
        hze.e("Must be called from the main thread.");
        n4fVar2.b = je1Var.e.a;
        ne1 ne1Var2 = this.h;
        if (ne1Var2 == null) {
            castDevice = null;
        } else {
            hze.e("Must be called from the main thread.");
            castDevice = ne1Var2.k;
        }
        if (castDevice != null && (n4fVar = this.g) != null) {
            n4fVar.c = castDevice.x;
            n4fVar.g = castDevice.r;
            n4fVar.h = castDevice.e;
        }
        n4f n4fVar3 = this.g;
        hze.h(n4fVar3);
        ne1 ne1Var3 = this.h;
        if (ne1Var3 != null) {
            i = ne1Var3.e();
        }
        n4fVar3.j = i;
        hze.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        hg6 hg6Var = j;
        if (this.g == null) {
            hg6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        hg6 hg6Var2 = je1.l;
        hze.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        hze.h(je1Var);
        hze.e("Must be called from the main thread.");
        String str2 = je1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            hze.h(this.g);
            return true;
        }
        hg6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        hze.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
