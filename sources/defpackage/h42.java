package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class h42 extends tb9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public h42(oz2 oz2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = oz2Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<kz2> list : hashMap.values()) {
            for (kz2 kz2Var : list) {
                this.f.add(kz2Var);
            }
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                if (zc9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final i42 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (i42) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (k = et2.k(2, i, arrayList2)) < arrayList.size()) {
            return (i42) arrayList.get(k);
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
                ((p42) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                p42 p42Var = (p42) obj;
                int i2 = zc9Var.f;
                View view = zc9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        i42 E = E(i);
                        yja yjaVar = (yja) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yjaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            yjaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            yjaVar.b(p42Var.g0.containsKey(file.toString()), !p42Var.j0);
                            return;
                        } else {
                            yjaVar.b(false, !p42Var.j0);
                            return;
                        }
                    }
                    return;
                }
                li5 li5Var = (li5) view;
                if (p42Var.q0) {
                    li5Var.setText(ue6.M0(2131746081, null));
                    return;
                } else {
                    li5Var.setText(ue6.M0(2131746082, null));
                    return;
                }
            default:
                kz2 kz2Var = (kz2) this.e.get(i);
                vrb vrbVar = (vrb) zc9Var.a;
                CharSequence m = yw3.m(oz2.a0(kz2Var), vrbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((oz2) obj).h) {
                    str = "+" + kz2Var.c;
                }
                vrbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View li5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                atb atbVar = ((p42) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            li5Var = new View(context);
                            li5Var.setTag(-33024);
                        } else {
                            li5Var = new pha(context, (nm9) null);
                        }
                    } else {
                        li5Var = new yja(1, atbVar, context);
                    }
                } else {
                    li5Var = new li5(context, atbVar);
                }
                return new zc9(li5Var);
            default:
                return new zc9(oz2.Z(context));
        }
    }

    public h42(p42 p42Var, Context context) {
        this.c = (byte) 0;
        this.n = p42Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
