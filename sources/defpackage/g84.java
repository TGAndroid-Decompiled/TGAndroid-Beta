package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g84 implements View.OnClickListener {
    public final byte a;
    public final h84 b;

    public g84(h84 h84Var, byte b) {
        this.a = b;
        this.b = h84Var;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        Integer num;
        View view2;
        int U;
        int i;
        TLRPC.StickerSet stickerSet3;
        byte b = this.a;
        h84 h84Var = this.b;
        switch (b) {
            case 0:
                d84 d84Var = h84Var.x;
                if (d84Var != null && (stickerSet = d84Var.b) != null) {
                    p94 p94Var = h84Var.K;
                    if (!p94Var.y2) {
                        p94Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new k74(p94Var, p94Var.c2, p94Var.getContext(), p94Var.d2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                q19 q19Var = h84Var.r;
                TextView textView = h84Var.n;
                TextView textView2 = h84Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (q19Var != null && q19Var.getVisibility() == 0 && q19Var.y.isEnabled()) {
                    q19Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                p94 p94Var2 = h84Var.K;
                ArrayList arrayList2 = p94Var2.t1;
                d84 d84Var2 = h84Var.x;
                if (d84Var2 != null && (stickerSet2 = d84Var2.b) != null) {
                    d84Var2.f = true;
                    a84 a84Var = p94Var2.V;
                    int i2 = p94Var2.g1;
                    ArrayList arrayList3 = p94Var2.u1;
                    c84 c84Var = p94Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(h84Var.x.b.id));
                    }
                    h84Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < c84Var.getChildCount()) {
                            if ((c84Var.getChildAt(i3) instanceof f84) && (U = RecyclerView.U((view2 = c84Var.getChildAt(i3)))) >= 0 && (i = a84Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && h84Var.x != null && ((d84) arrayList3.get(i)).b.id == h84Var.x.b.id) {
                                num = Integer.valueOf(U);
                            } else {
                                i3++;
                            }
                        } else {
                            num = null;
                            view2 = null;
                        }
                    }
                    if (num != null) {
                        a84Var.E(num.intValue(), view2);
                    }
                    if (h84Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = h84Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = x57.e0(i2).o0(tL_inputStickerSetID2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = p94Var2.c2;
                            if (eVar == null) {
                                eVar = new mx0(h84Var, (byte) 5);
                            }
                            o54.A0(eVar, o0, true, null, new j24(h84Var, (byte) 11));
                            return;
                        }
                        j38.f(i2).b(h84Var, 67);
                        x57 e0 = x57.e0(i2);
                        h84Var.s = tL_inputStickerSetID2;
                        e0.o0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                p94 p94Var3 = h84Var.K;
                d84 d84Var3 = h84Var.x;
                if (d84Var3 != null && (stickerSet3 = d84Var3.b) != null) {
                    d84Var3.f = false;
                    ArrayList arrayList4 = p94Var3.t1;
                    int i4 = p94Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    h84Var.a(true);
                    v74 v74Var = p94Var3.M;
                    if (v74Var != null) {
                        v74Var.p(p94Var3.getEmojipacks());
                    }
                    p94Var3.U(p94Var3.U.H0());
                    if (h84Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = h84Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = x57.e0(i4).o0(tL_inputStickerSetID3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = p94Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new mx0(h84Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            j34 j34Var = new j34(h84Var, o02, (byte) 4);
                            Pattern pattern = o54.O1;
                            if (eVar3.getFragmentView() != null) {
                                x57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, j34Var, false);
                                return;
                            }
                            return;
                        }
                        j38.f(i4).b(h84Var, 67);
                        x57 e02 = x57.e0(i4);
                        h84Var.w = tL_inputStickerSetID3;
                        e02.o0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                q84 q84Var = h84Var.K.x1;
                if (q84Var != null) {
                    q84Var.p();
                    return;
                }
                return;
            case 5:
                q84 q84Var2 = h84Var.K.x1;
                if (q84Var2 != null) {
                    q84Var2.p();
                    return;
                }
                return;
            default:
                q84 q84Var3 = h84Var.K.x1;
                if (q84Var3 != null) {
                    q84Var3.p();
                    return;
                }
                return;
        }
    }
}
