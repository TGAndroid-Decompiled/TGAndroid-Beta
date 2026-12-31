package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class j04 implements ss7 {
    public final ArrayList a;
    public ArrayList b;
    public ArrayList[] c;
    public final int d;
    public boolean e = false;
    public final l04 f;

    public j04(l04 l04Var, int i, ArrayList arrayList) {
        this.f = l04Var;
        this.d = i;
        this.a = arrayList == null ? new ArrayList() : arrayList;
    }

    public final void a(int i, dpd dpdVar) {
        int i2;
        ArrayList<Long> arrayList;
        if (i >= 0) {
            ArrayList[] arrayListArr = this.c;
            if (i < arrayListArr.length) {
                if (dpdVar != null && dpdVar.documents != null) {
                    arrayListArr[i] = new ArrayList();
                    for (int i3 = 0; i3 < dpdVar.documents.size(); i3++) {
                        TLRPC.Document document = dpdVar.documents.get(i3);
                        if (document == null) {
                            this.c[i].add(null);
                        } else {
                            ?? obj = new Object();
                            long j = document.id;
                            for (int i4 = 0; i4 < dpdVar.packs.size() && ((arrayList = dpdVar.packs.get(i4).documents) == null || !arrayList.contains(Long.valueOf(j))); i4++) {
                            }
                            obj.a = dpdVar;
                            obj.b = document.id;
                            this.c[i].add(obj);
                            if (this.f.A1) {
                                rzc rzcVar = dpdVar.set;
                                if (rzcVar != null && !rzcVar.emojis) {
                                    i2 = 10;
                                } else {
                                    i2 = 16;
                                }
                                if (this.c[i].size() >= i2) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                arrayListArr[i] = new ArrayList(12);
                for (int i5 = 0; i5 < 12; i5++) {
                    this.c[i].add(null);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rzc rzcVar;
        xr1 xr1Var;
        if (i == ws7.D0) {
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (this.b.get(i3) == null) {
                    cw6 e0 = cw6.e0(this.d);
                    ArrayList arrayList = this.a;
                    dpd o0 = e0.o0((q6c) arrayList.get(i3), true);
                    if (this.b.size() == 1 && o0 != null && (rzcVar = o0.set) != null && !rzcVar.emojis) {
                        l04 l04Var = this.f;
                        l04Var.dismiss();
                        Context context = l04Var.getContext();
                        e eVar = l04Var.l1;
                        q6c q6cVar = (q6c) arrayList.get(i3);
                        e eVar2 = l04Var.l1;
                        if (eVar2 instanceof wu1) {
                            xr1Var = ((wu1) eVar2).e0;
                        } else {
                            xr1Var = null;
                        }
                        new l7b(context, eVar, q6cVar, null, xr1Var, l04Var.K0).show();
                        return;
                    }
                    this.b.set(i3, o0);
                    if (o0 != null) {
                        a(i3, o0);
                    }
                }
            }
            l04 l04Var2 = ((c04) this).h;
            l04Var2.D0();
            mx mxVar = l04Var2.p1;
            if (mxVar != null && mxVar.getAdapter() != null) {
                mxVar.getAdapter().f();
            }
        }
    }
}
