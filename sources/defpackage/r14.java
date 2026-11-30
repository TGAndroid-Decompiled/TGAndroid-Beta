package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r14 implements View.OnClickListener {
    public final byte a;
    public final s14 b;

    public r14(s14 s14Var, byte b) {
        this.a = b;
        this.b = s14Var;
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
        s14 s14Var = this.b;
        switch (b) {
            case 0:
                o14 o14Var = s14Var.x;
                if (o14Var != null && (stickerSet = o14Var.b) != null) {
                    a34 a34Var = s14Var.H;
                    if (!a34Var.w2) {
                        a34Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new u04(a34Var, a34Var.Z1, a34Var.getContext(), a34Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zn8 zn8Var = s14Var.r;
                TextView textView = s14Var.n;
                TextView textView2 = s14Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (zn8Var != null && zn8Var.getVisibility() == 0 && zn8Var.w.isEnabled()) {
                    zn8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                a34 a34Var2 = s14Var.H;
                ArrayList arrayList2 = a34Var2.q1;
                o14 o14Var2 = s14Var.x;
                if (o14Var2 != null && (stickerSet2 = o14Var2.b) != null) {
                    o14Var2.f = true;
                    k14 k14Var = a34Var2.S;
                    int i2 = a34Var2.d1;
                    ArrayList arrayList3 = a34Var2.r1;
                    n14 n14Var = a34Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(s14Var.x.b.id));
                    }
                    s14Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < n14Var.getChildCount()) {
                            if ((n14Var.getChildAt(i3) instanceof q14) && (S = RecyclerView.S((view2 = n14Var.getChildAt(i3)))) >= 0 && (i = k14Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && s14Var.x != null && ((o14) arrayList3.get(i)).b.id == s14Var.x.b.id) {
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
                        k14Var.E(num.intValue(), view2);
                    }
                    if (s14Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = s14Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = qu6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = a34Var2.Z1;
                            if (eVar == null) {
                                eVar = new qu0(s14Var, (byte) 5);
                            }
                            xy3.F0(eVar, n0, true, null, new xw3(s14Var, (byte) 6));
                            return;
                        }
                        lq7.f(i2).b(s14Var, 65);
                        qu6 d0 = qu6.d0(i2);
                        s14Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                a34 a34Var3 = s14Var.H;
                o14 o14Var3 = s14Var.x;
                if (o14Var3 != null && (stickerSet3 = o14Var3.b) != null) {
                    o14Var3.f = false;
                    ArrayList arrayList4 = a34Var3.q1;
                    int i4 = a34Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    s14Var.a(true);
                    f14 f14Var = a34Var3.J;
                    if (f14Var != null) {
                        f14Var.p(a34Var3.getEmojipacks());
                    }
                    a34Var3.U(a34Var3.R.H0());
                    if (s14Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = s14Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = qu6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = a34Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new qu0(s14Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            hy3 hy3Var = new hy3(s14Var, n02, (byte) 3);
                            Pattern pattern = xy3.P1;
                            if (eVar3.getFragmentView() != null) {
                                qu6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, hy3Var, false);
                                return;
                            }
                            return;
                        }
                        lq7.f(i4).b(s14Var, 65);
                        qu6 d02 = qu6.d0(i4);
                        s14Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                b24 b24Var = s14Var.H.u1;
                if (b24Var != null) {
                    b24Var.p();
                    return;
                }
                return;
            case 5:
                b24 b24Var2 = s14Var.H.u1;
                if (b24Var2 != null) {
                    b24Var2.p();
                    return;
                }
                return;
            default:
                b24 b24Var3 = s14Var.H.u1;
                if (b24Var3 != null) {
                    b24Var3.p();
                    return;
                }
                return;
        }
    }
}
