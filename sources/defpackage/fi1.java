package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class fi1 extends ma {
    public int d = -1;
    public int e = -1;
    public final hi1 f;

    public fi1(hi1 hi1Var) {
        this.f = hi1Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return ((gi1) this.f.y.get(ci9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((gi1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        hi1 hi1Var;
        int i2;
        gi1 gi1Var;
        String a0;
        int i3 = ci9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    nbb nbbVar = (nbb) ci9Var.a;
                    nbbVar.a(Integer.toString(this.f.d.level), 0, null, fj6.M0(2131753114, null));
                    hi1 hi1Var2 = this.f;
                    fuc fucVar = hi1Var2.d.premium_audience;
                    int i4 = 2131746572;
                    if (fucVar != null) {
                        double d = fucVar.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) fucVar.part) / ((float) d)) * 100.0f)).concat("%");
                            if (qe2.V(this.f.M)) {
                                i4 = 2131746462;
                            }
                            nbbVar.a(str, 1, concat, fj6.M0(i4, null));
                            nbbVar.a(String.valueOf(this.f.d.boosts), 2, null, fj6.M0(2131753117, null));
                            ujd ujdVar = this.f.d;
                            nbbVar.a(String.valueOf(Math.max(0, ujdVar.next_level_boosts - ujdVar.boosts)), 3, null, fj6.M0(2131753112, null));
                            return;
                        }
                    }
                    if (qe2.V(hi1Var2.M)) {
                        i4 = 2131746462;
                    }
                    nbbVar.a("≈0", 1, "0%", fj6.M0(i4, null));
                    nbbVar.a(String.valueOf(this.f.d.boosts), 2, null, fj6.M0(2131753117, null));
                    ujd ujdVar2 = this.f.d;
                    nbbVar.a(String.valueOf(Math.max(0, ujdVar2.next_level_boosts - ujdVar2.boosts)), 3, null, fj6.M0(2131753112, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((gi1) this.f.y.get(i)).d;
                    k2d b2 = mk7.w1(this.f.b).b2(Long.valueOf(boost.user_id));
                    y45 y45Var = (y45) ci9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = fj6.a0("BoostsExpireOn", null, 2131753116, fj6.r(i6, false));
                    } else {
                        a0 = fj6.a0("BoostExpireOn", null, 2131753616, fj6.r(i6, false));
                    }
                    y45Var.e(b2, jx2.n(b2), a0, !((gi1) this.f.y.get(i)).f);
                    y45Var.setStatus(boost);
                    y45Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((fje) ci9Var.a).setText(((gi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    br6 br6Var = (br6) ci9Var.a;
                    hi1 hi1Var3 = this.f;
                    if (hi1Var3.H == 0) {
                        br6Var.b(2131230875, 5, fj6.G(hi1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        br6Var.b(2131230875, 5, fj6.G(hi1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((jc6) ci9Var.a).setLink(((gi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    ymc ymcVar = ((gi1) this.f.y.get(i)).e;
                    a55 a55Var = (a55) ci9Var.a;
                    if (ymcVar instanceof zmc) {
                        a55Var.e(ymcVar, fj6.G(ymcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), fj6.G(ymcVar.quantity, "BoostingSubscriptionsCountPlural", fj6.G(((zmc) ymcVar).months, "PrepaidGiveawayMonths", new Object[0])), !gi1Var.f);
                    } else if (ymcVar instanceof anc) {
                        anc ancVar = (anc) ymcVar;
                        a55Var.e(ymcVar, fj6.H(',', "BoostingStarsCountPlural", (int) ancVar.stars), fj6.G(ancVar.quantity, "AmongWinners", new Object[0]), !gi1Var.f);
                    }
                    a55Var.setImage(ymcVar);
                    a55Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    hi1 hi1Var4 = this.f;
                    int i8 = hi1Var4.S;
                    if (i7 != i8 || this.e != hi1Var4.R) {
                        this.d = i8;
                        this.e = hi1Var4.R;
                        hi1Var4.f.g();
                        hi1 hi1Var5 = this.f;
                        hi1Var5.f.a(0, fj6.G(hi1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                        if (mk7.w1(this.f.b).r4.g2.f && (i2 = (hi1Var = this.f).R) > 0 && i2 != hi1Var.S) {
                            hi1Var.f.a(1, fj6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        hi1 hi1Var6 = this.f;
                        hi1Var6.f.setInitialTabId(hi1Var6.H);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            gm1 gm1Var = (gm1) ci9Var.a;
            gm1Var.setTitle(((gi1) this.f.y.get(i)).c);
            gm1Var.c(false);
            if (ci9Var.f == 12) {
                gm1Var.setPadding(nm.M(3.0f), gm1Var.getPaddingTop(), gm1Var.getPaddingRight(), gm1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        p8a p8aVar;
        int i2;
        hi1 hi1Var = this.f;
        ule uleVar = hi1Var.e;
        sbb sbbVar = hi1Var.c;
        switch (i) {
            case 0:
                p8aVar = new nbb(hi1Var.getContext(), 2);
                break;
            case 1:
                View gm1Var = new gm1(hi1Var.getContext(), null);
                gm1Var.setPadding(gm1Var.getPaddingLeft(), nm.M(16.0f), gm1Var.getRight(), nm.M(16.0f));
                p8aVar = gm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = yle.U6;
                View tmaVar = new tma(context, yle.v0(null, i3, false), 0);
                ane.h(i3, null, tmaVar);
                p8aVar = tmaVar;
                break;
            case 3:
                jc6 jc6Var = new jc6(hi1Var.getContext(), hi1Var.c, null, false, false);
                jc6Var.d.setVisibility(8);
                jc6Var.a.setGravity(17);
                jc6Var.h.setVisibility(8);
                jc6Var.w.setVisibility(8);
                jc6Var.setPadding(nm.M(11.0f), 0, nm.M(11.0f), nm.M(24.0f));
                p8aVar = jc6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(hi1Var.getContext(), 2131231133, 0, 0, hi1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, nm.M(20.0f), 0, nm.M(20.0f));
                limitPreviewView.h(hi1Var.d, false);
                p8aVar = limitPreviewView;
                break;
            case 5:
                p8aVar = new y45(hi1Var.getContext());
                break;
            case 6:
                p8aVar = new fje(20, uleVar, viewGroup.getContext());
                break;
            case 7:
                p8aVar = new to4(hi1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                a6 a6Var = new a6(hi1Var.getContext(), (byte) 4);
                TextView textView = new TextView(hi1Var.getContext());
                if (qe2.V(hi1Var.M)) {
                    i2 = 2131747770;
                } else {
                    i2 = 2131747771;
                }
                sh4.u(14.0f, i2, 1, textView, null);
                ane.X(textView, yle.s6, null);
                textView.setGravity(17);
                a6Var.addView(textView, euh.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                p8aVar = a6Var;
                break;
            case 9:
                bq0 bq0Var = new bq0(hi1Var.getContext(), null, (byte) 1);
                bq0Var.a(yle.p6, yle.o6);
                p8aVar = bq0Var;
                break;
            case 10:
                pie pieVar = new pie(hi1Var.getContext());
                pieVar.o(2131232187, fj6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                pieVar.s = 64;
                int i4 = yle.k6;
                pieVar.g(i4, i4);
                p8aVar = pieVar;
                break;
            case 11:
                p8aVar = new a55(hi1Var.getContext());
                break;
            case 12:
                View gm1Var2 = new gm1(hi1Var.getContext(), null);
                gm1Var2.setPadding(gm1Var2.getPaddingLeft(), nm.M(16.0f), gm1Var2.getRight(), nm.M(8.0f));
                p8aVar = gm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(sbbVar.getParentActivity(), uleVar);
                hi1Var.f = scrollSlidingTextTabStrip;
                int i5 = yle.oi;
                int i6 = yle.ni;
                scrollSlidingTextTabStrip.P = i5;
                scrollSlidingTextTabStrip.Q = i6;
                scrollSlidingTextTabStrip.updateColors();
                hi1Var.f.setCompactPills(true);
                p8a p8aVar2 = new p8a(this, sbbVar.getParentActivity());
                hi1Var.f.setDelegate(new sw9(this, (byte) 17));
                p8aVar2.addView(hi1Var.f, euh.c(48.0f, -2));
                p8aVar = p8aVar2;
                break;
            default:
                i3g.b();
                return null;
        }
        return zt6.i(p8aVar, p8aVar, -1, -2);
    }
}
