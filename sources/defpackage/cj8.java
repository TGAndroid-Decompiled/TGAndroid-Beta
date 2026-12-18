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
public final class cj8 extends an9 {
    public final Context c;
    public final boolean d;
    public final jj8 e;

    public cj8(jj8 jj8Var, Context context, int i) {
        this.e = jj8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        jj8 jj8Var = this.e;
        if (i != jj8Var.V && i != jj8Var.k0 && i != jj8Var.a0 && i != jj8Var.d0) {
            if (i == jj8Var.U) {
                return 1;
            }
            if (i == jj8Var.W) {
                return 3;
            }
            if (i == jj8Var.b0) {
                return 5;
            }
            if (i == jj8Var.c0) {
                return 6;
            }
            if (i == jj8Var.l0) {
                return 10;
            }
            if (i == jj8Var.m0) {
                return 11;
            }
            if (i == jj8Var.e0) {
                return 7;
            }
            if (i >= jj8Var.f0 && i < jj8Var.g0) {
                if (jj8Var.O == null) {
                    return 8;
                }
                return 12;
            } else if (i >= jj8Var.h0 && i < jj8Var.i0) {
                return 9;
            } else {
                if (i == jj8Var.o0 - 1 || i == jj8Var.n0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = co9Var.a;
        jj8 jj8Var = this.e;
        HashMap hashMap = jj8Var.Q;
        ArrayList arrayList = jj8Var.p0;
        qj8 qj8Var = jj8Var.t0;
        ArrayList arrayList2 = jj8Var.P;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                m7c.h(j6c.X5, qj8Var.getResourceProvider(), view);
                ((mj8) view).updateColors();
                return;
            case 2:
                r3c r3cVar = (r3c) view;
                r3cVar.setFixedSize(0);
                if (i == jj8Var.V) {
                    if (z3) {
                        if (qj8Var.a) {
                            i3 = 2131752402;
                        } else {
                            i3 = 2131743274;
                        }
                        M0 = on6.M0(i3, null);
                    } else {
                        if (qj8Var.a) {
                            i2 = 2131752286;
                        } else {
                            i2 = 2131743256;
                        }
                        M0 = on6.M0(i2, null);
                    }
                    r3cVar.setText(cm.G2(cm.Q2(M0, -1, 0, new lb8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == jj8Var.d0) {
                    r3cVar.setText("");
                    r3cVar.setFixedSize(12);
                    return;
                } else if (i == jj8Var.k0) {
                    r3cVar.setText(on6.M0(2131743262, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((ij8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                b3c b3cVar = (b3c) view;
                b3cVar.updateColors();
                m7c.h(j6c.X5, qj8Var.getResourceProvider(), b3cVar);
                b3cVar.updateColors();
                if (i == jj8Var.c0) {
                    if (qj8Var.a) {
                        i4 = 2131752288;
                    } else {
                        i4 = 2131743259;
                    }
                    b3cVar.k(on6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                qq5 qq5Var = (qq5) view;
                if (i == jj8Var.e0) {
                    qq5Var.c(on6.M0(2131743263, null), false);
                }
                m7c.h(j6c.X5, qj8Var.getResourceProvider(), qq5Var);
                return;
            case 8:
                xi8 xi8Var = (xi8) view;
                int i7 = i - jj8Var.f0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    xi8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = jj8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = jj8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xi8Var.b(z, false);
                    xi8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                jj8Var.J = view;
                pj8 pj8Var = jj8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) qj8Var).currentAccount;
                ArrayList arrayList3 = afb.v(i5, false).I;
                arrayList2.add(on6.M0(2131749859, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (jj8Var.O == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(cm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        cn cnVar = new cn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        cnVar.size = cm.M(14.0f);
                        spannableStringBuilder.setSpan(cnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                bj8 bj8Var = new bj8(this, (byte) 0);
                ArrayList arrayList4 = pj8Var.f;
                if (pj8Var.O == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pj8Var.O = 0;
                pj8Var.h = bj8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                pj8Var.c.f();
                pj8Var.a(i9, z2);
                jj8Var.l(pj8Var);
                view.post(new zi8(jj8Var, (byte) 2));
                return;
            case 11:
                ((hj8) view).updateColors();
                return;
            case 12:
                o75 o75Var = (o75) view;
                int i10 = i - jj8Var.f0;
                if (jj8Var.N != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    o75Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = jj8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = jj8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    o75Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        f6c f6cVar;
        ij8 ij8Var;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        int i3;
        f6c f6cVar5;
        jj8 jj8Var = this.e;
        qj8 qj8Var = jj8Var.t0;
        switch (i) {
            case 1:
                Context context = jj8Var.getContext();
                i2 = ((e) qj8Var).currentAccount;
                f6cVar = ((e) qj8Var).resourceProvider;
                mj8 mj8Var = new mj8(this.d ? 1 : 0, i2, f6cVar, context);
                jj8Var.f = mj8Var;
                m7c.h(j6c.X5, qj8Var.getResourceProvider(), mj8Var);
                mj8Var.a(jj8Var.h, false);
                mj8Var.setOnColorClick(new bj8(this, (byte) 1));
                ij8Var = mj8Var;
                break;
            case 2:
            default:
                ij8Var = new r3c(jj8Var.getContext(), qj8Var.getResourceProvider());
                break;
            case 3:
                ij8 ij8Var2 = new ij8(jj8Var, jj8Var.getContext());
                jj8Var.H = ij8Var2;
                ij8Var2.b(false);
                ij8Var = ij8Var2;
                break;
            case 4:
                View q92Var = new q92(jj8Var.getContext(), (byte) 18);
                q92Var.setTag(-33024);
                ij8Var = q92Var;
                break;
            case 5:
                View view = new View(jj8Var.getContext());
                view.setTag(-33024);
                ij8Var = view;
                break;
            case 6:
                View b3cVar = new b3c(jj8Var.getContext(), qj8Var.getResourceProvider());
                m7c.h(j6c.X5, qj8Var.getResourceProvider(), b3cVar);
                ij8Var = b3cVar;
                break;
            case 7:
                Context context2 = jj8Var.getContext();
                f6cVar2 = ((e) qj8Var).resourceProvider;
                View qq5Var = new qq5(context2, f6cVar2);
                m7c.h(j6c.X5, qj8Var.getResourceProvider(), qq5Var);
                ij8Var = qq5Var;
                break;
            case 8:
                Context context3 = jj8Var.getContext();
                f6cVar3 = ((e) qj8Var).resourceProvider;
                View xi8Var = new xi8(f6cVar3, context3, false);
                xi8Var.setTag(-33024);
                ij8Var = xi8Var;
                break;
            case 9:
                Context context4 = this.c;
                f6cVar4 = ((e) qj8Var).resourceProvider;
                js4 js4Var = new js4(context4, f6cVar4);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(35);
                js4Var.setTag(-33024);
                ij8Var = js4Var;
                break;
            case 10:
                View q92Var2 = new q92(jj8Var.getContext(), (byte) 19);
                q92Var2.setTag(-33024);
                ij8Var = q92Var2;
                break;
            case 11:
                ij8Var = new hj8(jj8Var, jj8Var.getContext());
                break;
            case 12:
                Context context5 = jj8Var.getContext();
                i3 = ((e) qj8Var).currentAccount;
                f6cVar5 = ((e) qj8Var).resourceProvider;
                View o75Var = new o75(i3, f6cVar5, context5);
                o75Var.setTag(-33024);
                ij8Var = o75Var;
                break;
        }
        return new co9(ij8Var);
    }

    @Override
    public final void y(co9 co9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        jj8 jj8Var = this.e;
        ArrayList arrayList = jj8Var.p0;
        int i = co9Var.f;
        View view = co9Var.a;
        if (i == 10) {
            jj8Var.J = view;
            view.post(new zi8(jj8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            xi8 xi8Var = (xi8) view;
            int b = co9Var.b() - jj8Var.f0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                xi8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = jj8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = jj8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                xi8Var.b(z, false);
            }
        } else if (i == 12) {
            o75 o75Var = (o75) view;
            int b2 = co9Var.b() - jj8Var.f0;
            if (jj8Var.N != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                o75Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = jj8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = jj8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                o75Var.f(z, false);
            }
        }
    }
}
