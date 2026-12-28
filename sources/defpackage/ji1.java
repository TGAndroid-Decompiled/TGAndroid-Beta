package defpackage;

import java.util.ArrayList;
public final class ji1 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public bhd h;
    public int i = 0;
    public long j;
    public tub k;
    public boolean l;
    public boolean m;

    public final void a(bhd bhdVar) {
        this.h = bhdVar;
        this.i = 0;
        this.g = 0;
        this.d = false;
        this.a = false;
        this.e = false;
        this.c = 0L;
        if (bhdVar.my_boosts.isEmpty()) {
            this.b = true;
        }
        ArrayList<ngc> arrayList = bhdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ngc ngcVar = arrayList.get(i);
            i++;
            if (this.j == fj3.n(ngcVar.peer)) {
                this.i++;
            }
        }
        if (this.i > 0) {
            this.d = true;
        }
        ArrayList<ngc> arrayList2 = bhdVar.my_boosts;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            ngc ngcVar2 = arrayList2.get(i2);
            i2++;
            ngc ngcVar3 = ngcVar2;
            if (ngcVar3.peer == null) {
                this.g = ngcVar3.slot;
                break;
            }
        }
        if (this.g == 0) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList<ngc> arrayList4 = bhdVar.my_boosts;
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                ngc ngcVar4 = arrayList4.get(i3);
                i3++;
                ngc ngcVar5 = ngcVar4;
                cic cicVar = ngcVar5.peer;
                if (cicVar != null && fj3.n(cicVar) != (-this.k.id)) {
                    arrayList3.add(ngcVar5);
                }
            }
            if (arrayList3.size() == 1 && ((ngc) arrayList3.get(0)).cooldown_until_date == 0) {
                ngc ngcVar6 = (ngc) arrayList3.get(0);
                this.c = fj3.n(ngcVar6.peer);
                this.g = ngcVar6.slot;
                this.a = true;
            } else if (arrayList3.size() >= 1) {
                this.e = true;
                if (!mp0.k()) {
                    ngc ngcVar7 = (ngc) arrayList3.get(0);
                    this.c = fj3.n(ngcVar7.peer);
                    this.g = ngcVar7.slot;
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
