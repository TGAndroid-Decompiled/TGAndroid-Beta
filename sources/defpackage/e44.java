package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e44 implements View.OnClickListener {
    public final byte a;
    public final f44 b;

    public e44(f44 f44Var, byte b) {
        this.a = b;
        this.b = f44Var;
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
        f44 f44Var = this.b;
        switch (b) {
            case 0:
                b44 b44Var = f44Var.x;
                if (b44Var != null && (stickerSet = b44Var.b) != null) {
                    n54 n54Var = f44Var.H;
                    if (!n54Var.v2) {
                        n54Var.v2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new i34(n54Var, n54Var.Z1, n54Var.getContext(), n54Var.a2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cv8 cv8Var = f44Var.r;
                TextView textView = f44Var.n;
                TextView textView2 = f44Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (cv8Var != null && cv8Var.getVisibility() == 0 && cv8Var.y.isEnabled()) {
                    cv8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                n54 n54Var2 = f44Var.H;
                ArrayList arrayList2 = n54Var2.q1;
                b44 b44Var2 = f44Var.x;
                if (b44Var2 != null && (stickerSet2 = b44Var2.b) != null) {
                    b44Var2.f = true;
                    y34 y34Var = n54Var2.S;
                    int i2 = n54Var2.d1;
                    ArrayList arrayList3 = n54Var2.r1;
                    a44 a44Var = n54Var2.Q;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(f44Var.x.b.id));
                    }
                    f44Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < a44Var.getChildCount()) {
                            if ((a44Var.getChildAt(i3) instanceof d44) && (U = RecyclerView.U((view2 = a44Var.getChildAt(i3)))) >= 0 && (i = y34Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && f44Var.x != null && ((b44) arrayList3.get(i)).b.id == f44Var.x.b.id) {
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
                        y34Var.E(num.intValue(), view2);
                    }
                    if (f44Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = f44Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = uz6.e0(i2).o0(tL_inputStickerSetID2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = n54Var2.Z1;
                            if (eVar == null) {
                                eVar = new vv0(f44Var, (byte) 5);
                            }
                            l14.A0(eVar, o0, true, null, new nz3(f44Var, (byte) 6));
                            return;
                        }
                        xw7.f(i2).b(f44Var, 67);
                        uz6 e0 = uz6.e0(i2);
                        f44Var.s = tL_inputStickerSetID2;
                        e0.o0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                n54 n54Var3 = f44Var.H;
                b44 b44Var3 = f44Var.x;
                if (b44Var3 != null && (stickerSet3 = b44Var3.b) != null) {
                    b44Var3.f = false;
                    ArrayList arrayList4 = n54Var3.q1;
                    int i4 = n54Var3.d1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    f44Var.a(true);
                    t34 t34Var = n54Var3.J;
                    if (t34Var != null) {
                        t34Var.p(n54Var3.getEmojipacks());
                    }
                    n54Var3.U(n54Var3.R.H0());
                    if (f44Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = f44Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = uz6.e0(i4).o0(tL_inputStickerSetID3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = n54Var3.Z1;
                            if (eVar2 == null) {
                                eVar2 = new vv0(f44Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            z24 z24Var = new z24(f44Var, o02, (byte) 1);
                            Pattern pattern = l14.L1;
                            if (eVar3.getFragmentView() != null) {
                                uz6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, z24Var, false);
                                return;
                            }
                            return;
                        }
                        xw7.f(i4).b(f44Var, 67);
                        uz6 e02 = uz6.e0(i4);
                        f44Var.w = tL_inputStickerSetID3;
                        e02.o0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                o44 o44Var = f44Var.H.u1;
                if (o44Var != null) {
                    o44Var.p();
                    return;
                }
                return;
            case 5:
                o44 o44Var2 = f44Var.H.u1;
                if (o44Var2 != null) {
                    o44Var2.p();
                    return;
                }
                return;
            default:
                o44 o44Var3 = f44Var.H.u1;
                if (o44Var3 != null) {
                    o44Var3.p();
                    return;
                }
                return;
        }
    }
}
