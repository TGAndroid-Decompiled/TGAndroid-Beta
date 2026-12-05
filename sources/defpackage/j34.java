package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j34 implements View.OnClickListener {
    public final byte a;
    public final k34 b;

    public j34(k34 k34Var, byte b) {
        this.a = b;
        this.b = k34Var;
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
        k34 k34Var = this.b;
        switch (b) {
            case 0:
                g34 g34Var = k34Var.x;
                if (g34Var != null && (stickerSet = g34Var.b) != null) {
                    s44 s44Var = k34Var.H;
                    if (!s44Var.w2) {
                        s44Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new m24(s44Var, s44Var.Z1, s44Var.getContext(), s44Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dr8 dr8Var = k34Var.r;
                TextView textView = k34Var.n;
                TextView textView2 = k34Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (dr8Var != null && dr8Var.getVisibility() == 0 && dr8Var.w.isEnabled()) {
                    dr8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                s44 s44Var2 = k34Var.H;
                ArrayList arrayList2 = s44Var2.q1;
                g34 g34Var2 = k34Var.x;
                if (g34Var2 != null && (stickerSet2 = g34Var2.b) != null) {
                    g34Var2.f = true;
                    c34 c34Var = s44Var2.S;
                    int i2 = s44Var2.d1;
                    ArrayList arrayList3 = s44Var2.r1;
                    f34 f34Var = s44Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(k34Var.x.b.id));
                    }
                    k34Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < f34Var.getChildCount()) {
                            if ((f34Var.getChildAt(i3) instanceof i34) && (S = RecyclerView.S((view2 = f34Var.getChildAt(i3)))) >= 0 && (i = c34Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && k34Var.x != null && ((g34) arrayList3.get(i)).b.id == k34Var.x.b.id) {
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
                        c34Var.E(num.intValue(), view2);
                    }
                    if (k34Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = k34Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = sw6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = s44Var2.Z1;
                            if (eVar == null) {
                                eVar = new pv0(k34Var, (byte) 5);
                            }
                            p04.z0(eVar, n0, true, null, new zx3(k34Var, (byte) 8));
                            return;
                        }
                        rt7.f(i2).b(k34Var, 67);
                        sw6 d0 = sw6.d0(i2);
                        k34Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                s44 s44Var3 = k34Var.H;
                g34 g34Var3 = k34Var.x;
                if (g34Var3 != null && (stickerSet3 = g34Var3.b) != null) {
                    g34Var3.f = false;
                    ArrayList arrayList4 = s44Var3.q1;
                    int i4 = s44Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    k34Var.a(true);
                    x24 x24Var = s44Var3.J;
                    if (x24Var != null) {
                        x24Var.p(s44Var3.getEmojipacks());
                    }
                    s44Var3.V(s44Var3.R.H0());
                    if (k34Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = k34Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = sw6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = s44Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new pv0(k34Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            d24 d24Var = new d24(k34Var, n02, (byte) 2);
                            Pattern pattern = p04.L1;
                            if (eVar3.getFragmentView() != null) {
                                sw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, d24Var, false);
                                return;
                            }
                            return;
                        }
                        rt7.f(i4).b(k34Var, 67);
                        sw6 d02 = sw6.d0(i4);
                        k34Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                t34 t34Var = k34Var.H.u1;
                if (t34Var != null) {
                    t34Var.p();
                    return;
                }
                return;
            case 5:
                t34 t34Var2 = k34Var.H.u1;
                if (t34Var2 != null) {
                    t34Var2.p();
                    return;
                }
                return;
            default:
                t34 t34Var3 = k34Var.H.u1;
                if (t34Var3 != null) {
                    t34Var3.p();
                    return;
                }
                return;
        }
    }
}
