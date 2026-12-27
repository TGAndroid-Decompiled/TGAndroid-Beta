package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class an8 extends i9 {
    public boolean c;
    public final ua3 d;
    public final ewb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final dn8 s;
    public final boolean[] w;
    public final fn8 x;

    public an8(fn8 fn8Var, Context context, ua3 ua3Var, ua3 ua3Var2, ewb ewbVar, boolean z, boolean z2, boolean z3, Context context2, dn8 dn8Var, boolean[] zArr) {
        super(context, ua3Var, true);
        this.x = fn8Var;
        this.d = ua3Var2;
        this.e = ewbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = dn8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            an.h3(new rm8(this, (byte) 3));
        }
        fn8 fn8Var = this.x;
        fn8Var.X0 = null;
        fn8Var.W0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        en8 en8Var;
        boolean z2 = this.f;
        fn8 fn8Var = this.x;
        if (z2 && ((en8Var = fn8Var.s1) == null || en8Var.b == null)) {
            Context context = fn8Var.getContext();
            d09 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final us4 us4Var = new us4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
            ta7 ta7Var = new ta7((byte) 26);
            c8[] c8VarArr = new c8[5];
            ta7Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            ta7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, qo6.M0(2131753710, null), false, null);
            c.setOnClickListener(new p90(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 9);
            b6Var.setMinimumWidth(an.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (qo6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = an.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            ta7Var.c = x7Var;
            x7Var.setMinimumWidth(an.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new hc2(us4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, tzg.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 10);
            b6Var2.setMinimumWidth(an.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (qo6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = an.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, qo6.M0(2131744716, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    us4 us4Var2 = us4Var;
                    switch (b) {
                        case 0:
                            us4Var2.Z(true, true, 0.2f);
                            return;
                        case 1:
                            us4Var2.Z(true, true, 0.5f);
                            return;
                        case 2:
                            us4Var2.Z(true, true, 1.0f);
                            return;
                        case 3:
                            us4Var2.Z(true, true, 1.5f);
                            return;
                        default:
                            us4Var2.Z(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, qo6.M0(2131744719, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    us4 us4Var2 = us4Var;
                    switch (b) {
                        case 0:
                            us4Var2.Z(true, true, 0.2f);
                            return;
                        case 1:
                            us4Var2.Z(true, true, 0.5f);
                            return;
                        case 2:
                            us4Var2.Z(true, true, 1.0f);
                            return;
                        case 3:
                            us4Var2.Z(true, true, 1.5f);
                            return;
                        default:
                            us4Var2.Z(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, qo6.M0(2131744720, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    us4 us4Var2 = us4Var;
                    switch (b) {
                        case 0:
                            us4Var2.Z(true, true, 0.2f);
                            return;
                        case 1:
                            us4Var2.Z(true, true, 0.5f);
                            return;
                        case 2:
                            us4Var2.Z(true, true, 1.0f);
                            return;
                        case 3:
                            us4Var2.Z(true, true, 1.5f);
                            return;
                        default:
                            us4Var2.Z(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232385, qo6.M0(2131744723, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    us4 us4Var2 = us4Var;
                    switch (b) {
                        case 0:
                            us4Var2.Z(true, true, 0.2f);
                            return;
                        case 1:
                            us4Var2.Z(true, true, 0.5f);
                            return;
                        case 2:
                            us4Var2.Z(true, true, 1.0f);
                            return;
                        case 3:
                            us4Var2.Z(true, true, 1.5f);
                            return;
                        default:
                            us4Var2.Z(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232389, qo6.M0(2131744717, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    us4 us4Var2 = us4Var;
                    switch (b) {
                        case 0:
                            us4Var2.Z(true, true, 0.2f);
                            return;
                        case 1:
                            us4Var2.Z(true, true, 0.5f);
                            return;
                        case 2:
                            us4Var2.Z(true, true, 1.0f);
                            return;
                        case 3:
                            us4Var2.Z(true, true, 1.5f);
                            return;
                        default:
                            us4Var2.Z(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            fn8Var.g3 = ta7Var;
            ta7Var.I0(true, ewb.E1);
            Context context2 = fn8Var.getContext();
            ua3 ua3Var = this.d;
            c8 c8Var = new c8(0, ua3Var, context2, false, false);
            fn8Var.h3 = c8Var;
            c8Var.k(qo6.M0(2131744724, null), 2131232383, null);
            fn8Var.a1(true);
            fn8Var.h3.setMinimumWidth(an.M(196.0f));
            fn8Var.h3.setRightIcon(2131232074);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(fn8Var.h3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) fn8Var.h3.getLayoutParams();
            if (qo6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = an.M(48.0f);
            fn8Var.h3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) fn8Var.g3.b);
            c8 c8Var2 = fn8Var.h3;
            c8Var2.T = new um8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new vm8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(ord.B8, ua3Var, fn8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, tzg.o(-1, 8));
                return;
            }
            return;
        }
        fn8Var.g3 = null;
        fn8Var.h3 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat O0;
        fn8 fn8Var = this.x;
        if (fn8Var.h1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (O0 = kq7.w1(fn8Var.g2).O0(Long.valueOf(-fn8Var.f1))) != null) {
            TLRPC.ChatFull P0 = kq7.w1(fn8Var.g2).P0(O0.id);
            if (P0 == null) {
                P0 = at7.b0(fn8Var.g2).I0(O0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232393, qo6.M0(2131742988, null), false, this.d).setOnClickListener(new wh(this, storyItem, this.e, O0, (byte) 14));
            }
        }
    }
}
