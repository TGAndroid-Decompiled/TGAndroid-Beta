package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;
public final class jq extends kq {
    public final byte c = 0;
    public final nq d;
    public final Object e;

    public jq(nq nqVar, Context context) {
        super(nqVar);
        this.d = nqVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override
    public final IntentFilter d() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override
    public final int e() {
        Location location;
        boolean z;
        long j;
        Location location2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (((PowerManager) obj).isPowerSaveMode()) {
                    return 2;
                }
                return 1;
            default:
                cc7 cc7Var = (cc7) obj;
                epb epbVar = (epb) cc7Var.d;
                LocationManager locationManager = (LocationManager) cc7Var.c;
                if (epbVar.a > System.currentTimeMillis()) {
                    z = epbVar.b;
                } else {
                    Context context = (Context) cc7Var.b;
                    Location location3 = null;
                    if (fyh.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (fyh.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 != null && (location == null || location3.getTime() > location.getTime())) {
                        location = location3;
                    }
                    z = false;
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        n5f n5fVar = n5f.d;
                        n5f n5fVar2 = n5fVar;
                        if (n5fVar == null) {
                            ?? obj2 = new Object();
                            n5f.d = obj2;
                            n5fVar2 = obj2;
                        }
                        n5f n5fVar3 = n5fVar2;
                        n5fVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        n5fVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        if (n5fVar3.c) {
                            z = true;
                        }
                        long j2 = n5fVar3.b;
                        long j3 = n5fVar3.a;
                        n5fVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = n5fVar3.b;
                        if (j2 != -1 && j3 != -1) {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        } else {
                            j = currentTimeMillis + 43200000;
                        }
                        epbVar.b = z;
                        epbVar.a = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void k() {
        byte b = this.c;
        nq nqVar = this.d;
        switch (b) {
            case 0:
                nqVar.d(true);
                return;
            default:
                nqVar.d(true);
                return;
        }
    }

    public jq(nq nqVar, cc7 cc7Var) {
        super(nqVar);
        this.d = nqVar;
        this.e = cc7Var;
    }
}
