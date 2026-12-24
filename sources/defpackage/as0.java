package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class as0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public as0(Context context, int i, long j) {
        HashSet hashSet = new HashSet();
        this.f = hashSet;
        this.a = context;
        this.b = i;
        this.c = j;
        SharedPreferences sharedPreferences = context.getSharedPreferences("botlocation_" + i, 0);
        this.d = sharedPreferences.getBoolean(j + "_requested", false);
        boolean z = sharedPreferences.getBoolean(j + "_granted", false);
        this.e = z;
        if (z && !a()) {
            this.e = false;
            this.d = false;
            j();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    public static void b() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("botlocation_" + i, 0).edit().clear().apply();
        }
        g.clear();
    }

    public static as0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        as0 as0Var = (as0) hashMap.get(pair);
        if (as0Var == null) {
            as0 as0Var2 = new as0(context, i, j);
            hashMap.put(pair, as0Var2);
            return as0Var2;
        }
        return as0Var;
    }

    public static JSONObject g(Location location) {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        if (location != null) {
            z = true;
        } else {
            z = false;
        }
        try {
            jSONObject.put("available", z);
            if (location == null) {
                return jSONObject;
            }
            jSONObject.put("latitude", location.getLatitude());
            jSONObject.put("longitude", location.getLongitude());
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                jSONObject.put("horizontal_accuracy", location.getAccuracy());
            } else {
                jSONObject.put("horizontal_accuracy", (Object) null);
            }
            jSONObject.put("altitude", location.getAltitude());
            if (i >= 26) {
                jSONObject.put("vertical_accuracy", location.getVerticalAccuracyMeters());
            } else {
                jSONObject.put("vertical_accuracy", (Object) null);
            }
            jSONObject.put("course", location.getBearing());
            if (i >= 26) {
                jSONObject.put("course_accuracy", location.getBearingAccuracyDegrees());
            } else {
                jSONObject.put("course_accuracy", (Object) null);
            }
            jSONObject.put("speed", location.getSpeed());
            if (i >= 26) {
                jSONObject.put("speed_accuracy", location.getSpeedAccuracyMetersPerSecond());
                return jSONObject;
            }
            jSONObject.put("speed_accuracy", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            zf4.g(e, true);
            return jSONObject;
        }
    }

    public final boolean a() {
        Activity e = e();
        if (e != null) {
            if (e.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 || e.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c() {
        if (e() != null && e().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            return true;
        }
        return false;
    }

    public final Activity e() {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = bm.X(this.a);
        }
        if (activity == null) {
            return bm.X(a.b);
        }
        return activity;
    }

    public final boolean f() {
        if (a() && this.e) {
            return true;
        }
        return false;
    }

    public final void h(final dv0 dv0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            dv0Var.a(bool, bool);
        } else if (a() && (this.d || this.e)) {
            dv0Var.a(Boolean.FALSE, Boolean.TRUE);
        } else {
            final boolean[] zArr = new boolean[1];
            int i = this.b;
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
            SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, 2131753035, moc.r(Z1), moc.r(Z1)));
            de deVar = alertDialog$Builder.a;
            deVar.U = W2;
            zr0 zr0Var = new zr0(this.a, znc.h(i).f(), Z1);
            int i2 = p0c.F5;
            int v0 = p0c.v0(null, i2, false);
            deVar.c0 = zr0Var;
            deVar.d0 = v0;
            deVar.e0 = -1;
            alertDialog$Builder.m(i2, null);
            if (!a() && (e = e()) != null && (!e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") || !e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(wi6.M0(2131753031, null), new cf(e2, zArr, dv0Var, (byte) 5));
            } else {
                alertDialog$Builder.j(wi6.M0(2131753037, null), new vd(this) {
                    public final as0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar2, int i3) {
                        byte b = r4;
                        dv0 dv0Var2 = dv0Var;
                        boolean[] zArr2 = zArr;
                        as0 as0Var = this.b;
                        as0Var.getClass();
                        switch (b) {
                            case 0:
                                zArr2[0] = true;
                                if (!as0Var.a()) {
                                    iaf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(as0Var, dv0Var2, (byte) 5));
                                    return;
                                }
                                as0Var.d = true;
                                as0Var.e = true;
                                as0Var.j();
                                Iterator it = as0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                dv0Var2.a(bool2, bool2);
                                return;
                            default:
                                if (!zArr2[0]) {
                                    zArr2[0] = true;
                                    as0Var.d = true;
                                    as0Var.e = false;
                                    as0Var.j();
                                    Iterator it2 = as0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    dv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            alertDialog$Builder.g(wi6.M0(2131753036, null), new vd(this) {
                public final as0 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i3) {
                    byte b = r4;
                    dv0 dv0Var2 = dv0Var;
                    boolean[] zArr2 = zArr;
                    as0 as0Var = this.b;
                    as0Var.getClass();
                    switch (b) {
                        case 0:
                            zArr2[0] = true;
                            if (!as0Var.a()) {
                                iaf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(as0Var, dv0Var2, (byte) 5));
                                return;
                            }
                            as0Var.d = true;
                            as0Var.e = true;
                            as0Var.j();
                            Iterator it = as0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            dv0Var2.a(bool2, bool2);
                            return;
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                as0Var.d = true;
                                as0Var.e = false;
                                as0Var.j();
                                Iterator it2 = as0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                dv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                return;
                            }
                            return;
                    }
                }
            });
            alertDialog$Builder.i(new xf(this, zArr, dv0Var, (byte) 3));
            alertDialog$Builder.o();
        }
    }

    public final void i(cqc cqcVar) {
        JSONObject jSONObject = new JSONObject();
        if (this.e && a() && c()) {
            LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
            List<String> providers = locationManager.getProviders(true);
            Location location = null;
            for (int size = providers.size() - 1; size >= 0; size--) {
                location = locationManager.getLastKnownLocation(providers.get(size));
                if (location != null) {
                    break;
                }
            }
            if (location == null) {
                if (!locationManager.isProviderEnabled("gps")) {
                    Context context = LaunchActivity.L1;
                    if (context == null) {
                        context = a.b;
                    }
                    if (context != null) {
                        try {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            int i = p0c.F5;
                            alertDialog$Builder.l(2131624124, 72, p0c.v0(null, i, false), null);
                            alertDialog$Builder.m(i, null);
                            alertDialog$Builder.a.U = wi6.M0(2131749219, null);
                            alertDialog$Builder.j(wi6.M0(2131751116, null), new kh(context, (byte) 2));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                    cqcVar.a(g(null));
                    return;
                }
                try {
                    yr0 yr0Var = new yr0(this, locationManager, r0, cqcVar);
                    LocationListener[] locationListenerArr = {yr0Var};
                    locationManager.requestLocationUpdates("gps", 1L, 0.0f, yr0Var);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    cqcVar.a(g(null));
                    return;
                }
            }
            cqcVar.a(g(location));
            return;
        }
        try {
            jSONObject.put("available", false);
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
        cqcVar.a(jSONObject);
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(j47.p(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final vk8 vk8Var) {
        this.d = true;
        if (z && !a()) {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, 2131753035, moc.r(Z1), moc.r(Z1)));
            de deVar = alertDialog$Builder.a;
            deVar.U = W2;
            zr0 zr0Var = new zr0(this.a, znc.h(i).f(), Z1);
            int i2 = p0c.F5;
            int v0 = p0c.v0(null, i2, false);
            deVar.c0 = zr0Var;
            deVar.d0 = v0;
            deVar.e0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(wi6.M0(2131753037, null), new vd(this) {
                    public final as0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar2, int i3) {
                        byte b = r3;
                        vk8 vk8Var2 = vk8Var;
                        as0 as0Var = this.b;
                        switch (b) {
                            case 0:
                                if (!as0Var.a()) {
                                    iaf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(as0Var, vk8Var2, (byte) 6));
                                    return;
                                }
                                as0Var.d = true;
                                as0Var.e = true;
                                as0Var.j();
                                Iterator it = as0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                return;
                            default:
                                as0Var.d = true;
                                as0Var.e = false;
                                as0Var.j();
                                Iterator it2 = as0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                if (vk8Var2 != null) {
                                    vk8Var2.run();
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(wi6.M0(2131753031, null), new jf(e, (byte) 1));
            }
            alertDialog$Builder.g(wi6.M0(2131753036, null), new vd(this) {
                public final as0 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i3) {
                    byte b = r3;
                    vk8 vk8Var2 = vk8Var;
                    as0 as0Var = this.b;
                    switch (b) {
                        case 0:
                            if (!as0Var.a()) {
                                iaf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(as0Var, vk8Var2, (byte) 6));
                                return;
                            }
                            as0Var.d = true;
                            as0Var.e = true;
                            as0Var.j();
                            Iterator it = as0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            return;
                        default:
                            as0Var.d = true;
                            as0Var.e = false;
                            as0Var.j();
                            Iterator it2 = as0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            if (vk8Var2 != null) {
                                vk8Var2.run();
                                return;
                            }
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        } else {
            this.e = z;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (vk8Var != null) {
                vk8Var.run();
            }
        }
        j();
    }
}
