package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class gbf {
    public static final ql6 j = new ql6("ApplicationAnalytics", null);
    public final jpe a;
    public final upd b;
    public final gjf c;
    public final SharedPreferences f;
    public pff g;
    public we1 h;
    public boolean i;
    public final yj9 e = new yj9(Looper.getMainLooper(), (byte) 3);
    public final uvd d = new uvd(this, (byte) 3);

    public gbf(SharedPreferences sharedPreferences, jpe jpeVar, upd updVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = jpeVar;
        this.b = updVar;
        this.c = new gjf(str, bundle);
    }

    public static void a(gbf gbfVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        gbfVar.c();
        gbfVar.a.a(gbfVar.c.a(gbfVar.g, i), 228);
        gbfVar.e.removeCallbacks(gbfVar.d);
        if (!gbfVar.i) {
            gbfVar.g = null;
        }
    }

    public static void b(gbf gbfVar) {
        pff pffVar = gbfVar.g;
        SharedPreferences sharedPreferences = gbfVar.f;
        pffVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        pff.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", pffVar.b);
        edit.putString("receiver_metrics_id", pffVar.c);
        edit.putLong("analytics_session_id", pffVar.d);
        edit.putInt("event_sequence_number", pffVar.e);
        edit.putString("receiver_session_id", pffVar.f);
        edit.putInt("device_capabilities", pffVar.g);
        edit.putString("device_model_name", pffVar.h);
        edit.putInt("analytics_session_start_type", pffVar.j);
        edit.putBoolean("is_output_switcher_enabled", pffVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        pff pffVar;
        if (f()) {
            we1 we1Var = this.h;
            if (we1Var != null) {
                raf.e("Must be called from the main thread.");
                castDevice = we1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (pffVar = this.g) != null) {
                    pffVar.c = str;
                    pffVar.g = castDevice.r;
                    pffVar.h = castDevice.e;
                }
            }
            raf.h(this.g);
            return;
        }
        ql6 ql6Var = j;
        Log.w(ql6Var.a, ql6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        pff pffVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        pff pffVar2 = new pff(this.b);
        pff.l++;
        this.g = pffVar2;
        we1 we1Var = this.h;
        if (we1Var != null && we1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        pffVar2.i = z;
        ql6 ql6Var = se1.l;
        raf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        raf.h(se1Var);
        raf.e("Must be called from the main thread.");
        pffVar2.b = se1Var.e.a;
        we1 we1Var2 = this.h;
        if (we1Var2 == null) {
            castDevice = null;
        } else {
            raf.e("Must be called from the main thread.");
            castDevice = we1Var2.k;
        }
        if (castDevice != null && (pffVar = this.g) != null) {
            pffVar.c = castDevice.x;
            pffVar.g = castDevice.r;
            pffVar.h = castDevice.e;
        }
        pff pffVar3 = this.g;
        raf.h(pffVar3);
        we1 we1Var3 = this.h;
        if (we1Var3 != null) {
            i = we1Var3.e();
        }
        pffVar3.j = i;
        raf.h(this.g);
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
        raf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        raf.h(se1Var);
        raf.e("Must be called from the main thread.");
        String str2 = se1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            raf.h(this.g);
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
        raf.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
