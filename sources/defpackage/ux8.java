package defpackage;

import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public final class ux8 {
    public final int a;
    public boolean b;
    public boolean c;
    public int e;
    public long f;
    public int g;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ux8(int i) {
        this.a = i;
    }

    public final void a() {
        int i = 0;
        this.b = false;
        this.c = true;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }

    public final void b(t8d t8dVar) {
        ArrayList arrayList = this.d;
        if (t8dVar != null && (t8dVar.flags2 & 64) != 0) {
            long j = t8dVar.personal_channel_id;
            int i = t8dVar.personal_channel_message;
            if (this.c || this.b) {
                if (this.f == j && this.g == i) {
                    return;
                }
                this.c = false;
                arrayList.clear();
            }
            int i2 = this.e + 1;
            this.e = i2;
            this.b = true;
            this.f = j;
            this.g = i;
            int i3 = this.a;
            long e = zhf.h(i3).e();
            wi7 c0 = wi7.c0(i3);
            c0.a.b(new hd7(this, i, c0, j, e, i2));
            return;
        }
        this.e++;
        this.c = true;
        arrayList.clear();
        a();
    }

    public final void c(TLObject tLObject, wi7 wi7Var, long j, int i, ArrayList arrayList) {
        if (tLObject instanceof pnd) {
            pnd pndVar = (pnd) tLObject;
            int i2 = this.a;
            gg7.w1(i2).o4(pndVar.users, false);
            gg7.w1(i2).h4(pndVar.chats, false);
            wi7Var.s1(pndVar.users, pndVar.chats, true, true);
            wi7Var.n1(3, 0, 0, -j, 0L, pndVar, false);
            if (i == this.e && !pndVar.messages.isEmpty()) {
                ArrayList arrayList2 = this.d;
                arrayList2.clear();
                Collections.sort(arrayList, Comparator$CC.comparingInt(new vn((byte) 10)));
                fac facVar = (fac) c50.g(1, pndVar.messages);
                long j2 = facVar.grouped_id;
                if (j2 != 0) {
                    ArrayList<fac> arrayList3 = pndVar.messages;
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        fac facVar2 = arrayList3.get(i3);
                        i3++;
                        fac facVar3 = facVar2;
                        if (facVar3.grouped_id == j2) {
                            arrayList2.add(new z77(i2, facVar3, false, true));
                        }
                    }
                } else {
                    arrayList2.add(new z77(i2, facVar, false, true));
                }
                if (!arrayList2.isEmpty()) {
                    a();
                }
            }
        } else if (i != this.e) {
        } else {
            a();
        }
    }

    public final void d(int i, int i2, long j, wi7 wi7Var, ArrayList arrayList) {
        if (i != this.e) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (!isEmpty) {
            ArrayList arrayList2 = this.d;
            arrayList2.clear();
            Collections.sort(arrayList, Comparator$CC.comparingInt(new vn((byte) 9)));
            fac facVar = (fac) arrayList.get(arrayList.size() - 1);
            long j2 = facVar.grouped_id;
            if (j2 != 0) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    fac facVar2 = (fac) obj;
                    if (facVar2.grouped_id == j2) {
                        arrayList2.add(new z77(i3, facVar2, false, true));
                    }
                }
            } else {
                arrayList2.add(new z77(i3, facVar, false, true));
            }
            if (!arrayList2.isEmpty()) {
                a();
                return;
            }
        }
        u2e u2eVar = new u2e();
        u2eVar.channel = gg7.w1(i3).j1(j);
        for (int i5 = 10; i5 >= 0; i5--) {
            int i6 = i2 - i5;
            if (i6 >= 0) {
                u2eVar.id.add(gg7.l1(i6));
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(u2eVar, new vc7(this, wi7Var, j, i, arrayList));
    }
}
