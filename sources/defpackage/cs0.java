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
public final class cs0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public cs0(Context context, int i, long j) {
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

    public static cs0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        cs0 cs0Var = (cs0) hashMap.get(pair);
        if (cs0Var == null) {
            cs0 cs0Var2 = new cs0(context, i, j);
            hashMap.put(pair, cs0Var2);
            return cs0Var2;
        }
        return cs0Var;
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
            bg4.g(e, true);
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
        Activity activity = LaunchActivity.I1;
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

    public final void h(final hv0 hv0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            hv0Var.a(bool, bool);
        } else if (a() && (this.d || this.e)) {
            hv0Var.a(Boolean.FALSE, Boolean.TRUE);
        } else {
            final boolean[] zArr = new boolean[1];
            int i = this.b;
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
            SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, 2131753035, rlc.r(X1), rlc.r(X1)));
            de deVar = alertDialog$Builder.a;
            deVar.U = V2;
            bs0 bs0Var = new bs0(this.a, dlc.h(i).f(), X1);
            int i2 = cyb.F5;
            int v0 = cyb.v0(null, i2, false);
            deVar.c0 = bs0Var;
            deVar.d0 = v0;
            deVar.e0 = -1;
            alertDialog$Builder.m(i2, null);
            if (!a() && (e = e()) != null && (!e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") || !e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(hi6.M0(2131753031, null), new cf(e2, zArr, hv0Var, (byte) 5));
            } else {
                alertDialog$Builder.j(hi6.M0(2131753037, null), new vd(this) {
                    public final cs0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(de deVar2, int i3) {
                        byte b = r4;
                        hv0 hv0Var2 = hv0Var;
                        boolean[] zArr2 = zArr;
                        cs0 cs0Var = this.b;
                        cs0Var.getClass();
                        switch (b) {
                            case 0:
                                zArr2[0] = true;
                                if (!cs0Var.a()) {
                                    x6f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(cs0Var, hv0Var2, (byte) 5));
                                    return;
                                }
                                cs0Var.d = true;
                                cs0Var.e = true;
                                cs0Var.j();
                                Iterator it = cs0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                hv0Var2.a(bool2, bool2);
                                return;
                            default:
                                if (!zArr2[0]) {
                                    zArr2[0] = true;
                                    cs0Var.d = true;
                                    cs0Var.e = false;
                                    cs0Var.j();
                                    Iterator it2 = cs0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    hv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            alertDialog$Builder.g(hi6.M0(2131753036, null), new vd(this) {
                public final cs0 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i3) {
                    byte b = r4;
                    hv0 hv0Var2 = hv0Var;
                    boolean[] zArr2 = zArr;
                    cs0 cs0Var = this.b;
                    cs0Var.getClass();
                    switch (b) {
                        case 0:
                            zArr2[0] = true;
                            if (!cs0Var.a()) {
                                x6f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(cs0Var, hv0Var2, (byte) 5));
                                return;
                            }
                            cs0Var.d = true;
                            cs0Var.e = true;
                            cs0Var.j();
                            Iterator it = cs0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            hv0Var2.a(bool2, bool2);
                            return;
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                cs0Var.d = true;
                                cs0Var.e = false;
                                cs0Var.j();
                                Iterator it2 = cs0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                hv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                return;
                            }
                            return;
                    }
                }
            });
            alertDialog$Builder.i(new xf(this, zArr, hv0Var, (byte) 3));
            alertDialog$Builder.o();
        }
    }

    public final void i(xmc xmcVar) {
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
                    Context context = LaunchActivity.I1;
                    if (context == null) {
                        context = a.b;
                    }
                    if (context != null) {
                        try {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            int i = cyb.F5;
                            alertDialog$Builder.l(2131624123, 72, cyb.v0(null, i, false), null);
                            alertDialog$Builder.m(i, null);
                            alertDialog$Builder.a.U = hi6.M0(2131749268, null);
                            alertDialog$Builder.j(hi6.M0(2131751119, null), new kh(context, (byte) 2));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                    }
                    xmcVar.a(g(null));
                    return;
                }
                try {
                    as0 as0Var = new as0(this, locationManager, r0, xmcVar);
                    LocationListener[] locationListenerArr = {as0Var};
                    locationManager.requestLocationUpdates("gps", 1L, 0.0f, as0Var);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    xmcVar.a(g(null));
                    return;
                }
            }
            xmcVar.a(g(location));
            return;
        }
        try {
            jSONObject.put("available", false);
        } catch (Exception e3) {
            bg4.g(e3, true);
        }
        xmcVar.a(jSONObject);
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(d37.p(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final el8 el8Var) {
        this.d = true;
        if (z && !a()) {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, 2131753035, rlc.r(X1), rlc.r(X1)));
            de deVar = alertDialog$Builder.a;
            deVar.U = V2;
            bs0 bs0Var = new bs0(this.a, dlc.h(i).f(), X1);
            int i2 = cyb.F5;
            int v0 = cyb.v0(null, i2, false);
            deVar.c0 = bs0Var;
            deVar.d0 = v0;
            deVar.e0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(hi6.M0(2131753037, null), new vd(this) {
                    public final cs0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(de deVar2, int i3) {
                        byte b = r3;
                        el8 el8Var2 = el8Var;
                        cs0 cs0Var = this.b;
                        switch (b) {
                            case 0:
                                if (!cs0Var.a()) {
                                    x6f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(cs0Var, el8Var2, (byte) 6));
                                    return;
                                }
                                cs0Var.d = true;
                                cs0Var.e = true;
                                cs0Var.j();
                                Iterator it = cs0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                return;
                            default:
                                cs0Var.d = true;
                                cs0Var.e = false;
                                cs0Var.j();
                                Iterator it2 = cs0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                if (el8Var2 != null) {
                                    el8Var2.run();
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(hi6.M0(2131753031, null), new jf(e, (byte) 1));
            }
            alertDialog$Builder.g(hi6.M0(2131753036, null), new vd(this) {
                public final cs0 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i3) {
                    byte b = r3;
                    el8 el8Var2 = el8Var;
                    cs0 cs0Var = this.b;
                    switch (b) {
                        case 0:
                            if (!cs0Var.a()) {
                                x6f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(cs0Var, el8Var2, (byte) 6));
                                return;
                            }
                            cs0Var.d = true;
                            cs0Var.e = true;
                            cs0Var.j();
                            Iterator it = cs0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            return;
                        default:
                            cs0Var.d = true;
                            cs0Var.e = false;
                            cs0Var.j();
                            Iterator it2 = cs0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            if (el8Var2 != null) {
                                el8Var2.run();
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
            if (el8Var != null) {
                el8Var.run();
            }
        }
        j();
    }
}
