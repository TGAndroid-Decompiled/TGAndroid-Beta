package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class r32 extends qa9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public r32(vy2 vy2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = vy2Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<ry2> list : hashMap.values()) {
            for (ry2 ry2Var : list) {
                this.f.add(ry2Var);
            }
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                if (ub9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final s32 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (s32) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (k = ls2.k(2, i, arrayList2)) < arrayList.size()) {
            return (s32) arrayList.get(k);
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
                ((z32) this.n).Y();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                z32 z32Var = (z32) obj;
                int i2 = ub9Var.f;
                View view = ub9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        s32 E = E(i);
                        sia siaVar = (sia) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            siaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            siaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            siaVar.b(z32Var.S.containsKey(file.toString()), !z32Var.V);
                            return;
                        } else {
                            siaVar.b(false, !z32Var.V);
                            return;
                        }
                    }
                    return;
                }
                oh5 oh5Var = (oh5) view;
                if (z32Var.d0) {
                    oh5Var.setText(xd6.M0(2131746086, null));
                    return;
                } else {
                    oh5Var.setText(xd6.M0(2131746087, null));
                    return;
                }
            default:
                ry2 ry2Var = (ry2) this.e.get(i);
                oqb oqbVar = (oqb) ub9Var.a;
                CharSequence m = bw3.m(vy2.Z(ry2Var), oqbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((vy2) obj).h) {
                    str = "+" + ry2Var.c;
                }
                oqbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oh5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                trb trbVar = ((z32) this.n).a;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            oh5Var = new View(context);
                            oh5Var.setTag(-33024);
                        } else {
                            oh5Var = new kga(context, (jl9) null);
                        }
                    } else {
                        oh5Var = new sia(1, trbVar, context);
                    }
                } else {
                    oh5Var = new oh5(context, trbVar);
                }
                return new ub9(oh5Var);
            default:
                return new ub9(vy2.Y(context));
        }
    }

    public r32(z32 z32Var, Context context) {
        this.c = (byte) 0;
        this.n = z32Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
