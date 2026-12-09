package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class d52 extends gf9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public d52(r03 r03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = r03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<n03> list : hashMap.values()) {
            for (n03 n03Var : list) {
                this.f.add(n03Var);
            }
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                if (ig9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final e52 E(int i) {
        int j;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (e52) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (j = lu2.j(2, i, arrayList2)) < arrayList.size()) {
            return (e52) arrayList.get(j);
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
                ((l52) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                l52 l52Var = (l52) obj;
                int i2 = ig9Var.f;
                View view = ig9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        e52 E = E(i);
                        dna dnaVar = (dna) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dnaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            dnaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            dnaVar.b(l52Var.g0.containsKey(file.toString()), !l52Var.j0);
                            return;
                        } else {
                            dnaVar.b(false, !l52Var.j0);
                            return;
                        }
                    }
                    return;
                }
                zk5 zk5Var = (zk5) view;
                if (l52Var.q0) {
                    zk5Var.setText(kh6.M0(2131746033, null));
                    return;
                } else {
                    zk5Var.setText(kh6.M0(2131746034, null));
                    return;
                }
            default:
                n03 n03Var = (n03) this.e.get(i);
                evb evbVar = (evb) ig9Var.a;
                CharSequence m = dy3.m(r03.a0(n03Var), evbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((r03) obj).h) {
                    str = "+" + n03Var.c;
                }
                evbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View zk5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                iwb iwbVar = ((l52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            zk5Var = new View(context);
                            zk5Var.setTag(-33024);
                        } else {
                            zk5Var = new ska(context, (op9) null);
                        }
                    } else {
                        zk5Var = new dna(1, iwbVar, context);
                    }
                } else {
                    zk5Var = new zk5(context, iwbVar);
                }
                return new ig9(zk5Var);
            default:
                return new ig9(r03.Z(context));
        }
    }

    public d52(l52 l52Var, Context context) {
        this.c = (byte) 0;
        this.n = l52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
