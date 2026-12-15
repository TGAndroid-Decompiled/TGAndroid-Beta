package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class ngf {
    public static Context a;
    public static p8e b;

    public static p8e a(Context context) {
        Class cls;
        Class cls2;
        p8e p8eVar;
        z6f.h(context);
        Log.d("ngf", "preferredRenderer: null");
        p8e p8eVar2 = b;
        if (p8eVar2 == null) {
            int i = v65.e;
            int c = v65.c(context, 13400000);
            if (c == 0) {
                Log.i("ngf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    z6f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                p8eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof p8e) {
                                    p8eVar = (p8e) queryLocalInterface;
                                } else {
                                    p8eVar = new led(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = p8eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                ez7 ez7Var = new ez7(b2.getResources());
                                Parcel R = p8eVar.R();
                                zvd.c(R, ez7Var);
                                R.writeInt(12451000);
                                p8eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                oad.g(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    irb.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new u65(c);
        }
        return p8eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = tv3.c(context, tv3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("ngf", "Attempting to load maps_dynamite again.");
                            context2 = tv3.c(context, tv3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("ngf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = v65.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("ngf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = v65.e;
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
