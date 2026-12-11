package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class bd extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public bd(tg9 tg9Var) {
        this.b = new WeakReference(tg9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        l07 l07Var;
        l07 l07Var2;
        f17 f17Var;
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
                tg9 tg9Var = (tg9) this.b.get();
                if (tg9Var != null) {
                    SparseArray sparseArray = tg9Var.n;
                    zg9 zg9Var = tg9Var.r;
                    ArrayList arrayList = zg9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    ug9 ug9Var = null;
                    ug9 ug9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == tg9Var.h) {
                                tg9Var.h = 0;
                                if (zg9Var.E == tg9Var) {
                                    zg9Var.q();
                                }
                            }
                            if (((wg9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                wg9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (tg9Var.f == 0 && i3 == tg9Var.h && i4 >= 1) {
                                    tg9Var.h = 0;
                                    tg9Var.f = i4;
                                    nr4 a = nr4.a(bundle);
                                    if (zg9Var.E == tg9Var) {
                                        zg9Var.g(a);
                                    }
                                    if (zg9Var.E == tg9Var) {
                                        zg9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ug9) arrayList.get(i5)).b(zg9Var.E);
                                            i5++;
                                        }
                                        n07 n07Var = (n07) zg9Var.h;
                                        if (n07Var != null) {
                                            tg9 tg9Var2 = zg9Var.E;
                                            int i6 = tg9Var2.d;
                                            tg9Var2.d = i6 + 1;
                                            tg9Var2.b(10, i6, 0, n07Var.a, null);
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
                                wg9 wg9Var = (wg9) sparseArray.get(i3);
                                if (wg9Var != null) {
                                    sparseArray.remove(i3);
                                    wg9Var.b(bundle2);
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
                                if (((wg9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    wg9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (tg9Var.f != 0) {
                                    nr4 a2 = nr4.a(bundle4);
                                    if (zg9Var.E == tg9Var) {
                                        zg9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                wg9 wg9Var2 = (wg9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    wg9Var2.b(bundle5);
                                    break;
                                } else {
                                    wg9Var2.getClass();
                                    wg9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (tg9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        l07Var = new l07(bundle7);
                                    } else {
                                        l07Var = null;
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
                                            f17Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                l07Var2 = new l07(bundle9);
                                            } else {
                                                l07Var2 = null;
                                            }
                                            f17Var = new f17(l07Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(f17Var);
                                    }
                                    if (zg9Var.E == tg9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                ug9 ug9Var3 = (ug9) obj3;
                                                if (ug9Var3.a() == i4) {
                                                    ug9Var2 = ug9Var3;
                                                }
                                            }
                                        }
                                        if (ug9Var2 instanceof xg9) {
                                            ((xg9) ug9Var2).l(l07Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (zg9Var.E == tg9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        ug9 ug9Var4 = (ug9) obj4;
                                        if (ug9Var4.a() == i4) {
                                            ug9Var = ug9Var4;
                                        }
                                    }
                                }
                                e68 e68Var = zg9Var.G;
                                if (e68Var != null && (ug9Var instanceof h17)) {
                                    h17 h17Var = (h17) ug9Var;
                                    e55 e55Var = (e55) ((gh3) e68Var.b).c;
                                    if (e55Var.e == h17Var) {
                                        e55Var.i(e55Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ug9Var);
                                ug9Var.c();
                                zg9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = zg9.H;
                    return;
                }
                return;
        }
    }

    public bd() {
    }
}
