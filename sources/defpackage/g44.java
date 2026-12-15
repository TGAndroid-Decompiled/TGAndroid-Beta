package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g44 implements View.OnClickListener {
    public final byte a;
    public final h44 b;

    public g44(h44 h44Var, byte b) {
        this.a = b;
        this.b = h44Var;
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
        h44 h44Var = this.b;
        switch (b) {
            case 0:
                d44 d44Var = h44Var.x;
                if (d44Var != null && (stickerSet = d44Var.b) != null) {
                    p54 p54Var = h44Var.H;
                    if (!p54Var.w2) {
                        p54Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new j34(p54Var, p54Var.Z1, p54Var.getContext(), p54Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                lt8 lt8Var = h44Var.r;
                TextView textView = h44Var.n;
                TextView textView2 = h44Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (lt8Var != null && lt8Var.getVisibility() == 0 && lt8Var.w.isEnabled()) {
                    lt8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                p54 p54Var2 = h44Var.H;
                ArrayList arrayList2 = p54Var2.q1;
                d44 d44Var2 = h44Var.x;
                if (d44Var2 != null && (stickerSet2 = d44Var2.b) != null) {
                    d44Var2.f = true;
                    z34 z34Var = p54Var2.S;
                    int i2 = p54Var2.d1;
                    ArrayList arrayList3 = p54Var2.r1;
                    c44 c44Var = p54Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(h44Var.x.b.id));
                    }
                    h44Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < c44Var.getChildCount()) {
                            if ((c44Var.getChildAt(i3) instanceof f44) && (T = RecyclerView.T((view2 = c44Var.getChildAt(i3)))) >= 0 && (i = z34Var.x.get(T)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && h44Var.x != null && ((d44) arrayList3.get(i)).b.id == h44Var.x.b.id) {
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
                        z34Var.E(num.intValue(), view2);
                    }
                    if (h44Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = h44Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = sy6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = p54Var2.Z1;
                            if (eVar == null) {
                                eVar = new zv0(h44Var, (byte) 5);
                            }
                            m14.z0(eVar, n0, true, null, new wy3(h44Var, (byte) 8));
                            return;
                        }
                        uv7.f(i2).b(h44Var, 67);
                        sy6 d0 = sy6.d0(i2);
                        h44Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                p54 p54Var3 = h44Var.H;
                d44 d44Var3 = h44Var.x;
                if (d44Var3 != null && (stickerSet3 = d44Var3.b) != null) {
                    d44Var3.f = false;
                    ArrayList arrayList4 = p54Var3.q1;
                    int i4 = p54Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    h44Var.a(true);
                    u34 u34Var = p54Var3.J;
                    if (u34Var != null) {
                        u34Var.p(p54Var3.getEmojipacks());
                    }
                    p54Var3.V(p54Var3.R.H0());
                    if (h44Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = h44Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = sy6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = p54Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new zv0(h44Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            a34 a34Var = new a34(h44Var, n02, (byte) 1);
                            Pattern pattern = m14.L1;
                            if (eVar3.getFragmentView() != null) {
                                sy6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, a34Var, false);
                                return;
                            }
                            return;
                        }
                        uv7.f(i4).b(h44Var, 67);
                        sy6 d02 = sy6.d0(i4);
                        h44Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                q44 q44Var = h44Var.H.u1;
                if (q44Var != null) {
                    q44Var.p();
                    return;
                }
                return;
            case 5:
                q44 q44Var2 = h44Var.H.u1;
                if (q44Var2 != null) {
                    q44Var2.p();
                    return;
                }
                return;
            default:
                q44 q44Var3 = h44Var.H.u1;
                if (q44Var3 != null) {
                    q44Var3.p();
                    return;
                }
                return;
        }
    }
}
