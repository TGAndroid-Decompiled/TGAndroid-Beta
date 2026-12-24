package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class vj1 extends oa {
    public int d = -1;
    public int e = -1;
    public final xj1 f;

    public vj1(xj1 xj1Var) {
        this.f = xj1Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return ((wj1) this.f.y.get(vp9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((wj1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        xj1 xj1Var;
        int i2;
        wj1 wj1Var;
        String a0;
        int i3 = vp9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    glb glbVar = (glb) vp9Var.a;
                    glbVar.a(Integer.toString(this.f.d.level), 0, null, xo6.M0(2131753114, null));
                    xj1 xj1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = xj1Var2.d.premium_audience;
                    int i4 = 2131746602;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (hh2.V(this.f.M)) {
                                i4 = 2131746492;
                            }
                            glbVar.a(str, 1, concat, xo6.M0(i4, null));
                            glbVar.a(String.valueOf(this.f.d.boosts), 2, null, xo6.M0(2131753117, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            glbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, xo6.M0(2131753112, null));
                            return;
                        }
                    }
                    if (hh2.V(xj1Var2.M)) {
                        i4 = 2131746492;
                    }
                    glbVar.a("≈0", 1, "0%", xo6.M0(i4, null));
                    glbVar.a(String.valueOf(this.f.d.boosts), 2, null, xo6.M0(2131753117, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    glbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, xo6.M0(2131753112, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((wj1) this.f.y.get(i)).d;
                    TLRPC.User a2 = pq7.v1(this.f.b).a2(Long.valueOf(boost.user_id));
                    d95 d95Var = (d95) vp9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = xo6.a0("BoostsExpireOn", null, 2131753116, xo6.r(i6, false));
                    } else {
                        a0 = xo6.a0("BoostExpireOn", null, 2131753616, xo6.r(i6, false));
                    }
                    d95Var.d(a2, j03.p(a2), a0, !((wj1) this.f.y.get(i)).f);
                    d95Var.setStatus(boost);
                    d95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((s5c) vp9Var.a).setText(((wj1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    vw6 vw6Var = (vw6) vp9Var.a;
                    xj1 xj1Var3 = this.f;
                    if (xj1Var3.H == 0) {
                        vw6Var.b(2131230875, 5, xo6.G(xj1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        vw6Var.b(2131230875, 5, xo6.G(xj1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((pi6) vp9Var.a).setLink(((wj1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((wj1) this.f.y.get(i)).e;
                    h95 h95Var = (h95) vp9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        h95Var.d(prepaidGiveaway, xo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), xo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", xo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !wj1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        h95Var.d(prepaidGiveaway, xo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), xo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !wj1Var.f);
                    }
                    h95Var.setImage(prepaidGiveaway);
                    h95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    xj1 xj1Var4 = this.f;
                    int i8 = xj1Var4.S;
                    if (i7 != i8 || this.e != xj1Var4.R) {
                        this.d = i8;
                        this.e = xj1Var4.R;
                        xj1Var4.f.g();
                        xj1 xj1Var5 = this.f;
                        xj1Var5.f.a(0, xo6.G(xj1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                        if (pq7.v1(this.f.b).r4.d2.f && (i2 = (xj1Var = this.f).R) > 0 && i2 != xj1Var.S) {
                            xj1Var.f.a(1, xo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        xj1 xj1Var6 = this.f;
                        xj1Var6.f.setInitialTabId(xj1Var6.H);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            wn1 wn1Var = (wn1) vp9Var.a;
            wn1Var.setTitle(((wj1) this.f.y.get(i)).c);
            wn1Var.c(false);
            if (vp9Var.f == 12) {
                wn1Var.setPadding(cn.M(3.0f), wn1Var.getPaddingTop(), wn1Var.getPaddingRight(), wn1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        wga wgaVar;
        int i2;
        xj1 xj1Var = this.f;
        h8c h8cVar = xj1Var.e;
        llb llbVar = xj1Var.c;
        switch (i) {
            case 0:
                wgaVar = new glb(xj1Var.getContext(), 2);
                break;
            case 1:
                View wn1Var = new wn1(xj1Var.getContext(), null);
                wn1Var.setPadding(wn1Var.getPaddingLeft(), cn.M(16.0f), wn1Var.getRight(), cn.M(16.0f));
                wgaVar = wn1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = l8c.U6;
                View qvaVar = new qva(context, l8c.v0(null, i3, false), 0);
                n9c.h(i3, null, qvaVar);
                wgaVar = qvaVar;
                break;
            case 3:
                pi6 pi6Var = new pi6(xj1Var.getContext(), xj1Var.c, null, false, false);
                pi6Var.d.setVisibility(8);
                pi6Var.a.setGravity(17);
                pi6Var.h.setVisibility(8);
                pi6Var.w.setVisibility(8);
                pi6Var.setPadding(cn.M(11.0f), 0, cn.M(11.0f), cn.M(24.0f));
                wgaVar = pi6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(xj1Var.getContext(), 2131231133, 0, 0, xj1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, cn.M(20.0f), 0, cn.M(20.0f));
                limitPreviewView.h(xj1Var.d, false);
                wgaVar = limitPreviewView;
                break;
            case 5:
                wgaVar = new d95(xj1Var.getContext());
                break;
            case 6:
                wgaVar = new s5c(20, h8cVar, viewGroup.getContext());
                break;
            case 7:
                wgaVar = new ws4(xj1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(xj1Var.getContext(), (byte) 3);
                TextView textView = new TextView(xj1Var.getContext());
                if (hh2.V(xj1Var.M)) {
                    i2 = 2131747800;
                } else {
                    i2 = 2131747801;
                }
                rl4.u(14.0f, i2, 1, textView, null);
                n9c.X(textView, l8c.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, mgf.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                wgaVar = b6Var;
                break;
            case 9:
                cr0 cr0Var = new cr0(xj1Var.getContext(), null, (byte) 1);
                cr0Var.a(l8c.p6, l8c.o6);
                wgaVar = cr0Var;
                break;
            case 10:
                c5c c5cVar = new c5c(xj1Var.getContext());
                c5cVar.o(2131232187, xo6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                c5cVar.s = 64;
                int i4 = l8c.k6;
                c5cVar.g(i4, i4);
                wgaVar = c5cVar;
                break;
            case 11:
                wgaVar = new h95(xj1Var.getContext());
                break;
            case 12:
                View wn1Var2 = new wn1(xj1Var.getContext(), null);
                wn1Var2.setPadding(wn1Var2.getPaddingLeft(), cn.M(16.0f), wn1Var2.getRight(), cn.M(8.0f));
                wgaVar = wn1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(llbVar.getParentActivity(), h8cVar);
                xj1Var.f = scrollSlidingTextTabStrip;
                int i5 = l8c.oi;
                int i6 = l8c.ni;
                scrollSlidingTextTabStrip.P = i5;
                scrollSlidingTextTabStrip.Q = i6;
                scrollSlidingTextTabStrip.updateColors();
                xj1Var.f.setCompactPills(true);
                wga wgaVar2 = new wga(this, llbVar.getParentActivity());
                xj1Var.f.setDelegate(new n4a(this, (byte) 17));
                wgaVar2.addView(xj1Var.f, mgf.c(48.0f, -2));
                wgaVar = wgaVar2;
                break;
            default:
                uod.b();
                return null;
        }
        return yz6.g(wgaVar, wgaVar, -1, -2);
    }
}
