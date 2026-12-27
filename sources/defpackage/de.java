package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class de extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public de(jq9 jq9Var) {
        this.b = new WeakReference(jq9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        h87 h87Var;
        h87 h87Var2;
        b97 b97Var;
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
                jq9 jq9Var = (jq9) this.b.get();
                if (jq9Var != null) {
                    SparseArray sparseArray = jq9Var.n;
                    pq9 pq9Var = jq9Var.r;
                    ArrayList arrayList = pq9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    kq9 kq9Var = null;
                    kq9 kq9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == jq9Var.h) {
                                jq9Var.h = 0;
                                if (pq9Var.H == jq9Var) {
                                    pq9Var.q();
                                }
                            }
                            if (((mq9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                mq9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (jq9Var.f == 0 && i3 == jq9Var.h && i4 >= 1) {
                                    jq9Var.h = 0;
                                    jq9Var.f = i4;
                                    xw4 a = xw4.a(bundle);
                                    if (pq9Var.H == jq9Var) {
                                        pq9Var.g(a);
                                    }
                                    if (pq9Var.H == jq9Var) {
                                        pq9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((kq9) arrayList.get(i5)).b(pq9Var.H);
                                            i5++;
                                        }
                                        j87 j87Var = (j87) pq9Var.h;
                                        if (j87Var != null) {
                                            jq9 jq9Var2 = pq9Var.H;
                                            int i6 = jq9Var2.d;
                                            jq9Var2.d = i6 + 1;
                                            jq9Var2.b(10, i6, 0, j87Var.a, null);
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
                                mq9 mq9Var = (mq9) sparseArray.get(i3);
                                if (mq9Var != null) {
                                    sparseArray.remove(i3);
                                    mq9Var.b(bundle2);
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
                                if (((mq9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    mq9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (jq9Var.f != 0) {
                                    xw4 a2 = xw4.a(bundle4);
                                    if (pq9Var.H == jq9Var) {
                                        pq9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                mq9 mq9Var2 = (mq9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    mq9Var2.b(bundle5);
                                    break;
                                } else {
                                    mq9Var2.getClass();
                                    mq9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (jq9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        h87Var = new h87(bundle7);
                                    } else {
                                        h87Var = null;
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
                                            b97Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                h87Var2 = new h87(bundle9);
                                            } else {
                                                h87Var2 = null;
                                            }
                                            b97Var = new b97(h87Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(b97Var);
                                    }
                                    if (pq9Var.H == jq9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                kq9 kq9Var3 = (kq9) obj3;
                                                if (kq9Var3.a() == i4) {
                                                    kq9Var2 = kq9Var3;
                                                }
                                            }
                                        }
                                        if (kq9Var2 instanceof nq9) {
                                            ((nq9) kq9Var2).l(h87Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (pq9Var.H == jq9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        kq9 kq9Var4 = (kq9) obj4;
                                        if (kq9Var4.a() == i4) {
                                            kq9Var = kq9Var4;
                                        }
                                    }
                                }
                                ui9 ui9Var = pq9Var.J;
                                if (ui9Var != null && (kq9Var instanceof d97)) {
                                    d97 d97Var = (d97) kq9Var;
                                    pb5 pb5Var = (pb5) ((fl3) ui9Var.b).c;
                                    if (pb5Var.e == d97Var) {
                                        pb5Var.i(pb5Var.c(), 2);
                                    }
                                }
                                arrayList.remove(kq9Var);
                                kq9Var.c();
                                pq9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = pq9.K;
                    return;
                }
                return;
        }
    }

    public de() {
    }
}
