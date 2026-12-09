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

    public cd(ch9 ch9Var) {
        this.b = new WeakReference(ch9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        x07 x07Var;
        x07 x07Var2;
        r17 r17Var;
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
                ch9 ch9Var = (ch9) this.b.get();
                if (ch9Var != null) {
                    SparseArray sparseArray = ch9Var.n;
                    ih9 ih9Var = ch9Var.r;
                    ArrayList arrayList = ih9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    dh9 dh9Var = null;
                    dh9 dh9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == ch9Var.h) {
                                ch9Var.h = 0;
                                if (ih9Var.E == ch9Var) {
                                    ih9Var.q();
                                }
                            }
                            if (((fh9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                fh9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (ch9Var.f == 0 && i3 == ch9Var.h && i4 >= 1) {
                                    ch9Var.h = 0;
                                    ch9Var.f = i4;
                                    pr4 a = pr4.a(bundle);
                                    if (ih9Var.E == ch9Var) {
                                        ih9Var.g(a);
                                    }
                                    if (ih9Var.E == ch9Var) {
                                        ih9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((dh9) arrayList.get(i5)).b(ih9Var.E);
                                            i5++;
                                        }
                                        z07 z07Var = (z07) ih9Var.h;
                                        if (z07Var != null) {
                                            ch9 ch9Var2 = ih9Var.E;
                                            int i6 = ch9Var2.d;
                                            ch9Var2.d = i6 + 1;
                                            ch9Var2.b(10, i6, 0, z07Var.a, null);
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
                                fh9 fh9Var = (fh9) sparseArray.get(i3);
                                if (fh9Var != null) {
                                    sparseArray.remove(i3);
                                    fh9Var.b(bundle2);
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
                                if (((fh9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    fh9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (ch9Var.f != 0) {
                                    pr4 a2 = pr4.a(bundle4);
                                    if (ih9Var.E == ch9Var) {
                                        ih9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                fh9 fh9Var2 = (fh9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    fh9Var2.b(bundle5);
                                    break;
                                } else {
                                    fh9Var2.getClass();
                                    fh9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (ch9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        x07Var = new x07(bundle7);
                                    } else {
                                        x07Var = null;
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
                                            r17Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                x07Var2 = new x07(bundle9);
                                            } else {
                                                x07Var2 = null;
                                            }
                                            r17Var = new r17(x07Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(r17Var);
                                    }
                                    if (ih9Var.E == ch9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                dh9 dh9Var3 = (dh9) obj3;
                                                if (dh9Var3.a() == i4) {
                                                    dh9Var2 = dh9Var3;
                                                }
                                            }
                                        }
                                        if (dh9Var2 instanceof gh9) {
                                            ((gh9) dh9Var2).l(x07Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (ih9Var.E == ch9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        dh9 dh9Var4 = (dh9) obj4;
                                        if (dh9Var4.a() == i4) {
                                            dh9Var = dh9Var4;
                                        }
                                    }
                                }
                                p68 p68Var = ih9Var.G;
                                if (p68Var != null && (dh9Var instanceof t17)) {
                                    t17 t17Var = (t17) dh9Var;
                                    e55 e55Var = (e55) ((hh3) p68Var.b).c;
                                    if (e55Var.e == t17Var) {
                                        e55Var.i(e55Var.c(), 2);
                                    }
                                }
                                arrayList.remove(dh9Var);
                                dh9Var.c();
                                ih9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = ih9.H;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
