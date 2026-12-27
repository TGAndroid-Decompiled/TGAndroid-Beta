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
public final class nt0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public nt0(Context context, int i, long j) {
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

    public static nt0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        nt0 nt0Var = (nt0) hashMap.get(pair);
        if (nt0Var == null) {
            nt0 nt0Var2 = new nt0(context, i, j);
            hashMap.put(pair, nt0Var2);
            return nt0Var2;
        }
        return nt0Var;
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
            mk4.g(e, true);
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
            activity = an.X(this.a);
        }
        if (activity == null) {
            return an.X(a.b);
        }
        return activity;
    }

    public final boolean f() {
        if (a() && this.e) {
            return true;
        }
        return false;
    }

    public final void h(final pw0 pw0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            pw0Var.a(bool, bool);
        } else if (a() && (this.d || this.e)) {
            pw0Var.a(Boolean.FALSE, Boolean.TRUE);
        } else {
            final boolean[] zArr = new boolean[1];
            int i = this.b;
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
            SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, 2131753003, zfe.r(b2), zfe.r(b2)));
            df dfVar = alertDialog$Builder.a;
            dfVar.X = X2;
            mt0 mt0Var = new mt0(this.a, mfe.h(i).f(), b2);
            int i2 = ord.F5;
            int v0 = ord.v0(null, i2, false);
            dfVar.f0 = mt0Var;
            dfVar.g0 = v0;
            dfVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            if (!a() && (e = e()) != null && (!e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") || !e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(qo6.M0(2131752999, null), new dg(e2, zArr, pw0Var, (byte) 5));
            } else {
                alertDialog$Builder.j(qo6.M0(2131753005, null), new ve(this) {
                    public final nt0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(df dfVar2, int i3) {
                        byte b = r4;
                        pw0 pw0Var2 = pw0Var;
                        boolean[] zArr2 = zArr;
                        nt0 nt0Var = this.b;
                        nt0Var.getClass();
                        switch (b) {
                            case 0:
                                zArr2[0] = true;
                                if (!nt0Var.a()) {
                                    o3h.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(nt0Var, pw0Var2, (byte) 6));
                                    return;
                                }
                                nt0Var.d = true;
                                nt0Var.e = true;
                                nt0Var.j();
                                Iterator it = nt0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                pw0Var2.a(bool2, bool2);
                                return;
                            default:
                                if (!zArr2[0]) {
                                    zArr2[0] = true;
                                    nt0Var.d = true;
                                    nt0Var.e = false;
                                    nt0Var.j();
                                    Iterator it2 = nt0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    pw0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            alertDialog$Builder.g(qo6.M0(2131753004, null), new ve(this) {
                public final nt0 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i3) {
                    byte b = r4;
                    pw0 pw0Var2 = pw0Var;
                    boolean[] zArr2 = zArr;
                    nt0 nt0Var = this.b;
                    nt0Var.getClass();
                    switch (b) {
                        case 0:
                            zArr2[0] = true;
                            if (!nt0Var.a()) {
                                o3h.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(nt0Var, pw0Var2, (byte) 6));
                                return;
                            }
                            nt0Var.d = true;
                            nt0Var.e = true;
                            nt0Var.j();
                            Iterator it = nt0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            pw0Var2.a(bool2, bool2);
                            return;
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                nt0Var.d = true;
                                nt0Var.e = false;
                                nt0Var.j();
                                Iterator it2 = nt0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                pw0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                return;
                            }
                            return;
                    }
                }
            });
            alertDialog$Builder.i(new xg(this, zArr, pw0Var, (byte) 3));
            alertDialog$Builder.o();
        }
    }

    public final void i(qhe qheVar) {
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
                            int i = ord.F5;
                            alertDialog$Builder.l(2131624140, 72, ord.v0(null, i, false), null);
                            alertDialog$Builder.m(i, null);
                            alertDialog$Builder.a.X = qo6.M0(2131749189, null);
                            alertDialog$Builder.j(qo6.M0(2131751083, null), new ki(context, (byte) 2));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                    qheVar.a(g(null));
                    return;
                }
                try {
                    lt0 lt0Var = new lt0(this, locationManager, r0, qheVar);
                    LocationListener[] locationListenerArr = {lt0Var};
                    locationManager.requestLocationUpdates("gps", 1L, 0.0f, lt0Var);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    qheVar.a(g(null));
                    return;
                }
            }
            qheVar.a(g(location));
            return;
        }
        try {
            jSONObject.put("available", false);
        } catch (Exception e3) {
            mk4.g(e3, true);
        }
        qheVar.a(jSONObject);
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(qz6.q(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final g49 g49Var) {
        this.d = true;
        if (z && !a()) {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(this.c));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, 2131753003, zfe.r(b2), zfe.r(b2)));
            df dfVar = alertDialog$Builder.a;
            dfVar.X = X2;
            mt0 mt0Var = new mt0(this.a, mfe.h(i).f(), b2);
            int i2 = ord.F5;
            int v0 = ord.v0(null, i2, false);
            dfVar.f0 = mt0Var;
            dfVar.g0 = v0;
            dfVar.h0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(qo6.M0(2131753005, null), new ve(this) {
                    public final nt0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(df dfVar2, int i3) {
                        byte b = r3;
                        g49 g49Var2 = g49Var;
                        nt0 nt0Var = this.b;
                        switch (b) {
                            case 0:
                                if (!nt0Var.a()) {
                                    o3h.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(nt0Var, g49Var2, (byte) 7));
                                    return;
                                }
                                nt0Var.d = true;
                                nt0Var.e = true;
                                nt0Var.j();
                                Iterator it = nt0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                return;
                            default:
                                nt0Var.d = true;
                                nt0Var.e = false;
                                nt0Var.j();
                                Iterator it2 = nt0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                if (g49Var2 != null) {
                                    g49Var2.run();
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(qo6.M0(2131752999, null), new jg(e, (byte) 1));
            }
            alertDialog$Builder.g(qo6.M0(2131753004, null), new ve(this) {
                public final nt0 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i3) {
                    byte b = r3;
                    g49 g49Var2 = g49Var;
                    nt0 nt0Var = this.b;
                    switch (b) {
                        case 0:
                            if (!nt0Var.a()) {
                                o3h.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new x0(nt0Var, g49Var2, (byte) 7));
                                return;
                            }
                            nt0Var.d = true;
                            nt0Var.e = true;
                            nt0Var.j();
                            Iterator it = nt0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            return;
                        default:
                            nt0Var.d = true;
                            nt0Var.e = false;
                            nt0Var.j();
                            Iterator it2 = nt0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            if (g49Var2 != null) {
                                g49Var2.run();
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
            if (g49Var != null) {
                g49Var.run();
            }
        }
        j();
    }
}
