package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class r5f {
    public static final dk6 j = new dk6("ApplicationAnalytics", null);
    public final uje a;
    public final fkd b;
    public final sdf c;
    public final SharedPreferences f;
    public aaf g;
    public we1 h;
    public boolean i;
    public final vg9 e = new vg9(Looper.getMainLooper(), (byte) 3);
    public final r1e d = new r1e(this, (byte) 1);

    public r5f(SharedPreferences sharedPreferences, uje ujeVar, fkd fkdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = ujeVar;
        this.b = fkdVar;
        this.c = new sdf(str, bundle);
    }

    public static void a(r5f r5fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        r5fVar.c();
        r5fVar.a.a(r5fVar.c.a(r5fVar.g, i), 228);
        r5fVar.e.removeCallbacks(r5fVar.d);
        if (!r5fVar.i) {
            r5fVar.g = null;
        }
    }

    public static void b(r5f r5fVar) {
        aaf aafVar = r5fVar.g;
        SharedPreferences sharedPreferences = r5fVar.f;
        aafVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        aaf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", aafVar.b);
        edit.putString("receiver_metrics_id", aafVar.c);
        edit.putLong("analytics_session_id", aafVar.d);
        edit.putInt("event_sequence_number", aafVar.e);
        edit.putString("receiver_session_id", aafVar.f);
        edit.putInt("device_capabilities", aafVar.g);
        edit.putString("device_model_name", aafVar.h);
        edit.putInt("analytics_session_start_type", aafVar.j);
        edit.putBoolean("is_output_switcher_enabled", aafVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        aaf aafVar;
        if (f()) {
            we1 we1Var = this.h;
            if (we1Var != null) {
                f5f.e("Must be called from the main thread.");
                castDevice = we1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (aafVar = this.g) != null) {
                    aafVar.c = str;
                    aafVar.g = castDevice.r;
                    aafVar.h = castDevice.e;
                }
            }
            f5f.h(this.g);
            return;
        }
        dk6 dk6Var = j;
        Log.w(dk6Var.a, dk6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        aaf aafVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        aaf aafVar2 = new aaf(this.b);
        aaf.l++;
        this.g = aafVar2;
        we1 we1Var = this.h;
        if (we1Var != null && we1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        aafVar2.i = z;
        dk6 dk6Var = se1.l;
        f5f.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        f5f.h(se1Var);
        f5f.e("Must be called from the main thread.");
        aafVar2.b = se1Var.e.a;
        we1 we1Var2 = this.h;
        if (we1Var2 == null) {
            castDevice = null;
        } else {
            f5f.e("Must be called from the main thread.");
            castDevice = we1Var2.k;
        }
        if (castDevice != null && (aafVar = this.g) != null) {
            aafVar.c = castDevice.x;
            aafVar.g = castDevice.r;
            aafVar.h = castDevice.e;
        }
        aaf aafVar3 = this.g;
        f5f.h(aafVar3);
        we1 we1Var3 = this.h;
        if (we1Var3 != null) {
            i = we1Var3.e();
        }
        aafVar3.j = i;
        f5f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        dk6 dk6Var = j;
        if (this.g == null) {
            dk6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        dk6 dk6Var2 = se1.l;
        f5f.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        f5f.h(se1Var);
        f5f.e("Must be called from the main thread.");
        String str2 = se1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            f5f.h(this.g);
            return true;
        }
        dk6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        f5f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
