package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s54 extends bh9 {
    public final boolean c;
    public final u54 d;

    public s54(u54 u54Var, boolean z) {
        this.d = u54Var;
        this.c = z;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        u54 u54Var = this.d;
        if (z) {
            arrayList = u54Var.r1;
        } else {
            arrayList = u54Var.q1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        au5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        cg0 cg0Var = (cg0) ci9Var.a;
        boolean z = this.c;
        u54 u54Var = this.d;
        if (z) {
            arrayList = u54Var.r1;
        } else {
            arrayList = u54Var.q1;
        }
        juc jucVar = (juc) arrayList.get(i);
        cg0Var.setTag(jucVar);
        if (jucVar instanceof luc) {
            arrayList2 = ((luc) jucVar).documents;
        } else if (jucVar instanceof nuc) {
            TLRPC.TL_messages_stickerSet o0 = zz6.e0(u54Var.g1).o0(zz6.c0(jucVar.set), false);
            if (o0 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = o0.documents;
            }
        } else {
            arrayList2 = jucVar.covers;
        }
        TLRPC.Document document = jucVar.cover;
        if (document == null) {
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                if (jucVar.set != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (arrayList2.get(i3).id == jucVar.set.thumb_document_id) {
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
                if (dc7.P4(document)) {
                    colorFilter = yle.m0(u54Var.d2);
                } else {
                    colorFilter = null;
                }
                cg0Var.setColorFilter(colorFilter);
            }
            TLObject y = pg4.y(jucVar.set.thumbs, 90, false, null, false);
            tqb d = bt3.d(jucVar.set.thumbs, yle.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || dc7.b5(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = au5.c(pg4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = au5.k((TLRPC.PhotoSize) y, document, jucVar.set.thumb_version);
            } else {
                return;
            }
            au5 au5Var = k;
            if (au5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!tuh.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (dc7.W2(document, true) || dc7.b5(document))) {
                    if (d != null) {
                        cg0Var.q(au5.b(document), str2, d, jucVar);
                    } else {
                        cg0Var.i(au5.b(document), str2, au5Var, null, 0, jucVar);
                    }
                } else if (au5Var.p == 1) {
                    cg0Var.o(au5Var, str2, "tgs", d, jucVar);
                } else {
                    cg0Var.o(au5Var, null, "webp", d, jucVar);
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        r54 r54Var = new r54(this, this.d.getContext());
        r54Var.u(nm.M(24.0f), nm.M(24.0f));
        r54Var.setLayerNum(1);
        r54Var.setAspectFit(true);
        r54Var.setLayoutParams(new oh9(nm.M(34.0f), nm.M(34.0f)));
        return new ci9(r54Var);
    }
}
