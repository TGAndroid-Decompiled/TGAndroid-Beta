package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class t42 extends ai9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public t42(y03 y03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = y03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<u03> list : hashMap.values()) {
            for (u03 u03Var : list) {
                this.f.add(u03Var);
            }
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                if (cj9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final u42 E(int i) {
        int i2;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (u42) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (i2 = xu2.i(2, i, arrayList2)) < arrayList.size()) {
            return (u42) arrayList.get(i2);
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
                ((b52) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                b52 b52Var = (b52) obj;
                int i2 = cj9Var.f;
                View view = cj9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        u42 E = E(i);
                        jqa jqaVar = (jqa) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            jqaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            jqaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            jqaVar.b(b52Var.g0.containsKey(file.toString()), !b52Var.j0);
                            return;
                        } else {
                            jqaVar.b(false, !b52Var.j0);
                            return;
                        }
                    }
                    return;
                }
                jm5 jm5Var = (jm5) view;
                if (b52Var.q0) {
                    jm5Var.setText(wi6.M0(2131745959, null));
                    return;
                } else {
                    jm5Var.setText(wi6.M0(2131745960, null));
                    return;
                }
            default:
                u03 u03Var = (u03) this.e.get(i);
                fzb fzbVar = (fzb) cj9Var.a;
                CharSequence m = sy3.m(y03.a0(u03Var), fzbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((y03) obj).h) {
                    str = "+" + u03Var.c;
                }
                fzbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View jm5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                k0c k0cVar = ((b52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            jm5Var = new View(context);
                            jm5Var.setTag(-33024);
                        } else {
                            jm5Var = new aoa(context, (nu9) null);
                        }
                    } else {
                        jm5Var = new jqa(1, k0cVar, context);
                    }
                } else {
                    jm5Var = new jm5(context, k0cVar);
                }
                return new cj9(jm5Var);
            default:
                return new cj9(y03.Z(context));
        }
    }

    public t42(b52 b52Var, Context context) {
        this.c = (byte) 0;
        this.n = b52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
