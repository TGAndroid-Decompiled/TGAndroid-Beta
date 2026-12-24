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
public final class st0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public st0(Context context, int i, long j) {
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

    public static st0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        st0 st0Var = (st0) hashMap.get(pair);
        if (st0Var == null) {
            st0 st0Var2 = new st0(context, i, j);
            hashMap.put(pair, st0Var2);
            return st0Var2;
        }
        return st0Var;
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
            tk4.g(e, true);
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
        Activity activity = LaunchActivity.O1;
        if (activity == null) {
            activity = cn.X(this.a);
        }
        if (activity == null) {
            return cn.X(a.b);
        }
        return activity;
    }

    public final boolean f() {
        if (a() && this.e) {
            return true;
        }
        return false;
    }

    public final void h(final uw0 uw0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            uw0Var.a(bool, bool);
        } else if (a() && (this.d || this.e)) {
            uw0Var.a(Boolean.FALSE, Boolean.TRUE);
        } else {
            final boolean[] zArr = new boolean[1];
            int i = this.b;
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
            SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, 2131753003, uwc.r(a2), uwc.r(a2)));
            ef efVar = alertDialog$Builder.a;
            efVar.X = W2;
            rt0 rt0Var = new rt0(this.a, hwc.h(i).f(), a2);
            int i2 = l8c.F5;
            int v0 = l8c.v0(null, i2, false);
            efVar.f0 = rt0Var;
            efVar.g0 = v0;
            efVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            if (!a() && (e = e()) != null && (!e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") || !e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(xo6.M0(2131752999, null), new eg(e2, zArr, uw0Var, (byte) 5));
            } else {
                alertDialog$Builder.j(xo6.M0(2131753005, null), new we(this) {
                    public final st0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i3) {
                        byte b = r4;
                        uw0 uw0Var2 = uw0Var;
                        boolean[] zArr2 = zArr;
                        st0 st0Var = this.b;
                        st0Var.getClass();
                        switch (b) {
                            case 0:
                                zArr2[0] = true;
                                if (!st0Var.a()) {
                                    hkf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(st0Var, uw0Var2, (byte) 6));
                                    return;
                                }
                                st0Var.d = true;
                                st0Var.e = true;
                                st0Var.j();
                                Iterator it = st0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                uw0Var2.a(bool2, bool2);
                                return;
                            default:
                                if (!zArr2[0]) {
                                    zArr2[0] = true;
                                    st0Var.d = true;
                                    st0Var.e = false;
                                    st0Var.j();
                                    Iterator it2 = st0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    uw0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            alertDialog$Builder.g(xo6.M0(2131753004, null), new we(this) {
                public final st0 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i3) {
                    byte b = r4;
                    uw0 uw0Var2 = uw0Var;
                    boolean[] zArr2 = zArr;
                    st0 st0Var = this.b;
                    st0Var.getClass();
                    switch (b) {
                        case 0:
                            zArr2[0] = true;
                            if (!st0Var.a()) {
                                hkf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(st0Var, uw0Var2, (byte) 6));
                                return;
                            }
                            st0Var.d = true;
                            st0Var.e = true;
                            st0Var.j();
                            Iterator it = st0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            uw0Var2.a(bool2, bool2);
                            return;
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                st0Var.d = true;
                                st0Var.e = false;
                                st0Var.j();
                                Iterator it2 = st0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                uw0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                return;
                            }
                            return;
                    }
                }
            });
            alertDialog$Builder.i(new yg(this, zArr, uw0Var, (byte) 3));
            alertDialog$Builder.o();
        }
    }

    public final void i(kyc kycVar) {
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
                    Context context = LaunchActivity.O1;
                    if (context == null) {
                        context = a.b;
                    }
                    if (context != null) {
                        try {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            int i = l8c.F5;
                            alertDialog$Builder.l(2131624140, 72, l8c.v0(null, i, false), null);
                            alertDialog$Builder.m(i, null);
                            alertDialog$Builder.a.X = xo6.M0(2131749186, null);
                            alertDialog$Builder.j(xo6.M0(2131751083, null), new li(context, (byte) 2));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                    kycVar.a(g(null));
                    return;
                }
                try {
                    qt0 qt0Var = new qt0(this, locationManager, r0, kycVar);
                    LocationListener[] locationListenerArr = {qt0Var};
                    locationManager.requestLocationUpdates("gps", 1L, 0.0f, qt0Var);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    kycVar.a(g(null));
                    return;
                }
            }
            kycVar.a(g(location));
            return;
        }
        try {
            jSONObject.put("available", false);
        } catch (Exception e3) {
            tk4.g(e3, true);
        }
        kycVar.a(jSONObject);
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(yz6.p(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final l49 l49Var) {
        this.d = true;
        if (z && !a()) {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, 2131753003, uwc.r(a2), uwc.r(a2)));
            ef efVar = alertDialog$Builder.a;
            efVar.X = W2;
            rt0 rt0Var = new rt0(this.a, hwc.h(i).f(), a2);
            int i2 = l8c.F5;
            int v0 = l8c.v0(null, i2, false);
            efVar.f0 = rt0Var;
            efVar.g0 = v0;
            efVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(xo6.M0(2131753005, null), new we(this) {
                    public final st0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i3) {
                        byte b = r3;
                        l49 l49Var2 = l49Var;
                        st0 st0Var = this.b;
                        switch (b) {
                            case 0:
                                if (!st0Var.a()) {
                                    hkf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(st0Var, l49Var2, (byte) 7));
                                    return;
                                }
                                st0Var.d = true;
                                st0Var.e = true;
                                st0Var.j();
                                Iterator it = st0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                return;
                            default:
                                st0Var.d = true;
                                st0Var.e = false;
                                st0Var.j();
                                Iterator it2 = st0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                if (l49Var2 != null) {
                                    l49Var2.run();
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(xo6.M0(2131752999, null), new kg(e, (byte) 1));
            }
            alertDialog$Builder.g(xo6.M0(2131753004, null), new we(this) {
                public final st0 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i3) {
                    byte b = r3;
                    l49 l49Var2 = l49Var;
                    st0 st0Var = this.b;
                    switch (b) {
                        case 0:
                            if (!st0Var.a()) {
                                hkf.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(st0Var, l49Var2, (byte) 7));
                                return;
                            }
                            st0Var.d = true;
                            st0Var.e = true;
                            st0Var.j();
                            Iterator it = st0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            return;
                        default:
                            st0Var.d = true;
                            st0Var.e = false;
                            st0Var.j();
                            Iterator it2 = st0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            if (l49Var2 != null) {
                                l49Var2.run();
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
            if (l49Var != null) {
                l49Var.run();
            }
        }
        j();
    }
}
