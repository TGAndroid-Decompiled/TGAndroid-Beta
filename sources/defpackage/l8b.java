package defpackage;

import android.text.TextUtils;
import j$.util.Comparator$CC;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public class l8b {
    public static HashMap B;
    public final int c;
    public final long d;
    public final byte e;
    public final int f;
    public final AbstractSet k;
    public final AbstractSet l;
    public boolean r;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final jua x;
    public k8b y;
    public boolean z;
    public int a = 0;
    public final ArrayList b = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final ArrayList i = new ArrayList();
    public final HashMap j = new HashMap();
    public final HashSet m = new HashSet();
    public boolean n = true;
    public boolean o = true;
    public final ArrayList p = new ArrayList();
    public final i8b q = new i8b(this, (byte) 3);
    public int s = -1;
    public int A = -1;

    public l8b(int i, long j, int i2, int i3, yjf yjfVar) {
        this.c = i;
        this.d = j;
        this.e = i2;
        this.f = i3;
        this.x = new jua(this, yjfVar, (byte) 29);
        if (i2 == 0 && i3 > 0) {
            this.k = new LinkedHashSet();
            this.l = new LinkedHashSet();
        } else {
            this.k = new TreeSet(Comparator$CC.reverseOrder());
            this.l = new TreeSet(Comparator$CC.reverseOrder());
        }
        s();
    }

    public static long b(z77 z77Var) {
        if (z77Var == null) {
            return 0L;
        }
        long j = z77Var.k.date;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j * 1000);
        return (calendar.get(2) * 100) + (calendar.get(1) * 10000) + calendar.get(5);
    }

    public static boolean e(z77 z77Var, boolean z, boolean z2) {
        if (z77Var != null && z77Var.K4()) {
            if (!z || !z77.f4(z77Var.k)) {
                if ((z2 && z77.Z4(z77Var.k)) || (z77Var.l.media instanceof lgc)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static void v(AbstractSet abstractSet, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            if (abstractSet.contains(num)) {
                linkedHashSet.add(num);
            }
        }
        Iterator it = abstractSet.iterator();
        while (it.hasNext()) {
            Integer num2 = (Integer) it.next();
            if (!linkedHashSet.contains(num2)) {
                linkedHashSet.add(num2);
            }
        }
        abstractSet.clear();
        abstractSet.addAll(linkedHashSet);
    }

    public final void A(List list) {
        StringBuilder sb = new StringBuilder("StoriesList ");
        sb.append((int) this.e);
        sb.append("{");
        sb.append(this.d);
        sb.append("} updateDeletedStories {");
        sb.append(t8b.j0(list));
        dd8.q("}", sb);
        if (list != null) {
            boolean z = false;
            for (int i = 0; i < list.size(); i++) {
                e0d e0dVar = (e0d) list.get(i);
                if (e0dVar != null) {
                    Integer valueOf = Integer.valueOf(e0dVar.id);
                    AbstractSet abstractSet = this.l;
                    boolean contains = abstractSet.contains(valueOf);
                    AbstractSet abstractSet2 = this.k;
                    if (contains || abstractSet2.contains(Integer.valueOf(e0dVar.id))) {
                        abstractSet.remove(Integer.valueOf(e0dVar.id));
                        abstractSet2.remove(Integer.valueOf(e0dVar.id));
                        int i2 = this.s;
                        if (i2 != -1) {
                            this.s = i2 - 1;
                        }
                        z = true;
                    }
                    u(e0dVar.id, true);
                }
            }
            if (z) {
                d(true);
                x();
            }
        }
    }

    public final void B(ArrayList arrayList, boolean z) {
        v(this.k, arrayList);
        v(this.l, arrayList);
        d(false);
        if (z) {
            ?? tLMethod = new TLMethod();
            int i = this.c;
            tLMethod.peer = gg7.w1(i).n1(this.d);
            tLMethod.album_id = this.f;
            tLMethod.order = new ArrayList<>(arrayList);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
        }
    }

    public void C(ArrayList arrayList, boolean z) {
        if (this.f > 0) {
            B(arrayList, z);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int i = this.c;
        int f = gg7.w1(i).r4.H2.f();
        if (arrayList2.size() > f) {
            arrayList2.subList(f, arrayList2.size()).clear();
        }
        ArrayList arrayList3 = this.g;
        if (arrayList3.size() == arrayList2.size()) {
            for (int i2 = 0; i2 < arrayList3.size() && arrayList3.get(i2) == arrayList2.get(i2); i2++) {
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        d(false);
        if (z) {
            zme zmeVar = new zme();
            zmeVar.id.addAll(arrayList3);
            zmeVar.peer = gg7.w1(i).n1(this.d);
            ConnectionsManager.getInstance(i).sendRequest(zmeVar, new mf1((byte) 12));
        }
    }

    public final void D(List list, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        z77 z77Var;
        e0d e0dVar;
        StringBuilder sb = new StringBuilder("StoriesList ");
        byte b = this.e;
        sb.append((int) b);
        sb.append("{");
        sb.append(this.d);
        sb.append("} updateStories {");
        sb.append(t8b.j0(list));
        dd8.q("}", sb);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            boolean z4 = false;
            while (true) {
                int size = list.size();
                i = this.f;
                if (i2 >= size) {
                    break;
                }
                e0d e0dVar2 = (e0d) list.get(i2);
                if (e0dVar2 != null) {
                    Integer valueOf = Integer.valueOf(e0dVar2.id);
                    AbstractSet abstractSet = this.l;
                    boolean contains = abstractSet.contains(valueOf);
                    AbstractSet abstractSet2 = this.k;
                    if (!contains && !abstractSet2.contains(Integer.valueOf(e0dVar2.id))) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (b != 1 && !e0dVar2.pinned) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (i > 0) {
                        ArrayList<Integer> arrayList2 = e0dVar2.albums;
                        if (arrayList2 != null && arrayList2.contains(Integer.valueOf(i))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    if (e0dVar2 instanceof g0d) {
                        z3 = false;
                    }
                    HashMap hashMap = this.j;
                    if (z2 != z3) {
                        if (!z3) {
                            c50.q(e0dVar2.id, new StringBuilder("StoriesList remove story "));
                            u(e0dVar2.id, true);
                            int i3 = this.s;
                            if (i3 != -1) {
                                this.s = i3 - 1;
                            }
                        } else if (this.r) {
                            qe4.b("StoriesList put story " + e0dVar2.id);
                            t(y(e0dVar2), false);
                            arrayList.add(Integer.valueOf(e0dVar2.id));
                            int i4 = this.s;
                            if (i4 != -1) {
                                this.s = i4 + 1;
                            }
                        } else if (!this.u) {
                            qe4.b("StoriesList cannot put story " + e0dVar2.id + " -> reload");
                            if (this.A != -1) {
                                ConnectionsManager.getInstance(this.c).cancelRequest(this.A, true);
                                this.A = -1;
                            }
                            w();
                            int size2 = this.i.size();
                            hashMap.clear();
                            abstractSet.clear();
                            abstractSet2.clear();
                            j();
                            this.r = false;
                            this.w = false;
                            p(Utilities.j(size2, 50, 10), true);
                        }
                    } else if (z2 && z3 && ((z77Var = (z77) hashMap.get(Integer.valueOf(e0dVar2.id))) == null || z || (e0dVar = z77Var.l) == null || (e0dVar != e0dVar2 && (e0dVar.id != e0dVar2.id || e0dVar.media != e0dVar2.media || !TextUtils.equals(e0dVar.caption, e0dVar2.caption))))) {
                        c50.q(e0dVar2.id, new StringBuilder("StoriesList update story "));
                        hashMap.put(Integer.valueOf(e0dVar2.id), y(e0dVar2));
                    }
                    z4 = true;
                }
                i2++;
            }
            if (i > 0 && !arrayList.isEmpty()) {
                B(arrayList, false);
            }
            if (z4) {
                d(true);
                x();
            }
        }
    }

    public final void E(int i, ArrayList arrayList, boolean z) {
        e0d e0dVar;
        HashSet hashSet;
        boolean add;
        ArrayList<Integer> arrayList2;
        int size = arrayList.size();
        boolean z2 = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            num.getClass();
            z77 z77Var = (z77) this.j.get(num);
            if (z77Var != null && (e0dVar = z77Var.l) != null) {
                if (e0dVar.albums != null) {
                    hashSet = new HashSet(e0dVar.albums);
                } else {
                    hashSet = new HashSet();
                }
                Integer valueOf = Integer.valueOf(i);
                if (z) {
                    add = hashSet.remove(valueOf);
                } else {
                    add = hashSet.add(valueOf);
                }
                if (!hashSet.isEmpty()) {
                    arrayList2 = new ArrayList<>(hashSet);
                } else {
                    arrayList2 = null;
                }
                e0dVar.albums = arrayList2;
                z2 |= add;
            }
        }
        if (z2) {
            d(true);
            x();
        }
    }

    public final boolean a() {
        Long l;
        if (B == null || (l = (Long) B.get(Integer.valueOf(Objects.hash(Integer.valueOf(this.c), Integer.valueOf(this.e), Long.valueOf(this.d), Integer.valueOf(this.f))))) == null || System.currentTimeMillis() - l.longValue() > 120000) {
            return true;
        }
        return false;
    }

    public final void c(java.util.ArrayList r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l8b.c(java.util.ArrayList, boolean, boolean):void");
    }

    public final void d(boolean z) {
        c(this.i, this.n, this.o);
        if (z) {
            i8b i8bVar = this.q;
            pm.r(i8bVar);
            pm.h3(i8bVar);
        }
    }

    public z77 f(int i) {
        return (z77) this.j.get(Integer.valueOf(i));
    }

    public int g() {
        boolean z = this.o;
        ArrayList arrayList = this.i;
        if (z && this.n) {
            if (this.s < 0) {
                return arrayList.size();
            }
            return Math.max(arrayList.size(), this.s);
        }
        return arrayList.size();
    }

    public ArrayList h() {
        HashMap hashMap = this.h;
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList, new mx9((byte) 18));
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = this.g;
        byte b = this.e;
        if (b == 0) {
            if (this.f > 0) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = this.i;
                int size = arrayList5.size();
                while (i < size) {
                    Object obj = arrayList5.get(i);
                    i++;
                    arrayList4.add(Integer.valueOf(((z77) obj).l.id));
                }
                arrayList2.add(arrayList4);
                return arrayList2;
            } else if (!arrayList3.isEmpty()) {
                arrayList2.add(new ArrayList(arrayList3));
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            TreeSet treeSet = (TreeSet) hashMap.get((Long) obj2);
            if (treeSet != null) {
                ArrayList arrayList6 = new ArrayList(treeSet);
                if (b == 0 && !arrayList3.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        Integer num = (Integer) obj3;
                        num.getClass();
                        arrayList6.remove(num);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(arrayList6);
                }
            }
        }
        return arrayList2;
    }

    public int i() {
        return this.l.size();
    }

    public void j() {
        if (this.t) {
            this.v = true;
            return;
        }
        w();
        wi7 c0 = wi7.c0(this.c);
        c0.a.b(new j8b(this, c0, (byte) 1));
    }

    public boolean k() {
        if (!this.t && !this.u) {
            return false;
        }
        return true;
    }

    public boolean l() {
        if (this.l.isEmpty() && a()) {
            return true;
        }
        return false;
    }

    public final boolean m(int i) {
        if (this.e == 0 && this.f <= 0) {
            return this.g.contains(Integer.valueOf(i));
        }
        return false;
    }

    public final int n() {
        AbstractSet abstractSet = this.l;
        if (!abstractSet.isEmpty()) {
            ArrayList arrayList = new ArrayList(abstractSet);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Integer num = (Integer) arrayList.get(size);
                int intValue = num.intValue();
                if (!this.g.contains(num)) {
                    return intValue;
                }
            }
            return -1;
        }
        return -1;
    }

    public final int o() {
        int i = this.a;
        this.a = i + 1;
        this.b.add(Integer.valueOf(i));
        jua juaVar = this.x;
        if (juaVar != null) {
            pm.r(juaVar);
        }
        return i;
    }

    public final void p(int i, boolean z) {
        q(i, Collections.EMPTY_LIST, z);
    }

    public boolean q(int i, List list, boolean z) {
        int n;
        lme lmeVar;
        if (this.u || ((this.r || this.w || !a()) && !z)) {
            return false;
        }
        if (this.t) {
            this.y = new k8b(this, z, i, list);
            return false;
        }
        byte b = this.e;
        long j = this.d;
        int i2 = this.c;
        if (b == 0) {
            int i3 = this.f;
            if (i3 > 0) {
                ?? tLMethod = new TLMethod();
                tLMethod.album_id = i3;
                tLMethod.peer = gg7.w1(i2).n1(j);
                n = this.l.size();
                tLMethod.offset = n;
                tLMethod.limit = i;
                lmeVar = tLMethod;
            } else {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = gg7.w1(i2).n1(j);
                n = n();
                tLMethod2.offset_id = n;
                tLMethod2.limit = i;
                lmeVar = tLMethod2;
            }
        } else if (b == 2) {
            lme lmeVar2 = new lme();
            lmeVar2.peer = gg7.w1(i2).n1(j);
            lmeVar2.id.addAll(list);
            n = -1;
            lmeVar = lmeVar2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.peer = gg7.w1(i2).n1(j);
            n = n();
            tLMethod3.offset_id = n;
            tLMethod3.limit = i;
            lmeVar = tLMethod3;
        }
        StringBuilder sb = new StringBuilder("StoriesList ");
        sb.append((int) b);
        sb.append("{");
        sb.append(j);
        dd8.q("} load", sb);
        this.u = true;
        this.A = ConnectionsManager.getInstance(i2).sendRequest(lmeVar, new f22(this, n, (byte) 8));
        return true;
    }

    public boolean r(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.m;
        if (hashSet.contains(valueOf)) {
            return false;
        }
        hashSet.add(Integer.valueOf(i));
        x();
        ?? tLMethod = new TLMethod();
        tLMethod.id = new ArrayList<>();
        int i2 = this.c;
        tLMethod.peer = gg7.w1(i2).n1(this.d);
        tLMethod.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new mf1((byte) 2));
        ws7.f(i2).k(ws7.O5, new Object[0]);
        return true;
    }

    public void s() {
        if (!this.t && !this.u && !this.w) {
            this.t = true;
            wi7 c0 = wi7.c0(this.c);
            c0.a.b(new j8b(this, c0, (byte) 0));
        }
    }

    public final void t(z77 z77Var, boolean z) {
        AbstractSet abstractSet;
        if (z77Var == null) {
            return;
        }
        this.j.put(Integer.valueOf(z77Var.j1()), z77Var);
        if (z) {
            abstractSet = this.k;
        } else {
            abstractSet = this.l;
        }
        abstractSet.add(Integer.valueOf(z77Var.j1()));
        long b = b(z77Var);
        Long valueOf = Long.valueOf(b);
        HashMap hashMap = this.h;
        TreeSet treeSet = (TreeSet) hashMap.get(valueOf);
        if (treeSet == null) {
            Long valueOf2 = Long.valueOf(b);
            TreeSet treeSet2 = new TreeSet(Comparator$CC.reverseOrder());
            hashMap.put(valueOf2, treeSet2);
            treeSet = treeSet2;
        }
        treeSet.add(Integer.valueOf(z77Var.j1()));
    }

    public final void u(int i, boolean z) {
        z77 z77Var = (z77) this.j.remove(Integer.valueOf(i));
        if (z) {
            this.k.remove(Integer.valueOf(i));
        }
        this.l.remove(Integer.valueOf(i));
        this.g.remove(Integer.valueOf(i));
        if (z77Var != null) {
            long b = b(z77Var);
            Long valueOf = Long.valueOf(b);
            HashMap hashMap = this.h;
            Collection collection = (Collection) hashMap.get(valueOf);
            if (collection != null) {
                collection.remove(Integer.valueOf(i));
                if (collection.isEmpty()) {
                    hashMap.remove(Long.valueOf(b));
                }
            }
        }
    }

    public final void w() {
        HashMap hashMap = B;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(Objects.hash(Integer.valueOf(this.c), Integer.valueOf(this.e), Long.valueOf(this.d), Integer.valueOf(this.f))));
        }
    }

    public void x() {
        if (this.z) {
            return;
        }
        this.z = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.g);
        c(arrayList, true, true);
        wi7 c0 = wi7.c0(this.c);
        c0.a.b(new cva(this, arrayList, c0, arrayList2, (byte) 12));
    }

    public final z77 y(e0d e0dVar) {
        e0dVar.dialogId = this.d;
        e0dVar.messageId = e0dVar.id;
        z77 z77Var = new z77(this.c, e0dVar);
        z77Var.s0(false);
        return z77Var;
    }

    public final void z(int i) {
        jua juaVar;
        Integer valueOf = Integer.valueOf(i);
        ArrayList arrayList = this.b;
        arrayList.remove(valueOf);
        if (arrayList.isEmpty() && (juaVar = this.x) != null) {
            pm.r(juaVar);
            pm.i3(juaVar, 300000L);
        }
    }
}
