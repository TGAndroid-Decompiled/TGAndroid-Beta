package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class qc extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public qc(pd9 pd9Var) {
        this.b = new WeakReference(pd9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        hy6 hy6Var;
        hy6 hy6Var2;
        bz6 bz6Var;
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
                pd9 pd9Var = (pd9) this.b.get();
                if (pd9Var != null) {
                    SparseArray sparseArray = pd9Var.n;
                    vd9 vd9Var = pd9Var.r;
                    ArrayList arrayList = vd9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    qd9 qd9Var = null;
                    qd9 qd9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == pd9Var.h) {
                                pd9Var.h = 0;
                                if (vd9Var.E == pd9Var) {
                                    vd9Var.q();
                                }
                            }
                            if (((sd9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                sd9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (pd9Var.f == 0 && i3 == pd9Var.h && i4 >= 1) {
                                    pd9Var.h = 0;
                                    pd9Var.f = i4;
                                    eq4 a = eq4.a(bundle);
                                    if (vd9Var.E == pd9Var) {
                                        vd9Var.g(a);
                                    }
                                    if (vd9Var.E == pd9Var) {
                                        vd9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((qd9) arrayList.get(i5)).b(vd9Var.E);
                                            i5++;
                                        }
                                        jy6 jy6Var = (jy6) vd9Var.h;
                                        if (jy6Var != null) {
                                            pd9 pd9Var2 = vd9Var.E;
                                            int i6 = pd9Var2.d;
                                            pd9Var2.d = i6 + 1;
                                            pd9Var2.b(10, i6, 0, jy6Var.a, null);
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
                                sd9 sd9Var = (sd9) sparseArray.get(i3);
                                if (sd9Var != null) {
                                    sparseArray.remove(i3);
                                    sd9Var.b(bundle2);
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
                                if (((sd9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    sd9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (pd9Var.f != 0) {
                                    eq4 a2 = eq4.a(bundle4);
                                    if (vd9Var.E == pd9Var) {
                                        vd9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                sd9 sd9Var2 = (sd9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    sd9Var2.b(bundle5);
                                    break;
                                } else {
                                    sd9Var2.getClass();
                                    sd9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (pd9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        hy6Var = new hy6(bundle7);
                                    } else {
                                        hy6Var = null;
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
                                            bz6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                hy6Var2 = new hy6(bundle9);
                                            } else {
                                                hy6Var2 = null;
                                            }
                                            bz6Var = new bz6(hy6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(bz6Var);
                                    }
                                    if (vd9Var.E == pd9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                qd9 qd9Var3 = (qd9) obj3;
                                                if (qd9Var3.a() == i4) {
                                                    qd9Var2 = qd9Var3;
                                                }
                                            }
                                        }
                                        if (qd9Var2 instanceof td9) {
                                            ((td9) qd9Var2).l(hy6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (vd9Var.E == pd9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        qd9 qd9Var4 = (qd9) obj4;
                                        if (qd9Var4.a() == i4) {
                                            qd9Var = qd9Var4;
                                        }
                                    }
                                }
                                a38 a38Var = vd9Var.G;
                                if (a38Var != null && (qd9Var instanceof dz6)) {
                                    dz6 dz6Var = (dz6) qd9Var;
                                    p25 p25Var = (p25) ((dg3) a38Var.b).c;
                                    if (p25Var.e == dz6Var) {
                                        p25Var.i(p25Var.c(), 2);
                                    }
                                }
                                arrayList.remove(qd9Var);
                                qd9Var.c();
                                vd9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = vd9.H;
                    return;
                }
                return;
        }
    }

    public qc() {
    }
}
