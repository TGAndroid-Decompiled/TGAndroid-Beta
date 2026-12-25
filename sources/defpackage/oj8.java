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
public final class oj8 extends tn9 {
    public final Context c;
    public final boolean d;
    public final vj8 e;

    public oj8(vj8 vj8Var, Context context, int i) {
        this.e = vj8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 6 && i != 8 && i != 12) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.o0;
    }

    @Override
    public final int d(int i) {
        vj8 vj8Var = this.e;
        if (i != vj8Var.V && i != vj8Var.k0 && i != vj8Var.a0 && i != vj8Var.d0) {
            if (i == vj8Var.U) {
                return 1;
            }
            if (i == vj8Var.W) {
                return 3;
            }
            if (i == vj8Var.b0) {
                return 5;
            }
            if (i == vj8Var.c0) {
                return 6;
            }
            if (i == vj8Var.l0) {
                return 10;
            }
            if (i == vj8Var.m0) {
                return 11;
            }
            if (i == vj8Var.e0) {
                return 7;
            }
            if (i >= vj8Var.f0 && i < vj8Var.g0) {
                if (vj8Var.O == null) {
                    return 8;
                }
                return 12;
            } else if (i >= vj8Var.h0 && i < vj8Var.i0) {
                return 9;
            } else {
                if (i == vj8Var.o0 - 1 || i == vj8Var.n0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = vo9Var.a;
        vj8 vj8Var = this.e;
        HashMap hashMap = vj8Var.Q;
        ArrayList arrayList = vj8Var.p0;
        ck8 ck8Var = vj8Var.t0;
        ArrayList arrayList2 = vj8Var.P;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                f8c.h(d7c.X5, ck8Var.getResourceProvider(), view);
                ((yj8) view).updateColors();
                return;
            case 2:
                m4c m4cVar = (m4c) view;
                m4cVar.setFixedSize(0);
                if (i == vj8Var.V) {
                    if (z3) {
                        if (ck8Var.a) {
                            i3 = 2131752367;
                        } else {
                            i3 = 2131743201;
                        }
                        M0 = uo6.M0(i3, null);
                    } else {
                        if (ck8Var.a) {
                            i2 = 2131752251;
                        } else {
                            i2 = 2131743183;
                        }
                        M0 = uo6.M0(i2, null);
                    }
                    m4cVar.setText(cn.H2(cn.R2(M0, -1, 0, new mj8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == vj8Var.d0) {
                    m4cVar.setText("");
                    m4cVar.setFixedSize(12);
                    return;
                } else if (i == vj8Var.k0) {
                    m4cVar.setText(uo6.M0(2131743189, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((uj8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                w3c w3cVar = (w3c) view;
                w3cVar.updateColors();
                f8c.h(d7c.X5, ck8Var.getResourceProvider(), w3cVar);
                w3cVar.updateColors();
                if (i == vj8Var.c0) {
                    if (ck8Var.a) {
                        i4 = 2131752253;
                    } else {
                        i4 = 2131743186;
                    }
                    w3cVar.k(uo6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                tr5 tr5Var = (tr5) view;
                if (i == vj8Var.e0) {
                    tr5Var.c(uo6.M0(2131743190, null), false);
                }
                f8c.h(d7c.X5, ck8Var.getResourceProvider(), tr5Var);
                return;
            case 8:
                ij8 ij8Var = (ij8) view;
                int i7 = i - vj8Var.f0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    ij8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = vj8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = vj8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ij8Var.b(z, false);
                    ij8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                vj8Var.J = view;
                bk8 bk8Var = vj8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) ck8Var).currentAccount;
                ArrayList arrayList3 = zfb.v(i5, false).I;
                arrayList2.add(uo6.M0(2131749812, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (vj8Var.O == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(cn.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        co coVar = new co(starGift.getDocument(), textPaint.getFontMetricsInt());
                        coVar.size = cn.M(14.0f);
                        spannableStringBuilder.setSpan(coVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                nj8 nj8Var = new nj8(this, (byte) 0);
                ArrayList arrayList4 = bk8Var.f;
                if (bk8Var.O == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bk8Var.O = 0;
                bk8Var.h = nj8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                bk8Var.c.f();
                bk8Var.a(i9, z2);
                vj8Var.l(bk8Var);
                view.post(new kj8(vj8Var, (byte) 2));
                return;
            case 11:
                ((tj8) view).updateColors();
                return;
            case 12:
                u85 u85Var = (u85) view;
                int i10 = i - vj8Var.f0;
                if (vj8Var.N != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    u85Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = vj8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = vj8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    u85Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        z6c z6cVar;
        uj8 uj8Var;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        int i3;
        z6c z6cVar5;
        vj8 vj8Var = this.e;
        ck8 ck8Var = vj8Var.t0;
        switch (i) {
            case 1:
                Context context = vj8Var.getContext();
                i2 = ((e) ck8Var).currentAccount;
                z6cVar = ((e) ck8Var).resourceProvider;
                yj8 yj8Var = new yj8(this.d ? 1 : 0, i2, z6cVar, context);
                vj8Var.f = yj8Var;
                f8c.h(d7c.X5, ck8Var.getResourceProvider(), yj8Var);
                yj8Var.a(vj8Var.h, false);
                yj8Var.setOnColorClick(new nj8(this, (byte) 1));
                uj8Var = yj8Var;
                break;
            case 2:
            default:
                uj8Var = new m4c(vj8Var.getContext(), ck8Var.getResourceProvider());
                break;
            case 3:
                uj8 uj8Var2 = new uj8(vj8Var, vj8Var.getContext());
                vj8Var.H = uj8Var2;
                uj8Var2.b(false);
                uj8Var = uj8Var2;
                break;
            case 4:
                View la2Var = new la2(vj8Var.getContext(), (byte) 18);
                la2Var.setTag(-33024);
                uj8Var = la2Var;
                break;
            case 5:
                View view = new View(vj8Var.getContext());
                view.setTag(-33024);
                uj8Var = view;
                break;
            case 6:
                View w3cVar = new w3c(vj8Var.getContext(), ck8Var.getResourceProvider());
                f8c.h(d7c.X5, ck8Var.getResourceProvider(), w3cVar);
                uj8Var = w3cVar;
                break;
            case 7:
                Context context2 = vj8Var.getContext();
                z6cVar2 = ((e) ck8Var).resourceProvider;
                View tr5Var = new tr5(context2, z6cVar2);
                f8c.h(d7c.X5, ck8Var.getResourceProvider(), tr5Var);
                uj8Var = tr5Var;
                break;
            case 8:
                Context context3 = vj8Var.getContext();
                z6cVar3 = ((e) ck8Var).resourceProvider;
                View ij8Var = new ij8(z6cVar3, context3, false);
                ij8Var.setTag(-33024);
                uj8Var = ij8Var;
                break;
            case 9:
                Context context4 = this.c;
                z6cVar4 = ((e) ck8Var).resourceProvider;
                nt4 nt4Var = new nt4(context4, z6cVar4);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(35);
                nt4Var.setTag(-33024);
                uj8Var = nt4Var;
                break;
            case 10:
                View la2Var2 = new la2(vj8Var.getContext(), (byte) 19);
                la2Var2.setTag(-33024);
                uj8Var = la2Var2;
                break;
            case 11:
                uj8Var = new tj8(vj8Var, vj8Var.getContext());
                break;
            case 12:
                Context context5 = vj8Var.getContext();
                i3 = ((e) ck8Var).currentAccount;
                z6cVar5 = ((e) ck8Var).resourceProvider;
                View u85Var = new u85(i3, z6cVar5, context5);
                u85Var.setTag(-33024);
                uj8Var = u85Var;
                break;
        }
        return new vo9(uj8Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        vj8 vj8Var = this.e;
        ArrayList arrayList = vj8Var.p0;
        int i = vo9Var.f;
        View view = vo9Var.a;
        if (i == 10) {
            vj8Var.J = view;
            view.post(new kj8(vj8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ij8 ij8Var = (ij8) view;
            int b = vo9Var.b() - vj8Var.f0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                ij8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = vj8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = vj8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                ij8Var.b(z, false);
            }
        } else if (i == 12) {
            u85 u85Var = (u85) view;
            int b2 = vo9Var.b() - vj8Var.f0;
            if (vj8Var.N != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                u85Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = vj8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = vj8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                u85Var.f(z, false);
            }
        }
    }
}
