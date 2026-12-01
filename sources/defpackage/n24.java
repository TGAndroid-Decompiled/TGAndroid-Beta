package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n24 implements View.OnClickListener {
    public final byte a;
    public final o24 b;

    public n24(o24 o24Var, byte b) {
        this.a = b;
        this.b = o24Var;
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
        o24 o24Var = this.b;
        switch (b) {
            case 0:
                k24 k24Var = o24Var.x;
                if (k24Var != null && (stickerSet = k24Var.b) != null) {
                    w34 w34Var = o24Var.H;
                    if (!w34Var.w2) {
                        w34Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new q14(w34Var, w34Var.Z1, w34Var.getContext(), w34Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bp8 bp8Var = o24Var.r;
                TextView textView = o24Var.n;
                TextView textView2 = o24Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (bp8Var != null && bp8Var.getVisibility() == 0 && bp8Var.w.isEnabled()) {
                    bp8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                w34 w34Var2 = o24Var.H;
                ArrayList arrayList2 = w34Var2.q1;
                k24 k24Var2 = o24Var.x;
                if (k24Var2 != null && (stickerSet2 = k24Var2.b) != null) {
                    k24Var2.f = true;
                    g24 g24Var = w34Var2.S;
                    int i2 = w34Var2.d1;
                    ArrayList arrayList3 = w34Var2.r1;
                    j24 j24Var = w34Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(o24Var.x.b.id));
                    }
                    o24Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < j24Var.getChildCount()) {
                            if ((j24Var.getChildAt(i3) instanceof m24) && (S = RecyclerView.S((view2 = j24Var.getChildAt(i3)))) >= 0 && (i = g24Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && o24Var.x != null && ((k24) arrayList3.get(i)).b.id == o24Var.x.b.id) {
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
                        g24Var.E(num.intValue(), view2);
                    }
                    if (o24Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = o24Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = nv6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = w34Var2.Z1;
                            if (eVar == null) {
                                eVar = new cv0(o24Var, (byte) 5);
                            }
                            tz3.z0(eVar, n0, true, null, new zw3(o24Var, (byte) 9));
                            return;
                        }
                        kr7.f(i2).b(o24Var, 65);
                        nv6 d0 = nv6.d0(i2);
                        o24Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w34 w34Var3 = o24Var.H;
                k24 k24Var3 = o24Var.x;
                if (k24Var3 != null && (stickerSet3 = k24Var3.b) != null) {
                    k24Var3.f = false;
                    ArrayList arrayList4 = w34Var3.q1;
                    int i4 = w34Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    o24Var.a(true);
                    b24 b24Var = w34Var3.J;
                    if (b24Var != null) {
                        b24Var.p(w34Var3.getEmojipacks());
                    }
                    w34Var3.V(w34Var3.R.H0());
                    if (o24Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = o24Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = nv6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = w34Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new cv0(o24Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            h14 h14Var = new h14(o24Var, n02, (byte) 2);
                            Pattern pattern = tz3.L1;
                            if (eVar3.getFragmentView() != null) {
                                nv6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, h14Var, false);
                                return;
                            }
                            return;
                        }
                        kr7.f(i4).b(o24Var, 65);
                        nv6 d02 = nv6.d0(i4);
                        o24Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                x24 x24Var = o24Var.H.u1;
                if (x24Var != null) {
                    x24Var.p();
                    return;
                }
                return;
            case 5:
                x24 x24Var2 = o24Var.H.u1;
                if (x24Var2 != null) {
                    x24Var2.p();
                    return;
                }
                return;
            default:
                x24 x24Var3 = o24Var.H.u1;
                if (x24Var3 != null) {
                    x24Var3.p();
                    return;
                }
                return;
        }
    }
}
