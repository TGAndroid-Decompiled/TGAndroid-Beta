package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class uef {
    public static Context a;
    public static x6e b;

    public static x6e a(Context context) {
        Class cls;
        Class cls2;
        x6e x6eVar;
        f5f.h(context);
        Log.d("uef", "preferredRenderer: null");
        x6e x6eVar2 = b;
        if (x6eVar2 == null) {
            int i = f65.e;
            int c = f65.c(context, 13400000);
            if (c == 0) {
                Log.i("uef", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    f5f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                x6eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof x6e) {
                                    x6eVar = (x6e) queryLocalInterface;
                                } else {
                                    x6eVar = new tcd(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = x6eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                hy7 hy7Var = new hy7(b2.getResources());
                                Parcel R = x6eVar.R();
                                iud.c(R, hy7Var);
                                R.writeInt(12451000);
                                x6eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                t8d.j(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    xpb.d("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new e65(c);
        }
        return x6eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = fv3.c(context, fv3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("uef", "Attempting to load maps_dynamite again.");
                            context2 = fv3.c(context, fv3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("uef", "Failed to load maps module, use pre-Chimera", e2);
                            int i = f65.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("uef", "Failed to load maps module, use pre-Chimera", e);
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
