package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class fuh {
    public static final el6 j = new el6("ApplicationAnalytics", null);
    public final j8h a;
    public final y8g b;
    public final f2i c;
    public final SharedPreferences f;
    public oyh g;
    public cf1 h;
    public boolean i;
    public final gh9 e = new gh9(Looper.getMainLooper(), (byte) 3);
    public final u5g d = new u5g(this, (byte) 7);

    public fuh(SharedPreferences sharedPreferences, j8h j8hVar, y8g y8gVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = j8hVar;
        this.b = y8gVar;
        this.c = new f2i(str, bundle);
    }

    public static void a(fuh fuhVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        fuhVar.c();
        fuhVar.a.a(fuhVar.c.a(fuhVar.g, i), 228);
        fuhVar.e.removeCallbacks(fuhVar.d);
        if (!fuhVar.i) {
            fuhVar.g = null;
        }
    }

    public static void b(fuh fuhVar) {
        oyh oyhVar = fuhVar.g;
        SharedPreferences sharedPreferences = fuhVar.f;
        oyhVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        oyh.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", oyhVar.b);
        edit.putString("receiver_metrics_id", oyhVar.c);
        edit.putLong("analytics_session_id", oyhVar.d);
        edit.putInt("event_sequence_number", oyhVar.e);
        edit.putString("receiver_session_id", oyhVar.f);
        edit.putInt("device_capabilities", oyhVar.g);
        edit.putString("device_model_name", oyhVar.h);
        edit.putInt("analytics_session_start_type", oyhVar.j);
        edit.putBoolean("is_output_switcher_enabled", oyhVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        oyh oyhVar;
        if (f()) {
            cf1 cf1Var = this.h;
            if (cf1Var != null) {
                dvh.e("Must be called from the main thread.");
                castDevice = cf1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (oyhVar = this.g) != null) {
                    oyhVar.c = str;
                    oyhVar.g = castDevice.r;
                    oyhVar.h = castDevice.e;
                }
            }
            dvh.h(this.g);
            return;
        }
        el6 el6Var = j;
        Log.w(el6Var.a, el6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        oyh oyhVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        oyh oyhVar2 = new oyh(this.b);
        oyh.l++;
        this.g = oyhVar2;
        cf1 cf1Var = this.h;
        if (cf1Var != null && cf1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        oyhVar2.i = z;
        el6 el6Var = ye1.l;
        dvh.e("Must be called from the main thread.");
        ye1 ye1Var = ye1.n;
        dvh.h(ye1Var);
        dvh.e("Must be called from the main thread.");
        oyhVar2.b = ye1Var.e.a;
        cf1 cf1Var2 = this.h;
        if (cf1Var2 == null) {
            castDevice = null;
        } else {
            dvh.e("Must be called from the main thread.");
            castDevice = cf1Var2.k;
        }
        if (castDevice != null && (oyhVar = this.g) != null) {
            oyhVar.c = castDevice.x;
            oyhVar.g = castDevice.r;
            oyhVar.h = castDevice.e;
        }
        oyh oyhVar3 = this.g;
        dvh.h(oyhVar3);
        cf1 cf1Var3 = this.h;
        if (cf1Var3 != null) {
            i = cf1Var3.e();
        }
        oyhVar3.j = i;
        dvh.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        el6 el6Var = j;
        if (this.g == null) {
            el6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        el6 el6Var2 = ye1.l;
        dvh.e("Must be called from the main thread.");
        ye1 ye1Var = ye1.n;
        dvh.h(ye1Var);
        dvh.e("Must be called from the main thread.");
        String str2 = ye1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            dvh.h(this.g);
            return true;
        }
        el6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        dvh.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
