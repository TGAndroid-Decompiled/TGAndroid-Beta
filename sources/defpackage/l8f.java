package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class l8f {
    public static Context a;
    public static v0e b;

    public static v0e a(Context context) {
        Class cls;
        Class cls2;
        v0e v0eVar;
        vye.h(context);
        Log.d("l8f", "preferredRenderer: null");
        v0e v0eVar2 = b;
        if (v0eVar2 == null) {
            int i = z15.e;
            int c = z15.c(context, 13400000);
            if (c == 0) {
                Log.i("l8f", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    vye.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                v0eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof v0e) {
                                    v0eVar = (v0e) queryLocalInterface;
                                } else {
                                    v0eVar = new s6d(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = v0eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                ws7 ws7Var = new ws7(b2.getResources());
                                Parcel R = v0eVar.R();
                                god.c(R, ws7Var);
                                R.writeInt(12451000);
                                v0eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                m6d.i(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    wtb.i("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new y15(c);
        }
        return v0eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = ft3.c(context, ft3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("l8f", "Attempting to load maps_dynamite again.");
                            context2 = ft3.c(context, ft3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("l8f", "Failed to load maps module, use pre-Chimera", e2);
                            int i = z15.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("l8f", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = z15.e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
            }
            a = context2;
            return context2;
        }
        return context3;
    }
}
