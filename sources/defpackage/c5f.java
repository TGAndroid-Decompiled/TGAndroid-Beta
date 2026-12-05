package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class c5f {
    public static final ui6 j = new ui6("ApplicationAnalytics", null);
    public final dje a;
    public final ojd b;
    public final bdf c;
    public final SharedPreferences f;
    public k9f g;
    public ne1 h;
    public boolean i;
    public final qf9 e = new qf9(Looper.getMainLooper(), (byte) 3);
    public final ppd d = new ppd(this, (byte) 3);

    public c5f(SharedPreferences sharedPreferences, dje djeVar, ojd ojdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = djeVar;
        this.b = ojdVar;
        this.c = new bdf(str, bundle);
    }

    public static void a(c5f c5fVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        c5fVar.c();
        c5fVar.a.a(c5fVar.c.a(c5fVar.g, i), 228);
        c5fVar.e.removeCallbacks(c5fVar.d);
        if (!c5fVar.i) {
            c5fVar.g = null;
        }
    }

    public static void b(c5f c5fVar) {
        k9f k9fVar = c5fVar.g;
        SharedPreferences sharedPreferences = c5fVar.f;
        k9fVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        k9f.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", k9fVar.b);
        edit.putString("receiver_metrics_id", k9fVar.c);
        edit.putLong("analytics_session_id", k9fVar.d);
        edit.putInt("event_sequence_number", k9fVar.e);
        edit.putString("receiver_session_id", k9fVar.f);
        edit.putInt("device_capabilities", k9fVar.g);
        edit.putString("device_model_name", k9fVar.h);
        edit.putInt("analytics_session_start_type", k9fVar.j);
        edit.putBoolean("is_output_switcher_enabled", k9fVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        k9f k9fVar;
        if (f()) {
            ne1 ne1Var = this.h;
            if (ne1Var != null) {
                n4f.e("Must be called from the main thread.");
                castDevice = ne1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (k9fVar = this.g) != null) {
                    k9fVar.c = str;
                    k9fVar.g = castDevice.r;
                    k9fVar.h = castDevice.e;
                }
            }
            n4f.h(this.g);
            return;
        }
        ui6 ui6Var = j;
        Log.w(ui6Var.a, ui6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        k9f k9fVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        k9f k9fVar2 = new k9f(this.b);
        k9f.l++;
        this.g = k9fVar2;
        ne1 ne1Var = this.h;
        if (ne1Var != null && ne1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        k9fVar2.i = z;
        ui6 ui6Var = je1.l;
        n4f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        n4f.h(je1Var);
        n4f.e("Must be called from the main thread.");
        k9fVar2.b = je1Var.e.a;
        ne1 ne1Var2 = this.h;
        if (ne1Var2 == null) {
            castDevice = null;
        } else {
            n4f.e("Must be called from the main thread.");
            castDevice = ne1Var2.k;
        }
        if (castDevice != null && (k9fVar = this.g) != null) {
            k9fVar.c = castDevice.x;
            k9fVar.g = castDevice.r;
            k9fVar.h = castDevice.e;
        }
        k9f k9fVar3 = this.g;
        n4f.h(k9fVar3);
        ne1 ne1Var3 = this.h;
        if (ne1Var3 != null) {
            i = ne1Var3.e();
        }
        k9fVar3.j = i;
        n4f.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        ui6 ui6Var = j;
        if (this.g == null) {
            ui6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        ui6 ui6Var2 = je1.l;
        n4f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        n4f.h(je1Var);
        n4f.e("Must be called from the main thread.");
        String str2 = je1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            n4f.h(this.g);
            return true;
        }
        ui6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        n4f.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
