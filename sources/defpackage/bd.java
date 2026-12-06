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

    public bd(yf9 yf9Var) {
        this.b = new WeakReference(yf9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        sz6 sz6Var;
        sz6 sz6Var2;
        m07 m07Var;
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
                yf9 yf9Var = (yf9) this.b.get();
                if (yf9Var != null) {
                    SparseArray sparseArray = yf9Var.n;
                    eg9 eg9Var = yf9Var.r;
                    ArrayList arrayList = eg9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    zf9 zf9Var = null;
                    zf9 zf9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == yf9Var.h) {
                                yf9Var.h = 0;
                                if (eg9Var.E == yf9Var) {
                                    eg9Var.q();
                                }
                            }
                            if (((bg9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                bg9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (yf9Var.f == 0 && i3 == yf9Var.h && i4 >= 1) {
                                    yf9Var.h = 0;
                                    yf9Var.f = i4;
                                    jr4 a = jr4.a(bundle);
                                    if (eg9Var.E == yf9Var) {
                                        eg9Var.g(a);
                                    }
                                    if (eg9Var.E == yf9Var) {
                                        eg9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((zf9) arrayList.get(i5)).b(eg9Var.E);
                                            i5++;
                                        }
                                        uz6 uz6Var = (uz6) eg9Var.h;
                                        if (uz6Var != null) {
                                            yf9 yf9Var2 = eg9Var.E;
                                            int i6 = yf9Var2.d;
                                            yf9Var2.d = i6 + 1;
                                            yf9Var2.b(10, i6, 0, uz6Var.a, null);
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
                                bg9 bg9Var = (bg9) sparseArray.get(i3);
                                if (bg9Var != null) {
                                    sparseArray.remove(i3);
                                    bg9Var.b(bundle2);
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
                                if (((bg9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    bg9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (yf9Var.f != 0) {
                                    jr4 a2 = jr4.a(bundle4);
                                    if (eg9Var.E == yf9Var) {
                                        eg9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                bg9 bg9Var2 = (bg9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    bg9Var2.b(bundle5);
                                    break;
                                } else {
                                    bg9Var2.getClass();
                                    bg9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (yf9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        sz6Var = new sz6(bundle7);
                                    } else {
                                        sz6Var = null;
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
                                            m07Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                sz6Var2 = new sz6(bundle9);
                                            } else {
                                                sz6Var2 = null;
                                            }
                                            m07Var = new m07(sz6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(m07Var);
                                    }
                                    if (eg9Var.E == yf9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                zf9 zf9Var3 = (zf9) obj3;
                                                if (zf9Var3.a() == i4) {
                                                    zf9Var2 = zf9Var3;
                                                }
                                            }
                                        }
                                        if (zf9Var2 instanceof cg9) {
                                            ((cg9) zf9Var2).l(sz6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (eg9Var.E == yf9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        zf9 zf9Var4 = (zf9) obj4;
                                        if (zf9Var4.a() == i4) {
                                            zf9Var = zf9Var4;
                                        }
                                    }
                                }
                                z58 z58Var = eg9Var.G;
                                if (z58Var != null && (zf9Var instanceof o07)) {
                                    o07 o07Var = (o07) zf9Var;
                                    z35 z35Var = (z35) ((ch3) z58Var.b).c;
                                    if (z35Var.e == o07Var) {
                                        z35Var.i(z35Var.c(), 2);
                                    }
                                }
                                arrayList.remove(zf9Var);
                                zf9Var.c();
                                eg9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = eg9.H;
                    return;
                }
                return;
        }
    }

    public bd() {
    }
}
