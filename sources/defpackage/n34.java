package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n34 implements View.OnClickListener {
    public final byte a;
    public final o34 b;

    public n34(o34 o34Var, byte b) {
        this.a = b;
        this.b = o34Var;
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
        o34 o34Var = this.b;
        switch (b) {
            case 0:
                k34 k34Var = o34Var.x;
                if (k34Var != null && (stickerSet = k34Var.b) != null) {
                    w44 w44Var = o34Var.H;
                    if (!w44Var.w2) {
                        w44Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new q24(w44Var, w44Var.Z1, w44Var.getContext(), w44Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kr8 kr8Var = o34Var.r;
                TextView textView = o34Var.n;
                TextView textView2 = o34Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (kr8Var != null && kr8Var.getVisibility() == 0 && kr8Var.w.isEnabled()) {
                    kr8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                w44 w44Var2 = o34Var.H;
                ArrayList arrayList2 = w44Var2.q1;
                k34 k34Var2 = o34Var.x;
                if (k34Var2 != null && (stickerSet2 = k34Var2.b) != null) {
                    k34Var2.f = true;
                    g34 g34Var = w44Var2.S;
                    int i2 = w44Var2.d1;
                    ArrayList arrayList3 = w44Var2.r1;
                    j34 j34Var = w44Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(o34Var.x.b.id));
                    }
                    o34Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < j34Var.getChildCount()) {
                            if ((j34Var.getChildAt(i3) instanceof m34) && (S = RecyclerView.S((view2 = j34Var.getChildAt(i3)))) >= 0 && (i = g34Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && o34Var.x != null && ((k34) arrayList3.get(i)).b.id == o34Var.x.b.id) {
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
                        g34Var.E(num.intValue(), view2);
                    }
                    if (o34Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = o34Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = yw6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = w44Var2.Z1;
                            if (eVar == null) {
                                eVar = new uv0(o34Var, (byte) 5);
                            }
                            t04.z0(eVar, n0, true, null, new dy3(o34Var, (byte) 8));
                            return;
                        }
                        yt7.f(i2).b(o34Var, 67);
                        yw6 d0 = yw6.d0(i2);
                        o34Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w44 w44Var3 = o34Var.H;
                k34 k34Var3 = o34Var.x;
                if (k34Var3 != null && (stickerSet3 = k34Var3.b) != null) {
                    k34Var3.f = false;
                    ArrayList arrayList4 = w44Var3.q1;
                    int i4 = w44Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    o34Var.a(true);
                    b34 b34Var = w44Var3.J;
                    if (b34Var != null) {
                        b34Var.p(w44Var3.getEmojipacks());
                    }
                    w44Var3.V(w44Var3.R.H0());
                    if (o34Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = o34Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = yw6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = w44Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new uv0(o34Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            h24 h24Var = new h24(o34Var, n02, (byte) 2);
                            Pattern pattern = t04.L1;
                            if (eVar3.getFragmentView() != null) {
                                yw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, h24Var, false);
                                return;
                            }
                            return;
                        }
                        yt7.f(i4).b(o34Var, 67);
                        yw6 d02 = yw6.d0(i4);
                        o34Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                x34 x34Var = o34Var.H.u1;
                if (x34Var != null) {
                    x34Var.p();
                    return;
                }
                return;
            case 5:
                x34 x34Var2 = o34Var.H.u1;
                if (x34Var2 != null) {
                    x34Var2.p();
                    return;
                }
                return;
            default:
                x34 x34Var3 = o34Var.H.u1;
                if (x34Var3 != null) {
                    x34Var3.p();
                    return;
                }
                return;
        }
    }
}
