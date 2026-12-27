package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a84 implements View.OnClickListener {
    public final byte a;
    public final b84 b;

    public a84(b84 b84Var, byte b) {
        this.a = b;
        this.b = b84Var;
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
        b84 b84Var = this.b;
        switch (b) {
            case 0:
                x74 x74Var = b84Var.x;
                if (x74Var != null && (stickerSet = x74Var.b) != null) {
                    j94 j94Var = b84Var.K;
                    if (!j94Var.y2) {
                        j94Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new e74(j94Var, j94Var.c2, j94Var.getContext(), j94Var.d2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n19 n19Var = b84Var.r;
                TextView textView = b84Var.n;
                TextView textView2 = b84Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (n19Var != null && n19Var.getVisibility() == 0 && n19Var.y.isEnabled()) {
                    n19Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                j94 j94Var2 = b84Var.K;
                ArrayList arrayList2 = j94Var2.t1;
                x74 x74Var2 = b84Var.x;
                if (x74Var2 != null && (stickerSet2 = x74Var2.b) != null) {
                    x74Var2.f = true;
                    u74 u74Var = j94Var2.V;
                    int i2 = j94Var2.g1;
                    ArrayList arrayList3 = j94Var2.u1;
                    w74 w74Var = j94Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(b84Var.x.b.id));
                    }
                    b84Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < w74Var.getChildCount()) {
                            if ((w74Var.getChildAt(i3) instanceof z74) && (U = RecyclerView.U((view2 = w74Var.getChildAt(i3)))) >= 0 && (i = u74Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && b84Var.x != null && ((x74) arrayList3.get(i)).b.id == b84Var.x.b.id) {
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
                        u74Var.E(num.intValue(), view2);
                    }
                    if (b84Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = b84Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = q57.e0(i2).o0(tL_inputStickerSetID2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = j94Var2.c2;
                            if (eVar == null) {
                                eVar = new hx0(b84Var, (byte) 5);
                            }
                            i54.A0(eVar, o0, true, null, new g24(b84Var, (byte) 10));
                            return;
                        }
                        e38.f(i2).b(b84Var, 67);
                        q57 e0 = q57.e0(i2);
                        b84Var.s = tL_inputStickerSetID2;
                        e0.o0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                j94 j94Var3 = b84Var.K;
                x74 x74Var3 = b84Var.x;
                if (x74Var3 != null && (stickerSet3 = x74Var3.b) != null) {
                    x74Var3.f = false;
                    ArrayList arrayList4 = j94Var3.t1;
                    int i4 = j94Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    b84Var.a(true);
                    p74 p74Var = j94Var3.M;
                    if (p74Var != null) {
                        p74Var.p(j94Var3.getEmojipacks());
                    }
                    j94Var3.U(j94Var3.U.H0());
                    if (b84Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = b84Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = q57.e0(i4).o0(tL_inputStickerSetID3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = j94Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new hx0(b84Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            e34 e34Var = new e34(b84Var, o02, (byte) 4);
                            Pattern pattern = i54.O1;
                            if (eVar3.getFragmentView() != null) {
                                q57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, e34Var, false);
                                return;
                            }
                            return;
                        }
                        e38.f(i4).b(b84Var, 67);
                        q57 e02 = q57.e0(i4);
                        b84Var.w = tL_inputStickerSetID3;
                        e02.o0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                k84 k84Var = b84Var.K.x1;
                if (k84Var != null) {
                    k84Var.p();
                    return;
                }
                return;
            case 5:
                k84 k84Var2 = b84Var.K.x1;
                if (k84Var2 != null) {
                    k84Var2.p();
                    return;
                }
                return;
            default:
                k84 k84Var3 = b84Var.K.x1;
                if (k84Var3 != null) {
                    k84Var3.p();
                    return;
                }
                return;
        }
    }
}
