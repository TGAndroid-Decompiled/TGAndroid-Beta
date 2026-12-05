package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class bef {
    public static Context a;
    public static g6e b;

    public static g6e a(Context context) {
        Class cls;
        Class cls2;
        g6e g6eVar;
        n4f.h(context);
        Log.d("bef", "preferredRenderer: null");
        g6e g6eVar2 = b;
        if (g6eVar2 == null) {
            int i = v45.e;
            int c = v45.c(context, 13400000);
            if (c == 0) {
                Log.i("bef", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    n4f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                g6eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof g6e) {
                                    g6eVar = (g6e) queryLocalInterface;
                                } else {
                                    g6eVar = new bcd(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = g6eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                ix7 ix7Var = new ix7(b2.getResources());
                                Parcel R = g6eVar.R();
                                rtd.c(R, ix7Var);
                                R.writeInt(12451000);
                                g6eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                b8d.j(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    xob.c("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new u45(c);
        }
        return g6eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = zu3.c(context, zu3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("bef", "Attempting to load maps_dynamite again.");
                            context2 = zu3.c(context, zu3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("bef", "Failed to load maps module, use pre-Chimera", e2);
                            int i = v45.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("bef", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = v45.e;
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
