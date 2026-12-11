package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ud8 extends h9 {
    public boolean c;
    public final e83 d;
    public final ukb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final xd8 s;
    public final boolean[] w;
    public final zd8 x;

    public ud8(zd8 zd8Var, Context context, e83 e83Var, e83 e83Var2, ukb ukbVar, boolean z, boolean z2, boolean z3, Context context2, xd8 xd8Var, boolean[] zArr) {
        super(context, e83Var, true);
        this.x = zd8Var;
        this.d = e83Var2;
        this.e = ukbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = xd8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            am.f3(new kd8(this, (byte) 3));
        }
        zd8 zd8Var = this.x;
        zd8Var.T0 = null;
        zd8Var.S0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        yd8 yd8Var;
        boolean z2 = this.f;
        zd8 zd8Var = this.x;
        if (z2 && ((yd8Var = zd8Var.o1) == null || yd8Var.b == null)) {
            Context context = zd8Var.getContext();
            xq8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final it4 it4Var = new it4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
            x27 x27Var = new x27((byte) 22);
            c8[] c8VarArr = new c8[5];
            x27Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            x27Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232067, jh6.M0(2131753742, null), false, null);
            c.setOnClickListener(new f80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(am.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (jh6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = am.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            x27Var.c = x7Var;
            x7Var.setMinimumWidth(am.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new ia2(it4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, b1f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(am.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (jh6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = am.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232379, jh6.M0(2131744839, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    it4 it4Var2 = it4Var;
                    switch (b) {
                        case 0:
                            it4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            it4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            it4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            it4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            it4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, jh6.M0(2131744842, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    it4 it4Var2 = it4Var;
                    switch (b) {
                        case 0:
                            it4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            it4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            it4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            it4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            it4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, jh6.M0(2131744843, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    it4 it4Var2 = it4Var;
                    switch (b) {
                        case 0:
                            it4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            it4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            it4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            it4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            it4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, jh6.M0(2131744846, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    it4 it4Var2 = it4Var;
                    switch (b) {
                        case 0:
                            it4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            it4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            it4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            it4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            it4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, jh6.M0(2131744840, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    it4 it4Var2 = it4Var;
                    switch (b) {
                        case 0:
                            it4Var2.H(true, true, 0.2f);
                            return;
                        case 1:
                            it4Var2.H(true, true, 0.5f);
                            return;
                        case 2:
                            it4Var2.H(true, true, 1.0f);
                            return;
                        case 3:
                            it4Var2.H(true, true, 1.5f);
                            return;
                        default:
                            it4Var2.H(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            zd8Var.c3 = x27Var;
            x27Var.C0(true, ukb.B1);
            Context context2 = zd8Var.getContext();
            e83 e83Var = this.d;
            c8 c8Var = new c8(0, e83Var, context2, false, false);
            zd8Var.d3 = c8Var;
            c8Var.k(jh6.M0(2131744847, null), 2131232378, null);
            zd8Var.a1(true);
            zd8Var.d3.setMinimumWidth(am.M(196.0f));
            zd8Var.d3.setRightIcon(2131232069);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(zd8Var.d3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) zd8Var.d3.getLayoutParams();
            if (jh6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = am.M(48.0f);
            zd8Var.d3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) zd8Var.c3.b);
            c8 c8Var2 = zd8Var.d3;
            c8Var2.Q = new od8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new pd8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(jwb.H8, e83Var, zd8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, b1f.o(-1, 8));
                return;
            }
            return;
        }
        zd8Var.c3 = null;
        zd8Var.d3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        zd8 zd8Var = this.x;
        if (zd8Var.d1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = li7.s1(zd8Var.c2).M0(Long.valueOf(-zd8Var.b1))) != null) {
            TLRPC.ChatFull N0 = li7.s1(zd8Var.c2).N0(M0.id);
            if (N0 == null) {
                N0 = zk7.a0(zd8Var.c2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232388, jh6.M0(2131743113, null), false, this.d).setOnClickListener(new vg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
