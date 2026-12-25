package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e84 implements View.OnClickListener {
    public final byte a;
    public final f84 b;

    public e84(f84 f84Var, byte b) {
        this.a = b;
        this.b = f84Var;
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
        f84 f84Var = this.b;
        switch (b) {
            case 0:
                b84 b84Var = f84Var.x;
                if (b84Var != null && (stickerSet = b84Var.b) != null) {
                    n94 n94Var = f84Var.K;
                    if (!n94Var.y2) {
                        n94Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new i74(n94Var, n94Var.c2, n94Var.getContext(), n94Var.d2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                r09 r09Var = f84Var.r;
                TextView textView = f84Var.n;
                TextView textView2 = f84Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (r09Var != null && r09Var.getVisibility() == 0 && r09Var.y.isEnabled()) {
                    r09Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                n94 n94Var2 = f84Var.K;
                ArrayList arrayList2 = n94Var2.t1;
                b84 b84Var2 = f84Var.x;
                if (b84Var2 != null && (stickerSet2 = b84Var2.b) != null) {
                    b84Var2.f = true;
                    y74 y74Var = n94Var2.V;
                    int i2 = n94Var2.g1;
                    ArrayList arrayList3 = n94Var2.u1;
                    a84 a84Var = n94Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(f84Var.x.b.id));
                    }
                    f84Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < a84Var.getChildCount()) {
                            if ((a84Var.getChildAt(i3) instanceof d84) && (U = RecyclerView.U((view2 = a84Var.getChildAt(i3)))) >= 0 && (i = y74Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && f84Var.x != null && ((b84) arrayList3.get(i)).b.id == f84Var.x.b.id) {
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
                        y74Var.E(num.intValue(), view2);
                    }
                    if (f84Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = f84Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = i57.e0(i2).o0(tL_inputStickerSetID2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = n94Var2.c2;
                            if (eVar == null) {
                                eVar = new lx0(f84Var, (byte) 5);
                            }
                            m54.A0(eVar, o0, true, null, new b24(f84Var, (byte) 12));
                            return;
                        }
                        v28.f(i2).b(f84Var, 67);
                        i57 e0 = i57.e0(i2);
                        f84Var.s = tL_inputStickerSetID2;
                        e0.o0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                n94 n94Var3 = f84Var.K;
                b84 b84Var3 = f84Var.x;
                if (b84Var3 != null && (stickerSet3 = b84Var3.b) != null) {
                    b84Var3.f = false;
                    ArrayList arrayList4 = n94Var3.t1;
                    int i4 = n94Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    f84Var.a(true);
                    t74 t74Var = n94Var3.M;
                    if (t74Var != null) {
                        t74Var.p(n94Var3.getEmojipacks());
                    }
                    n94Var3.U(n94Var3.U.H0());
                    if (f84Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = f84Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = i57.e0(i4).o0(tL_inputStickerSetID3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = n94Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new lx0(f84Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            h34 h34Var = new h34(f84Var, o02, (byte) 4);
                            Pattern pattern = m54.O1;
                            if (eVar3.getFragmentView() != null) {
                                i57.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, h34Var, false);
                                return;
                            }
                            return;
                        }
                        v28.f(i4).b(f84Var, 67);
                        i57 e02 = i57.e0(i4);
                        f84Var.w = tL_inputStickerSetID3;
                        e02.o0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                o84 o84Var = f84Var.K.x1;
                if (o84Var != null) {
                    o84Var.p();
                    return;
                }
                return;
            case 5:
                o84 o84Var2 = f84Var.K.x1;
                if (o84Var2 != null) {
                    o84Var2.p();
                    return;
                }
                return;
            default:
                o84 o84Var3 = f84Var.K.x1;
                if (o84Var3 != null) {
                    o84Var3.p();
                    return;
                }
                return;
        }
    }
}
