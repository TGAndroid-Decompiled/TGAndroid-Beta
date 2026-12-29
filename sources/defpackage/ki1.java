package defpackage;

import java.util.ArrayList;
public final class ki1 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public vjd h;
    public int i = 0;
    public long j;
    public bxb k;
    public boolean l;
    public boolean m;

    public final void a(vjd vjdVar) {
        this.h = vjdVar;
        this.i = 0;
        this.g = 0;
        this.d = false;
        this.a = false;
        this.e = false;
        this.c = 0L;
        if (vjdVar.my_boosts.isEmpty()) {
            this.b = true;
        }
        ArrayList<fjc> arrayList = vjdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            fjc fjcVar = arrayList.get(i);
            i++;
            if (this.j == gj3.n(fjcVar.peer)) {
                this.i++;
            }
        }
        if (this.i > 0) {
            this.d = true;
        }
        ArrayList<fjc> arrayList2 = vjdVar.my_boosts;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            fjc fjcVar2 = arrayList2.get(i2);
            i2++;
            fjc fjcVar3 = fjcVar2;
            if (fjcVar3.peer == null) {
                this.g = fjcVar3.slot;
                break;
            }
        }
        if (this.g == 0) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList<fjc> arrayList4 = vjdVar.my_boosts;
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                fjc fjcVar4 = arrayList4.get(i3);
                i3++;
                fjc fjcVar5 = fjcVar4;
                ukc ukcVar = fjcVar5.peer;
                if (ukcVar != null && gj3.n(ukcVar) != (-this.k.id)) {
                    arrayList3.add(fjcVar5);
                }
            }
            if (arrayList3.size() == 1 && ((fjc) arrayList3.get(0)).cooldown_until_date == 0) {
                fjc fjcVar6 = (fjc) arrayList3.get(0);
                this.c = gj3.n(fjcVar6.peer);
                this.g = fjcVar6.slot;
                this.a = true;
            } else if (arrayList3.size() >= 1) {
                this.e = true;
                if (!mp0.k()) {
                    fjc fjcVar7 = (fjc) arrayList3.get(0);
                    this.c = gj3.n(fjcVar7.peer);
                    this.g = fjcVar7.slot;
                }
                this.a = true;
            } else {
                this.a = false;
            }
        } else {
            this.a = true;
        }
        if (this.m) {
            this.a = false;
        }
    }
}
