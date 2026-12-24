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

    public de(pq9 pq9Var) {
        this.b = new WeakReference(pq9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        o87 o87Var;
        o87 o87Var2;
        i97 i97Var;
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
                pq9 pq9Var = (pq9) this.b.get();
                if (pq9Var != null) {
                    SparseArray sparseArray = pq9Var.n;
                    vq9 vq9Var = pq9Var.r;
                    ArrayList arrayList = vq9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    qq9 qq9Var = null;
                    qq9 qq9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == pq9Var.h) {
                                pq9Var.h = 0;
                                if (vq9Var.H == pq9Var) {
                                    vq9Var.q();
                                }
                            }
                            if (((sq9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                sq9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (pq9Var.f == 0 && i3 == pq9Var.h && i4 >= 1) {
                                    pq9Var.h = 0;
                                    pq9Var.f = i4;
                                    dx4 a = dx4.a(bundle);
                                    if (vq9Var.H == pq9Var) {
                                        vq9Var.g(a);
                                    }
                                    if (vq9Var.H == pq9Var) {
                                        vq9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((qq9) arrayList.get(i5)).b(vq9Var.H);
                                            i5++;
                                        }
                                        q87 q87Var = (q87) vq9Var.h;
                                        if (q87Var != null) {
                                            pq9 pq9Var2 = vq9Var.H;
                                            int i6 = pq9Var2.d;
                                            pq9Var2.d = i6 + 1;
                                            pq9Var2.b(10, i6, 0, q87Var.a, null);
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
                                sq9 sq9Var = (sq9) sparseArray.get(i3);
                                if (sq9Var != null) {
                                    sparseArray.remove(i3);
                                    sq9Var.b(bundle2);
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
                                if (((sq9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    sq9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (pq9Var.f != 0) {
                                    dx4 a2 = dx4.a(bundle4);
                                    if (vq9Var.H == pq9Var) {
                                        vq9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                sq9 sq9Var2 = (sq9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    sq9Var2.b(bundle5);
                                    break;
                                } else {
                                    sq9Var2.getClass();
                                    sq9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (pq9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        o87Var = new o87(bundle7);
                                    } else {
                                        o87Var = null;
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
                                            i97Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                o87Var2 = new o87(bundle9);
                                            } else {
                                                o87Var2 = null;
                                            }
                                            i97Var = new i97(o87Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(i97Var);
                                    }
                                    if (vq9Var.H == pq9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                qq9 qq9Var3 = (qq9) obj3;
                                                if (qq9Var3.a() == i4) {
                                                    qq9Var2 = qq9Var3;
                                                }
                                            }
                                        }
                                        if (qq9Var2 instanceof tq9) {
                                            ((tq9) qq9Var2).l(o87Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (vq9Var.H == pq9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        qq9 qq9Var4 = (qq9) obj4;
                                        if (qq9Var4.a() == i4) {
                                            qq9Var = qq9Var4;
                                        }
                                    }
                                }
                                jk9 jk9Var = vq9Var.J;
                                if (jk9Var != null && (qq9Var instanceof k97)) {
                                    k97 k97Var = (k97) qq9Var;
                                    vb5 vb5Var = (vb5) ((ml3) jk9Var.b).c;
                                    if (vb5Var.e == k97Var) {
                                        vb5Var.i(vb5Var.c(), 2);
                                    }
                                }
                                arrayList.remove(qq9Var);
                                qq9Var.c();
                                vq9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = vq9.K;
                    return;
                }
                return;
        }
    }

    public de() {
    }
}
