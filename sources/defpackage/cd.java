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

    public cd(zh9 zh9Var) {
        this.b = new WeakReference(zh9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        j17 j17Var;
        j17 j17Var2;
        d27 d27Var;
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
                zh9 zh9Var = (zh9) this.b.get();
                if (zh9Var != null) {
                    SparseArray sparseArray = zh9Var.n;
                    fi9 fi9Var = zh9Var.r;
                    ArrayList arrayList = fi9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    ai9 ai9Var = null;
                    ai9 ai9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == zh9Var.h) {
                                zh9Var.h = 0;
                                if (fi9Var.E == zh9Var) {
                                    fi9Var.q();
                                }
                            }
                            if (((ci9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                ci9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (zh9Var.f == 0 && i3 == zh9Var.h && i4 >= 1) {
                                    zh9Var.h = 0;
                                    zh9Var.f = i4;
                                    ds4 a = ds4.a(bundle);
                                    if (fi9Var.E == zh9Var) {
                                        fi9Var.g(a);
                                    }
                                    if (fi9Var.E == zh9Var) {
                                        fi9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ai9) arrayList.get(i5)).b(fi9Var.E);
                                            i5++;
                                        }
                                        l17 l17Var = (l17) fi9Var.h;
                                        if (l17Var != null) {
                                            zh9 zh9Var2 = fi9Var.E;
                                            int i6 = zh9Var2.d;
                                            zh9Var2.d = i6 + 1;
                                            zh9Var2.b(10, i6, 0, l17Var.a, null);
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
                                ci9 ci9Var = (ci9) sparseArray.get(i3);
                                if (ci9Var != null) {
                                    sparseArray.remove(i3);
                                    ci9Var.b(bundle2);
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
                                if (((ci9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    ci9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (zh9Var.f != 0) {
                                    ds4 a2 = ds4.a(bundle4);
                                    if (fi9Var.E == zh9Var) {
                                        fi9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                ci9 ci9Var2 = (ci9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    ci9Var2.b(bundle5);
                                    break;
                                } else {
                                    ci9Var2.getClass();
                                    ci9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (zh9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        j17Var = new j17(bundle7);
                                    } else {
                                        j17Var = null;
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
                                            d27Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                j17Var2 = new j17(bundle9);
                                            } else {
                                                j17Var2 = null;
                                            }
                                            d27Var = new d27(j17Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(d27Var);
                                    }
                                    if (fi9Var.E == zh9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                ai9 ai9Var3 = (ai9) obj3;
                                                if (ai9Var3.a() == i4) {
                                                    ai9Var2 = ai9Var3;
                                                }
                                            }
                                        }
                                        if (ai9Var2 instanceof di9) {
                                            ((di9) ai9Var2).l(j17Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (fi9Var.E == zh9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        ai9 ai9Var4 = (ai9) obj4;
                                        if (ai9Var4.a() == i4) {
                                            ai9Var = ai9Var4;
                                        }
                                    }
                                }
                                y78 y78Var = fi9Var.G;
                                if (y78Var != null && (ai9Var instanceof f27)) {
                                    f27 f27Var = (f27) ai9Var;
                                    w55 w55Var = (w55) ((sh3) y78Var.b).c;
                                    if (w55Var.e == f27Var) {
                                        w55Var.i(w55Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ai9Var);
                                ai9Var.c();
                                fi9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = fi9.H;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
