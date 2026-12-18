package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class b62 extends an9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public b62(g23 g23Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = g23Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<c23> list : hashMap.values()) {
            for (c23 c23Var : list) {
                this.f.add(c23Var);
            }
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
                if (co9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final c62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (c62) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (l = xv2.l(2, i, arrayList2)) < arrayList.size()) {
            return (c62) arrayList.get(l);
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
                ((j62) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                j62 j62Var = (j62) obj;
                int i2 = co9Var.f;
                View view = co9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        c62 E = E(i);
                        jwa jwaVar = (jwa) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            jwaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            jwaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            jwaVar.b(j62Var.j0.containsKey(file.toString()), !j62Var.m0);
                            return;
                        } else {
                            jwaVar.b(false, !j62Var.m0);
                            return;
                        }
                    }
                    return;
                }
                qq5 qq5Var = (qq5) view;
                if (j62Var.t0) {
                    qq5Var.setText(on6.M0(2131745973, null));
                    return;
                } else {
                    qq5Var.setText(on6.M0(2131745974, null));
                    return;
                }
            default:
                c23 c23Var = (c23) this.e.get(i);
                z4c z4cVar = (z4c) co9Var.a;
                CharSequence m = m14.m(g23.h0(c23Var), z4cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((g23) obj).h) {
                    str = "+" + c23Var.c;
                }
                z4cVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View qq5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                f6c f6cVar = ((j62) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            qq5Var = new View(context);
                            qq5Var.setTag(-33024);
                        } else {
                            qq5Var = new aua(context, (le9) null);
                        }
                    } else {
                        qq5Var = new jwa(1, f6cVar, context);
                    }
                } else {
                    qq5Var = new qq5(context, f6cVar);
                }
                return new co9(qq5Var);
            default:
                return new co9(g23.g0(context));
        }
    }

    public b62(j62 j62Var, Context context) {
        this.c = (byte) 0;
        this.n = j62Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
