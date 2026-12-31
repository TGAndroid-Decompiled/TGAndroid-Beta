package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u34 extends qb9 {
    public final boolean c;
    public final w34 d;

    public u34(w34 w34Var, boolean z) {
        this.d = w34Var;
        this.c = z;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        w34 w34Var = this.d;
        if (z) {
            arrayList = w34Var.r1;
        } else {
            arrayList = w34Var.q1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        tq5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        wf0 wf0Var = (wf0) rc9Var.a;
        boolean z = this.c;
        w34 w34Var = this.d;
        if (z) {
            arrayList = w34Var.r1;
        } else {
            arrayList = w34Var.q1;
        }
        szc szcVar = (szc) arrayList.get(i);
        wf0Var.setTag(szcVar);
        if (szcVar instanceof uzc) {
            arrayList2 = ((uzc) szcVar).documents;
        } else if (szcVar instanceof xzc) {
            dpd o0 = cw6.e0(w34Var.g1).o0(cw6.c0(szcVar.set), false);
            if (o0 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = o0.documents;
            }
        } else {
            arrayList2 = szcVar.covers;
        }
        TLRPC.Document document = szcVar.cover;
        if (document == null) {
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                if (szcVar.set != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (arrayList2.get(i3).id == szcVar.set.thumb_document_id) {
                            document = arrayList2.get(i3);
                            break;
                        }
                    }
                }
                document = null;
                if (document == null) {
                    document = arrayList2.get(0);
                }
            } else {
                document = null;
            }
        }
        if (document != null) {
            if (z) {
                if (z77.P4(document)) {
                    colorFilter = ave.m0(w34Var.d2);
                } else {
                    colorFilter = null;
                }
                wf0Var.setColorFilter(colorFilter);
            }
            TLObject y = le4.y(szcVar.set.thumbs, 90, false, null, false);
            ijb d = lr3.d(szcVar.set.thumbs, ave.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || z77.b5(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = tq5.d(le4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = tq5.k((TLRPC.PhotoSize) y, document, szcVar.set.thumb_version);
            } else {
                return;
            }
            tq5 tq5Var = k;
            if (tq5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!a3i.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (z77.W2(document, true) || z77.b5(document))) {
                    if (d != null) {
                        wf0Var.q(tq5.c(document), str2, d, szcVar);
                    } else {
                        wf0Var.j(tq5.c(document), str2, tq5Var, null, 0, szcVar);
                    }
                } else if (tq5Var.p == 1) {
                    wf0Var.o(tq5Var, str2, "tgs", d, szcVar);
                } else {
                    wf0Var.o(tq5Var, null, "webp", d, szcVar);
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        jd0 jd0Var = new jd0((byte) 5, this.d.getContext(), this);
        jd0Var.u(pm.M(24.0f), pm.M(24.0f));
        jd0Var.setLayerNum(1);
        jd0Var.setAspectFit(true);
        jd0Var.setLayoutParams(new dc9(pm.M(34.0f), pm.M(34.0f)));
        return new rc9(jd0Var);
    }
}
