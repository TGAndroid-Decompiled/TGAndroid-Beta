package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class rd extends Handler {
    public final byte a = 0;
    public WeakReference b;

    public rd(rb9 rb9Var) {
        this.b = new WeakReference(rb9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        cx6 cx6Var;
        cx6 cx6Var2;
        wx6 wx6Var;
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
                rb9 rb9Var = (rb9) this.b.get();
                if (rb9Var != null) {
                    SparseArray sparseArray = rb9Var.n;
                    xb9 xb9Var = rb9Var.r;
                    ArrayList arrayList = xb9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    sb9 sb9Var = null;
                    sb9 sb9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == rb9Var.h) {
                                rb9Var.h = 0;
                                if (xb9Var.E == rb9Var) {
                                    xb9Var.q();
                                }
                            }
                            if (((ub9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                ub9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (rb9Var.f == 0 && i3 == rb9Var.h && i4 >= 1) {
                                    rb9Var.h = 0;
                                    rb9Var.f = i4;
                                    ip4 a = ip4.a(bundle);
                                    if (xb9Var.E == rb9Var) {
                                        xb9Var.g(a);
                                    }
                                    if (xb9Var.E == rb9Var) {
                                        xb9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((sb9) arrayList.get(i5)).b(xb9Var.E);
                                            i5++;
                                        }
                                        ex6 ex6Var = (ex6) xb9Var.h;
                                        if (ex6Var != null) {
                                            rb9 rb9Var2 = xb9Var.E;
                                            int i6 = rb9Var2.d;
                                            rb9Var2.d = i6 + 1;
                                            rb9Var2.b(10, i6, 0, ex6Var.a, null);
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
                                ub9 ub9Var = (ub9) sparseArray.get(i3);
                                if (ub9Var != null) {
                                    sparseArray.remove(i3);
                                    ub9Var.b(bundle2);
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
                                if (((ub9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    ub9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (rb9Var.f != 0) {
                                    ip4 a2 = ip4.a(bundle4);
                                    if (xb9Var.E == rb9Var) {
                                        xb9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                ub9 ub9Var2 = (ub9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    ub9Var2.b(bundle5);
                                    break;
                                } else {
                                    ub9Var2.getClass();
                                    ub9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (rb9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        cx6Var = new cx6(bundle7);
                                    } else {
                                        cx6Var = null;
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
                                            wx6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                cx6Var2 = new cx6(bundle9);
                                            } else {
                                                cx6Var2 = null;
                                            }
                                            wx6Var = new wx6(cx6Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(wx6Var);
                                    }
                                    if (xb9Var.E == rb9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                sb9 sb9Var3 = (sb9) obj3;
                                                if (sb9Var3.a() == i4) {
                                                    sb9Var2 = sb9Var3;
                                                }
                                            }
                                        }
                                        if (sb9Var2 instanceof vb9) {
                                            ((vb9) sb9Var2).l(cx6Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (xb9Var.E == rb9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        sb9 sb9Var4 = (sb9) obj4;
                                        if (sb9Var4.a() == i4) {
                                            sb9Var = sb9Var4;
                                        }
                                    }
                                }
                                y89 y89Var = xb9Var.G;
                                if (y89Var != null && (sb9Var instanceof yx6)) {
                                    yx6 yx6Var = (yx6) sb9Var;
                                    t15 t15Var = (t15) ((gg3) y89Var.b).c;
                                    if (t15Var.e == yx6Var) {
                                        t15Var.i(t15Var.c(), 2);
                                    }
                                }
                                arrayList.remove(sb9Var);
                                sb9Var.c();
                                xb9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = xb9.H;
                    return;
                }
                return;
        }
    }

    public rd() {
    }
}
