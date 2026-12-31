package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class r24 implements View.OnClickListener {
    public final byte a;
    public final s24 b;

    public r24(s24 s24Var, byte b) {
        this.a = b;
        this.b = s24Var;
    }

    @Override
    public final void onClick(View view) {
        rzc rzcVar;
        rzc rzcVar2;
        Integer num;
        View view2;
        int U;
        int i;
        rzc rzcVar3;
        byte b = this.a;
        s24 s24Var = this.b;
        switch (b) {
            case 0:
                o24 o24Var = s24Var.x;
                if (o24Var != null && (rzcVar = o24Var.b) != null) {
                    w34 w34Var = s24Var.K;
                    if (!w34Var.y2) {
                        w34Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        ?? tLObject = new TLObject();
                        tLObject.id = rzcVar.id;
                        tLObject.access_hash = rzcVar.access_hash;
                        arrayList.add(tLObject);
                        new a24(w34Var, w34Var.c2, w34Var.getContext(), w34Var.d2, arrayList, rzcVar).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xp8 xp8Var = s24Var.r;
                TextView textView = s24Var.n;
                TextView textView2 = s24Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (xp8Var != null && xp8Var.getVisibility() == 0 && xp8Var.y.isEnabled()) {
                    xp8Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                w34 w34Var2 = s24Var.K;
                ArrayList arrayList2 = w34Var2.t1;
                o24 o24Var2 = s24Var.x;
                if (o24Var2 != null && (rzcVar2 = o24Var2.b) != null) {
                    o24Var2.f = true;
                    l24 l24Var = w34Var2.V;
                    int i2 = w34Var2.g1;
                    ArrayList arrayList3 = w34Var2.u1;
                    n24 n24Var = w34Var2.T;
                    if (!arrayList2.contains(Long.valueOf(rzcVar2.id))) {
                        arrayList2.add(Long.valueOf(s24Var.x.b.id));
                    }
                    s24Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < n24Var.getChildCount()) {
                            if ((n24Var.getChildAt(i3) instanceof q24) && (U = RecyclerView.U((view2 = n24Var.getChildAt(i3)))) >= 0 && (i = l24Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && s24Var.x != null && ((o24) arrayList3.get(i)).b.id == s24Var.x.b.id) {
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
                        l24Var.E(num.intValue(), view2);
                    }
                    if (s24Var.s == null) {
                        ?? tLObject2 = new TLObject();
                        rzc rzcVar4 = s24Var.x.b;
                        tLObject2.id = rzcVar4.id;
                        tLObject2.access_hash = rzcVar4.access_hash;
                        dpd o0 = cw6.e0(i2).o0(tLObject2, true);
                        if (o0 != null && o0.set != null) {
                            e eVar = w34Var2.c2;
                            if (eVar == null) {
                                eVar = new wv0(s24Var, (byte) 5);
                            }
                            l04.z0(eVar, o0, true, null, new xx3(s24Var, (byte) 9));
                            return;
                        }
                        ws7.f(i2).b(s24Var, 67);
                        cw6 e0 = cw6.e0(i2);
                        s24Var.s = tLObject2;
                        e0.o0(tLObject2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w34 w34Var3 = s24Var.K;
                o24 o24Var3 = s24Var.x;
                if (o24Var3 != null && (rzcVar3 = o24Var3.b) != null) {
                    o24Var3.f = false;
                    ArrayList arrayList4 = w34Var3.t1;
                    int i4 = w34Var3.g1;
                    arrayList4.remove(Long.valueOf(rzcVar3.id));
                    s24Var.a(true);
                    ry3 ry3Var = w34Var3.M;
                    if (ry3Var != null) {
                        ry3Var.p(w34Var3.getEmojipacks());
                    }
                    w34Var3.U(w34Var3.U.H0());
                    if (s24Var.w == null) {
                        ?? tLObject3 = new TLObject();
                        rzc rzcVar5 = s24Var.x.b;
                        tLObject3.id = rzcVar5.id;
                        tLObject3.access_hash = rzcVar5.access_hash;
                        dpd o02 = cw6.e0(i4).o0(tLObject3, true);
                        if (o02 != null && o02.set != null) {
                            e eVar2 = w34Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new wv0(s24Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            ly3 ly3Var = new ly3(s24Var, o02, (byte) 4);
                            Pattern pattern = l04.O1;
                            if (eVar3.getFragmentView() != null) {
                                cw6.e0(eVar3.getCurrentAccount()).k2(eVar3.getFragmentView().getContext(), o02, null, 0, eVar3, null, true, true, ly3Var, false);
                                return;
                            }
                            return;
                        }
                        ws7.f(i4).b(s24Var, 67);
                        cw6 e02 = cw6.e0(i4);
                        s24Var.w = tLObject3;
                        e02.o0(tLObject3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                a34 a34Var = s24Var.K.x1;
                if (a34Var != null) {
                    a34Var.o();
                    return;
                }
                return;
            case 5:
                a34 a34Var2 = s24Var.K.x1;
                if (a34Var2 != null) {
                    a34Var2.o();
                    return;
                }
                return;
            default:
                a34 a34Var3 = s24Var.K.x1;
                if (a34Var3 != null) {
                    a34Var3.o();
                    return;
                }
                return;
        }
    }
}
