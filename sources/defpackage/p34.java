package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p34 implements View.OnClickListener {
    public final byte a;
    public final q34 b;

    public p34(q34 q34Var, byte b) {
        this.a = b;
        this.b = q34Var;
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
        q34 q34Var = this.b;
        switch (b) {
            case 0:
                m34 m34Var = q34Var.x;
                if (m34Var != null && (stickerSet = m34Var.b) != null) {
                    y44 y44Var = q34Var.H;
                    if (!y44Var.w2) {
                        y44Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new s24(y44Var, y44Var.Z1, y44Var.getContext(), y44Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fs8 fs8Var = q34Var.r;
                TextView textView = q34Var.n;
                TextView textView2 = q34Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (fs8Var != null && fs8Var.getVisibility() == 0 && fs8Var.w.isEnabled()) {
                    fs8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                y44 y44Var2 = q34Var.H;
                ArrayList arrayList2 = y44Var2.q1;
                m34 m34Var2 = q34Var.x;
                if (m34Var2 != null && (stickerSet2 = m34Var2.b) != null) {
                    m34Var2.f = true;
                    i34 i34Var = y44Var2.S;
                    int i2 = y44Var2.d1;
                    ArrayList arrayList3 = y44Var2.r1;
                    l34 l34Var = y44Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(q34Var.x.b.id));
                    }
                    q34Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < l34Var.getChildCount()) {
                            if ((l34Var.getChildAt(i3) instanceof o34) && (S = RecyclerView.S((view2 = l34Var.getChildAt(i3)))) >= 0 && (i = i34Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && q34Var.x != null && ((m34) arrayList3.get(i)).b.id == q34Var.x.b.id) {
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
                        i34Var.E(num.intValue(), view2);
                    }
                    if (q34Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = q34Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = rx6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = y44Var2.Z1;
                            if (eVar == null) {
                                eVar = new zv0(q34Var, (byte) 5);
                            }
                            w04.z0(eVar, n0, true, null, new fy3(q34Var, (byte) 8));
                            return;
                        }
                        ru7.f(i2).b(q34Var, 67);
                        rx6 d0 = rx6.d0(i2);
                        q34Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                y44 y44Var3 = q34Var.H;
                m34 m34Var3 = q34Var.x;
                if (m34Var3 != null && (stickerSet3 = m34Var3.b) != null) {
                    m34Var3.f = false;
                    ArrayList arrayList4 = y44Var3.q1;
                    int i4 = y44Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    q34Var.a(true);
                    d34 d34Var = y44Var3.J;
                    if (d34Var != null) {
                        d34Var.p(y44Var3.getEmojipacks());
                    }
                    y44Var3.V(y44Var3.R.H0());
                    if (q34Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = q34Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = rx6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = y44Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new zv0(q34Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            g04 g04Var = new g04(q34Var, n02, (byte) 3);
                            Pattern pattern = w04.L1;
                            if (eVar3.getFragmentView() != null) {
                                rx6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, g04Var, false);
                                return;
                            }
                            return;
                        }
                        ru7.f(i4).b(q34Var, 67);
                        rx6 d02 = rx6.d0(i4);
                        q34Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                z34 z34Var = q34Var.H.u1;
                if (z34Var != null) {
                    z34Var.p();
                    return;
                }
                return;
            case 5:
                z34 z34Var2 = q34Var.H.u1;
                if (z34Var2 != null) {
                    z34Var2.p();
                    return;
                }
                return;
            default:
                z34 z34Var3 = q34Var.H.u1;
                if (z34Var3 != null) {
                    z34Var3.p();
                    return;
                }
                return;
        }
    }
}
