package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class a6f {
    public static final ek6 j = new ek6("ApplicationAnalytics", null);
    public final bke a;
    public final nkd b;
    public final aef c;
    public final SharedPreferences f;
    public jaf g;
    public xe1 h;
    public boolean i;
    public final eh9 e = new eh9(Looper.getMainLooper(), (byte) 3);
    public final y1e d = new y1e(this, (byte) 2);

    public a6f(SharedPreferences sharedPreferences, bke bkeVar, nkd nkdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = bkeVar;
        this.b = nkdVar;
        this.c = new aef(str, bundle);
    }

    public static void a(a6f a6fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        a6fVar.c();
        a6fVar.a.a(a6fVar.c.a(a6fVar.g, i), 228);
        a6fVar.e.removeCallbacks(a6fVar.d);
        if (!a6fVar.i) {
            a6fVar.g = null;
        }
    }

    public static void b(a6f a6fVar) {
        jaf jafVar = a6fVar.g;
        SharedPreferences sharedPreferences = a6fVar.f;
        jafVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        jaf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", jafVar.b);
        edit.putString("receiver_metrics_id", jafVar.c);
        edit.putLong("analytics_session_id", jafVar.d);
        edit.putInt("event_sequence_number", jafVar.e);
        edit.putString("receiver_session_id", jafVar.f);
        edit.putInt("device_capabilities", jafVar.g);
        edit.putString("device_model_name", jafVar.h);
        edit.putInt("analytics_session_start_type", jafVar.j);
        edit.putBoolean("is_output_switcher_enabled", jafVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        jaf jafVar;
        if (f()) {
            xe1 xe1Var = this.h;
            if (xe1Var != null) {
                o5f.e("Must be called from the main thread.");
                castDevice = xe1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (jafVar = this.g) != null) {
                    jafVar.c = str;
                    jafVar.g = castDevice.r;
                    jafVar.h = castDevice.e;
                }
            }
            o5f.h(this.g);
            return;
        }
        ek6 ek6Var = j;
        Log.w(ek6Var.a, ek6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        jaf jafVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        jaf jafVar2 = new jaf(this.b);
        jaf.l++;
        this.g = jafVar2;
        xe1 xe1Var = this.h;
        if (xe1Var != null && xe1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        jafVar2.i = z;
        ek6 ek6Var = te1.l;
        o5f.e("Must be called from the main thread.");
        te1 te1Var = te1.n;
        o5f.h(te1Var);
        o5f.e("Must be called from the main thread.");
        jafVar2.b = te1Var.e.a;
        xe1 xe1Var2 = this.h;
        if (xe1Var2 == null) {
            castDevice = null;
        } else {
            o5f.e("Must be called from the main thread.");
            castDevice = xe1Var2.k;
        }
        if (castDevice != null && (jafVar = this.g) != null) {
            jafVar.c = castDevice.x;
            jafVar.g = castDevice.r;
            jafVar.h = castDevice.e;
        }
        jaf jafVar3 = this.g;
        o5f.h(jafVar3);
        xe1 xe1Var3 = this.h;
        if (xe1Var3 != null) {
            i = xe1Var3.e();
        }
        jafVar3.j = i;
        o5f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ek6 ek6Var = j;
        if (this.g == null) {
            ek6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ek6 ek6Var2 = te1.l;
        o5f.e("Must be called from the main thread.");
        te1 te1Var = te1.n;
        o5f.h(te1Var);
        o5f.e("Must be called from the main thread.");
        String str2 = te1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            o5f.h(this.g);
            return true;
        }
        ek6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        o5f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
