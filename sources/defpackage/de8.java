package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class de8 extends h9 {
    public boolean c;
    public final g83 d;
    public final zkb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final ge8 s;
    public final boolean[] w;
    public final ie8 x;

    public de8(ie8 ie8Var, Context context, g83 g83Var, g83 g83Var2, zkb zkbVar, boolean z, boolean z2, boolean z3, Context context2, ge8 ge8Var, boolean[] zArr) {
        super(context, g83Var, true);
        this.x = ie8Var;
        this.d = g83Var2;
        this.e = zkbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = ge8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.f3(new td8(this, (byte) 3));
        }
        ie8 ie8Var = this.x;
        ie8Var.T0 = null;
        ie8Var.S0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        he8 he8Var;
        boolean z2 = this.f;
        ie8 ie8Var = this.x;
        if (z2 && ((he8Var = ie8Var.o1) == null || he8Var.b == null)) {
            Context context = ie8Var.getContext();
            hr8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final kt4 kt4Var = new kt4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
            j37 j37Var = new j37((byte) 22);
            c8[] c8VarArr = new c8[5];
            j37Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            j37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232067, kh6.M0(2131753741, null), false, null);
            c.setOnClickListener(new f80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(bm.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (kh6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = bm.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            j37Var.c = x7Var;
            x7Var.setMinimumWidth(bm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new ka2(kt4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, k1f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(bm.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (kh6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = bm.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232379, kh6.M0(2131744853, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kt4 kt4Var2 = kt4Var;
                    switch (b) {
                        case 0:
                            kt4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            kt4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            kt4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            kt4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            kt4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, kh6.M0(2131744856, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kt4 kt4Var2 = kt4Var;
                    switch (b) {
                        case 0:
                            kt4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            kt4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            kt4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            kt4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            kt4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, kh6.M0(2131744857, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kt4 kt4Var2 = kt4Var;
                    switch (b) {
                        case 0:
                            kt4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            kt4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            kt4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            kt4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            kt4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, kh6.M0(2131744860, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kt4 kt4Var2 = kt4Var;
                    switch (b) {
                        case 0:
                            kt4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            kt4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            kt4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            kt4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            kt4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, kh6.M0(2131744854, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kt4 kt4Var2 = kt4Var;
                    switch (b) {
                        case 0:
                            kt4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            kt4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            kt4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            kt4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            kt4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            ie8Var.c3 = j37Var;
            j37Var.E0(true, zkb.B1);
            Context context2 = ie8Var.getContext();
            g83 g83Var = this.d;
            c8 c8Var = new c8(0, g83Var, context2, false, false);
            ie8Var.d3 = c8Var;
            c8Var.k(kh6.M0(2131744861, null), 2131232378, null);
            ie8Var.a1(true);
            ie8Var.d3.setMinimumWidth(bm.M(196.0f));
            ie8Var.d3.setRightIcon(2131232069);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ie8Var.d3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ie8Var.d3.getLayoutParams();
            if (kh6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = bm.M(48.0f);
            ie8Var.d3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) ie8Var.c3.b);
            c8 c8Var2 = ie8Var.d3;
            c8Var2.Q = new xd8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new yd8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(nwb.H8, g83Var, ie8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, k1f.o(-1, 8));
                return;
            }
            return;
        }
        ie8Var.c3 = null;
        ie8Var.d3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        ie8 ie8Var = this.x;
        if (ie8Var.d1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = xi7.s1(ie8Var.c2).M0(Long.valueOf(-ie8Var.b1))) != null) {
            TLRPC.ChatFull N0 = xi7.s1(ie8Var.c2).N0(M0.id);
            if (N0 == null) {
                N0 = ml7.a0(ie8Var.c2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232388, kh6.M0(2131743127, null), false, this.d).setOnClickListener(new wg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
