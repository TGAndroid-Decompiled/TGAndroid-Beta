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

    public de(pp9 pp9Var) {
        this.b = new WeakReference(pp9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        z77 z77Var;
        z77 z77Var2;
        t87 t87Var;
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
                pp9 pp9Var = (pp9) this.b.get();
                if (pp9Var != null) {
                    SparseArray sparseArray = pp9Var.n;
                    vp9 vp9Var = pp9Var.r;
                    ArrayList arrayList = vp9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    qp9 qp9Var = null;
                    qp9 qp9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == pp9Var.h) {
                                pp9Var.h = 0;
                                if (vp9Var.H == pp9Var) {
                                    vp9Var.q();
                                }
                            }
                            if (((sp9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                sp9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (pp9Var.f == 0 && i3 == pp9Var.h && i4 >= 1) {
                                    pp9Var.h = 0;
                                    pp9Var.f = i4;
                                    bx4 a = bx4.a(bundle);
                                    if (vp9Var.H == pp9Var) {
                                        vp9Var.g(a);
                                    }
                                    if (vp9Var.H == pp9Var) {
                                        vp9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((qp9) arrayList.get(i5)).b(vp9Var.H);
                                            i5++;
                                        }
                                        b87 b87Var = (b87) vp9Var.h;
                                        if (b87Var != null) {
                                            pp9 pp9Var2 = vp9Var.H;
                                            int i6 = pp9Var2.d;
                                            pp9Var2.d = i6 + 1;
                                            pp9Var2.b(10, i6, 0, b87Var.a, null);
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
                                sp9 sp9Var = (sp9) sparseArray.get(i3);
                                if (sp9Var != null) {
                                    sparseArray.remove(i3);
                                    sp9Var.b(bundle2);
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
                                if (((sp9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    sp9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (pp9Var.f != 0) {
                                    bx4 a2 = bx4.a(bundle4);
                                    if (vp9Var.H == pp9Var) {
                                        vp9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                sp9 sp9Var2 = (sp9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    sp9Var2.b(bundle5);
                                    break;
                                } else {
                                    sp9Var2.getClass();
                                    sp9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (pp9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        z77Var = new z77(bundle7);
                                    } else {
                                        z77Var = null;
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
                                            t87Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                z77Var2 = new z77(bundle9);
                                            } else {
                                                z77Var2 = null;
                                            }
                                            t87Var = new t87(z77Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(t87Var);
                                    }
                                    if (vp9Var.H == pp9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                qp9 qp9Var3 = (qp9) obj3;
                                                if (qp9Var3.a() == i4) {
                                                    qp9Var2 = qp9Var3;
                                                }
                                            }
                                        }
                                        if (qp9Var2 instanceof tp9) {
                                            ((tp9) qp9Var2).l(z77Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (vp9Var.H == pp9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        qp9 qp9Var4 = (qp9) obj4;
                                        if (qp9Var4.a() == i4) {
                                            qp9Var = qp9Var4;
                                        }
                                    }
                                }
                                zj9 zj9Var = vp9Var.J;
                                if (zj9Var != null && (qp9Var instanceof v87)) {
                                    v87 v87Var = (v87) qp9Var;
                                    sb5 sb5Var = (sb5) ((kl3) zj9Var.b).c;
                                    if (sb5Var.e == v87Var) {
                                        sb5Var.i(sb5Var.c(), 2);
                                    }
                                }
                                arrayList.remove(qp9Var);
                                qp9Var.c();
                                vp9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = vp9.K;
                    return;
                }
                return;
        }
    }

    public de() {
    }
}
