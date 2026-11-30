package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class eaf {
    public static Context a;
    public static o2e b;

    public static o2e a(Context context) {
        Class cls;
        Class cls2;
        o2e o2eVar;
        r0f.h(context);
        Log.d("eaf", "preferredRenderer: null");
        o2e o2eVar2 = b;
        if (o2eVar2 == null) {
            int i = u25.e;
            int c = u25.c(context, 13400000);
            if (c == 0) {
                Log.i("eaf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    r0f.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                o2eVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof o2e) {
                                    o2eVar = (o2e) queryLocalInterface;
                                } else {
                                    o2eVar = new k8d(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = o2eVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                eu7 eu7Var = new eu7(b2.getResources());
                                Parcel R = o2eVar.R();
                                ypd.c(R, eu7Var);
                                R.writeInt(12451000);
                                o2eVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                p4d.k(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    llb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new t25(c);
        }
        return o2eVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = jt3.c(context, jt3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("eaf", "Attempting to load maps_dynamite again.");
                            context2 = jt3.c(context, jt3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("eaf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = u25.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("eaf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = u25.e;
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
