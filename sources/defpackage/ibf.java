package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class ibf {
    public static Context a;
    public static q3e b;

    public static q3e a(Context context) {
        Class cls;
        Class cls2;
        q3e q3eVar;
        w1f.h(context);
        Log.d("ibf", "preferredRenderer: null");
        q3e q3eVar2 = b;
        if (q3eVar2 == null) {
            int i = s35.e;
            int c = s35.c(context, 13400000);
            if (c == 0) {
                Log.i("ibf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    w1f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                q3eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof q3e) {
                                    q3eVar = (q3e) queryLocalInterface;
                                } else {
                                    q3eVar = new n9d(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = q3eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                iv7 iv7Var = new iv7(b2.getResources());
                                Parcel R = q3eVar.R();
                                brd.c(R, iv7Var);
                                R.writeInt(12451000);
                                q3eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                s5d.k(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    qmb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new r35(c);
        }
        return q3eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = eu3.c(context, eu3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("ibf", "Attempting to load maps_dynamite again.");
                            context2 = eu3.c(context, eu3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("ibf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = s35.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("ibf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = s35.e;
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
