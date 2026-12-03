package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class v42 extends lc9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public v42(i03 i03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = i03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<e03> list : hashMap.values()) {
            for (e03 e03Var : list) {
                this.f.add(e03Var);
            }
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                if (pd9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final w42 E(int i) {
        int j;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (w42) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (j = zt2.j(2, i, arrayList2)) < arrayList.size()) {
            return (w42) arrayList.get(j);
        }
        return null;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                ArrayList arrayList = (ArrayList) this.h;
                int size = this.e.size();
                if (this.f.isEmpty() && !arrayList.isEmpty()) {
                    size += arrayList.size() + 2;
                }
                return size + 1;
            default:
                ArrayList arrayList2 = this.e;
                if (arrayList2 == null) {
                    return 0;
                }
                return arrayList2.size();
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == b() - 1) {
                    return 3;
                }
                int size = this.e.size();
                if (i == size) {
                    return 2;
                }
                if (i == size + 1) {
                    return 0;
                }
                return 1;
            default:
                return 0;
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((d52) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                d52 d52Var = (d52) obj;
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        w42 E = E(i);
                        oka okaVar = (oka) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            okaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            okaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            okaVar.b(d52Var.g0.containsKey(file.toString()), !d52Var.j0);
                            return;
                        } else {
                            okaVar.b(false, !d52Var.j0);
                            return;
                        }
                    }
                    return;
                }
                hj5 hj5Var = (hj5) view;
                if (d52Var.q0) {
                    hj5Var.setText(qf6.M0(2131746081, null));
                    return;
                } else {
                    hj5Var.setText(qf6.M0(2131746082, null));
                    return;
                }
            default:
                e03 e03Var = (e03) this.e.get(i);
                osb osbVar = (osb) pd9Var.a;
                CharSequence m = tx3.m(i03.a0(e03Var), osbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((i03) obj).h) {
                    str = "+" + e03Var.c;
                }
                osbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View hj5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                stb stbVar = ((d52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            hj5Var = new View(context);
                            hj5Var.setTag(-33024);
                        } else {
                            hj5Var = new fia(context, (ep9) null);
                        }
                    } else {
                        hj5Var = new oka(1, stbVar, context);
                    }
                } else {
                    hj5Var = new hj5(context, stbVar);
                }
                return new pd9(hj5Var);
            default:
                return new pd9(i03.Z(context));
        }
    }

    public v42(d52 d52Var, Context context) {
        this.c = (byte) 0;
        this.n = d52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
