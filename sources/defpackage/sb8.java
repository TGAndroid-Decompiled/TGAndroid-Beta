package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class sb8 extends i9 {
    public boolean c;
    public final j63 d;
    public final efb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final vb8 s;
    public final boolean[] w;
    public final xb8 x;

    public sb8(xb8 xb8Var, Context context, j63 j63Var, j63 j63Var2, efb efbVar, boolean z, boolean z2, boolean z3, Context context2, vb8 vb8Var, boolean[] zArr) {
        super(context, j63Var, true);
        this.x = xb8Var;
        this.d = j63Var2;
        this.e = efbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = vb8Var;
        this.w = zArr;
    }

    @Override
    public final void k(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb8.k(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void l() {
        if (!this.c && !this.w[0]) {
            pm.h3(new jb8(this, (byte) 3));
        }
        xb8 xb8Var = this.x;
        xb8Var.X0 = null;
        xb8Var.W0 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        wb8 wb8Var;
        boolean z2 = this.f;
        xb8 xb8Var = this.x;
        if (z2 && ((wb8Var = xb8Var.s1) == null || wb8Var.b == null)) {
            Context context = xb8Var.getContext();
            no8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final oj3 oj3Var = new oj3(this, actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 26);
            oh2 oh2Var = new oh2((byte) 0, false);
            c8[] c8VarArr = new c8[5];
            oh2Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            oh2Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, rf6.M0(2131753710, null), false, null);
            c.setOnClickListener(new u80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View c6Var = new c6(context, (byte) 10);
            c6Var.setMinimumWidth(pm.M(196.0f));
            c6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(c6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c6Var.getLayoutParams();
            if (rf6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = pm.M(8.0f);
            c6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            oh2Var.c = x7Var;
            x7Var.setMinimumWidth(pm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new z82(oj3Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, g2i.o(-1, 44));
            View c6Var2 = new c6(context, (byte) 11);
            c6Var2.setMinimumWidth(pm.M(196.0f));
            c6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(c6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) c6Var2.getLayoutParams();
            if (rf6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = pm.M(8.0f);
            c6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, rf6.M0(2131744681, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oj3 oj3Var2 = oj3Var;
                    switch (b) {
                        case 0:
                            oj3Var2.p(true, true, 0.2f);
                            return;
                        case 1:
                            oj3Var2.p(true, true, 0.5f);
                            return;
                        case 2:
                            oj3Var2.p(true, true, 1.0f);
                            return;
                        case 3:
                            oj3Var2.p(true, true, 1.5f);
                            return;
                        default:
                            oj3Var2.p(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, rf6.M0(2131744684, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oj3 oj3Var2 = oj3Var;
                    switch (b) {
                        case 0:
                            oj3Var2.p(true, true, 0.2f);
                            return;
                        case 1:
                            oj3Var2.p(true, true, 0.5f);
                            return;
                        case 2:
                            oj3Var2.p(true, true, 1.0f);
                            return;
                        case 3:
                            oj3Var2.p(true, true, 1.5f);
                            return;
                        default:
                            oj3Var2.p(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, rf6.M0(2131744685, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oj3 oj3Var2 = oj3Var;
                    switch (b) {
                        case 0:
                            oj3Var2.p(true, true, 0.2f);
                            return;
                        case 1:
                            oj3Var2.p(true, true, 0.5f);
                            return;
                        case 2:
                            oj3Var2.p(true, true, 1.0f);
                            return;
                        case 3:
                            oj3Var2.p(true, true, 1.5f);
                            return;
                        default:
                            oj3Var2.p(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232385, rf6.M0(2131744688, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oj3 oj3Var2 = oj3Var;
                    switch (b) {
                        case 0:
                            oj3Var2.p(true, true, 0.2f);
                            return;
                        case 1:
                            oj3Var2.p(true, true, 0.5f);
                            return;
                        case 2:
                            oj3Var2.p(true, true, 1.0f);
                            return;
                        case 3:
                            oj3Var2.p(true, true, 1.5f);
                            return;
                        default:
                            oj3Var2.p(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232389, rf6.M0(2131744682, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    oj3 oj3Var2 = oj3Var;
                    switch (b) {
                        case 0:
                            oj3Var2.p(true, true, 0.2f);
                            return;
                        case 1:
                            oj3Var2.p(true, true, 0.5f);
                            return;
                        case 2:
                            oj3Var2.p(true, true, 1.0f);
                            return;
                        case 3:
                            oj3Var2.p(true, true, 1.5f);
                            return;
                        default:
                            oj3Var2.p(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            xb8Var.g3 = oh2Var;
            oh2Var.N(true, efb.E1);
            Context context2 = xb8Var.getContext();
            j63 j63Var = this.d;
            c8 c8Var = new c8(0, j63Var, context2, false, false);
            xb8Var.h3 = c8Var;
            c8Var.k(rf6.M0(2131744689, null), 2131232383, null);
            xb8Var.a1(true);
            xb8Var.h3.setMinimumWidth(pm.M(196.0f));
            xb8Var.h3.setRightIcon(2131232074);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(xb8Var.h3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) xb8Var.h3.getLayoutParams();
            if (rf6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = pm.M(48.0f);
            xb8Var.h3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) xb8Var.g3.b);
            c8 c8Var2 = xb8Var.h3;
            c8Var2.T = new mb8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new nb8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(ave.B8, j63Var, xb8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, g2i.o(-1, 8));
                return;
            }
            return;
        }
        xb8Var.g3 = null;
        xb8Var.h3 = null;
    }

    public final void u(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, e0d e0dVar) {
        iqb O0;
        xb8 xb8Var = this.x;
        if (xb8Var.h1 && e0dVar != null && !(e0dVar.media instanceof ngc) && (O0 = gg7.w1(xb8Var.g2).O0(Long.valueOf(-xb8Var.f1))) != null) {
            lqb P0 = gg7.w1(xb8Var.g2).P0(O0.id);
            if (P0 == null) {
                P0 = wi7.c0(xb8Var.g2).J0(O0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232393, rf6.M0(2131742951, null), false, this.d).setOnClickListener(new vh(this, e0dVar, this.e, O0, (byte) 14));
            }
        }
    }
}
