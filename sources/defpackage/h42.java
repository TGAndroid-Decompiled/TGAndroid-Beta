package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class h42 extends sb9 {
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
    public final boolean D(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                if (yc9Var.f == 1) {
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
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                p42 p42Var = (p42) obj;
                int i2 = yc9Var.f;
                View view = yc9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        i42 E = E(i);
                        xja xjaVar = (xja) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            xjaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            xjaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            xjaVar.b(p42Var.g0.containsKey(file.toString()), !p42Var.j0);
                            return;
                        } else {
                            xjaVar.b(false, !p42Var.j0);
                            return;
                        }
                    }
                    return;
                }
                mi5 mi5Var = (mi5) view;
                if (p42Var.q0) {
                    mi5Var.setText(ve6.M0(2131746086, null));
                    return;
                } else {
                    mi5Var.setText(ve6.M0(2131746087, null));
                    return;
                }
            default:
                kz2 kz2Var = (kz2) this.e.get(i);
                trb trbVar = (trb) yc9Var.a;
                CharSequence m = zw3.m(oz2.Z(kz2Var), trbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((oz2) obj).h) {
                    str = "+" + kz2Var.c;
                }
                trbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View mi5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ysb ysbVar = ((p42) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            mi5Var = new View(context);
                            mi5Var.setTag(-33024);
                        } else {
                            mi5Var = new oha(context, (mm9) null);
                        }
                    } else {
                        mi5Var = new xja(1, ysbVar, context);
                    }
                } else {
                    mi5Var = new mi5(context, ysbVar);
                }
                return new yc9(mi5Var);
            default:
                return new yc9(oz2.Y(context));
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
