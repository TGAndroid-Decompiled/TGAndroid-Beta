package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class af8 extends i9 {
    public boolean c;
    public final s83 d;
    public final qmb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final df8 s;
    public final boolean[] w;
    public final ff8 x;

    public af8(ff8 ff8Var, Context context, s83 s83Var, s83 s83Var2, qmb qmbVar, boolean z, boolean z2, boolean z3, Context context2, df8 df8Var, boolean[] zArr) {
        super(context, s83Var, true);
        this.x = ff8Var;
        this.d = s83Var2;
        this.e = qmbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = df8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.f3(new re8(this, (byte) 3));
        }
        ff8 ff8Var = this.x;
        ff8Var.U0 = null;
        ff8Var.T0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        ef8 ef8Var;
        boolean z2 = this.f;
        ff8 ff8Var = this.x;
        if (z2 && ((ef8Var = ff8Var.p1) == null || ef8Var.b == null)) {
            Context context = ff8Var.getContext();
            bs8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final yt4 yt4Var = new yt4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
            w37 w37Var = new w37((byte) 22);
            c8[] c8VarArr = new c8[5];
            w37Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            w37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232067, ii6.M0(2131753742, null), false, null);
            c.setOnClickListener(new g80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(bm.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (ii6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = bm.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            w37Var.c = x7Var;
            x7Var.setMinimumWidth(bm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new la2(yt4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, j3f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(bm.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (ii6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = bm.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232379, ii6.M0(2131744823, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, ii6.M0(2131744826, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, ii6.M0(2131744827, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, ii6.M0(2131744830, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, ii6.M0(2131744824, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            ff8Var.d3 = w37Var;
            w37Var.x0(true, qmb.B1);
            Context context2 = ff8Var.getContext();
            s83 s83Var = this.d;
            c8 c8Var = new c8(0, s83Var, context2, false, false);
            ff8Var.e3 = c8Var;
            c8Var.k(ii6.M0(2131744831, null), 2131232378, null);
            ff8Var.a1(true);
            ff8Var.e3.setMinimumWidth(bm.M(196.0f));
            ff8Var.e3.setRightIcon(2131232069);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ff8Var.e3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ff8Var.e3.getLayoutParams();
            if (ii6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = bm.M(48.0f);
            ff8Var.e3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) ff8Var.d3.b);
            c8 c8Var2 = ff8Var.e3;
            c8Var2.Q = new ue8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new ve8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(eyb.B8, s83Var, ff8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, j3f.o(-1, 8));
                return;
            }
            return;
        }
        ff8Var.d3 = null;
        ff8Var.e3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        ff8 ff8Var = this.x;
        if (ff8Var.e1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = mj7.s1(ff8Var.d2).M0(Long.valueOf(-ff8Var.c1))) != null) {
            TLRPC.ChatFull N0 = mj7.s1(ff8Var.d2).N0(M0.id);
            if (N0 == null) {
                N0 = am7.a0(ff8Var.d2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232388, ii6.M0(2131743097, null), false, this.d).setOnClickListener(new wg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
