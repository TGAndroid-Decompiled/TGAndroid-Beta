package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class iy0 implements lw0 {
    public boolean a;
    public final Context b;
    public final ule c;
    public final ny0 d;

    public iy0(ny0 ny0Var, Context context, ule uleVar) {
        this.d = ny0Var;
        this.b = context;
        this.c = uleVar;
    }

    @Override
    public final qt0 F0() {
        ny0 ny0Var = this.d;
        if (ny0Var.G0 == null) {
            qt0 qt0Var = new qt0(this.b);
            ny0Var.G0 = qt0Var;
            qt0Var.k = ny0Var.H.getWebView();
        }
        return ny0Var.G0;
    }

    @Override
    public final void H() {
        y0();
    }

    @Override
    public final void N(boolean z) {
        this.d.w0 = z;
    }

    @Override
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
        ny0 ny0Var = this.d;
        jy0 jy0Var = ny0Var.q0;
        ?? obj = new Object();
        obj.a = z;
        obj.b = z2;
        obj.c = z3;
        obj.d = z4;
        obj.e = str;
        obj.f = j;
        obj.g = i;
        obj.h = i2;
        obj.i = str2;
        int totalHeight = jy0Var.getTotalHeight();
        jy0Var.e.d = obj;
        vq0.b(jy0Var.f[1].l, obj, true);
        jy0Var.invalidate();
        if (totalHeight != jy0Var.getTotalHeight() && jy0Var.r != null) {
            int totalHeight2 = jy0Var.getTotalHeight();
            Runnable runnable = jy0Var.r;
            if (totalHeight < totalHeight2) {
                nm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ny0Var.i0) {
            ny0Var.I();
            ny0Var.L();
        }
    }

    @Override
    public final void Q(int i) {
        this.d.A(i, true);
    }

    @Override
    public final void Z(boolean z) {
        this.d.t(z);
    }

    @Override
    public final void g() {
        ny0 ny0Var = this.d;
        k2d b2 = mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
        c57 c57Var = new c57((byte) 10, false);
        c57Var.b = new gy0(this, (byte) 0);
        o41 V = new v41(ny0Var.u0, ny0Var.J).V(Arrays.asList(b2), nm.X2(fj6.a0(null, null, 2131753042, faf.r(b2))), null, c57Var);
        V.j = 5000;
        V.k(true);
    }

    @Override
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        ny0 ny0Var = this.d;
        jy0 jy0Var = ny0Var.q0;
        ?? obj = new Object();
        obj.a = z;
        obj.b = z2;
        obj.c = z3;
        obj.d = z4;
        obj.e = str;
        obj.f = j;
        obj.g = i;
        obj.h = i2;
        obj.i = null;
        int totalHeight = jy0Var.getTotalHeight();
        jy0Var.e.c = obj;
        tq0[] tq0VarArr = jy0Var.f;
        tq0VarArr[0].l.a();
        if (obj.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) obj.e);
            spannableStringBuilder.setSpan(new nn(obj.f, 1.4f, tq0VarArr[0].l.a.getFontMetricsInt()), 0, 1, 33);
            tq0VarArr[0].l.t(spannableStringBuilder, true, true);
        } else {
            tq0VarArr[0].l.t(obj.e, true, true);
        }
        jy0Var.invalidate();
        if (totalHeight != jy0Var.getTotalHeight() && jy0Var.r != null) {
            int totalHeight2 = jy0Var.getTotalHeight();
            Runnable runnable = jy0Var.r;
            if (totalHeight < totalHeight2) {
                nm.i3(runnable, 200L);
            } else {
                runnable.run();
            }
        }
        if (ny0Var.i0) {
            ny0Var.I();
            ny0Var.L();
        }
    }

    @Override
    public final void i0(int i) {
        this.d.D(i, true);
    }

    @Override
    public final void j() {
        this.d.m(true);
    }

    @Override
    public final void j0() {
        ey0 ey0Var = this.d.x;
        if (ey0Var.c) {
            return;
        }
        ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
    }

    @Override
    public final void k(c7c c7cVar, String str, TLObject tLObject) {
        ny0 ny0Var = this.d;
        ey0 ey0Var = ny0Var.x;
        my0 my0Var = ny0Var.f;
        e lastFragment = ((LaunchActivity) ny0Var.p0).O().getLastFragment();
        m mVar = null;
        if (tLObject instanceof vhd) {
            nm.x1(my0Var);
            ze zeVar = new ze(3, null, ny0Var.getContext());
            zeVar.r(150L);
            h7b.v(ny0Var.L, false).X(null, c7cVar, (vhd) tLObject, new ce(zeVar, (byte) 4), new x0(this, str, (byte) 9));
            return;
        }
        if (tLObject instanceof shd) {
            shd shdVar = (shd) tLObject;
            mk7.w1(ny0Var.L).o4(shdVar.users, false);
            mVar = new m(shdVar, null, str, lastFragment);
        } else if (tLObject instanceof whd) {
            mVar = new m((whd) tLObject);
        }
        if (mVar != null) {
            ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
            nm.x1(my0Var);
            x48 x48Var = new x48(this.b);
            x48Var.show();
            mVar.d1 = new ag(this, x48Var, str, (byte) 7);
            mVar.c1 = this.c;
            x48Var.c(mVar);
        }
    }

    @Override
    public final void k0(boolean z) {
        this.d.g0 = z;
    }

    @Override
    public final void l() {
        ny0 ny0Var = this.d;
        if (ny0Var.I0 != null) {
            oz0 P = LaunchActivity.N1.P();
            if (P != null) {
                P.e(ny0Var.I0);
            }
            ny0Var.I0 = null;
        }
    }

    @Override
    public final void l0(int i, int i2, boolean z) {
        ny0 ny0Var = this.d;
        ny0Var.z0 = i;
        ny0Var.y(i2, z, true);
    }

    @Override
    public final void m(TLRPC.Document document) {
        ny0 ny0Var = this.d;
        new v41(ny0Var.u0, ny0Var.J).q(document, fj6.M0(2131753030, null)).k(true);
    }

    @Override
    public final void p(String str) {
        ny0 ny0Var = this.d;
        if (!ny0Var.o() && ny0Var.O == 0 && !this.a) {
            this.a = true;
            ?? tLMethod = new TLMethod();
            tLMethod.bot = mk7.w1(ny0Var.L).s1(ny0Var.M);
            tLMethod.random_id = Utilities.b.nextLong();
            tLMethod.button_text = ny0Var.R;
            tLMethod.data = str;
            ConnectionsManager.getInstance(ny0Var.L).sendRequest(tLMethod, new hy0(this, (byte) 0));
        }
    }

    @Override
    public final void s(ArrayList arrayList) {
        String G;
        int size = arrayList.size();
        ny0 ny0Var = this.d;
        if (size == 1) {
            G = fj6.a0(null, null, 2131752916, mk7.w1(ny0Var.L).E1(((Long) arrayList.get(0)).longValue(), false));
        } else {
            G = fj6.G(arrayList.size(), "BotSharedToMany", new Object[0]);
        }
        new v41(ny0Var.u0, ny0Var.J).Q(2131624029, 36, nm.X2(G)).k(true);
    }

    @Override
    public final void u(k2d k2dVar, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        ny0 ny0Var = this.d;
        if (isEmpty) {
            Activity activity = ny0Var.p0;
            if (activity instanceof LaunchActivity) {
                e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                if (lastFragment instanceof yv1) {
                    ts1 ts1Var = ((yv1) lastFragment).e0;
                    ts1Var.setFieldText("@" + faf.p(k2dVar) + " " + str);
                    ny0Var.m(false);
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        an3 an3Var = new an3(bundle);
        nm.x1(ny0Var.f);
        x48 x48Var = new x48(this.b);
        an3Var.H2 = new yu((Object) this, (Object) k2dVar, (Object) x48Var, str, (byte) 2);
        x48Var.show();
        x48Var.c(an3Var);
    }

    @Override
    public final void u0(boolean z) {
        ny0 ny0Var = this.d;
        ule uleVar = ny0Var.J;
        FrameLayout frameLayout = ny0Var.u0;
        k2d b2 = mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
        if (z) {
            c57 c57Var = new c57((byte) 10, false);
            fj6.M0(2131743300, null);
            c57Var.b = new gy0(this, (byte) 1);
            o41 V = new v41(frameLayout, uleVar).V(Arrays.asList(b2), nm.X2(fj6.a0(null, null, 2131753000, faf.r(b2))), null, c57Var);
            V.j = 5000;
            V.k(true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        zt6.v(null, null, 2131753002, new Object[]{faf.r(b2)}, spannableStringBuilder);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) nm.I2(nm.m2(fj6.M0(2131753001, null), new gy0(this, (byte) 2)), true));
        o41 P = new v41(frameLayout, uleVar).P(2131624012, spannableStringBuilder);
        P.j = 5000;
        P.k(true);
    }

    @Override
    public final String v(boolean z, boolean z2) {
        ny0 ny0Var = this.d;
        boolean z3 = ny0Var.i0;
        if (z3 == z) {
            if (!z3) {
                return null;
            }
            return "ALREADY_FULLSCREEN";
        }
        ny0Var.C(z, true, z2);
        return null;
    }

    @Override
    public final void v0(int i) {
        i0(i);
    }

    @Override
    public final void w0(boolean z) {
        ey0 ey0Var = this.d.x;
        if (ey0Var != null) {
            ey0Var.setAllowSwipes(z);
        }
    }

    @Override
    public final boolean x() {
        ny0 ny0Var = this.d;
        if (!ny0Var.o()) {
            if (zz6.e0(ny0Var.L).m(ny0Var.M) || mk7.w1(ny0Var.L).Y3.contains(Long.valueOf(ny0Var.M))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void y0() {
        this.d.m(false);
    }

    @Override
    public final void z(boolean z) {
        int i;
        ny0 ny0Var = this.d;
        ImageView backButton = ny0Var.b0.getBackButton();
        ny0Var.B0 = z;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        nm.Q3(backButton, i);
        ur0 ur0Var = ny0Var.r0;
        if (ur0Var != null) {
            ur0Var.O = z;
            ur0Var.invalidate();
        }
    }

    @Override
    public final void X(int i, boolean z) {
    }
}
