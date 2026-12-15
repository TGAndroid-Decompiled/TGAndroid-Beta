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

    public cd(bi9 bi9Var) {
        this.b = new WeakReference(bi9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        l17 l17Var;
        l17 l17Var2;
        f27 f27Var;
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
                bi9 bi9Var = (bi9) this.b.get();
                if (bi9Var != null) {
                    SparseArray sparseArray = bi9Var.n;
                    hi9 hi9Var = bi9Var.r;
                    ArrayList arrayList = hi9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    ci9 ci9Var = null;
                    ci9 ci9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == bi9Var.h) {
                                bi9Var.h = 0;
                                if (hi9Var.E == bi9Var) {
                                    hi9Var.q();
                                }
                            }
                            if (((ei9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                ei9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (bi9Var.f == 0 && i3 == bi9Var.h && i4 >= 1) {
                                    bi9Var.h = 0;
                                    bi9Var.f = i4;
                                    ds4 a = ds4.a(bundle);
                                    if (hi9Var.E == bi9Var) {
                                        hi9Var.g(a);
                                    }
                                    if (hi9Var.E == bi9Var) {
                                        hi9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ci9) arrayList.get(i5)).b(hi9Var.E);
                                            i5++;
                                        }
                                        n17 n17Var = (n17) hi9Var.h;
                                        if (n17Var != null) {
                                            bi9 bi9Var2 = hi9Var.E;
                                            int i6 = bi9Var2.d;
                                            bi9Var2.d = i6 + 1;
                                            bi9Var2.b(10, i6, 0, n17Var.a, null);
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
                                ei9 ei9Var = (ei9) sparseArray.get(i3);
                                if (ei9Var != null) {
                                    sparseArray.remove(i3);
                                    ei9Var.b(bundle2);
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
                                if (((ei9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    ei9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (bi9Var.f != 0) {
                                    ds4 a2 = ds4.a(bundle4);
                                    if (hi9Var.E == bi9Var) {
                                        hi9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                ei9 ei9Var2 = (ei9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    ei9Var2.b(bundle5);
                                    break;
                                } else {
                                    ei9Var2.getClass();
                                    ei9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (bi9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        l17Var = new l17(bundle7);
                                    } else {
                                        l17Var = null;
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
                                            f27Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                l17Var2 = new l17(bundle9);
                                            } else {
                                                l17Var2 = null;
                                            }
                                            f27Var = new f27(l17Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(f27Var);
                                    }
                                    if (hi9Var.E == bi9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                ci9 ci9Var3 = (ci9) obj3;
                                                if (ci9Var3.a() == i4) {
                                                    ci9Var2 = ci9Var3;
                                                }
                                            }
                                        }
                                        if (ci9Var2 instanceof fi9) {
                                            ((fi9) ci9Var2).l(l17Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (hi9Var.E == bi9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        ci9 ci9Var4 = (ci9) obj4;
                                        if (ci9Var4.a() == i4) {
                                            ci9Var = ci9Var4;
                                        }
                                    }
                                }
                                a88 a88Var = hi9Var.G;
                                if (a88Var != null && (ci9Var instanceof h27)) {
                                    h27 h27Var = (h27) ci9Var;
                                    y55 y55Var = (y55) ((sh3) a88Var.b).c;
                                    if (y55Var.e == h27Var) {
                                        y55Var.i(y55Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ci9Var);
                                ci9Var.c();
                                hi9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = hi9.H;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
