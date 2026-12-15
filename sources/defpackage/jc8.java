package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jc8 extends cg9 {
    public final Context c;
    public final boolean d;
    public final qc8 e;

    public jc8(qc8 qc8Var, Context context, int i) {
        this.e = qc8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 3 && i != 6 && i != 8 && i != 12) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.l0;
    }

    @Override
    public final int d(int i) {
        qc8 qc8Var = this.e;
        if (i != qc8Var.S && i != qc8Var.h0 && i != qc8Var.U && i != qc8Var.a0) {
            if (i == qc8Var.R) {
                return 1;
            }
            if (i == qc8Var.T) {
                return 3;
            }
            if (i == qc8Var.V) {
                return 5;
            }
            if (i == qc8Var.W) {
                return 6;
            }
            if (i == qc8Var.i0) {
                return 10;
            }
            if (i == qc8Var.j0) {
                return 11;
            }
            if (i == qc8Var.b0) {
                return 7;
            }
            if (i >= qc8Var.c0 && i < qc8Var.d0) {
                if (qc8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= qc8Var.e0 && i < qc8Var.f0) {
                return 9;
            } else {
                if (i == qc8Var.l0 - 1 || i == qc8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = eh9Var.a;
        qc8 qc8Var = this.e;
        HashMap hashMap = qc8Var.N;
        ArrayList arrayList = qc8Var.m0;
        xc8 xc8Var = qc8Var.q0;
        ArrayList arrayList2 = qc8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                ezb.h(cyb.X5, xc8Var.getResourceProvider(), view);
                ((tc8) view).updateColors();
                return;
            case 2:
                mvb mvbVar = (mvb) view;
                mvbVar.setFixedSize(0);
                if (i == qc8Var.S) {
                    if (z3) {
                        if (xc8Var.a) {
                            i3 = 2131752402;
                        } else {
                            i3 = 2131743310;
                        }
                        M0 = hi6.M0(i3, null);
                    } else {
                        if (xc8Var.a) {
                            i2 = 2131752286;
                        } else {
                            i2 = 2131743292;
                        }
                        M0 = hi6.M0(i2, null);
                    }
                    mvbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new hc8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == qc8Var.a0) {
                    mvbVar.setText("");
                    mvbVar.setFixedSize(12);
                    return;
                } else if (i == qc8Var.h0) {
                    mvbVar.setText(hi6.M0(2131743298, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((pc8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                wub wubVar = (wub) view;
                wubVar.updateColors();
                ezb.h(cyb.X5, xc8Var.getResourceProvider(), wubVar);
                wubVar.updateColors();
                if (i == qc8Var.W) {
                    if (xc8Var.a) {
                        i4 = 2131752288;
                    } else {
                        i4 = 2131743295;
                    }
                    wubVar.k(hi6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                vl5 vl5Var = (vl5) view;
                if (i == qc8Var.b0) {
                    vl5Var.c(hi6.M0(2131743299, null), false);
                }
                ezb.h(cyb.X5, xc8Var.getResourceProvider(), vl5Var);
                return;
            case 8:
                dc8 dc8Var = (dc8) view;
                int i7 = i - qc8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    dc8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = qc8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = qc8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dc8Var.b(z, false);
                    dc8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                qc8Var.G = view;
                wc8 wc8Var = qc8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) xc8Var).currentAccount;
                ArrayList arrayList3 = d7b.v(i5, false).I;
                arrayList2.add(hi6.M0(2131749883, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (qc8Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(bm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        bn bnVar = new bn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        bnVar.size = bm.M(14.0f);
                        spannableStringBuilder.setSpan(bnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                ic8 ic8Var = new ic8(this, (byte) 0);
                ArrayList arrayList4 = wc8Var.f;
                if (wc8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wc8Var.L = 0;
                wc8Var.h = ic8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                wc8Var.c.f();
                wc8Var.a(i9, z2);
                qc8Var.l(wc8Var);
                view.post(new fc8(qc8Var, (byte) 2));
                return;
            case 11:
                ((oc8) view).updateColors();
                return;
            case 12:
                j35 j35Var = (j35) view;
                int i10 = i - qc8Var.c0;
                if (qc8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    j35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = qc8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = qc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    j35Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        int i2;
        yxb yxbVar;
        pc8 pc8Var;
        yxb yxbVar2;
        yxb yxbVar3;
        yxb yxbVar4;
        int i3;
        yxb yxbVar5;
        qc8 qc8Var = this.e;
        xc8 xc8Var = qc8Var.q0;
        switch (i) {
            case 1:
                Context context = qc8Var.getContext();
                i2 = ((e) xc8Var).currentAccount;
                yxbVar = ((e) xc8Var).resourceProvider;
                tc8 tc8Var = new tc8(this.d ? 1 : 0, i2, yxbVar, context);
                qc8Var.f = tc8Var;
                ezb.h(cyb.X5, xc8Var.getResourceProvider(), tc8Var);
                tc8Var.a(qc8Var.h, false);
                tc8Var.setOnColorClick(new ic8(this, (byte) 1));
                pc8Var = tc8Var;
                break;
            case 2:
            default:
                pc8Var = new mvb(qc8Var.getContext(), xc8Var.getResourceProvider());
                break;
            case 3:
                pc8 pc8Var2 = new pc8(qc8Var, qc8Var.getContext());
                qc8Var.E = pc8Var2;
                pc8Var2.b(false);
                pc8Var = pc8Var2;
                break;
            case 4:
                View n82Var = new n82(qc8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                pc8Var = n82Var;
                break;
            case 5:
                View view = new View(qc8Var.getContext());
                view.setTag(-33024);
                pc8Var = view;
                break;
            case 6:
                View wubVar = new wub(qc8Var.getContext(), xc8Var.getResourceProvider());
                ezb.h(cyb.X5, xc8Var.getResourceProvider(), wubVar);
                pc8Var = wubVar;
                break;
            case 7:
                Context context2 = qc8Var.getContext();
                yxbVar2 = ((e) xc8Var).resourceProvider;
                View vl5Var = new vl5(context2, yxbVar2);
                ezb.h(cyb.X5, xc8Var.getResourceProvider(), vl5Var);
                pc8Var = vl5Var;
                break;
            case 8:
                Context context3 = qc8Var.getContext();
                yxbVar3 = ((e) xc8Var).resourceProvider;
                View dc8Var = new dc8(yxbVar3, context3, false);
                dc8Var.setTag(-33024);
                pc8Var = dc8Var;
                break;
            case 9:
                Context context4 = this.c;
                yxbVar4 = ((e) xc8Var).resourceProvider;
                qo4 qo4Var = new qo4(context4, yxbVar4);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(35);
                qo4Var.setTag(-33024);
                pc8Var = qo4Var;
                break;
            case 10:
                View n82Var2 = new n82(qc8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                pc8Var = n82Var2;
                break;
            case 11:
                pc8Var = new oc8(qc8Var, qc8Var.getContext());
                break;
            case 12:
                Context context5 = qc8Var.getContext();
                i3 = ((e) xc8Var).currentAccount;
                yxbVar5 = ((e) xc8Var).resourceProvider;
                View j35Var = new j35(i3, yxbVar5, context5);
                j35Var.setTag(-33024);
                pc8Var = j35Var;
                break;
        }
        return new eh9(pc8Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        qc8 qc8Var = this.e;
        ArrayList arrayList = qc8Var.m0;
        int i = eh9Var.f;
        View view = eh9Var.a;
        if (i == 10) {
            qc8Var.G = view;
            view.post(new fc8(qc8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            dc8 dc8Var = (dc8) view;
            int b = eh9Var.b() - qc8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                dc8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = qc8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = qc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                dc8Var.b(z, false);
            }
        } else if (i == 12) {
            j35 j35Var = (j35) view;
            int b2 = eh9Var.b() - qc8Var.c0;
            if (qc8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                j35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = qc8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = qc8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                j35Var.f(z, false);
            }
        }
    }
}
