package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class ei1 extends ma {
    public int d = -1;
    public int e = -1;
    public final gi1 f;

    public ei1(gi1 gi1Var) {
        this.f = gi1Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return ((fi1) this.f.y.get(kg9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((fi1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        gi1 gi1Var;
        int i2;
        fi1 fi1Var;
        String a0;
        int i3 = kg9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    u9b u9bVar = (u9b) kg9Var.a;
                    u9bVar.a(Integer.toString(this.f.d.level), 0, null, ki6.M0(2131753114, null));
                    gi1 gi1Var2 = this.f;
                    nrc nrcVar = gi1Var2.d.premium_audience;
                    int i4 = 2131746605;
                    if (nrcVar != null) {
                        double d = nrcVar.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) nrcVar.part) / ((float) d)) * 100.0f)).concat("%");
                            if (pe2.V(this.f.M)) {
                                i4 = 2131746495;
                            }
                            u9bVar.a(str, 1, concat, ki6.M0(i4, null));
                            u9bVar.a(String.valueOf(this.f.d.boosts), 2, null, ki6.M0(2131753117, null));
                            ahd ahdVar = this.f.d;
                            u9bVar.a(String.valueOf(Math.max(0, ahdVar.next_level_boosts - ahdVar.boosts)), 3, null, ki6.M0(2131753112, null));
                            return;
                        }
                    }
                    if (pe2.V(gi1Var2.M)) {
                        i4 = 2131746495;
                    }
                    u9bVar.a("≈0", 1, "0%", ki6.M0(i4, null));
                    u9bVar.a(String.valueOf(this.f.d.boosts), 2, null, ki6.M0(2131753117, null));
                    ahd ahdVar2 = this.f.d;
                    u9bVar.a(String.valueOf(Math.max(0, ahdVar2.next_level_boosts - ahdVar2.boosts)), 3, null, ki6.M0(2131753112, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((fi1) this.f.y.get(i)).d;
                    qzc b2 = gj7.w1(this.f.b).b2(Long.valueOf(boost.user_id));
                    x45 x45Var = (x45) kg9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = ki6.a0("BoostsExpireOn", null, 2131753116, ki6.r(i6, false));
                    } else {
                        a0 = ki6.a0("BoostExpireOn", null, 2131753616, ki6.r(i6, false));
                    }
                    x45Var.e(b2, hx2.n(b2), a0, !((fi1) this.f.y.get(i)).f);
                    x45Var.setStatus(boost);
                    x45Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((jge) kg9Var.a).setText(((fi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    gq6 gq6Var = (gq6) kg9Var.a;
                    gi1 gi1Var3 = this.f;
                    if (gi1Var3.H == 0) {
                        gq6Var.b(2131230875, 5, ki6.G(gi1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        gq6Var.b(2131230875, 5, ki6.G(gi1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((fc6) kg9Var.a).setLink(((fi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    gkc gkcVar = ((fi1) this.f.y.get(i)).e;
                    z45 z45Var = (z45) kg9Var.a;
                    if (gkcVar instanceof hkc) {
                        z45Var.e(gkcVar, ki6.G(gkcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ki6.G(gkcVar.quantity, "BoostingSubscriptionsCountPlural", ki6.G(((hkc) gkcVar).months, "PrepaidGiveawayMonths", new Object[0])), !fi1Var.f);
                    } else if (gkcVar instanceof ikc) {
                        ikc ikcVar = (ikc) gkcVar;
                        z45Var.e(gkcVar, ki6.H(',', "BoostingStarsCountPlural", (int) ikcVar.stars), ki6.G(ikcVar.quantity, "AmongWinners", new Object[0]), !fi1Var.f);
                    }
                    z45Var.setImage(gkcVar);
                    z45Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    gi1 gi1Var4 = this.f;
                    int i8 = gi1Var4.S;
                    if (i7 != i8 || this.e != gi1Var4.R) {
                        this.d = i8;
                        this.e = gi1Var4.R;
                        gi1Var4.f.g();
                        gi1 gi1Var5 = this.f;
                        gi1Var5.f.a(0, ki6.G(gi1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                        if (gj7.w1(this.f.b).r4.e2.f && (i2 = (gi1Var = this.f).R) > 0 && i2 != gi1Var.S) {
                            gi1Var.f.a(1, ki6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        gi1 gi1Var6 = this.f;
                        gi1Var6.f.setInitialTabId(gi1Var6.H);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            fm1 fm1Var = (fm1) kg9Var.a;
            fm1Var.setTitle(((fi1) this.f.y.get(i)).c);
            fm1Var.c(false);
            if (kg9Var.f == 12) {
                fm1Var.setPadding(nm.M(3.0f), fm1Var.getPaddingTop(), fm1Var.getPaddingRight(), fm1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        u6a u6aVar;
        int i2;
        gi1 gi1Var = this.f;
        wie wieVar = gi1Var.e;
        z9b z9bVar = gi1Var.c;
        switch (i) {
            case 0:
                u6aVar = new u9b(gi1Var.getContext(), 2);
                break;
            case 1:
                View fm1Var = new fm1(gi1Var.getContext(), null);
                fm1Var.setPadding(fm1Var.getPaddingLeft(), nm.M(16.0f), fm1Var.getRight(), nm.M(16.0f));
                u6aVar = fm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = aje.U6;
                View ykaVar = new yka(context, aje.v0(null, i3, false), 0);
                cke.h(i3, null, ykaVar);
                u6aVar = ykaVar;
                break;
            case 3:
                fc6 fc6Var = new fc6(gi1Var.getContext(), gi1Var.c, null, false, false);
                fc6Var.d.setVisibility(8);
                fc6Var.a.setGravity(17);
                fc6Var.h.setVisibility(8);
                fc6Var.w.setVisibility(8);
                fc6Var.setPadding(nm.M(11.0f), 0, nm.M(11.0f), nm.M(24.0f));
                u6aVar = fc6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(gi1Var.getContext(), 2131231133, 0, 0, gi1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, nm.M(20.0f), 0, nm.M(20.0f));
                limitPreviewView.h(gi1Var.d, false);
                u6aVar = limitPreviewView;
                break;
            case 5:
                u6aVar = new x45(gi1Var.getContext());
                break;
            case 6:
                u6aVar = new jge(20, wieVar, viewGroup.getContext());
                break;
            case 7:
                u6aVar = new so4(gi1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                a6 a6Var = new a6(gi1Var.getContext(), (byte) 4);
                TextView textView = new TextView(gi1Var.getContext());
                if (pe2.V(gi1Var.M)) {
                    i2 = 2131747803;
                } else {
                    i2 = 2131747804;
                }
                rh4.u(14.0f, i2, 1, textView, null);
                cke.X(textView, aje.s6, null);
                textView.setGravity(17);
                a6Var.addView(textView, nqh.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                u6aVar = a6Var;
                break;
            case 9:
                bq0 bq0Var = new bq0(gi1Var.getContext(), null, (byte) 1);
                bq0Var.a(aje.p6, aje.o6);
                u6aVar = bq0Var;
                break;
            case 10:
                tfe tfeVar = new tfe(gi1Var.getContext());
                tfeVar.o(2131232187, ki6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                tfeVar.s = 64;
                int i4 = aje.k6;
                tfeVar.g(i4, i4);
                u6aVar = tfeVar;
                break;
            case 11:
                u6aVar = new z45(gi1Var.getContext());
                break;
            case 12:
                View fm1Var2 = new fm1(gi1Var.getContext(), null);
                fm1Var2.setPadding(fm1Var2.getPaddingLeft(), nm.M(16.0f), fm1Var2.getRight(), nm.M(8.0f));
                u6aVar = fm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(z9bVar.getParentActivity(), wieVar);
                gi1Var.f = scrollSlidingTextTabStrip;
                int i5 = aje.oi;
                int i6 = aje.ni;
                scrollSlidingTextTabStrip.P = i5;
                scrollSlidingTextTabStrip.Q = i6;
                scrollSlidingTextTabStrip.updateColors();
                gi1Var.f.setCompactPills(true);
                u6a u6aVar2 = new u6a(this, z9bVar.getParentActivity());
                gi1Var.f.setDelegate(new yu9(this, (byte) 17));
                u6aVar2.addView(gi1Var.f, nqh.c(48.0f, -2));
                u6aVar = u6aVar2;
                break;
            default:
                i1g.a();
                return null;
        }
        return ss6.i(u6aVar, u6aVar, -1, -2);
    }
}
