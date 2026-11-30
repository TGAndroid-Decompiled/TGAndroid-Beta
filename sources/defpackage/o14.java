package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o14 implements View.OnClickListener {
    public final byte a;
    public final p14 b;

    public o14(p14 p14Var, byte b) {
        this.a = b;
        this.b = p14Var;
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
        p14 p14Var = this.b;
        switch (b) {
            case 0:
                l14 l14Var = p14Var.x;
                if (l14Var != null && (stickerSet = l14Var.b) != null) {
                    x24 x24Var = p14Var.H;
                    if (!x24Var.w2) {
                        x24Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new r04(x24Var, x24Var.Z1, x24Var.getContext(), x24Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rm8 rm8Var = p14Var.r;
                TextView textView = p14Var.n;
                TextView textView2 = p14Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (rm8Var != null && rm8Var.getVisibility() == 0 && rm8Var.w.isEnabled()) {
                    rm8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                x24 x24Var2 = p14Var.H;
                ArrayList arrayList2 = x24Var2.q1;
                l14 l14Var2 = p14Var.x;
                if (l14Var2 != null && (stickerSet2 = l14Var2.b) != null) {
                    l14Var2.f = true;
                    h14 h14Var = x24Var2.S;
                    int i2 = x24Var2.d1;
                    ArrayList arrayList3 = x24Var2.r1;
                    k14 k14Var = x24Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(p14Var.x.b.id));
                    }
                    p14Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < k14Var.getChildCount()) {
                            if ((k14Var.getChildAt(i3) instanceof n14) && (S = RecyclerView.S((view2 = k14Var.getChildAt(i3)))) >= 0 && (i = h14Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && p14Var.x != null && ((l14) arrayList3.get(i)).b.id == p14Var.x.b.id) {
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
                        h14Var.E(num.intValue(), view2);
                    }
                    if (p14Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = p14Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = ot6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = x24Var2.Z1;
                            if (eVar == null) {
                                eVar = new qu0(p14Var, (byte) 5);
                            }
                            uy3.F0(eVar, n0, true, null, new uw3(p14Var, (byte) 6));
                            return;
                        }
                        ep7.f(i2).b(p14Var, 65);
                        ot6 d0 = ot6.d0(i2);
                        p14Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                x24 x24Var3 = p14Var.H;
                l14 l14Var3 = p14Var.x;
                if (l14Var3 != null && (stickerSet3 = l14Var3.b) != null) {
                    l14Var3.f = false;
                    ArrayList arrayList4 = x24Var3.q1;
                    int i4 = x24Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    p14Var.a(true);
                    c14 c14Var = x24Var3.J;
                    if (c14Var != null) {
                        c14Var.p(x24Var3.getEmojipacks());
                    }
                    x24Var3.U(x24Var3.R.H0());
                    if (p14Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = p14Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = ot6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = x24Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new qu0(p14Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            ey3 ey3Var = new ey3(p14Var, n02, (byte) 3);
                            Pattern pattern = uy3.P1;
                            if (eVar3.getFragmentView() != null) {
                                ot6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, ey3Var, false);
                                return;
                            }
                            return;
                        }
                        ep7.f(i4).b(p14Var, 65);
                        ot6 d02 = ot6.d0(i4);
                        p14Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                y14 y14Var = p14Var.H.u1;
                if (y14Var != null) {
                    y14Var.p();
                    return;
                }
                return;
            case 5:
                y14 y14Var2 = p14Var.H.u1;
                if (y14Var2 != null) {
                    y14Var2.p();
                    return;
                }
                return;
            default:
                y14 y14Var3 = p14Var.H.u1;
                if (y14Var3 != null) {
                    y14Var3.p();
                    return;
                }
                return;
        }
    }
}
