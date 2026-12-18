package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class cd extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public cd(wo9 wo9Var) {
        this.b = new WeakReference(wo9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        d77 d77Var;
        d77 d77Var2;
        x77 x77Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i != -3 && i != -2 && i != -1) {
                    if (i == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        return;
                    }
                    return;
                }
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                return;
            default:
                wo9 wo9Var = (wo9) this.b.get();
                if (wo9Var != null) {
                    SparseArray sparseArray = wo9Var.n;
                    cp9 cp9Var = wo9Var.r;
                    ArrayList arrayList = cp9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    xo9 xo9Var = null;
                    xo9 xo9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == wo9Var.h) {
                                wo9Var.h = 0;
                                if (cp9Var.H == wo9Var) {
                                    cp9Var.q();
                                }
                            }
                            if (((zo9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                zo9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (wo9Var.f == 0 && i3 == wo9Var.h && i4 >= 1) {
                                    wo9Var.h = 0;
                                    wo9Var.f = i4;
                                    zv4 a = zv4.a(bundle);
                                    if (cp9Var.H == wo9Var) {
                                        cp9Var.g(a);
                                    }
                                    if (cp9Var.H == wo9Var) {
                                        cp9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((xo9) arrayList.get(i5)).b(cp9Var.H);
                                            i5++;
                                        }
                                        f77 f77Var = (f77) cp9Var.h;
                                        if (f77Var != null) {
                                            wo9 wo9Var2 = cp9Var.H;
                                            int i6 = wo9Var2.d;
                                            wo9Var2.d = i6 + 1;
                                            wo9Var2.b(10, i6, 0, f77Var.a, null);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                zo9 zo9Var = (zo9) sparseArray.get(i3);
                                if (zo9Var != null) {
                                    sparseArray.remove(i3);
                                    zo9Var.b(bundle2);
                                    return;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                if (peekData != null) {
                                    str = peekData.getString("error");
                                }
                                Bundle bundle3 = (Bundle) obj;
                                if (((zo9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    zo9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (wo9Var.f != 0) {
                                    zv4 a2 = zv4.a(bundle4);
                                    if (cp9Var.H == wo9Var) {
                                        cp9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                zo9 zo9Var2 = (zo9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    zo9Var2.b(bundle5);
                                    break;
                                } else {
                                    zo9Var2.getClass();
                                    zo9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (wo9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        d77Var = new d77(bundle7);
                                    } else {
                                        d77Var = null;
                                    }
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            x77Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                d77Var2 = new d77(bundle9);
                                            } else {
                                                d77Var2 = null;
                                            }
                                            x77Var = new x77(d77Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(x77Var);
                                    }
                                    if (cp9Var.H == wo9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                xo9 xo9Var3 = (xo9) obj3;
                                                if (xo9Var3.a() == i4) {
                                                    xo9Var2 = xo9Var3;
                                                }
                                            }
                                        }
                                        if (xo9Var2 instanceof ap9) {
                                            ((ap9) xo9Var2).l(d77Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (cp9Var.H == wo9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        xo9 xo9Var4 = (xo9) obj4;
                                        if (xo9Var4.a() == i4) {
                                            xo9Var = xo9Var4;
                                        }
                                    }
                                }
                                dp9 dp9Var = cp9Var.J;
                                if (dp9Var != null && (xo9Var instanceof z77)) {
                                    z77 z77Var = (z77) xo9Var;
                                    la5 la5Var = (la5) ((hk3) dp9Var.b).c;
                                    if (la5Var.e == z77Var) {
                                        la5Var.i(la5Var.c(), 2);
                                    }
                                }
                                arrayList.remove(xo9Var);
                                xo9Var.c();
                                cp9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = cp9.K;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
