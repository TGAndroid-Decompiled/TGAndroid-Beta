package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class r88 extends f9 {
    public boolean c;
    public final f73 d;
    public final lfb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final v88 s;
    public final boolean[] w;
    public final x88 x;

    public r88(x88 x88Var, Context context, f73 f73Var, f73 f73Var2, lfb lfbVar, boolean z, boolean z2, boolean z3, Context context2, v88 v88Var, boolean[] zArr) {
        super(context, f73Var, true);
        this.x = x88Var;
        this.d = f73Var2;
        this.e = lfbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = v88Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r88.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            hm.c3(new i88(this, (byte) 3));
        }
        x88 x88Var = this.x;
        x88Var.j1 = null;
        x88Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        w88 w88Var;
        boolean z2 = this.f;
        x88 x88Var = this.x;
        if (z2 && ((w88Var = x88Var.E1) == null || w88Var.b == null)) {
            Context context = x88Var.getContext();
            rl8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final do4 do4Var = new do4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
            oz6 oz6Var = new oz6((byte) 22);
            a8[] a8VarArr = new a8[5];
            oz6Var.d = a8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            oz6Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232063, nd6.M0(2131753717, null), false, null);
            c.setOnClickListener(new x70(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(hm.L(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (nd6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = hm.L(8.0f);
            b6Var.setLayoutParams(layoutParams);
            v7 v7Var = new v7(context, null);
            oz6Var.c = v7Var;
            v7Var.setMinimumWidth(hm.L(196.0f));
            v7Var.setDrawShadow(false);
            v7Var.setBackgroundColor(-14540254);
            v7Var.setTextColor(-1);
            v7Var.setOnValueChange(new q92(do4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, dve.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(hm.L(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (nd6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = hm.L(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232375, nd6.M0(2131744888, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do4 do4Var2 = do4Var;
                    switch (b) {
                        case 0:
                            do4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            do4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            do4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            do4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            do4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            a8VarArr[0] = c2;
            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232379, nd6.M0(2131744891, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do4 do4Var2 = do4Var;
                    switch (b) {
                        case 0:
                            do4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            do4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            do4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            do4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            do4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            a8VarArr[1] = c3;
            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, nd6.M0(2131744892, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do4 do4Var2 = do4Var;
                    switch (b) {
                        case 0:
                            do4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            do4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            do4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            do4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            do4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            a8VarArr[2] = c4;
            a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232376, nd6.M0(2131744895, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do4 do4Var2 = do4Var;
                    switch (b) {
                        case 0:
                            do4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            do4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            do4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            do4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            do4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            a8VarArr[3] = c5;
            a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, nd6.M0(2131744889, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    do4 do4Var2 = do4Var;
                    switch (b) {
                        case 0:
                            do4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            do4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            do4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            do4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            do4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            a8VarArr[4] = c6;
            x88Var.s3 = oz6Var;
            oz6Var.A0(true, lfb.B1);
            Context context2 = x88Var.getContext();
            f73 f73Var = this.d;
            a8 a8Var = new a8(0, f73Var, context2, false, false);
            x88Var.t3 = a8Var;
            a8Var.j(nd6.M0(2131744896, null), 2131232374, null);
            x88Var.g1(true);
            x88Var.t3.setMinimumWidth(hm.L(196.0f));
            x88Var.t3.setRightIcon(2131232065);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(x88Var.t3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) x88Var.t3.getLayoutParams();
            if (nd6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = hm.L(48.0f);
            x88Var.t3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) x88Var.s3.b);
            a8 a8Var2 = x88Var.t3;
            a8Var2.Q = new l88(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            a8Var2.setOnClickListener(new m88(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                j8 j8Var = new j8(brb.H8, f73Var, x88Var.getContext());
                j8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, dve.o(-1, 8));
                return;
            }
            return;
        }
        x88Var.s3 = null;
        x88Var.t3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat N0;
        x88 x88Var = this.x;
        if (x88Var.t1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (N0 = ye7.t1(x88Var.s2).N0(Long.valueOf(-x88Var.r1))) != null) {
            TLRPC.ChatFull O0 = ye7.t1(x88Var.s2).O0(N0.id);
            if (O0 == null) {
                O0 = nh7.a0(x88Var.s2).F0(N0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (O0 != null && O0.can_view_stats) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232384, nd6.M0(2131743162, null), false, this.d).setOnClickListener(new ch(this, storyItem, this.e, N0, (byte) 13));
            }
        }
    }
}
