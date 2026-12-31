package defpackage;

import java.util.ArrayList;
public final class vh1 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public psd h;
    public int i = 0;
    public long j;
    public iqb k;
    public boolean l;
    public boolean m;

    public final void a(psd psdVar) {
        this.h = psdVar;
        this.i = 0;
        this.g = 0;
        this.d = false;
        this.a = false;
        this.e = false;
        this.c = 0L;
        if (psdVar.my_boosts.isEmpty()) {
            this.b = true;
        }
        ArrayList<djc> arrayList = psdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            djc djcVar = arrayList.get(i);
            i++;
            if (this.j == nth.n(djcVar.peer)) {
                this.i++;
            }
        }
        if (this.i > 0) {
            this.d = true;
        }
        ArrayList<djc> arrayList2 = psdVar.my_boosts;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            djc djcVar2 = arrayList2.get(i2);
            i2++;
            djc djcVar3 = djcVar2;
            if (djcVar3.peer == null) {
                this.g = djcVar3.slot;
                break;
            }
        }
        if (this.g == 0) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList<djc> arrayList4 = psdVar.my_boosts;
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                djc djcVar4 = arrayList4.get(i3);
                i3++;
                djc djcVar5 = djcVar4;
                bnc bncVar = djcVar5.peer;
                if (bncVar != null && nth.n(bncVar) != (-this.k.id)) {
                    arrayList3.add(djcVar5);
                }
            }
            if (arrayList3.size() == 1 && ((djc) arrayList3.get(0)).cooldown_until_date == 0) {
                djc djcVar6 = (djc) arrayList3.get(0);
                this.c = nth.n(djcVar6.peer);
                this.g = djcVar6.slot;
                this.a = true;
            } else if (arrayList3.size() >= 1) {
                this.e = true;
                if (!fp0.k()) {
                    djc djcVar7 = (djc) arrayList3.get(0);
                    this.c = nth.n(djcVar7.peer);
                    this.g = djcVar7.slot;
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
