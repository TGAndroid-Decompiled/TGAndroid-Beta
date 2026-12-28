package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class h4i {
    public static Context a;
    public static mvg b;

    public static mvg a(Context context) {
        Class cls;
        Class cls2;
        mvg mvgVar;
        dvh.h(context);
        Log.d("h4i", "preferredRenderer: null");
        mvg mvgVar2 = b;
        if (mvgVar2 == null) {
            int i = o85.e;
            int c = o85.c(context, 13400000);
            if (c == 0) {
                Log.i("h4i", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    dvh.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                mvgVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof mvg) {
                                    mvgVar = (mvg) queryLocalInterface;
                                } else {
                                    mvgVar = new o1g(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = mvgVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                oz7 oz7Var = new oz7(b2.getResources());
                                Parcel R = mvgVar.R();
                                yig.c(R, oz7Var);
                                R.writeInt(12451000);
                                mvgVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                i1g.i(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    vce.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new n85(c);
        }
        return mvgVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = kw3.c(context, kw3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("h4i", "Attempting to load maps_dynamite again.");
                            context2 = kw3.c(context, kw3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("h4i", "Failed to load maps module, use pre-Chimera", e2);
                            int i = o85.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("h4i", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = o85.e;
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
