package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
public final class fif {
    public static final jq6 j = new jq6("ApplicationAnalytics", null);
    public final hwe a;
    public final wwd b;
    public final eqf c;
    public final SharedPreferences f;
    public nmf g;
    public rf1 h;
    public boolean i;
    public final yo9 e = new yo9(Looper.getMainLooper(), (byte) 3);
    public final cee d = new cee(this, (byte) 2);

    public fif(SharedPreferences sharedPreferences, hwe hweVar, wwd wwdVar, Bundle bundle, String str) {
        this.f = sharedPreferences;
        this.a = hweVar;
        this.b = wwdVar;
        this.c = new eqf(str, bundle);
    }

    public static void a(fif fifVar, int i) {
        j.b("log session ended with error = %d", Integer.valueOf(i));
        fifVar.c();
        fifVar.a.a(fifVar.c.a(fifVar.g, i), 228);
        fifVar.e.removeCallbacks(fifVar.d);
        if (!fifVar.i) {
            fifVar.g = null;
        }
    }

    public static void b(fif fifVar) {
        nmf nmfVar = fifVar.g;
        SharedPreferences sharedPreferences = fifVar.f;
        nmfVar.getClass();
        if (sharedPreferences == null) {
            return;
        }
        nmf.k.b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", nmfVar.b);
        edit.putString("receiver_metrics_id", nmfVar.c);
        edit.putLong("analytics_session_id", nmfVar.d);
        edit.putInt("event_sequence_number", nmfVar.e);
        edit.putString("receiver_session_id", nmfVar.f);
        edit.putInt("device_capabilities", nmfVar.g);
        edit.putString("device_model_name", nmfVar.h);
        edit.putInt("analytics_session_start_type", nmfVar.j);
        edit.putBoolean("is_output_switcher_enabled", nmfVar.i);
        edit.apply();
    }

    public final void c() {
        CastDevice castDevice;
        nmf nmfVar;
        if (f()) {
            rf1 rf1Var = this.h;
            if (rf1Var != null) {
                mif.e("Must be called from the main thread.");
                castDevice = rf1Var.k;
            } else {
                castDevice = null;
            }
            if (castDevice != null) {
                String str = castDevice.x;
                if (!TextUtils.equals(this.g.c, str) && (nmfVar = this.g) != null) {
                    nmfVar.c = str;
                    nmfVar.g = castDevice.r;
                    nmfVar.h = castDevice.e;
                }
            }
            mif.h(this.g);
            return;
        }
        jq6 jq6Var = j;
        Log.w(jq6Var.a, jq6Var.d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
        d();
    }

    public final void d() {
        boolean z;
        CastDevice castDevice;
        nmf nmfVar;
        int i = 0;
        j.b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        nmf nmfVar2 = new nmf(this.b);
        nmf.l++;
        this.g = nmfVar2;
        rf1 rf1Var = this.h;
        if (rf1Var != null && rf1Var.g.f) {
            z = true;
        } else {
            z = false;
        }
        nmfVar2.i = z;
        jq6 jq6Var = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        mif.h(nf1Var);
        mif.e("Must be called from the main thread.");
        nmfVar2.b = nf1Var.e.a;
        rf1 rf1Var2 = this.h;
        if (rf1Var2 == null) {
            castDevice = null;
        } else {
            mif.e("Must be called from the main thread.");
            castDevice = rf1Var2.k;
        }
        if (castDevice != null && (nmfVar = this.g) != null) {
            nmfVar.c = castDevice.x;
            nmfVar.g = castDevice.r;
            nmfVar.h = castDevice.e;
        }
        nmf nmfVar3 = this.g;
        mif.h(nmfVar3);
        rf1 rf1Var3 = this.h;
        if (rf1Var3 != null) {
            i = rf1Var3.e();
        }
        nmfVar3.j = i;
        mif.h(this.g);
    }

    public final void e() {
        this.e.postDelayed(this.d, 300000L);
    }

    public final boolean f() {
        String str;
        jq6 jq6Var = j;
        if (this.g == null) {
            jq6Var.b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        jq6 jq6Var2 = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        mif.h(nf1Var);
        mif.e("Must be called from the main thread.");
        String str2 = nf1Var.e.a;
        if (str2 != null && (str = this.g.b) != null && TextUtils.equals(str, str2)) {
            mif.h(this.g);
            return true;
        }
        jq6Var.b("The analytics session doesn't match the application ID %s", str2);
        return false;
    }

    public final boolean g(String str) {
        String str2;
        if (!f()) {
            return false;
        }
        mif.h(this.g);
        if (str != null && (str2 = this.g.f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        j.b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
