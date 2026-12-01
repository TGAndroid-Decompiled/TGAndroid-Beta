package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class o2f {
    public static final oh6 j = new oh6("ApplicationAnalytics", null);
    public final qge a;
    public final bhd b;
    public final naf c;
    public final SharedPreferences f;
    public w6f g;
    public ae1 h;
    public boolean i;
    public final vd9 e = new vd9(Looper.getMainLooper(), (byte) 3);
    public final and d = new and(this, (byte) 3);

    public o2f(SharedPreferences sharedPreferences, qge qgeVar, bhd bhdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = qgeVar;
        this.b = bhdVar;
        this.c = new naf(str, bundle);
    }

    public static void a(o2f o2fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        o2fVar.c();
        o2fVar.a.a(o2fVar.c.a(o2fVar.g, i), 228);
        o2fVar.e.removeCallbacks(o2fVar.d);
        if (!o2fVar.i) {
            o2fVar.g = null;
        }
    }

    public static void b(o2f o2fVar) {
        w6f w6fVar = o2fVar.g;
        SharedPreferences sharedPreferences = o2fVar.f;
        w6fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        w6f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", w6fVar.b);
        edit.putString("receiver_metrics_id", w6fVar.c);
        edit.putLong("analytics_session_id", w6fVar.d);
        edit.putInt("event_sequence_number", w6fVar.e);
        edit.putString("receiver_session_id", w6fVar.f);
        edit.putInt("device_capabilities", w6fVar.g);
        edit.putString("device_model_name", w6fVar.h);
        edit.putInt("analytics_session_start_type", w6fVar.j);
        edit.putBoolean("is_output_switcher_enabled", w6fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        w6f w6fVar;
        if (f()) {
            ae1 ae1Var = this.h;
            if (ae1Var != null) {
                x1f.e("Must be called from the main thread.");
                castDevice = ae1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (w6fVar = this.g) != null) {
                    w6fVar.c = str;
                    w6fVar.g = castDevice.r;
                    w6fVar.h = castDevice.e;
                }
            }
            x1f.h(this.g);
            return;
        }
        oh6 oh6Var = j;
        Log.w(oh6Var.a, oh6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        w6f w6fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        w6f w6fVar2 = new w6f(this.b);
        w6f.l++;
        this.g = w6fVar2;
        ae1 ae1Var = this.h;
        if (ae1Var != null && ae1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        w6fVar2.i = z;
        oh6 oh6Var = wd1.l;
        x1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        x1f.h(wd1Var);
        x1f.e("Must be called from the main thread.");
        w6fVar2.b = wd1Var.e.a;
        ae1 ae1Var2 = this.h;
        if (ae1Var2 == null) {
            castDevice = null;
        } else {
            x1f.e("Must be called from the main thread.");
            castDevice = ae1Var2.k;
        }
        if (castDevice != null && (w6fVar = this.g) != null) {
            w6fVar.c = castDevice.x;
            w6fVar.g = castDevice.r;
            w6fVar.h = castDevice.e;
        }
        w6f w6fVar3 = this.g;
        x1f.h(w6fVar3);
        ae1 ae1Var3 = this.h;
        if (ae1Var3 != null) {
            i = ae1Var3.e();
        }
        w6fVar3.j = i;
        x1f.h(this.g);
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
        x1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        x1f.h(wd1Var);
        x1f.e("Must be called from the main thread.");
        String str2 = wd1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            x1f.h(this.g);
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
        x1f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
