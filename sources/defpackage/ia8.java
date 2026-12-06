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
public final class ia8 extends be9 {
    public final Context c;
    public final boolean d;
    public final pa8 e;

    public ia8(pa8 pa8Var, Context context, int i) {
        this.e = pa8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        pa8 pa8Var = this.e;
        if (i != pa8Var.S && i != pa8Var.h0 && i != pa8Var.U && i != pa8Var.a0) {
            if (i == pa8Var.R) {
                return 1;
            }
            if (i == pa8Var.T) {
                return 3;
            }
            if (i == pa8Var.V) {
                return 5;
            }
            if (i == pa8Var.W) {
                return 6;
            }
            if (i == pa8Var.i0) {
                return 10;
            }
            if (i == pa8Var.j0) {
                return 11;
            }
            if (i == pa8Var.b0) {
                return 7;
            }
            if (i >= pa8Var.c0 && i < pa8Var.d0) {
                if (pa8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= pa8Var.e0 && i < pa8Var.f0) {
                return 9;
            } else {
                if (i == pa8Var.l0 - 1 || i == pa8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ef9Var.a;
        pa8 pa8Var = this.e;
        HashMap hashMap = pa8Var.N;
        ArrayList arrayList = pa8Var.m0;
        wa8 wa8Var = pa8Var.q0;
        ArrayList arrayList2 = pa8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                qwb.h(svb.d6, wa8Var.getResourceProvider(), view);
                ((sa8) view).updateColors();
                return;
            case 2:
                atb atbVar = (atb) view;
                atbVar.setFixedSize(0);
                if (i == pa8Var.S) {
                    if (z3) {
                        if (wa8Var.a) {
                            i3 = 2131752401;
                        } else {
                            i3 = 2131743349;
                        }
                        M0 = fg6.M0(i3, null);
                    } else {
                        if (wa8Var.a) {
                            i2 = 2131752285;
                        } else {
                            i2 = 2131743331;
                        }
                        M0 = fg6.M0(i2, null);
                    }
                    atbVar.setText(ul.F2(ul.P2(M0, -1, 0, new ga8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == pa8Var.a0) {
                    atbVar.setText("");
                    atbVar.setFixedSize(12);
                    return;
                } else if (i == pa8Var.h0) {
                    atbVar.setText(fg6.M0(2131743337, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((oa8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                ksb ksbVar = (ksb) view;
                ksbVar.updateColors();
                qwb.h(svb.d6, wa8Var.getResourceProvider(), ksbVar);
                ksbVar.updateColors();
                if (i == pa8Var.W) {
                    if (wa8Var.a) {
                        i4 = 2131752287;
                    } else {
                        i4 = 2131743334;
                    }
                    ksbVar.k(fg6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                vj5 vj5Var = (vj5) view;
                if (i == pa8Var.b0) {
                    vj5Var.c(fg6.M0(2131743338, null), false);
                }
                qwb.h(svb.d6, wa8Var.getResourceProvider(), vj5Var);
                return;
            case 8:
                ca8 ca8Var = (ca8) view;
                int i7 = i - pa8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    ca8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = pa8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = pa8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ca8Var.b(z, false);
                    ca8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                pa8Var.G = view;
                va8 va8Var = pa8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) wa8Var).currentAccount;
                ArrayList arrayList3 = x4b.v(i5, false).I;
                arrayList2.add(fg6.M0(2131749885, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (pa8Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(ul.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        um umVar = new um(starGift.getDocument(), textPaint.getFontMetricsInt());
                        umVar.size = ul.M(14.0f);
                        spannableStringBuilder.setSpan(umVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                ha8 ha8Var = new ha8(this, (byte) 0);
                ArrayList arrayList4 = va8Var.f;
                if (va8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                va8Var.L = 0;
                va8Var.h = ha8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                va8Var.c.f();
                va8Var.a(i9, z2);
                pa8Var.l(va8Var);
                view.post(new ea8(pa8Var, (byte) 2));
                return;
            case 11:
                ((na8) view).updateColors();
                return;
            case 12:
                q15 q15Var = (q15) view;
                int i10 = i - pa8Var.c0;
                if (pa8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    q15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = pa8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = pa8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    q15Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        nvb nvbVar;
        oa8 oa8Var;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        int i3;
        nvb nvbVar5;
        pa8 pa8Var = this.e;
        wa8 wa8Var = pa8Var.q0;
        switch (i) {
            case 1:
                Context context = pa8Var.getContext();
                i2 = ((e) wa8Var).currentAccount;
                nvbVar = ((e) wa8Var).resourceProvider;
                sa8 sa8Var = new sa8(this.d ? 1 : 0, i2, nvbVar, context);
                pa8Var.f = sa8Var;
                qwb.h(svb.d6, wa8Var.getResourceProvider(), sa8Var);
                sa8Var.a(pa8Var.h, false);
                sa8Var.setOnColorClick(new ha8(this, (byte) 1));
                oa8Var = sa8Var;
                break;
            case 2:
            default:
                oa8Var = new atb(pa8Var.getContext(), wa8Var.getResourceProvider());
                break;
            case 3:
                oa8 oa8Var2 = new oa8(pa8Var, pa8Var.getContext());
                pa8Var.E = oa8Var2;
                oa8Var2.b(false);
                oa8Var = oa8Var2;
                break;
            case 4:
                View m82Var = new m82(pa8Var.getContext(), (byte) 18);
                m82Var.setTag(-33024);
                oa8Var = m82Var;
                break;
            case 5:
                View view = new View(pa8Var.getContext());
                view.setTag(-33024);
                oa8Var = view;
                break;
            case 6:
                View ksbVar = new ksb(pa8Var.getContext(), wa8Var.getResourceProvider());
                qwb.h(svb.d6, wa8Var.getResourceProvider(), ksbVar);
                oa8Var = ksbVar;
                break;
            case 7:
                Context context2 = pa8Var.getContext();
                nvbVar2 = ((e) wa8Var).resourceProvider;
                View vj5Var = new vj5(context2, nvbVar2);
                qwb.h(svb.d6, wa8Var.getResourceProvider(), vj5Var);
                oa8Var = vj5Var;
                break;
            case 8:
                Context context3 = pa8Var.getContext();
                nvbVar3 = ((e) wa8Var).resourceProvider;
                View ca8Var = new ca8(nvbVar3, context3, false);
                ca8Var.setTag(-33024);
                oa8Var = ca8Var;
                break;
            case 9:
                Context context4 = this.c;
                nvbVar4 = ((e) wa8Var).resourceProvider;
                wn4 wn4Var = new wn4(context4, nvbVar4);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(35);
                wn4Var.setTag(-33024);
                oa8Var = wn4Var;
                break;
            case 10:
                View m82Var2 = new m82(pa8Var.getContext(), (byte) 19);
                m82Var2.setTag(-33024);
                oa8Var = m82Var2;
                break;
            case 11:
                oa8Var = new na8(pa8Var, pa8Var.getContext());
                break;
            case 12:
                Context context5 = pa8Var.getContext();
                i3 = ((e) wa8Var).currentAccount;
                nvbVar5 = ((e) wa8Var).resourceProvider;
                View q15Var = new q15(i3, nvbVar5, context5);
                q15Var.setTag(-33024);
                oa8Var = q15Var;
                break;
        }
        return new ef9(oa8Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        pa8 pa8Var = this.e;
        ArrayList arrayList = pa8Var.m0;
        int i = ef9Var.f;
        View view = ef9Var.a;
        if (i == 10) {
            pa8Var.G = view;
            view.post(new ea8(pa8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ca8 ca8Var = (ca8) view;
            int b = ef9Var.b() - pa8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                ca8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = pa8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = pa8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                ca8Var.b(z, false);
            }
        } else if (i == 12) {
            q15 q15Var = (q15) view;
            int b2 = ef9Var.b() - pa8Var.c0;
            if (pa8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                q15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = pa8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = pa8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                q15Var.f(z, false);
            }
        }
    }
}
