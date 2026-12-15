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

    public cd(yh9 yh9Var) {
        this.b = new WeakReference(yh9Var);
    }

    @Override
    public final void handleMessage(Message message) {
        i17 i17Var;
        i17 i17Var2;
        c27 c27Var;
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
                yh9 yh9Var = (yh9) this.b.get();
                if (yh9Var != null) {
                    SparseArray sparseArray = yh9Var.n;
                    ei9 ei9Var = yh9Var.r;
                    ArrayList arrayList = ei9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    String str = null;
                    zh9 zh9Var = null;
                    zh9 zh9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == yh9Var.h) {
                                yh9Var.h = 0;
                                if (ei9Var.E == yh9Var) {
                                    ei9Var.q();
                                }
                            }
                            if (((bi9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                bi9.a(null, null);
                                return;
                            }
                            return;
                        case 1:
                            return;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (yh9Var.f == 0 && i3 == yh9Var.h && i4 >= 1) {
                                    yh9Var.h = 0;
                                    yh9Var.f = i4;
                                    cs4 a = cs4.a(bundle);
                                    if (ei9Var.E == yh9Var) {
                                        ei9Var.g(a);
                                    }
                                    if (ei9Var.E == yh9Var) {
                                        ei9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((zh9) arrayList.get(i5)).b(ei9Var.E);
                                            i5++;
                                        }
                                        k17 k17Var = (k17) ei9Var.h;
                                        if (k17Var != null) {
                                            yh9 yh9Var2 = ei9Var.E;
                                            int i6 = yh9Var2.d;
                                            yh9Var2.d = i6 + 1;
                                            yh9Var2.b(10, i6, 0, k17Var.a, null);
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
                                bi9 bi9Var = (bi9) sparseArray.get(i3);
                                if (bi9Var != null) {
                                    sparseArray.remove(i3);
                                    bi9Var.b(bundle2);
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
                                if (((bi9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    bi9.a(str, bundle3);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (yh9Var.f != 0) {
                                    cs4 a2 = cs4.a(bundle4);
                                    if (ei9Var.E == yh9Var) {
                                        ei9Var.g(a2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                bi9 bi9Var2 = (bi9) sparseArray.get(i3);
                                if (bundle5.containsKey("routeId")) {
                                    sparseArray.remove(i3);
                                    bi9Var2.b(bundle5);
                                    break;
                                } else {
                                    bi9Var2.getClass();
                                    bi9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                }
                            } else {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (yh9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    if (bundle7 != null) {
                                        i17Var = new i17(bundle7);
                                    } else {
                                        i17Var = null;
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
                                            c27Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            if (bundle9 != null) {
                                                i17Var2 = new i17(bundle9);
                                            } else {
                                                i17Var2 = null;
                                            }
                                            c27Var = new c27(i17Var2, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(c27Var);
                                    }
                                    if (ei9Var.E == yh9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                zh9 zh9Var3 = (zh9) obj3;
                                                if (zh9Var3.a() == i4) {
                                                    zh9Var2 = zh9Var3;
                                                }
                                            }
                                        }
                                        if (zh9Var2 instanceof ci9) {
                                            ((ci9) zh9Var2).l(i17Var, arrayList2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            break;
                        case 8:
                            if (ei9Var.E == yh9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        zh9 zh9Var4 = (zh9) obj4;
                                        if (zh9Var4.a() == i4) {
                                            zh9Var = zh9Var4;
                                        }
                                    }
                                }
                                x78 x78Var = ei9Var.G;
                                if (x78Var != null && (zh9Var instanceof e27)) {
                                    e27 e27Var = (e27) zh9Var;
                                    v55 v55Var = (v55) ((sh3) x78Var.b).c;
                                    if (v55Var.e == e27Var) {
                                        v55Var.i(v55Var.c(), 2);
                                    }
                                }
                                arrayList.remove(zh9Var);
                                zh9Var.c();
                                ei9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = ei9.H;
                    return;
                }
                return;
        }
    }

    public cd() {
    }
}
