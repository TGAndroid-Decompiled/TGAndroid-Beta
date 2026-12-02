package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class fp0 extends FrameLayout {
    public final ip0 a;

    public fp0(ip0 ip0Var, Activity activity) {
        super(activity);
        this.a = ip0Var;
        setWillNotDraw(false);
        gp0 gp0Var = new gp0(ip0Var, getContext());
        gp0 gp0Var2 = new gp0(ip0Var, getContext());
        gp0 gp0Var3 = new gp0(ip0Var, getContext());
        gp0Var.b(2131231088, pf6.M0(2131753649, null));
        gp0Var2.b(2131231121, pf6.M0(2131749316, null));
        gp0Var3.b(2131231131, pf6.M0(2131750787, null));
        gp0Var.setOnClickListener(new View.OnClickListener(this) {
            public final fp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                stb stbVar;
                byte b = r2;
                fp0 fp0Var = this.b;
                switch (b) {
                    case 0:
                        ip0 ip0Var2 = fp0Var.a;
                        long j = ip0Var2.S;
                        xh1 xh1Var = ip0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ip0Var2.U;
                        int i = j86.N2;
                        if (xh1Var != null && tL_premium_boostsStatus != null && ip0Var2.getParentActivity() != null) {
                            j86 j86Var = new j86(19, ip0Var2.getCurrentAccount(), ip0Var2.getResourceProvider(), ip0Var2.getParentActivity(), ip0Var2);
                            j86Var.m1(xh1Var);
                            j86Var.l1(tL_premium_boostsStatus, true);
                            j86Var.n1(j);
                            j86Var.X1 = null;
                            ip0Var2.showDialog(j86Var);
                            return;
                        }
                        return;
                    case 1:
                        ip0 ip0Var3 = fp0Var.a;
                        ip0Var3.y0(true);
                        long j2 = ip0Var3.S;
                        stbVar = ((e) ip0Var3).resourceProvider;
                        ao0.y0(ip0Var3, stbVar, j2, null);
                        ao0.k1.G0 = new o1(fp0Var, (byte) 5);
                        return;
                    default:
                        ip0 ip0Var4 = fp0Var.a;
                        j86 j86Var2 = new j86(31, ip0Var4.T, ip0Var4.getResourceProvider(), fp0Var.getContext(), ip0Var4);
                        j86Var2.l1(ip0Var4.U, true);
                        j86Var2.n1(ip0Var4.S);
                        ip0Var4.showDialog(j86Var2);
                        return;
                }
            }
        });
        gp0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final fp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                stb stbVar;
                byte b = r2;
                fp0 fp0Var = this.b;
                switch (b) {
                    case 0:
                        ip0 ip0Var2 = fp0Var.a;
                        long j = ip0Var2.S;
                        xh1 xh1Var = ip0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ip0Var2.U;
                        int i = j86.N2;
                        if (xh1Var != null && tL_premium_boostsStatus != null && ip0Var2.getParentActivity() != null) {
                            j86 j86Var = new j86(19, ip0Var2.getCurrentAccount(), ip0Var2.getResourceProvider(), ip0Var2.getParentActivity(), ip0Var2);
                            j86Var.m1(xh1Var);
                            j86Var.l1(tL_premium_boostsStatus, true);
                            j86Var.n1(j);
                            j86Var.X1 = null;
                            ip0Var2.showDialog(j86Var);
                            return;
                        }
                        return;
                    case 1:
                        ip0 ip0Var3 = fp0Var.a;
                        ip0Var3.y0(true);
                        long j2 = ip0Var3.S;
                        stbVar = ((e) ip0Var3).resourceProvider;
                        ao0.y0(ip0Var3, stbVar, j2, null);
                        ao0.k1.G0 = new o1(fp0Var, (byte) 5);
                        return;
                    default:
                        ip0 ip0Var4 = fp0Var.a;
                        j86 j86Var2 = new j86(31, ip0Var4.T, ip0Var4.getResourceProvider(), fp0Var.getContext(), ip0Var4);
                        j86Var2.l1(ip0Var4.U, true);
                        j86Var2.n1(ip0Var4.S);
                        ip0Var4.showDialog(j86Var2);
                        return;
                }
            }
        });
        gp0Var3.setOnClickListener(new View.OnClickListener(this) {
            public final fp0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                stb stbVar;
                byte b = r2;
                fp0 fp0Var = this.b;
                switch (b) {
                    case 0:
                        ip0 ip0Var2 = fp0Var.a;
                        long j = ip0Var2.S;
                        xh1 xh1Var = ip0Var2.V;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ip0Var2.U;
                        int i = j86.N2;
                        if (xh1Var != null && tL_premium_boostsStatus != null && ip0Var2.getParentActivity() != null) {
                            j86 j86Var = new j86(19, ip0Var2.getCurrentAccount(), ip0Var2.getResourceProvider(), ip0Var2.getParentActivity(), ip0Var2);
                            j86Var.m1(xh1Var);
                            j86Var.l1(tL_premium_boostsStatus, true);
                            j86Var.n1(j);
                            j86Var.X1 = null;
                            ip0Var2.showDialog(j86Var);
                            return;
                        }
                        return;
                    case 1:
                        ip0 ip0Var3 = fp0Var.a;
                        ip0Var3.y0(true);
                        long j2 = ip0Var3.S;
                        stbVar = ((e) ip0Var3).resourceProvider;
                        ao0.y0(ip0Var3, stbVar, j2, null);
                        ao0.k1.G0 = new o1(fp0Var, (byte) 5);
                        return;
                    default:
                        ip0 ip0Var4 = fp0Var.a;
                        j86 j86Var2 = new j86(31, ip0Var4.T, ip0Var4.getResourceProvider(), fp0Var.getContext(), ip0Var4);
                        j86Var2.l1(ip0Var4.U, true);
                        j86Var2.n1(ip0Var4.S);
                        ip0Var4.showDialog(j86Var2);
                        return;
                }
            }
        });
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(gp0Var, tye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        if (zg7.s1(ip0Var.T).l4.X1.f && ne2.N(ip0Var.j0)) {
            linearLayout.addView(gp0Var2, tye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(gp0Var3, tye.k(6.0f, 0.0f, 6.0f, 0.0f, -2, -2));
        addView(linearLayout, tye.d(-2, -2.0f, 1, 0.0f, 19.0f, 0.0f, 0.0f));
    }
}
