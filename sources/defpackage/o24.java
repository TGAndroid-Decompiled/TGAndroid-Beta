package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o24 implements View.OnClickListener {
    public final byte a;
    public final p24 b;

    public o24(p24 p24Var, byte b) {
        this.a = b;
        this.b = p24Var;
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
        p24 p24Var = this.b;
        switch (b) {
            case 0:
                l24 l24Var = p24Var.x;
                if (l24Var != null && (stickerSet = l24Var.b) != null) {
                    x34 x34Var = p24Var.H;
                    if (!x34Var.w2) {
                        x34Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new r14(x34Var, x34Var.Z1, x34Var.getContext(), x34Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ep8 ep8Var = p24Var.r;
                TextView textView = p24Var.n;
                TextView textView2 = p24Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (ep8Var != null && ep8Var.getVisibility() == 0 && ep8Var.w.isEnabled()) {
                    ep8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                x34 x34Var2 = p24Var.H;
                ArrayList arrayList2 = x34Var2.q1;
                l24 l24Var2 = p24Var.x;
                if (l24Var2 != null && (stickerSet2 = l24Var2.b) != null) {
                    l24Var2.f = true;
                    h24 h24Var = x34Var2.S;
                    int i2 = x34Var2.d1;
                    ArrayList arrayList3 = x34Var2.r1;
                    k24 k24Var = x34Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(p24Var.x.b.id));
                    }
                    p24Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < k24Var.getChildCount()) {
                            if ((k24Var.getChildAt(i3) instanceof n24) && (S = RecyclerView.S((view2 = k24Var.getChildAt(i3)))) >= 0 && (i = h24Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && p24Var.x != null && ((l24) arrayList3.get(i)).b.id == p24Var.x.b.id) {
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
                        h24Var.E(num.intValue(), view2);
                    }
                    if (p24Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = p24Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = ov6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = x34Var2.Z1;
                            if (eVar == null) {
                                eVar = new cv0(p24Var, (byte) 5);
                            }
                            uz3.z0(eVar, n0, true, null, new px3(p24Var, (byte) 7));
                            return;
                        }
                        nr7.f(i2).b(p24Var, 65);
                        ov6 d0 = ov6.d0(i2);
                        p24Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                x34 x34Var3 = p24Var.H;
                l24 l24Var3 = p24Var.x;
                if (l24Var3 != null && (stickerSet3 = l24Var3.b) != null) {
                    l24Var3.f = false;
                    ArrayList arrayList4 = x34Var3.q1;
                    int i4 = x34Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    p24Var.a(true);
                    c24 c24Var = x34Var3.J;
                    if (c24Var != null) {
                        c24Var.p(x34Var3.getEmojipacks());
                    }
                    x34Var3.V(x34Var3.R.H0());
                    if (p24Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = p24Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = ov6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = x34Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new cv0(p24Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            i14 i14Var = new i14(p24Var, n02, (byte) 2);
                            Pattern pattern = uz3.L1;
                            if (eVar3.getFragmentView() != null) {
                                ov6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, i14Var, false);
                                return;
                            }
                            return;
                        }
                        nr7.f(i4).b(p24Var, 65);
                        ov6 d02 = ov6.d0(i4);
                        p24Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                y24 y24Var = p24Var.H.u1;
                if (y24Var != null) {
                    y24Var.p();
                    return;
                }
                return;
            case 5:
                y24 y24Var2 = p24Var.H.u1;
                if (y24Var2 != null) {
                    y24Var2.p();
                    return;
                }
                return;
            default:
                y24 y24Var3 = p24Var.H.u1;
                if (y24Var3 != null) {
                    y24Var3.p();
                    return;
                }
                return;
        }
    }
}
