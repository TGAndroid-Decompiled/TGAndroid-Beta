package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d44 implements View.OnClickListener {
    public final byte a;
    public final e44 b;

    public d44(e44 e44Var, byte b) {
        this.a = b;
        this.b = e44Var;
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
        e44 e44Var = this.b;
        switch (b) {
            case 0:
                a44 a44Var = e44Var.x;
                if (a44Var != null && (stickerSet = a44Var.b) != null) {
                    m54 m54Var = e44Var.H;
                    if (!m54Var.w2) {
                        m54Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new g34(m54Var, m54Var.Z1, m54Var.getContext(), m54Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ft8 ft8Var = e44Var.r;
                TextView textView = e44Var.n;
                TextView textView2 = e44Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (ft8Var != null && ft8Var.getVisibility() == 0 && ft8Var.w.isEnabled()) {
                    ft8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                m54 m54Var2 = e44Var.H;
                ArrayList arrayList2 = m54Var2.q1;
                a44 a44Var2 = e44Var.x;
                if (a44Var2 != null && (stickerSet2 = a44Var2.b) != null) {
                    a44Var2.f = true;
                    w34 w34Var = m54Var2.S;
                    int i2 = m54Var2.d1;
                    ArrayList arrayList3 = m54Var2.r1;
                    z34 z34Var = m54Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(e44Var.x.b.id));
                    }
                    e44Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < z34Var.getChildCount()) {
                            if ((z34Var.getChildAt(i3) instanceof c44) && (T = RecyclerView.T((view2 = z34Var.getChildAt(i3)))) >= 0 && (i = w34Var.x.get(T)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && e44Var.x != null && ((a44) arrayList3.get(i)).b.id == e44Var.x.b.id) {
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
                        w34Var.E(num.intValue(), view2);
                    }
                    if (e44Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = e44Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = my6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = m54Var2.Z1;
                            if (eVar == null) {
                                eVar = new zv0(e44Var, (byte) 5);
                            }
                            j14.z0(eVar, n0, true, null, new ty3(e44Var, (byte) 8));
                            return;
                        }
                        ov7.f(i2).b(e44Var, 67);
                        my6 d0 = my6.d0(i2);
                        e44Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                m54 m54Var3 = e44Var.H;
                a44 a44Var3 = e44Var.x;
                if (a44Var3 != null && (stickerSet3 = a44Var3.b) != null) {
                    a44Var3.f = false;
                    ArrayList arrayList4 = m54Var3.q1;
                    int i4 = m54Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    e44Var.a(true);
                    r34 r34Var = m54Var3.J;
                    if (r34Var != null) {
                        r34Var.p(m54Var3.getEmojipacks());
                    }
                    m54Var3.V(m54Var3.R.H0());
                    if (e44Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = e44Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = my6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = m54Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new zv0(e44Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            x24 x24Var = new x24(e44Var, n02, (byte) 1);
                            Pattern pattern = j14.L1;
                            if (eVar3.getFragmentView() != null) {
                                my6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, x24Var, false);
                                return;
                            }
                            return;
                        }
                        ov7.f(i4).b(e44Var, 67);
                        my6 d02 = my6.d0(i4);
                        e44Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                n44 n44Var = e44Var.H.u1;
                if (n44Var != null) {
                    n44Var.p();
                    return;
                }
                return;
            case 5:
                n44 n44Var2 = e44Var.H.u1;
                if (n44Var2 != null) {
                    n44Var2.p();
                    return;
                }
                return;
            default:
                n44 n44Var3 = e44Var.H.u1;
                if (n44Var3 != null) {
                    n44Var3.p();
                    return;
                }
                return;
        }
    }
}
