package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class r32 extends k99 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public r32(ty2 ty2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = ty2Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<py2> list : hashMap.values()) {
            for (py2 py2Var : list) {
                this.f.add(py2Var);
            }
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        switch (this.c) {
            case 0:
                if (na9Var.f == 1) {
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
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (k = ks2.k(2, i, arrayList2)) < arrayList.size()) {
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
                ((z32) this.n).X();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                z32 z32Var = (z32) obj;
                int i2 = na9Var.f;
                View view = na9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        s32 E = E(i);
                        mha mhaVar = (mha) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mhaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            mhaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            mhaVar.b(z32Var.S.containsKey(file.toString()), !z32Var.V);
                            return;
                        } else {
                            mhaVar.b(false, !z32Var.V);
                            return;
                        }
                    }
                    return;
                }
                kg5 kg5Var = (kg5) view;
                if (z32Var.d0) {
                    kg5Var.setText(sc6.M0(2131746086, null));
                    return;
                } else {
                    kg5Var.setText(sc6.M0(2131746087, null));
                    return;
                }
            default:
                py2 py2Var = (py2) this.e.get(i);
                gpb gpbVar = (gpb) na9Var.a;
                CharSequence m = yv3.m(ty2.Y(py2Var), gpbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((ty2) obj).h) {
                    str = "+" + py2Var.c;
                }
                gpbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View kg5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                kqb kqbVar = ((z32) this.n).a;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            kg5Var = new View(context);
                            kg5Var.setTag(-33024);
                        } else {
                            kg5Var = new efa(context, (ck9) null);
                        }
                    } else {
                        kg5Var = new mha(1, kqbVar, context);
                    }
                } else {
                    kg5Var = new kg5(context, kqbVar);
                }
                return new na9(kg5Var);
            default:
                return new na9(ty2.X(context));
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
