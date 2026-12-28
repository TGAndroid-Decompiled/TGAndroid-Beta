package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r54 extends jf9 {
    public final boolean c;
    public final t54 d;

    public r54(t54 t54Var, boolean z) {
        this.d = t54Var;
        this.c = z;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        t54 t54Var = this.d;
        if (z) {
            arrayList = t54Var.r1;
        } else {
            arrayList = t54Var.q1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        yt5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        cg0 cg0Var = (cg0) kg9Var.a;
        boolean z = this.c;
        t54 t54Var = this.d;
        if (z) {
            arrayList = t54Var.r1;
        } else {
            arrayList = t54Var.q1;
        }
        rrc rrcVar = (rrc) arrayList.get(i);
        cg0Var.setTag(rrcVar);
        if (rrcVar instanceof trc) {
            arrayList2 = ((trc) rrcVar).documents;
        } else if (rrcVar instanceof vrc) {
            TLRPC.TL_messages_stickerSet o0 = sy6.e0(t54Var.g1).o0(sy6.c0(rrcVar.set), false);
            if (o0 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = o0.documents;
            }
        } else {
            arrayList2 = rrcVar.covers;
        }
        TLRPC.Document document = rrcVar.cover;
        if (document == null) {
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                if (rrcVar.set != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (arrayList2.get(i3).id == rrcVar.set.thumb_document_id) {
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
                if (xa7.O4(document)) {
                    colorFilter = aje.m0(t54Var.d2);
                } else {
                    colorFilter = null;
                }
                cg0Var.setColorFilter(colorFilter);
            }
            TLObject y = og4.y(rrcVar.set.thumbs, 90, false, null, false);
            lob d = at3.d(rrcVar.set.thumbs, aje.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || xa7.a5(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = yt5.c(og4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = yt5.k((TLRPC.PhotoSize) y, document, rrcVar.set.thumb_version);
            } else {
                return;
            }
            yt5 yt5Var = k;
            if (yt5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!crh.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (xa7.V2(document, true) || xa7.a5(document))) {
                    if (d != null) {
                        cg0Var.q(yt5.b(document), str2, d, rrcVar);
                    } else {
                        cg0Var.i(yt5.b(document), str2, yt5Var, null, 0, rrcVar);
                    }
                } else if (yt5Var.p == 1) {
                    cg0Var.o(yt5Var, str2, "tgs", d, rrcVar);
                } else {
                    cg0Var.o(yt5Var, null, "webp", d, rrcVar);
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        q54 q54Var = new q54(this, this.d.getContext());
        q54Var.u(nm.M(24.0f), nm.M(24.0f));
        q54Var.setLayerNum(1);
        q54Var.setAspectFit(true);
        q54Var.setLayoutParams(new wf9(nm.M(34.0f), nm.M(34.0f)));
        return new kg9(q54Var);
    }
}
