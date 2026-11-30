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

    public qc(hb9 hb9Var) {
        this.b = new WeakReference(hb9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        iw6 iw6Var;
        iw6 iw6Var2;
        cx6 cx6Var;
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
                hb9 hb9Var = (hb9) this.b.get();
                if (hb9Var != null) {
                    SparseArray sparseArray = hb9Var.n;
                    nb9 nb9Var = hb9Var.r;
                    ArrayList arrayList = nb9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    ib9 ib9Var = null;
                    ib9 ib9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == hb9Var.h) {
                                hb9Var.h = 0;
                                if (nb9Var.E == hb9Var) {
                                    nb9Var.q();
                                }
                            }
                            if (((kb9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                kb9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (hb9Var.f == 0 && i3 == hb9Var.h && i4 >= 1) {
                                    hb9Var.h = 0;
                                    hb9Var.f = i4;
                                    dp4 a = dp4.a(bundle);
                                    if (nb9Var.E == hb9Var) {
                                        nb9Var.g(a);
                                    }
                                    if (nb9Var.E == hb9Var) {
                                        nb9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ib9) arrayList.get(i5)).b(nb9Var.E);
                                            i5++;
                                        }
                                        kw6 kw6Var = (kw6) nb9Var.h;
                                        if (kw6Var != null) {
                                            hb9 hb9Var2 = nb9Var.E;
                                            int i6 = hb9Var2.d;
                                            hb9Var2.d = i6 + 1;
                                            hb9Var2.b(10, i6, 0, kw6Var.a, null);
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
                                kb9 kb9Var = (kb9) sparseArray.get(i3);
                                if (kb9Var != null) {
                                    sparseArray.remove(i3);
                                    kb9Var.b(bundle2);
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
                                if (((kb9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    kb9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (hb9Var.f != 0) {
                                    dp4 a2 = dp4.a(bundle4);
                                    if (nb9Var.E == hb9Var) {
                                        nb9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                kb9 kb9Var2 = (kb9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    kb9Var2.b(bundle5);
                                    break;
                                } else {
                                    kb9Var2.getClass();
                                    kb9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (hb9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        iw6Var = new iw6(bundle7);
                                    } else {
                                        iw6Var = null;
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
                                            cx6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                iw6Var2 = new iw6(bundle9);
                                            } else {
                                                iw6Var2 = null;
                                            }
                                            cx6Var = new cx6(iw6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(cx6Var);
                                    }
                                    if (nb9Var.E == hb9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                ib9 ib9Var3 = (ib9) obj3;
                                                if (ib9Var3.a() == i4) {
                                                    ib9Var2 = ib9Var3;
                                                }
                                            }
                                        }
                                        if (ib9Var2 instanceof lb9) {
                                            ((lb9) ib9Var2).l(iw6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (nb9Var.E == hb9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        ib9 ib9Var4 = (ib9) obj4;
                                        if (ib9Var4.a() == i4) {
                                            ib9Var = ib9Var4;
                                        }
                                    }
                                }
                                t08 t08Var = nb9Var.G;
                                if (t08Var != null && (ib9Var instanceof ex6)) {
                                    ex6 ex6Var = (ex6) ib9Var;
                                    x05 x05Var = (x05) ((hf3) t08Var.b).c;
                                    if (x05Var.e == ex6Var) {
                                        x05Var.i(x05Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ib9Var);
                                ib9Var.c();
                                nb9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = nb9.H;
                    return;
                }
                return;
        }
    }

    public qc() {
    }
}
