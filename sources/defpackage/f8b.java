package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class f8b extends l8b {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public f8b(int i, long j, String str, z7b z7bVar) {
        super(i, j, 4, -1, z7bVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        int i = this.c;
        tLMethod.bot = gg7.w1(i).s1(this.d);
        tLMethod.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            z77 f = f(num.intValue());
            if (f != null) {
                tLMethod.order.add(gg7.s5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
        ArrayList arrayList4 = this.H;
        if (arrayList4.isEmpty()) {
            arrayList4.add(new ArrayList());
        }
        ((ArrayList) arrayList4.get(0)).clear();
        ((ArrayList) arrayList4.get(0)).addAll(arrayList3);
        ArrayList arrayList5 = this.i;
        arrayList5.clear();
        arrayList5.addAll(arrayList2);
    }

    public final void F(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i >= arrayList2.size()) {
                break;
            }
            z77 z77Var = (z77) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                } else if (gg7.t0(z77Var.l.media, (mfc) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && z77Var.j1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(z77Var.j1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        f1e f1eVar = new f1e();
        int i3 = this.c;
        f1eVar.bot = gg7.w1(i3).s1(this.d);
        f1eVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            f1eVar.media.add(gg7.s5((mfc) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(f1eVar, null);
        i8b i8bVar = this.q;
        pm.r(i8bVar);
        pm.h3(i8bVar);
    }

    public final void G(v2c v2cVar, wmb wmbVar) {
        ArrayList arrayList;
        z77 z77Var;
        int j1;
        e0d e0dVar;
        mfc mfcVar;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i < arrayList.size()) {
                z77Var = (z77) arrayList.get(i);
                if (v2cVar != null && (e0dVar = z77Var.l) != null && (mfcVar = e0dVar.media) != null) {
                    if (v2cVar instanceof f3c) {
                        TLRPC.Photo photo = mfcVar.photo;
                        if (photo != null && photo.id == ((f3c) v2cVar).id.id) {
                            break;
                        }
                    } else if ((v2cVar instanceof y2c) && (document = mfcVar.document) != null && document.id == ((y2c) v2cVar).id.id) {
                        break;
                    }
                }
                i++;
            } else {
                z77Var = null;
                i = 0;
                break;
            }
        }
        ArrayList arrayList2 = this.H;
        if (z77Var != null) {
            arrayList.remove(z77Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        z77 z77Var2 = new z77(this.c, new e8b(this, this.d, wmbVar));
        fac facVar = z77Var2.k;
        if (z77Var == null) {
            j1 = this.I;
            this.I = j1 + 1;
        } else {
            j1 = z77Var.j1();
        }
        facVar.id = j1;
        z77Var2.l.id = j1;
        z77Var2.j = this;
        z77Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(z77Var2.j1()));
        arrayList.add(i, z77Var2);
        i8b i8bVar = this.q;
        pm.r(i8bVar);
        pm.h3(i8bVar);
    }

    public final boolean H(Runnable runnable) {
        TLMethod<?> tLMethod;
        if (!this.C && !this.D) {
            long j = this.d;
            String str = this.E;
            int i = this.c;
            if (str != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = gg7.w1(i).s1(j);
                tLMethod2.lang_code = str;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = gg7.w1(i).s1(j);
                tLMethod = tLMethod3;
            }
            this.C = true;
            this.F = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new boa(this, runnable, (byte) 13));
            return true;
        }
        return false;
    }

    public final void I(wmb wmbVar) {
        z77 z77Var = new z77(this.c, new e8b(this, this.d, wmbVar));
        fac facVar = z77Var.k;
        int i = this.I;
        this.I = i + 1;
        facVar.id = i;
        z77Var.l.id = i;
        z77Var.j = this;
        z77Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(z77Var.j1()));
        this.i.add(0, z77Var);
        i8b i8bVar = this.q;
        pm.r(i8bVar);
        pm.h3(i8bVar);
    }

    @Override
    public final z77 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 < arrayList.size()) {
                if (((z77) arrayList.get(i2)).j1() == i) {
                    return (z77) arrayList.get(i2);
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    @Override
    public final int g() {
        return this.i.size();
    }

    @Override
    public final ArrayList h() {
        return this.H;
    }

    @Override
    public final int i() {
        return this.i.size();
    }

    @Override
    public final boolean k() {
        return this.C;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override
    public final boolean r(int i) {
        return false;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void x() {
    }
}
