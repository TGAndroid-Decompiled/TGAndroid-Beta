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

    public cd(vh9 vh9Var) {
        this.b = new WeakReference(vh9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        f17 f17Var;
        f17 f17Var2;
        z17 z17Var;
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
                vh9 vh9Var = (vh9) this.b.get();
                if (vh9Var != null) {
                    SparseArray sparseArray = vh9Var.n;
                    bi9 bi9Var = vh9Var.r;
                    ArrayList arrayList = bi9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    wh9 wh9Var = null;
                    wh9 wh9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == vh9Var.h) {
                                vh9Var.h = 0;
                                if (bi9Var.E == vh9Var) {
                                    bi9Var.q();
                                }
                            }
                            if (((yh9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                yh9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (vh9Var.f == 0 && i3 == vh9Var.h && i4 >= 1) {
                                    vh9Var.h = 0;
                                    vh9Var.f = i4;
                                    as4 a = as4.a(bundle);
                                    if (bi9Var.E == vh9Var) {
                                        bi9Var.g(a);
                                    }
                                    if (bi9Var.E == vh9Var) {
                                        bi9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((wh9) arrayList.get(i5)).b(bi9Var.E);
                                            i5++;
                                        }
                                        h17 h17Var = (h17) bi9Var.h;
                                        if (h17Var != null) {
                                            vh9 vh9Var2 = bi9Var.E;
                                            int i6 = vh9Var2.d;
                                            vh9Var2.d = i6 + 1;
                                            vh9Var2.b(10, i6, 0, h17Var.a, null);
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
                                yh9 yh9Var = (yh9) sparseArray.get(i3);
                                if (yh9Var != null) {
                                    sparseArray.remove(i3);
                                    yh9Var.b(bundle2);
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
                                if (((yh9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    yh9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (vh9Var.f != 0) {
                                    as4 a2 = as4.a(bundle4);
                                    if (bi9Var.E == vh9Var) {
                                        bi9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                yh9 yh9Var2 = (yh9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    yh9Var2.b(bundle5);
                                    break;
                                } else {
                                    yh9Var2.getClass();
                                    yh9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (vh9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        f17Var = new f17(bundle7);
                                    } else {
                                        f17Var = null;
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
                                            z17Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                f17Var2 = new f17(bundle9);
                                            } else {
                                                f17Var2 = null;
                                            }
                                            z17Var = new z17(f17Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(z17Var);
                                    }
                                    if (bi9Var.E == vh9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                wh9 wh9Var3 = (wh9) obj3;
                                                if (wh9Var3.a() == i4) {
                                                    wh9Var2 = wh9Var3;
                                                }
                                            }
                                        }
                                        if (wh9Var2 instanceof zh9) {
                                            ((zh9) wh9Var2).l(f17Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (bi9Var.E == vh9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        wh9 wh9Var4 = (wh9) obj4;
                                        if (wh9Var4.a() == i4) {
                                            wh9Var = wh9Var4;
                                        }
                                    }
                                }
                                u78 u78Var = bi9Var.G;
                                if (u78Var != null && (wh9Var instanceof b27)) {
                                    b27 b27Var = (b27) wh9Var;
                                    t55 t55Var = (t55) ((sh3) u78Var.b).c;
                                    if (t55Var.e == b27Var) {
                                        t55Var.i(t55Var.c(), 2);
                                    }
                                }
                                arrayList.remove(wh9Var);
                                wh9Var.c();
                                bi9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = bi9.H;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
