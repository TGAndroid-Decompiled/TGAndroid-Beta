package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class l3f {
    public static final ki6 j = new ki6("ApplicationAnalytics", null);
    public final ohe a;
    public final zhd b;
    public final mbf c;
    public final SharedPreferences f;
    public u7f g;
    public ne1 h;
    public boolean i;
    public final le9 e = new le9(Looper.getMainLooper(), (byte) 3);
    public final znd d = new znd(this, (byte) 3);

    public l3f(SharedPreferences sharedPreferences, ohe oheVar, zhd zhdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = oheVar;
        this.b = zhdVar;
        this.c = new mbf(str, bundle);
    }

    public static void a(l3f l3fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        l3fVar.c();
        l3fVar.a.a(l3fVar.c.a(l3fVar.g, i), 228);
        l3fVar.e.removeCallbacks(l3fVar.d);
        if (!l3fVar.i) {
            l3fVar.g = null;
        }
    }

    public static void b(l3f l3fVar) {
        u7f u7fVar = l3fVar.g;
        SharedPreferences sharedPreferences = l3fVar.f;
        u7fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        u7f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", u7fVar.b);
        edit.putString("receiver_metrics_id", u7fVar.c);
        edit.putLong("analytics_session_id", u7fVar.d);
        edit.putInt("event_sequence_number", u7fVar.e);
        edit.putString("receiver_session_id", u7fVar.f);
        edit.putInt("device_capabilities", u7fVar.g);
        edit.putString("device_model_name", u7fVar.h);
        edit.putInt("analytics_session_start_type", u7fVar.j);
        edit.putBoolean("is_output_switcher_enabled", u7fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        u7f u7fVar;
        if (f()) {
            ne1 ne1Var = this.h;
            if (ne1Var != null) {
                u2f.e("Must be called from the main thread.");
                castDevice = ne1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (u7fVar = this.g) != null) {
                    u7fVar.c = str;
                    u7fVar.g = castDevice.r;
                    u7fVar.h = castDevice.e;
                }
            }
            u2f.h(this.g);
            return;
        }
        ki6 ki6Var = j;
        Log.w(ki6Var.a, ki6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        u7f u7fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        u7f u7fVar2 = new u7f(this.b);
        u7f.l++;
        this.g = u7fVar2;
        ne1 ne1Var = this.h;
        if (ne1Var != null && ne1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        u7fVar2.i = z;
        ki6 ki6Var = je1.l;
        u2f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        u2f.h(je1Var);
        u2f.e("Must be called from the main thread.");
        u7fVar2.b = je1Var.e.a;
        ne1 ne1Var2 = this.h;
        if (ne1Var2 == null) {
            castDevice = null;
        } else {
            u2f.e("Must be called from the main thread.");
            castDevice = ne1Var2.k;
        }
        if (castDevice != null && (u7fVar = this.g) != null) {
            u7fVar.c = castDevice.x;
            u7fVar.g = castDevice.r;
            u7fVar.h = castDevice.e;
        }
        u7f u7fVar3 = this.g;
        u2f.h(u7fVar3);
        ne1 ne1Var3 = this.h;
        if (ne1Var3 != null) {
            i = ne1Var3.e();
        }
        u7fVar3.j = i;
        u2f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ki6 ki6Var = j;
        if (this.g == null) {
            ki6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ki6 ki6Var2 = je1.l;
        u2f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        u2f.h(je1Var);
        u2f.e("Must be called from the main thread.");
        String str2 = je1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            u2f.h(this.g);
            return true;
        }
        ki6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        u2f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
