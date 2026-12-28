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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class ps0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public ps0(Context context, int i, long j) {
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

    public static ps0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        ps0 ps0Var = (ps0) hashMap.get(pair);
        if (ps0Var == null) {
            ps0 ps0Var2 = new ps0(context, i, j);
            hashMap.put(pair, ps0Var2);
            return ps0Var2;
        }
        return ps0Var;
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
            tg4.g(e, true);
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
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(this.a);
        }
        if (activity == null) {
            return nm.X(a.b);
        }
        return activity;
    }

    public final boolean f() {
        if (a() && this.e) {
            return true;
        }
        return false;
    }

    public final void h(final pv0 pv0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            pv0Var.a(bool, bool);
        } else if (a() && (this.d || this.e)) {
            pv0Var.a(Boolean.FALSE, Boolean.TRUE);
        } else {
            final boolean[] zArr = new boolean[1];
            int i = this.b;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
            SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, 2131753003, n6f.r(b2), n6f.r(b2)));
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = X2;
            os0 os0Var = new os0(this.a, b6f.h(i).f(), b2);
            int i2 = aje.F5;
            int v0 = aje.v0(null, i2, false);
            zeVar.f0 = os0Var;
            zeVar.g0 = v0;
            zeVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            if (!a() && (e = e()) != null && (!e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") || !e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(ki6.M0(2131752999, null), new ag(e2, zArr, pv0Var, (byte) 5));
            } else {
                alertDialog$Builder.j(ki6.M0(2131753005, null), new re(this) {
                    public final ps0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i3) {
                        byte b = r4;
                        pv0 pv0Var2 = pv0Var;
                        boolean[] zArr2 = zArr;
                        ps0 ps0Var = this.b;
                        ps0Var.getClass();
                        switch (b) {
                            case 0:
                                zArr2[0] = true;
                                if (!ps0Var.a()) {
                                    nuh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, pv0Var2, (byte) 6));
                                    return;
                                }
                                ps0Var.d = true;
                                ps0Var.e = true;
                                ps0Var.j();
                                Iterator it = ps0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                pv0Var2.a(bool2, bool2);
                                return;
                            default:
                                if (!zArr2[0]) {
                                    zArr2[0] = true;
                                    ps0Var.d = true;
                                    ps0Var.e = false;
                                    ps0Var.j();
                                    Iterator it2 = ps0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    pv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            alertDialog$Builder.g(ki6.M0(2131753004, null), new re(this) {
                public final ps0 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i3) {
                    byte b = r4;
                    pv0 pv0Var2 = pv0Var;
                    boolean[] zArr2 = zArr;
                    ps0 ps0Var = this.b;
                    ps0Var.getClass();
                    switch (b) {
                        case 0:
                            zArr2[0] = true;
                            if (!ps0Var.a()) {
                                nuh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, pv0Var2, (byte) 6));
                                return;
                            }
                            ps0Var.d = true;
                            ps0Var.e = true;
                            ps0Var.j();
                            Iterator it = ps0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            pv0Var2.a(bool2, bool2);
                            return;
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                ps0Var.d = true;
                                ps0Var.e = false;
                                ps0Var.j();
                                Iterator it2 = ps0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                pv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                return;
                            }
                            return;
                    }
                }
            });
            alertDialog$Builder.i(new ug(this, zArr, pv0Var, (byte) 3));
            alertDialog$Builder.o();
        }
    }

    public final void i(d8f d8fVar) {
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
                    Context context = LaunchActivity.N1;
                    if (context == null) {
                        context = a.b;
                    }
                    if (context != null) {
                        try {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            int i = aje.F5;
                            alertDialog$Builder.l(2131624140, 72, aje.v0(null, i, false), null);
                            alertDialog$Builder.m(i, null);
                            alertDialog$Builder.a.X = ki6.M0(2131749189, null);
                            alertDialog$Builder.j(ki6.M0(2131751083, null), new mi(context, (byte) 2));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    d8fVar.a(g(null));
                    return;
                }
                try {
                    ns0 ns0Var = new ns0(this, locationManager, r0, d8fVar);
                    LocationListener[] locationListenerArr = {ns0Var};
                    locationManager.requestLocationUpdates("gps", 1L, 0.0f, ns0Var);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    d8fVar.a(g(null));
                    return;
                }
            }
            d8fVar.a(g(location));
            return;
        }
        try {
            jSONObject.put("available", false);
        } catch (Exception e3) {
            tg4.g(e3, true);
        }
        d8fVar.a(jSONObject);
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(ss6.r(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final fw8 fw8Var) {
        this.d = true;
        if (z && !a()) {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, 2131753003, n6f.r(b2), n6f.r(b2)));
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = X2;
            os0 os0Var = new os0(this.a, b6f.h(i).f(), b2);
            int i2 = aje.F5;
            int v0 = aje.v0(null, i2, false);
            zeVar.f0 = os0Var;
            zeVar.g0 = v0;
            zeVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(ki6.M0(2131753005, null), new re(this) {
                    public final ps0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i3) {
                        byte b = r3;
                        fw8 fw8Var2 = fw8Var;
                        ps0 ps0Var = this.b;
                        switch (b) {
                            case 0:
                                if (!ps0Var.a()) {
                                    nuh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, fw8Var2, (byte) 7));
                                    return;
                                }
                                ps0Var.d = true;
                                ps0Var.e = true;
                                ps0Var.j();
                                Iterator it = ps0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                return;
                            default:
                                ps0Var.d = true;
                                ps0Var.e = false;
                                ps0Var.j();
                                Iterator it2 = ps0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                if (fw8Var2 != null) {
                                    fw8Var2.run();
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(ki6.M0(2131752999, null), new hg(e, (byte) 1));
            }
            alertDialog$Builder.g(ki6.M0(2131753004, null), new re(this) {
                public final ps0 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i3) {
                    byte b = r3;
                    fw8 fw8Var2 = fw8Var;
                    ps0 ps0Var = this.b;
                    switch (b) {
                        case 0:
                            if (!ps0Var.a()) {
                                nuh.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(ps0Var, fw8Var2, (byte) 7));
                                return;
                            }
                            ps0Var.d = true;
                            ps0Var.e = true;
                            ps0Var.j();
                            Iterator it = ps0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            return;
                        default:
                            ps0Var.d = true;
                            ps0Var.e = false;
                            ps0Var.j();
                            Iterator it2 = ps0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            if (fw8Var2 != null) {
                                fw8Var2.run();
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
            if (fw8Var != null) {
                fw8Var.run();
            }
        }
        j();
    }
}
