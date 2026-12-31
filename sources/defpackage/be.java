package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class be extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public be(md9 md9Var) {
        this.b = new WeakReference(md9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        ty6 ty6Var;
        ty6 ty6Var2;
        nz6 nz6Var;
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
                md9 md9Var = (md9) this.b.get();
                if (md9Var != null) {
                    SparseArray sparseArray = md9Var.n;
                    sd9 sd9Var = md9Var.r;
                    ArrayList arrayList = sd9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    nd9 nd9Var = null;
                    nd9 nd9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == md9Var.h) {
                                md9Var.h = 0;
                                if (sd9Var.H == md9Var) {
                                    sd9Var.q();
                                }
                            }
                            if (((pd9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                pd9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (md9Var.f == 0 && i3 == md9Var.h && i4 >= 1) {
                                    md9Var.h = 0;
                                    md9Var.f = i4;
                                    lq4 a = lq4.a(bundle);
                                    if (sd9Var.H == md9Var) {
                                        sd9Var.g(a);
                                    }
                                    if (sd9Var.H == md9Var) {
                                        sd9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((nd9) arrayList.get(i5)).b(sd9Var.H);
                                            i5++;
                                        }
                                        vy6 vy6Var = (vy6) sd9Var.h;
                                        if (vy6Var != null) {
                                            md9 md9Var2 = sd9Var.H;
                                            int i6 = md9Var2.d;
                                            md9Var2.d = i6 + 1;
                                            md9Var2.b(10, i6, 0, vy6Var.a, null);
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
                                pd9 pd9Var = (pd9) sparseArray.get(i3);
                                if (pd9Var != null) {
                                    sparseArray.remove(i3);
                                    pd9Var.b(bundle2);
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
                                if (((pd9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    pd9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (md9Var.f != 0) {
                                    lq4 a2 = lq4.a(bundle4);
                                    if (sd9Var.H == md9Var) {
                                        sd9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                pd9 pd9Var2 = (pd9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    pd9Var2.b(bundle5);
                                    break;
                                } else {
                                    pd9Var2.getClass();
                                    pd9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (md9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        ty6Var = new ty6(bundle7);
                                    } else {
                                        ty6Var = null;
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
                                            nz6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                ty6Var2 = new ty6(bundle9);
                                            } else {
                                                ty6Var2 = null;
                                            }
                                            nz6Var = new nz6(ty6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(nz6Var);
                                    }
                                    if (sd9Var.H == md9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                nd9 nd9Var3 = (nd9) obj3;
                                                if (nd9Var3.a() == i4) {
                                                    nd9Var2 = nd9Var3;
                                                }
                                            }
                                        }
                                        if (nd9Var2 instanceof qd9) {
                                            ((qd9) nd9Var2).l(ty6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (sd9Var.H == md9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        nd9 nd9Var4 = (nd9) obj4;
                                        if (nd9Var4.a() == i4) {
                                            nd9Var = nd9Var4;
                                        }
                                    }
                                }
                                s09 s09Var = sd9Var.J;
                                if (s09Var != null && (nd9Var instanceof pz6)) {
                                    pz6 pz6Var = (pz6) nd9Var;
                                    t45 t45Var = (t45) ((rg3) s09Var.b).c;
                                    if (t45Var.e == pz6Var) {
                                        t45Var.i(t45Var.c(), 2);
                                    }
                                }
                                arrayList.remove(nd9Var);
                                nd9Var.c();
                                sd9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = sd9.K;
                    return;
                }
                return;
        }
    }

    public be() {
    }
}
