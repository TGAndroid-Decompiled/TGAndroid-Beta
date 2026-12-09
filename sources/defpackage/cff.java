package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class cff {
    public static Context a;
    public static e7e b;

    public static e7e a(Context context) {
        Class cls;
        Class cls2;
        e7e e7eVar;
        o5f.h(context);
        Log.d("cff", "preferredRenderer: null");
        e7e e7eVar2 = b;
        if (e7eVar2 == null) {
            int i = f65.e;
            int c = f65.c(context, 13400000);
            if (c == 0) {
                Log.i("cff", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    o5f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                e7eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof e7e) {
                                    e7eVar = (e7e) queryLocalInterface;
                                } else {
                                    e7eVar = new add(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = e7eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                uy7 uy7Var = new uy7(b2.getResources());
                                Parcel R = e7eVar.R();
                                oud.c(R, uy7Var);
                                R.writeInt(12451000);
                                e7eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                c9d.j(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    bqb.d("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new e65(c);
        }
        return e7eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = hv3.c(context, hv3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("cff", "Attempting to load maps_dynamite again.");
                            context2 = hv3.c(context, hv3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("cff", "Failed to load maps module, use pre-Chimera", e2);
                            int i = f65.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("cff", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = f65.e;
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
