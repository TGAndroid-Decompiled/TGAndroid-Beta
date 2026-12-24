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

    public cd(wj9 wj9Var) {
        this.b = new WeakReference(wj9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        o27 o27Var;
        o27 o27Var2;
        i37 i37Var;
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
                wj9 wj9Var = (wj9) this.b.get();
                if (wj9Var != null) {
                    SparseArray sparseArray = wj9Var.n;
                    ck9 ck9Var = wj9Var.r;
                    ArrayList arrayList = ck9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    xj9 xj9Var = null;
                    xj9 xj9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == wj9Var.h) {
                                wj9Var.h = 0;
                                if (ck9Var.E == wj9Var) {
                                    ck9Var.q();
                                }
                            }
                            if (((zj9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                zj9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (wj9Var.f == 0 && i3 == wj9Var.h && i4 >= 1) {
                                    wj9Var.h = 0;
                                    wj9Var.f = i4;
                                    ds4 a = ds4.a(bundle);
                                    if (ck9Var.E == wj9Var) {
                                        ck9Var.g(a);
                                    }
                                    if (ck9Var.E == wj9Var) {
                                        ck9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((xj9) arrayList.get(i5)).b(ck9Var.E);
                                            i5++;
                                        }
                                        q27 q27Var = (q27) ck9Var.h;
                                        if (q27Var != null) {
                                            wj9 wj9Var2 = ck9Var.E;
                                            int i6 = wj9Var2.d;
                                            wj9Var2.d = i6 + 1;
                                            wj9Var2.b(10, i6, 0, q27Var.a, null);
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
                                zj9 zj9Var = (zj9) sparseArray.get(i3);
                                if (zj9Var != null) {
                                    sparseArray.remove(i3);
                                    zj9Var.b(bundle2);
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
                                if (((zj9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    zj9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (wj9Var.f != 0) {
                                    ds4 a2 = ds4.a(bundle4);
                                    if (ck9Var.E == wj9Var) {
                                        ck9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                zj9 zj9Var2 = (zj9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    zj9Var2.b(bundle5);
                                    break;
                                } else {
                                    zj9Var2.getClass();
                                    zj9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (wj9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        o27Var = new o27(bundle7);
                                    } else {
                                        o27Var = null;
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
                                            i37Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                o27Var2 = new o27(bundle9);
                                            } else {
                                                o27Var2 = null;
                                            }
                                            i37Var = new i37(o27Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(i37Var);
                                    }
                                    if (ck9Var.E == wj9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                xj9 xj9Var3 = (xj9) obj3;
                                                if (xj9Var3.a() == i4) {
                                                    xj9Var2 = xj9Var3;
                                                }
                                            }
                                        }
                                        if (xj9Var2 instanceof ak9) {
                                            ((ak9) xj9Var2).l(o27Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (ck9Var.E == wj9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        xj9 xj9Var4 = (xj9) obj4;
                                        if (xj9Var4.a() == i4) {
                                            xj9Var = xj9Var4;
                                        }
                                    }
                                }
                                gh9 gh9Var = ck9Var.G;
                                if (gh9Var != null && (xj9Var instanceof k37)) {
                                    k37 k37Var = (k37) xj9Var;
                                    h65 h65Var = (h65) ((qh3) gh9Var.b).c;
                                    if (h65Var.e == k37Var) {
                                        h65Var.i(h65Var.c(), 2);
                                    }
                                }
                                arrayList.remove(xj9Var);
                                xj9Var.c();
                                ck9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = ck9.H;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
