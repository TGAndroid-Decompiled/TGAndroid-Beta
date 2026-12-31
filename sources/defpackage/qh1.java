package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class qh1 extends oa {
    public int d = -1;
    public int e = -1;
    public final sh1 f;

    public qh1(sh1 sh1Var) {
        this.f = sh1Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return ((rh1) this.f.y.get(rc9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((rh1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        sh1 sh1Var;
        int i2;
        rh1 rh1Var;
        String a0;
        int i3 = rc9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    o4b o4bVar = (o4b) rc9Var.a;
                    o4bVar.a(Integer.toString(this.f.d.level), 0, null, rf6.M0(2131753114, null));
                    sh1 sh1Var2 = this.f;
                    nzc nzcVar = sh1Var2.d.premium_audience;
                    int i4 = 2131746572;
                    if (nzcVar != null) {
                        double d = nzcVar.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) nzcVar.part) / ((float) d)) * 100.0f)).concat("%");
                            if (gd2.V(this.f.M)) {
                                i4 = 2131746462;
                            }
                            o4bVar.a(str, 1, concat, rf6.M0(i4, null));
                            o4bVar.a(String.valueOf(this.f.d.boosts), 2, null, rf6.M0(2131753117, null));
                            osd osdVar = this.f.d;
                            o4bVar.a(String.valueOf(Math.max(0, osdVar.next_level_boosts - osdVar.boosts)), 3, null, rf6.M0(2131753112, null));
                            return;
                        }
                    }
                    if (gd2.V(sh1Var2.M)) {
                        i4 = 2131746462;
                    }
                    o4bVar.a("≈0", 1, "0%", rf6.M0(i4, null));
                    o4bVar.a(String.valueOf(this.f.d.boosts), 2, null, rf6.M0(2131753117, null));
                    osd osdVar2 = this.f.d;
                    o4bVar.a(String.valueOf(Math.max(0, osdVar2.next_level_boosts - osdVar2.boosts)), 3, null, rf6.M0(2131753112, null));
                    return;
                } else if (i3 == 5) {
                    glb glbVar = ((rh1) this.f.y.get(i)).d;
                    s8d b2 = gg7.w1(this.f.b).b2(Long.valueOf(glbVar.user_id));
                    e25 e25Var = (e25) rc9Var.a;
                    int i5 = glbVar.multiplier;
                    int i6 = glbVar.expires;
                    if (i5 > 1) {
                        a0 = rf6.a0("BoostsExpireOn", null, 2131753116, rf6.r(i6, false));
                    } else {
                        a0 = rf6.a0("BoostExpireOn", null, 2131753616, rf6.r(i6, false));
                    }
                    e25Var.e(b2, uv2.n(b2), a0, !((rh1) this.f.y.get(i)).f);
                    e25Var.setStatus(glbVar);
                    e25Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((hse) rc9Var.a).setText(((rh1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    kn6 kn6Var = (kn6) rc9Var.a;
                    sh1 sh1Var3 = this.f;
                    if (sh1Var3.H == 0) {
                        kn6Var.b(2131230875, 5, rf6.G(sh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        kn6Var.b(2131230875, 5, rf6.G(sh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((w86) rc9Var.a).setLink(((rh1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    upc upcVar = ((rh1) this.f.y.get(i)).e;
                    g25 g25Var = (g25) rc9Var.a;
                    if (upcVar instanceof vpc) {
                        g25Var.e(upcVar, rf6.G(upcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), rf6.G(upcVar.quantity, "BoostingSubscriptionsCountPlural", rf6.G(((vpc) upcVar).months, "PrepaidGiveawayMonths", new Object[0])), !rh1Var.f);
                    } else if (upcVar instanceof wpc) {
                        wpc wpcVar = (wpc) upcVar;
                        g25Var.e(upcVar, rf6.H(',', "BoostingStarsCountPlural", (int) wpcVar.stars), rf6.G(wpcVar.quantity, "AmongWinners", new Object[0]), !rh1Var.f);
                    }
                    g25Var.setImage(upcVar);
                    g25Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    sh1 sh1Var4 = this.f;
                    int i8 = sh1Var4.S;
                    if (i7 != i8 || this.e != sh1Var4.R) {
                        this.d = i8;
                        this.e = sh1Var4.R;
                        sh1Var4.f.g();
                        sh1 sh1Var5 = this.f;
                        sh1Var5.f.a(0, rf6.G(sh1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                        if (gg7.w1(this.f.b).r4.g2.f && (i2 = (sh1Var = this.f).R) > 0 && i2 != sh1Var.S) {
                            sh1Var.f.a(1, rf6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        sh1 sh1Var6 = this.f;
                        sh1Var6.f.setInitialTabId(sh1Var6.H);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            nl1 nl1Var = (nl1) rc9Var.a;
            nl1Var.setTitle(((rh1) this.f.y.get(i)).c);
            nl1Var.c(false);
            if (rc9Var.f == 12) {
                nl1Var.setPadding(pm.M(3.0f), nl1Var.getPaddingTop(), nl1Var.getPaddingRight(), nl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        o2a o2aVar;
        int i2;
        sh1 sh1Var = this.f;
        wue wueVar = sh1Var.e;
        t4b t4bVar = sh1Var.c;
        switch (i) {
            case 0:
                o2aVar = new o4b(sh1Var.getContext(), 2);
                break;
            case 1:
                View nl1Var = new nl1(sh1Var.getContext(), null);
                nl1Var.setPadding(nl1Var.getPaddingLeft(), pm.M(16.0f), nl1Var.getRight(), pm.M(16.0f));
                o2aVar = nl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = ave.U6;
                View igaVar = new iga(context, ave.v0(null, i3, false), 0);
                bwe.h(i3, null, igaVar);
                o2aVar = igaVar;
                break;
            case 3:
                w86 w86Var = new w86(sh1Var.getContext(), sh1Var.c, null, false, false);
                w86Var.d.setVisibility(8);
                w86Var.a.setGravity(17);
                w86Var.h.setVisibility(8);
                w86Var.w.setVisibility(8);
                w86Var.setPadding(pm.M(11.0f), 0, pm.M(11.0f), pm.M(24.0f));
                o2aVar = w86Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(sh1Var.getContext(), 2131231133, 0, 0, sh1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, pm.M(20.0f), 0, pm.M(20.0f));
                limitPreviewView.h(sh1Var.d, false);
                o2aVar = limitPreviewView;
                break;
            case 5:
                o2aVar = new e25(sh1Var.getContext());
                break;
            case 6:
                o2aVar = new hse(20, wueVar, viewGroup.getContext());
                break;
            case 7:
                o2aVar = new gm4(sh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                c6 c6Var = new c6(sh1Var.getContext(), (byte) 4);
                TextView textView = new TextView(sh1Var.getContext());
                if (gd2.V(sh1Var.M)) {
                    i2 = 2131747770;
                } else {
                    i2 = 2131747771;
                }
                of4.v(14.0f, i2, 1, textView, null);
                bwe.X(textView, ave.s6, null);
                textView.setGravity(17);
                c6Var.addView(textView, g2i.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                o2aVar = c6Var;
                break;
            case 9:
                up0 up0Var = new up0(sh1Var.getContext(), null, (byte) 1);
                up0Var.a(ave.p6, ave.o6);
                o2aVar = up0Var;
                break;
            case 10:
                rre rreVar = new rre(sh1Var.getContext());
                rreVar.o(2131232187, rf6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                rreVar.s = 64;
                int i4 = ave.k6;
                rreVar.g(i4, i4);
                o2aVar = rreVar;
                break;
            case 11:
                o2aVar = new g25(sh1Var.getContext());
                break;
            case 12:
                View nl1Var2 = new nl1(sh1Var.getContext(), null);
                nl1Var2.setPadding(nl1Var2.getPaddingLeft(), pm.M(16.0f), nl1Var2.getRight(), pm.M(8.0f));
                o2aVar = nl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(t4bVar.getParentActivity(), wueVar);
                sh1Var.f = scrollSlidingTextTabStrip;
                int i5 = ave.oi;
                int i6 = ave.ni;
                scrollSlidingTextTabStrip.P = i5;
                scrollSlidingTextTabStrip.Q = i6;
                scrollSlidingTextTabStrip.updateColors();
                sh1Var.f.setCompactPills(true);
                o2a o2aVar2 = new o2a(this, t4bVar.getParentActivity());
                sh1Var.f.setDelegate(new tq9(this, (byte) 17));
                o2aVar2.addView(sh1Var.f, g2i.c(48.0f, -2));
                o2aVar = o2aVar2;
                break;
            default:
                scg.a();
                return null;
        }
        return zo6.j(o2aVar, o2aVar, -1, -2);
    }
}
