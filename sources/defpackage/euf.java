package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class euf {
    public static Context a;
    public static zle b;

    public static zle a(Context context) {
        Class cls;
        Class cls2;
        zle zleVar;
        zkf.h(context);
        Log.d("euf", "preferredRenderer: null");
        zle zleVar2 = b;
        if (zleVar2 == null) {
            int i = xc5.e;
            int c = xc5.c(context, 13400000);
            if (c == 0) {
                Log.i("euf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    zkf.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                zleVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof zle) {
                                    zleVar = (zle) queryLocalInterface;
                                } else {
                                    zleVar = new yrd(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = zleVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                a78 a78Var = new a78(b2.getResources());
                                Parcel R = zleVar.R();
                                j9e.c(R, a78Var);
                                R.writeInt(12451000);
                                zleVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                uod.k(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    w5c.h("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new wc5(c);
        }
        return zleVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = rz3.c(context, rz3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("euf", "Attempting to load maps_dynamite again.");
                            context2 = rz3.c(context, rz3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("euf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = xc5.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("euf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = xc5.e;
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
