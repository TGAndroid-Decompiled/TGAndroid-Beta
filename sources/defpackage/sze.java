package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class sze {
    public static final mf6 j = new mf6("ApplicationAnalytics", null);
    public final tde a;
    public final fed b;
    public final s7f c;
    public final SharedPreferences f;
    public b4f g;
    public od1 h;
    public boolean i;
    public final jb9 e = new jb9(Looper.getMainLooper(), (byte) 3);
    public final ake d = new ake(this, (byte) 0);

    public sze(SharedPreferences sharedPreferences, tde tdeVar, fed fedVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = tdeVar;
        this.b = fedVar;
        this.c = new s7f(str, bundle);
    }

    public static void a(sze szeVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        szeVar.c();
        szeVar.a.a(szeVar.c.a(szeVar.g, i), 228);
        szeVar.e.removeCallbacks(szeVar.d);
        if (!szeVar.i) {
            szeVar.g = null;
        }
    }

    public static void b(sze szeVar) {
        b4f b4fVar = szeVar.g;
        SharedPreferences sharedPreferences = szeVar.f;
        b4fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        b4f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", b4fVar.b);
        edit.putString("receiver_metrics_id", b4fVar.c);
        edit.putLong("analytics_session_id", b4fVar.d);
        edit.putInt("event_sequence_number", b4fVar.e);
        edit.putString("receiver_session_id", b4fVar.f);
        edit.putInt("device_capabilities", b4fVar.g);
        edit.putString("device_model_name", b4fVar.h);
        edit.putInt("analytics_session_start_type", b4fVar.j);
        edit.putBoolean("is_output_switcher_enabled", b4fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        b4f b4fVar;
        if (f()) {
            od1 od1Var = this.h;
            if (od1Var != null) {
                vye.e("Must be called from the main thread.");
                castDevice = od1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (b4fVar = this.g) != null) {
                    b4fVar.c = str;
                    b4fVar.g = castDevice.r;
                    b4fVar.h = castDevice.e;
                }
            }
            vye.h(this.g);
            return;
        }
        mf6 mf6Var = j;
        Log.w(mf6Var.a, mf6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        b4f b4fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        b4f b4fVar2 = new b4f(this.b);
        b4f.l++;
        this.g = b4fVar2;
        od1 od1Var = this.h;
        if (od1Var != null && od1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        b4fVar2.i = z;
        mf6 mf6Var = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        vye.h(kd1Var);
        vye.e("Must be called from the main thread.");
        b4fVar2.b = kd1Var.e.a;
        od1 od1Var2 = this.h;
        if (od1Var2 == null) {
            castDevice = null;
        } else {
            vye.e("Must be called from the main thread.");
            castDevice = od1Var2.k;
        }
        if (castDevice != null && (b4fVar = this.g) != null) {
            b4fVar.c = castDevice.x;
            b4fVar.g = castDevice.r;
            b4fVar.h = castDevice.e;
        }
        b4f b4fVar3 = this.g;
        vye.h(b4fVar3);
        od1 od1Var3 = this.h;
        if (od1Var3 != null) {
            i = od1Var3.e();
        }
        b4fVar3.j = i;
        vye.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        mf6 mf6Var = j;
        if (this.g == null) {
            mf6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        mf6 mf6Var2 = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        vye.h(kd1Var);
        vye.e("Must be called from the main thread.");
        String str2 = kd1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            vye.h(this.g);
            return true;
        }
        mf6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        vye.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
