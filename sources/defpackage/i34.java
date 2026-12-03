package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i34 implements View.OnClickListener {
    public final byte a;
    public final j34 b;

    public i34(j34 j34Var, byte b) {
        this.a = b;
        this.b = j34Var;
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
        j34 j34Var = this.b;
        switch (b) {
            case 0:
                f34 f34Var = j34Var.x;
                if (f34Var != null && (stickerSet = f34Var.b) != null) {
                    r44 r44Var = j34Var.H;
                    if (!r44Var.w2) {
                        r44Var.w2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new l24(r44Var, r44Var.Z1, r44Var.getContext(), r44Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                tp8 tp8Var = j34Var.r;
                TextView textView = j34Var.n;
                TextView textView2 = j34Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (tp8Var != null && tp8Var.getVisibility() == 0 && tp8Var.w.isEnabled()) {
                    tp8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                r44 r44Var2 = j34Var.H;
                ArrayList arrayList2 = r44Var2.q1;
                f34 f34Var2 = j34Var.x;
                if (f34Var2 != null && (stickerSet2 = f34Var2.b) != null) {
                    f34Var2.f = true;
                    b34 b34Var = r44Var2.S;
                    int i2 = r44Var2.d1;
                    ArrayList arrayList3 = r44Var2.r1;
                    e34 e34Var = r44Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(j34Var.x.b.id));
                    }
                    j34Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < e34Var.getChildCount()) {
                            if ((e34Var.getChildAt(i3) instanceof h34) && (S = RecyclerView.S((view2 = e34Var.getChildAt(i3)))) >= 0 && (i = b34Var.x.get(S)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && j34Var.x != null && ((f34) arrayList3.get(i)).b.id == j34Var.x.b.id) {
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
                        b34Var.E(num.intValue(), view2);
                    }
                    if (j34Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = j34Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = gw6.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = r44Var2.Z1;
                            if (eVar == null) {
                                eVar = new ov0(j34Var, (byte) 5);
                            }
                            o04.z0(eVar, n0, true, null, new xx3(j34Var, (byte) 8));
                            return;
                        }
                        ds7.f(i2).b(j34Var, 65);
                        gw6 d0 = gw6.d0(i2);
                        j34Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                r44 r44Var3 = j34Var.H;
                f34 f34Var3 = j34Var.x;
                if (f34Var3 != null && (stickerSet3 = f34Var3.b) != null) {
                    f34Var3.f = false;
                    ArrayList arrayList4 = r44Var3.q1;
                    int i4 = r44Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    j34Var.a(true);
                    w24 w24Var = r44Var3.J;
                    if (w24Var != null) {
                        w24Var.p(r44Var3.getEmojipacks());
                    }
                    r44Var3.V(r44Var3.R.H0());
                    if (j34Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = j34Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = gw6.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = r44Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new ov0(j34Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            c24 c24Var = new c24(j34Var, n02, (byte) 2);
                            Pattern pattern = o04.L1;
                            if (eVar3.getFragmentView() != null) {
                                gw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, c24Var, false);
                                return;
                            }
                            return;
                        }
                        ds7.f(i4).b(j34Var, 65);
                        gw6 d02 = gw6.d0(i4);
                        j34Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                s34 s34Var = j34Var.H.u1;
                if (s34Var != null) {
                    s34Var.p();
                    return;
                }
                return;
            case 5:
                s34 s34Var2 = j34Var.H.u1;
                if (s34Var2 != null) {
                    s34Var2.p();
                    return;
                }
                return;
            default:
                s34 s34Var3 = j34Var.H.u1;
                if (s34Var3 != null) {
                    s34Var3.p();
                    return;
                }
                return;
        }
    }
}
