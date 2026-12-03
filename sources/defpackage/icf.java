package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class icf {
    public static Context a;
    public static q4e b;

    public static q4e a(Context context) {
        Class cls;
        Class cls2;
        q4e q4eVar;
        u2f.h(context);
        Log.d("icf", "preferredRenderer: null");
        q4e q4eVar2 = b;
        if (q4eVar2 == null) {
            int i = n45.e;
            int c = n45.c(context, 13400000);
            if (c == 0) {
                Log.i("icf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    u2f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                q4eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof q4e) {
                                    q4eVar = (q4e) queryLocalInterface;
                                } else {
                                    q4eVar = new mad(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = q4eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                zv7 zv7Var = new zv7(b2.getResources());
                                Parcel R = q4eVar.R();
                                bsd.c(R, zv7Var);
                                R.writeInt(12451000);
                                q4eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                h7d.k(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    knb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new m45(c);
        }
        return q4eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = yu3.c(context, yu3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("icf", "Attempting to load maps_dynamite again.");
                            context2 = yu3.c(context, yu3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("icf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = n45.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("icf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = n45.e;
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
