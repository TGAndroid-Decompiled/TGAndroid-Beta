package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;
public final class pp extends qp {
    public final byte c = 0;
    public final tp d;
    public final Object e;

    public pp(tp tpVar, Context context) {
        super(tpVar);
        this.d = tpVar;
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
                ou9 ou9Var = (ou9) obj;
                imb imbVar = (imb) ou9Var.d;
                LocationManager locationManager = (LocationManager) ou9Var.c;
                if (imbVar.a > System.currentTimeMillis()) {
                    z = imbVar.b;
                } else {
                    Context context = (Context) ou9Var.b;
                    Location location3 = null;
                    if (d4f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (d4f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        mec mecVar = mec.d;
                        mec mecVar2 = mecVar;
                        if (mecVar == null) {
                            ?? obj2 = new Object();
                            mec.d = obj2;
                            mecVar2 = obj2;
                        }
                        mec mecVar3 = mecVar2;
                        mecVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        mecVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        if (mecVar3.c) {
                            z = true;
                        }
                        long j2 = mecVar3.b;
                        long j3 = mecVar3.a;
                        mecVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = mecVar3.b;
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
                        imbVar.b = z;
                        imbVar.a = j;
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
        tp tpVar = this.d;
        switch (b) {
            case 0:
                tpVar.d(true);
                return;
            default:
                tpVar.d(true);
                return;
        }
    }

    public pp(tp tpVar, ou9 ou9Var) {
        super(tpVar);
        this.d = tpVar;
        this.e = ou9Var;
    }
}
