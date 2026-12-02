package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class m3f {
    public static final ji6 j = new ji6("ApplicationAnalytics", null);
    public final phe a;
    public final aid b;
    public final nbf c;
    public final SharedPreferences f;
    public v7f g;
    public me1 h;
    public boolean i;
    public final le9 e = new le9(Looper.getMainLooper(), (byte) 3);
    public final aod d = new aod(this, (byte) 3);

    public m3f(SharedPreferences sharedPreferences, phe pheVar, aid aidVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = pheVar;
        this.b = aidVar;
        this.c = new nbf(str, bundle);
    }

    public static void a(m3f m3fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        m3fVar.c();
        m3fVar.a.a(m3fVar.c.a(m3fVar.g, i), 228);
        m3fVar.e.removeCallbacks(m3fVar.d);
        if (!m3fVar.i) {
            m3fVar.g = null;
        }
    }

    public static void b(m3f m3fVar) {
        v7f v7fVar = m3fVar.g;
        SharedPreferences sharedPreferences = m3fVar.f;
        v7fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        v7f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", v7fVar.b);
        edit.putString("receiver_metrics_id", v7fVar.c);
        edit.putLong("analytics_session_id", v7fVar.d);
        edit.putInt("event_sequence_number", v7fVar.e);
        edit.putString("receiver_session_id", v7fVar.f);
        edit.putInt("device_capabilities", v7fVar.g);
        edit.putString("device_model_name", v7fVar.h);
        edit.putInt("analytics_session_start_type", v7fVar.j);
        edit.putBoolean("is_output_switcher_enabled", v7fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        v7f v7fVar;
        if (f()) {
            me1 me1Var = this.h;
            if (me1Var != null) {
                v2f.e("Must be called from the main thread.");
                castDevice = me1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (v7fVar = this.g) != null) {
                    v7fVar.c = str;
                    v7fVar.g = castDevice.r;
                    v7fVar.h = castDevice.e;
                }
            }
            v2f.h(this.g);
            return;
        }
        ji6 ji6Var = j;
        Log.w(ji6Var.a, ji6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        v7f v7fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        v7f v7fVar2 = new v7f(this.b);
        v7f.l++;
        this.g = v7fVar2;
        me1 me1Var = this.h;
        if (me1Var != null && me1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        v7fVar2.i = z;
        ji6 ji6Var = ie1.l;
        v2f.e("Must be called from the main thread.");
        ie1 ie1Var = ie1.n;
        v2f.h(ie1Var);
        v2f.e("Must be called from the main thread.");
        v7fVar2.b = ie1Var.e.a;
        me1 me1Var2 = this.h;
        if (me1Var2 == null) {
            castDevice = null;
        } else {
            v2f.e("Must be called from the main thread.");
            castDevice = me1Var2.k;
        }
        if (castDevice != null && (v7fVar = this.g) != null) {
            v7fVar.c = castDevice.x;
            v7fVar.g = castDevice.r;
            v7fVar.h = castDevice.e;
        }
        v7f v7fVar3 = this.g;
        v2f.h(v7fVar3);
        me1 me1Var3 = this.h;
        if (me1Var3 != null) {
            i = me1Var3.e();
        }
        v7fVar3.j = i;
        v2f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ji6 ji6Var = j;
        if (this.g == null) {
            ji6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ji6 ji6Var2 = ie1.l;
        v2f.e("Must be called from the main thread.");
        ie1 ie1Var = ie1.n;
        v2f.h(ie1Var);
        v2f.e("Must be called from the main thread.");
        String str2 = ie1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            v2f.h(this.g);
            return true;
        }
        ji6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        v2f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
