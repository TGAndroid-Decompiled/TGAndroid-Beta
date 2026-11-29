package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k24 implements View.OnClickListener {
    public final byte a;
    public final l24 b;

    public k24(l24 l24Var, byte b) {
        this.a = b;
        this.b = l24Var;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        Integer num;
        View view2;
        int S;
        int i;
        TLRPC.StickerSet stickerSet3;
        byte b = this.a;
        l24 l24Var = this.b;
        switch (b) {
            case 0:
                h24 h24Var = l24Var.x;
                if (h24Var != null && (stickerSet = h24Var.b) != null) {
                    t34 t34Var = l24Var.H;
                    if (!t34Var.w2) {
                        t34Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new n14(t34Var, t34Var.Z1, t34Var.getContext(), t34Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                an8 an8Var = l24Var.r;
                TextView textView = l24Var.n;
                TextView textView2 = l24Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (an8Var != null && an8Var.getVisibility() == 0 && an8Var.w.isEnabled()) {
                    an8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                t34 t34Var2 = l24Var.H;
                ArrayList arrayList2 = t34Var2.q1;
                h24 h24Var2 = l24Var.x;
                if (h24Var2 != null && (stickerSet2 = h24Var2.b) != null) {
                    h24Var2.f = true;
                    d24 d24Var = t34Var2.S;
                    int i2 = t34Var2.d1;
                    ArrayList arrayList3 = t34Var2.r1;
                    g24 g24Var = t34Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(l24Var.x.b.id));
                    }
                    l24Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < g24Var.getChildCount()) {
                            if ((g24Var.getChildAt(i3) instanceof j24) && (S = RecyclerView.S((view2 = g24Var.getChildAt(i3)))) >= 0 && (i = d24Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && l24Var.x != null && ((h24) arrayList3.get(i)).b.id == l24Var.x.b.id) {
                                num = Integer.valueOf(S);
                            } else {
                                i3++;
                            }
                        } else {
                            num = null;
                            view2 = null;
                        }
                    }
                    if (num != null) {
                        d24Var.E(num.intValue(), view2);
                    }
                    if (l24Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = l24Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = iu6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = t34Var2.Z1;
                            if (eVar == null) {
                                eVar = new qv0(l24Var, (byte) 5);
                            }
                            qz3.F0(eVar, n0, true, null, new zw3(l24Var, (byte) 8));
                            return;
                        }
                        op7.f(i2).b(l24Var, 65);
                        iu6 d0 = iu6.d0(i2);
                        l24Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                t34 t34Var3 = l24Var.H;
                h24 h24Var3 = l24Var.x;
                if (h24Var3 != null && (stickerSet3 = h24Var3.b) != null) {
                    h24Var3.f = false;
                    ArrayList arrayList4 = t34Var3.q1;
                    int i4 = t34Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    l24Var.a(true);
                    y14 y14Var = t34Var3.J;
                    if (y14Var != null) {
                        y14Var.p(t34Var3.getEmojipacks());
                    }
                    t34Var3.U(t34Var3.R.H0());
                    if (l24Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = l24Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = iu6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = t34Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new qv0(l24Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            lx3 lx3Var = new lx3(l24Var, n02, (byte) 4);
                            Pattern pattern = qz3.P1;
                            if (eVar3.getFragmentView() != null) {
                                iu6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, lx3Var, false);
                                return;
                            }
                            return;
                        }
                        op7.f(i4).b(l24Var, 65);
                        iu6 d02 = iu6.d0(i4);
                        l24Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                u24 u24Var = l24Var.H.u1;
                if (u24Var != null) {
                    u24Var.p();
                    return;
                }
                return;
            case 5:
                u24 u24Var2 = l24Var.H.u1;
                if (u24Var2 != null) {
                    u24Var2.p();
                    return;
                }
                return;
            default:
                u24 u24Var3 = l24Var.H.u1;
                if (u24Var3 != null) {
                    u24Var3.p();
                    return;
                }
                return;
        }
    }
}
