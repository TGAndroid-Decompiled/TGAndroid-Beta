package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rc8 extends g9 {
    public boolean c;
    public final w73 d;
    public final ujb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final uc8 s;
    public final boolean[] w;
    public final wc8 x;

    public rc8(wc8 wc8Var, Context context, w73 w73Var, w73 w73Var2, ujb ujbVar, boolean z, boolean z2, boolean z3, Context context2, uc8 uc8Var, boolean[] zArr) {
        super(context, w73Var, true);
        this.x = wc8Var;
        this.d = w73Var2;
        this.e = ujbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = uc8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            pl.e3(new ic8(this, (byte) 3));
        }
        wc8 wc8Var = this.x;
        wc8Var.n1 = null;
        wc8Var.m1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        vc8 vc8Var;
        boolean z2 = this.f;
        wc8 wc8Var = this.x;
        if (z2 && ((vc8Var = wc8Var.I1) == null || vc8Var.b == null)) {
            Context context = wc8Var.getContext();
            up8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final cq4 cq4Var = new cq4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
            z17 z17Var = new z17((byte) 22);
            b8[] b8VarArr = new b8[5];
            z17Var.d = b8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            z17Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, ag6.M0(2131753741, null), false, null);
            c.setOnClickListener(new v70(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(pl.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (ag6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = pl.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            w7 w7Var = new w7(context, null);
            z17Var.c = w7Var;
            w7Var.setMinimumWidth(pl.M(196.0f));
            w7Var.setDrawShadow(false);
            w7Var.setBackgroundColor(-14540254);
            w7Var.setTextColor(-1);
            w7Var.setOnValueChange(new ba2(cq4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(w7Var, j0f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(pl.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (ag6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = pl.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232377, ag6.M0(2131744861, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cq4 cq4Var2 = cq4Var;
                    switch (b) {
                        case 0:
                            cq4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            cq4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            cq4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            cq4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            cq4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            b8VarArr[0] = c2;
            b8 c3 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232381, ag6.M0(2131744864, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cq4 cq4Var2 = cq4Var;
                    switch (b) {
                        case 0:
                            cq4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            cq4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            cq4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            cq4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            cq4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            b8VarArr[1] = c3;
            b8 c4 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, ag6.M0(2131744865, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cq4 cq4Var2 = cq4Var;
                    switch (b) {
                        case 0:
                            cq4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            cq4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            cq4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            cq4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            cq4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            b8VarArr[2] = c4;
            b8 c5 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, ag6.M0(2131744868, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cq4 cq4Var2 = cq4Var;
                    switch (b) {
                        case 0:
                            cq4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            cq4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            cq4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            cq4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            cq4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            b8VarArr[3] = c5;
            b8 c6 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, ag6.M0(2131744862, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cq4 cq4Var2 = cq4Var;
                    switch (b) {
                        case 0:
                            cq4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            cq4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            cq4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            cq4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            cq4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            b8VarArr[4] = c6;
            wc8Var.w3 = z17Var;
            z17Var.E0(true, ujb.B1);
            Context context2 = wc8Var.getContext();
            w73 w73Var = this.d;
            b8 b8Var = new b8(0, w73Var, context2, false, false);
            wc8Var.x3 = b8Var;
            b8Var.j(ag6.M0(2131744869, null), 2131232376, null);
            wc8Var.i1(true);
            wc8Var.x3.setMinimumWidth(pl.M(196.0f));
            wc8Var.x3.setRightIcon(2131232067);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(wc8Var.x3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) wc8Var.x3.getLayoutParams();
            if (ag6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = pl.M(48.0f);
            wc8Var.x3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) wc8Var.w3.b);
            b8 b8Var2 = wc8Var.x3;
            b8Var2.Q = new lc8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            b8Var2.setOnClickListener(new mc8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                k8 k8Var = new k8(lvb.H8, w73Var, wc8Var.getContext());
                k8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var, j0f.o(-1, 8));
                return;
            }
            return;
        }
        wc8Var.w3 = null;
        wc8Var.x3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        wc8 wc8Var = this.x;
        if (wc8Var.x1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = kh7.s1(wc8Var.w2).M0(Long.valueOf(-wc8Var.v1))) != null) {
            TLRPC.ChatFull N0 = kh7.s1(wc8Var.w2).N0(M0.id);
            if (N0 == null) {
                N0 = ak7.a0(wc8Var.w2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232386, ag6.M0(2131743135, null), false, this.d).setOnClickListener(new kg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
