package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l44 implements View.OnClickListener {
    public final byte a;
    public final m44 b;

    public l44(m44 m44Var, byte b) {
        this.a = b;
        this.b = m44Var;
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
        m44 m44Var = this.b;
        switch (b) {
            case 0:
                i44 i44Var = m44Var.x;
                if (i44Var != null && (stickerSet = i44Var.b) != null) {
                    t54 t54Var = m44Var.K;
                    if (!t54Var.y2) {
                        t54Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        ?? tLObject = new TLObject();
                        tLObject.id = stickerSet.id;
                        tLObject.access_hash = stickerSet.access_hash;
                        arrayList.add(tLObject);
                        new t34(t54Var, t54Var.c2, t54Var.getContext(), t54Var.d2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ct8 ct8Var = m44Var.r;
                TextView textView = m44Var.n;
                TextView textView2 = m44Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (ct8Var != null && ct8Var.getVisibility() == 0 && ct8Var.y.isEnabled()) {
                    ct8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                t54 t54Var2 = m44Var.K;
                ArrayList arrayList2 = t54Var2.t1;
                i44 i44Var2 = m44Var.x;
                if (i44Var2 != null && (stickerSet2 = i44Var2.b) != null) {
                    i44Var2.f = true;
                    f44 f44Var = t54Var2.V;
                    int i2 = t54Var2.g1;
                    ArrayList arrayList3 = t54Var2.u1;
                    h44 h44Var = t54Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(m44Var.x.b.id));
                    }
                    m44Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < h44Var.getChildCount()) {
                            if ((h44Var.getChildAt(i3) instanceof k44) && (U = RecyclerView.U((view2 = h44Var.getChildAt(i3)))) >= 0 && (i = f44Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && m44Var.x != null && ((i44) arrayList3.get(i)).b.id == m44Var.x.b.id) {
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
                        f44Var.E(num.intValue(), view2);
                    }
                    if (m44Var.s == null) {
                        ?? tLObject2 = new TLObject();
                        TLRPC.StickerSet stickerSet4 = m44Var.x.b;
                        tLObject2.id = stickerSet4.id;
                        tLObject2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet o0 = sy6.e0(i2).o0(tLObject2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = t54Var2.c2;
                            if (eVar == null) {
                                eVar = new hw0(m44Var, (byte) 5);
                            }
                            e24.A0(eVar, o0, true, null, new wy3(m44Var, (byte) 12));
                            return;
                        }
                        yv7.f(i2).b(m44Var, 67);
                        sy6 e0 = sy6.e0(i2);
                        m44Var.s = tLObject2;
                        e0.o0(tLObject2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                t54 t54Var3 = m44Var.K;
                i44 i44Var3 = m44Var.x;
                if (i44Var3 != null && (stickerSet3 = i44Var3.b) != null) {
                    i44Var3.f = false;
                    ArrayList arrayList4 = t54Var3.t1;
                    int i4 = t54Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    m44Var.a(true);
                    a44 a44Var = t54Var3.M;
                    if (a44Var != null) {
                        a44Var.p(t54Var3.getEmojipacks());
                    }
                    t54Var3.U(t54Var3.U.H0());
                    if (m44Var.w == null) {
                        ?? tLObject3 = new TLObject();
                        TLRPC.StickerSet stickerSet5 = m44Var.x.b;
                        tLObject3.id = stickerSet5.id;
                        tLObject3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet o02 = sy6.e0(i4).o0(tLObject3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = t54Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new hw0(m44Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            b04 b04Var = new b04(m44Var, o02, (byte) 4);
                            Pattern pattern = e24.O1;
                            if (eVar3.getFragmentView() != null) {
                                sy6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, b04Var, false);
                                return;
                            }
                            return;
                        }
                        yv7.f(i4).b(m44Var, 67);
                        sy6 e02 = sy6.e0(i4);
                        m44Var.w = tLObject3;
                        e02.o0(tLObject3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                v44 v44Var = m44Var.K.x1;
                if (v44Var != null) {
                    v44Var.p();
                    return;
                }
                return;
            case 5:
                v44 v44Var2 = m44Var.K.x1;
                if (v44Var2 != null) {
                    v44Var2.p();
                    return;
                }
                return;
            default:
                v44 v44Var3 = m44Var.K.x1;
                if (v44Var3 != null) {
                    v44Var3.p();
                    return;
                }
                return;
        }
    }
}
