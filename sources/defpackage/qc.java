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

    public qc(sd9 sd9Var) {
        this.b = new WeakReference(sd9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        iy6 iy6Var;
        iy6 iy6Var2;
        cz6 cz6Var;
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
                sd9 sd9Var = (sd9) this.b.get();
                if (sd9Var != null) {
                    SparseArray sparseArray = sd9Var.n;
                    yd9 yd9Var = sd9Var.r;
                    ArrayList arrayList = yd9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    td9 td9Var = null;
                    td9 td9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == sd9Var.h) {
                                sd9Var.h = 0;
                                if (yd9Var.E == sd9Var) {
                                    yd9Var.q();
                                }
                            }
                            if (((vd9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                vd9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (sd9Var.f == 0 && i3 == sd9Var.h && i4 >= 1) {
                                    sd9Var.h = 0;
                                    sd9Var.f = i4;
                                    fq4 a = fq4.a(bundle);
                                    if (yd9Var.E == sd9Var) {
                                        yd9Var.g(a);
                                    }
                                    if (yd9Var.E == sd9Var) {
                                        yd9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((td9) arrayList.get(i5)).b(yd9Var.E);
                                            i5++;
                                        }
                                        ky6 ky6Var = (ky6) yd9Var.h;
                                        if (ky6Var != null) {
                                            sd9 sd9Var2 = yd9Var.E;
                                            int i6 = sd9Var2.d;
                                            sd9Var2.d = i6 + 1;
                                            sd9Var2.b(10, i6, 0, ky6Var.a, null);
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
                                vd9 vd9Var = (vd9) sparseArray.get(i3);
                                if (vd9Var != null) {
                                    sparseArray.remove(i3);
                                    vd9Var.b(bundle2);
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
                                if (((vd9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    vd9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (sd9Var.f != 0) {
                                    fq4 a2 = fq4.a(bundle4);
                                    if (yd9Var.E == sd9Var) {
                                        yd9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                vd9 vd9Var2 = (vd9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    vd9Var2.b(bundle5);
                                    break;
                                } else {
                                    vd9Var2.getClass();
                                    vd9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (sd9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        iy6Var = new iy6(bundle7);
                                    } else {
                                        iy6Var = null;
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
                                            cz6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                iy6Var2 = new iy6(bundle9);
                                            } else {
                                                iy6Var2 = null;
                                            }
                                            cz6Var = new cz6(iy6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(cz6Var);
                                    }
                                    if (yd9Var.E == sd9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                td9 td9Var3 = (td9) obj3;
                                                if (td9Var3.a() == i4) {
                                                    td9Var2 = td9Var3;
                                                }
                                            }
                                        }
                                        if (td9Var2 instanceof wd9) {
                                            ((wd9) td9Var2).l(iy6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (yd9Var.E == sd9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        td9 td9Var4 = (td9) obj4;
                                        if (td9Var4.a() == i4) {
                                            td9Var = td9Var4;
                                        }
                                    }
                                }
                                d38 d38Var = yd9Var.G;
                                if (d38Var != null && (td9Var instanceof ez6)) {
                                    ez6 ez6Var = (ez6) td9Var;
                                    q25 q25Var = (q25) ((dg3) d38Var.b).c;
                                    if (q25Var.e == ez6Var) {
                                        q25Var.i(q25Var.c(), 2);
                                    }
                                }
                                arrayList.remove(td9Var);
                                td9Var.c();
                                yd9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = yd9.H;
                    return;
                }
                return;
        }
    }

    public qc() {
    }
}
