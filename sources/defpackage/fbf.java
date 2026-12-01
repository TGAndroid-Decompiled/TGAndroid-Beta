package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class fbf {
    public static Context a;
    public static n3e b;

    public static n3e a(Context context) {
        Class cls;
        Class cls2;
        n3e n3eVar;
        t1f.h(context);
        Log.d("fbf", "preferredRenderer: null");
        n3e n3eVar2 = b;
        if (n3eVar2 == null) {
            int i = r35.e;
            int c = r35.c(context, 13400000);
            if (c == 0) {
                Log.i("fbf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    t1f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                n3eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof n3e) {
                                    n3eVar = (n3e) queryLocalInterface;
                                } else {
                                    n3eVar = new k9d(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = n3eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                fv7 fv7Var = new fv7(b2.getResources());
                                Parcel R = n3eVar.R();
                                yqd.c(R, fv7Var);
                                R.writeInt(12451000);
                                n3eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                p5d.k(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    nmb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new q35(c);
        }
        return n3eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = du3.c(context, du3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("fbf", "Attempting to load maps_dynamite again.");
                            context2 = du3.c(context, du3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("fbf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = r35.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("fbf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = r35.e;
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
