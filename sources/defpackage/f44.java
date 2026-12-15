package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f44 implements View.OnClickListener {
    public final byte a;
    public final g44 b;

    public f44(g44 g44Var, byte b) {
        this.a = b;
        this.b = g44Var;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        Integer num;
        View view2;
        int T;
        int i;
        TLRPC.StickerSet stickerSet3;
        byte b = this.a;
        g44 g44Var = this.b;
        switch (b) {
            case 0:
                c44 c44Var = g44Var.x;
                if (c44Var != null && (stickerSet = c44Var.b) != null) {
                    o54 o54Var = g44Var.H;
                    if (!o54Var.w2) {
                        o54Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new i34(o54Var, o54Var.Z1, o54Var.getContext(), o54Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                it8 it8Var = g44Var.r;
                TextView textView = g44Var.n;
                TextView textView2 = g44Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (it8Var != null && it8Var.getVisibility() == 0 && it8Var.w.isEnabled()) {
                    it8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                o54 o54Var2 = g44Var.H;
                ArrayList arrayList2 = o54Var2.q1;
                c44 c44Var2 = g44Var.x;
                if (c44Var2 != null && (stickerSet2 = c44Var2.b) != null) {
                    c44Var2.f = true;
                    y34 y34Var = o54Var2.S;
                    int i2 = o54Var2.d1;
                    ArrayList arrayList3 = o54Var2.r1;
                    b44 b44Var = o54Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(g44Var.x.b.id));
                    }
                    g44Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < b44Var.getChildCount()) {
                            if ((b44Var.getChildAt(i3) instanceof e44) && (T = RecyclerView.T((view2 = b44Var.getChildAt(i3)))) >= 0 && (i = y34Var.x.get(T)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && g44Var.x != null && ((c44) arrayList3.get(i)).b.id == g44Var.x.b.id) {
                                num = Integer.valueOf(T);
                            } else {
                                i3++;
                            }
                        } else {
                            num = null;
                            view2 = null;
                        }
                    }
                    if (num != null) {
                        y34Var.E(num.intValue(), view2);
                    }
                    if (g44Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = g44Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = py6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = o54Var2.Z1;
                            if (eVar == null) {
                                eVar = new zv0(g44Var, (byte) 5);
                            }
                            l14.z0(eVar, n0, true, null, new vy3(g44Var, (byte) 8));
                            return;
                        }
                        rv7.f(i2).b(g44Var, 67);
                        py6 d0 = py6.d0(i2);
                        g44Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                o54 o54Var3 = g44Var.H;
                c44 c44Var3 = g44Var.x;
                if (c44Var3 != null && (stickerSet3 = c44Var3.b) != null) {
                    c44Var3.f = false;
                    ArrayList arrayList4 = o54Var3.q1;
                    int i4 = o54Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    g44Var.a(true);
                    t34 t34Var = o54Var3.J;
                    if (t34Var != null) {
                        t34Var.p(o54Var3.getEmojipacks());
                    }
                    o54Var3.V(o54Var3.R.H0());
                    if (g44Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = g44Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = py6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = o54Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new zv0(g44Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            z24 z24Var = new z24(g44Var, n02, (byte) 1);
                            Pattern pattern = l14.L1;
                            if (eVar3.getFragmentView() != null) {
                                py6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, z24Var, false);
                                return;
                            }
                            return;
                        }
                        rv7.f(i4).b(g44Var, 67);
                        py6 d02 = py6.d0(i4);
                        g44Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                p44 p44Var = g44Var.H.u1;
                if (p44Var != null) {
                    p44Var.p();
                    return;
                }
                return;
            case 5:
                p44 p44Var2 = g44Var.H.u1;
                if (p44Var2 != null) {
                    p44Var2.p();
                    return;
                }
                return;
            default:
                p44 p44Var3 = g44Var.H.u1;
                if (p44Var3 != null) {
                    p44Var3.p();
                    return;
                }
                return;
        }
    }
}
