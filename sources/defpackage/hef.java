package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class hef {
    public static Context a;
    public static l6e b;

    public static l6e a(Context context) {
        Class cls;
        Class cls2;
        l6e l6eVar;
        r4f.h(context);
        Log.d("hef", "preferredRenderer: null");
        l6e l6eVar2 = b;
        if (l6eVar2 == null) {
            int i = b55.e;
            int c = b55.c(context, 13400000);
            if (c == 0) {
                Log.i("hef", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    r4f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                l6eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof l6e) {
                                    l6eVar = (l6e) queryLocalInterface;
                                } else {
                                    l6eVar = new hcd(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = l6eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                px7 px7Var = new px7(b2.getResources());
                                Parcel R = l6eVar.R();
                                wtd.c(R, px7Var);
                                R.writeInt(12451000);
                                l6eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                i8d.j(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    fpb.c("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new a55(c);
        }
        return l6eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = dv3.c(context, dv3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("hef", "Attempting to load maps_dynamite again.");
                            context2 = dv3.c(context, dv3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("hef", "Failed to load maps module, use pre-Chimera", e2);
                            int i = b55.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("hef", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = b55.e;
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
