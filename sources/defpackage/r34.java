package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r34 implements View.OnClickListener {
    public final byte a;
    public final s34 b;

    public r34(s34 s34Var, byte b) {
        this.a = b;
        this.b = s34Var;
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
        s34 s34Var = this.b;
        switch (b) {
            case 0:
                o34 o34Var = s34Var.x;
                if (o34Var != null && (stickerSet = o34Var.b) != null) {
                    a54 a54Var = s34Var.H;
                    if (!a54Var.w2) {
                        a54Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new u24(a54Var, a54Var.Z1, a54Var.getContext(), a54Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ps8 ps8Var = s34Var.r;
                TextView textView = s34Var.n;
                TextView textView2 = s34Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (ps8Var != null && ps8Var.getVisibility() == 0 && ps8Var.w.isEnabled()) {
                    ps8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                a54 a54Var2 = s34Var.H;
                ArrayList arrayList2 = a54Var2.q1;
                o34 o34Var2 = s34Var.x;
                if (o34Var2 != null && (stickerSet2 = o34Var2.b) != null) {
                    o34Var2.f = true;
                    k34 k34Var = a54Var2.S;
                    int i2 = a54Var2.d1;
                    ArrayList arrayList3 = a54Var2.r1;
                    n34 n34Var = a54Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(s34Var.x.b.id));
                    }
                    s34Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < n34Var.getChildCount()) {
                            if ((n34Var.getChildAt(i3) instanceof q34) && (S = RecyclerView.S((view2 = n34Var.getChildAt(i3)))) >= 0 && (i = k34Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && s34Var.x != null && ((o34) arrayList3.get(i)).b.id == s34Var.x.b.id) {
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
                        k34Var.E(num.intValue(), view2);
                    }
                    if (s34Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = s34Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = dy6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = a54Var2.Z1;
                            if (eVar == null) {
                                eVar = new zv0(s34Var, (byte) 5);
                            }
                            y04.z0(eVar, n0, true, null, new ux3(s34Var, (byte) 10));
                            return;
                        }
                        dv7.f(i2).b(s34Var, 67);
                        dy6 d0 = dy6.d0(i2);
                        s34Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                a54 a54Var3 = s34Var.H;
                o34 o34Var3 = s34Var.x;
                if (o34Var3 != null && (stickerSet3 = o34Var3.b) != null) {
                    o34Var3.f = false;
                    ArrayList arrayList4 = a54Var3.q1;
                    int i4 = a54Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    s34Var.a(true);
                    f34 f34Var = a54Var3.J;
                    if (f34Var != null) {
                        f34Var.p(a54Var3.getEmojipacks());
                    }
                    a54Var3.V(a54Var3.R.H0());
                    if (s34Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = s34Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = dy6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = a54Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new zv0(s34Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            i04 i04Var = new i04(s34Var, n02, (byte) 3);
                            Pattern pattern = y04.L1;
                            if (eVar3.getFragmentView() != null) {
                                dy6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, i04Var, false);
                                return;
                            }
                            return;
                        }
                        dv7.f(i4).b(s34Var, 67);
                        dy6 d02 = dy6.d0(i4);
                        s34Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                b44 b44Var = s34Var.H.u1;
                if (b44Var != null) {
                    b44Var.p();
                    return;
                }
                return;
            case 5:
                b44 b44Var2 = s34Var.H.u1;
                if (b44Var2 != null) {
                    b44Var2.p();
                    return;
                }
                return;
            default:
                b44 b44Var3 = s34Var.H.u1;
                if (b44Var3 != null) {
                    b44Var3.p();
                    return;
                }
                return;
        }
    }
}
