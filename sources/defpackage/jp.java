package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;
public final class jp extends kp {
    public final byte c = 0;
    public final np d;
    public final Object e;

    public jp(np npVar, Context context) {
        super(npVar);
        this.d = npVar;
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
                ys9 ys9Var = (ys9) obj;
                nkb nkbVar = (nkb) ys9Var.d;
                LocationManager locationManager = (LocationManager) ys9Var.c;
                if (nkbVar.a > System.currentTimeMillis()) {
                    z = nkbVar.b;
                } else {
                    Context context = (Context) ys9Var.b;
                    Location location3 = null;
                    if (f2f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (f2f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        qcc qccVar = qcc.d;
                        qcc qccVar2 = qccVar;
                        if (qccVar == null) {
                            ?? obj2 = new Object();
                            qcc.d = obj2;
                            qccVar2 = obj2;
                        }
                        qcc qccVar3 = qccVar2;
                        qccVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        qccVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        if (qccVar3.c) {
                            z = true;
                        }
                        long j2 = qccVar3.b;
                        long j3 = qccVar3.a;
                        qccVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = qccVar3.b;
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
                        nkbVar.b = z;
                        nkbVar.a = j;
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
        np npVar = this.d;
        switch (b) {
            case 0:
                npVar.d(true);
                return;
            default:
                npVar.d(true);
                return;
        }
    }

    public jp(np npVar, ys9 ys9Var) {
        super(npVar);
        this.d = npVar;
        this.e = ys9Var;
    }
}
