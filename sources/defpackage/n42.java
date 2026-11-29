package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class n42 extends t99 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final Object n;

    public n42(qz2 qz2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = qz2Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<mz2> list : hashMap.values()) {
            for (mz2 mz2Var : list) {
                this.f.add(mz2Var);
            }
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                if (xa9Var.f == 1) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final o42 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (o42) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (k = ht2.k(2, i, arrayList2)) < arrayList.size()) {
            return (o42) arrayList.get(k);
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
                ((v42) this.n).Y();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                v42 v42Var = (v42) obj;
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 != 0) {
                    if (i2 == 1) {
                        o42 E = E(i);
                        tha thaVar = (tha) view;
                        int i3 = E.a;
                        if (i3 != 0) {
                            String str2 = E.b;
                            String str3 = E.c;
                            if (i != this.e.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            thaVar.d(str2, str3, null, null, i3, z);
                        } else {
                            thaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                        }
                        File file = E.f;
                        if (file != null) {
                            thaVar.b(v42Var.S.containsKey(file.toString()), !v42Var.V);
                            return;
                        } else {
                            thaVar.b(false, !v42Var.V);
                            return;
                        }
                    }
                    return;
                }
                fh5 fh5Var = (fh5) view;
                if (v42Var.d0) {
                    fh5Var.setText(nd6.M0(2131746062, null));
                    return;
                } else {
                    fh5Var.setText(nd6.M0(2131746063, null));
                    return;
                }
            default:
                mz2 mz2Var = (mz2) this.e.get(i);
                rpb rpbVar = (rpb) xa9Var.a;
                CharSequence m = uw3.m(qz2.a0(mz2Var), rpbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((qz2) obj).h) {
                    str = "+" + mz2Var.c;
                }
                rpbVar.c(m, str, false, false);
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View fh5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                wqb wqbVar = ((v42) this.n).a;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            fh5Var = new View(context);
                            fh5Var.setTag(-33024);
                        } else {
                            fh5Var = new kfa(context, (mk9) null);
                        }
                    } else {
                        fh5Var = new tha(1, wqbVar, context);
                    }
                } else {
                    fh5Var = new fh5(context, wqbVar);
                }
                return new xa9(fh5Var);
            default:
                return new xa9(qz2.Z(context));
        }
    }

    public n42(v42 v42Var, Context context) {
        this.c = (byte) 0;
        this.n = v42Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
