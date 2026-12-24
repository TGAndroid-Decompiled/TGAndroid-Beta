package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class en8 extends i9 {
    public boolean c;
    public final cb3 d;
    public final lwb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final hn8 s;
    public final boolean[] w;
    public final jn8 x;

    public en8(jn8 jn8Var, Context context, cb3 cb3Var, cb3 cb3Var2, lwb lwbVar, boolean z, boolean z2, boolean z3, Context context2, hn8 hn8Var, boolean[] zArr) {
        super(context, cb3Var, true);
        this.x = jn8Var;
        this.d = cb3Var2;
        this.e = lwbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = hn8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            cn.g3(new vm8(this, (byte) 3));
        }
        jn8 jn8Var = this.x;
        jn8Var.X0 = null;
        jn8Var.W0 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        in8 in8Var;
        boolean z2 = this.f;
        jn8 jn8Var = this.x;
        if (z2 && ((in8Var = jn8Var.s1) == null || in8Var.b == null)) {
            Context context = jn8Var.getContext();
            h09 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final ct4 ct4Var = new ct4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
            bb7 bb7Var = new bb7((byte) 26);
            c8[] c8VarArr = new c8[5];
            bb7Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            bb7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, xo6.M0(2131753710, null), false, null);
            c.setOnClickListener(new r90(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(cn.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (xo6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = cn.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            bb7Var.c = x7Var;
            x7Var.setMinimumWidth(cn.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new pc2(ct4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, mgf.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(cn.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (xo6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = cn.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, xo6.M0(2131744713, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ct4 ct4Var2 = ct4Var;
                    switch (b) {
                        case 0:
                            ct4Var2.j0(true, true, 0.2f);
                            return;
                        case 1:
                            ct4Var2.j0(true, true, 0.5f);
                            return;
                        case 2:
                            ct4Var2.j0(true, true, 1.0f);
                            return;
                        case 3:
                            ct4Var2.j0(true, true, 1.5f);
                            return;
                        default:
                            ct4Var2.j0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, xo6.M0(2131744716, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ct4 ct4Var2 = ct4Var;
                    switch (b) {
                        case 0:
                            ct4Var2.j0(true, true, 0.2f);
                            return;
                        case 1:
                            ct4Var2.j0(true, true, 0.5f);
                            return;
                        case 2:
                            ct4Var2.j0(true, true, 1.0f);
                            return;
                        case 3:
                            ct4Var2.j0(true, true, 1.5f);
                            return;
                        default:
                            ct4Var2.j0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, xo6.M0(2131744717, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ct4 ct4Var2 = ct4Var;
                    switch (b) {
                        case 0:
                            ct4Var2.j0(true, true, 0.2f);
                            return;
                        case 1:
                            ct4Var2.j0(true, true, 0.5f);
                            return;
                        case 2:
                            ct4Var2.j0(true, true, 1.0f);
                            return;
                        case 3:
                            ct4Var2.j0(true, true, 1.5f);
                            return;
                        default:
                            ct4Var2.j0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232385, xo6.M0(2131744720, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ct4 ct4Var2 = ct4Var;
                    switch (b) {
                        case 0:
                            ct4Var2.j0(true, true, 0.2f);
                            return;
                        case 1:
                            ct4Var2.j0(true, true, 0.5f);
                            return;
                        case 2:
                            ct4Var2.j0(true, true, 1.0f);
                            return;
                        case 3:
                            ct4Var2.j0(true, true, 1.5f);
                            return;
                        default:
                            ct4Var2.j0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232389, xo6.M0(2131744714, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ct4 ct4Var2 = ct4Var;
                    switch (b) {
                        case 0:
                            ct4Var2.j0(true, true, 0.2f);
                            return;
                        case 1:
                            ct4Var2.j0(true, true, 0.5f);
                            return;
                        case 2:
                            ct4Var2.j0(true, true, 1.0f);
                            return;
                        case 3:
                            ct4Var2.j0(true, true, 1.5f);
                            return;
                        default:
                            ct4Var2.j0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            jn8Var.g3 = bb7Var;
            bb7Var.G0(true, lwb.E1);
            Context context2 = jn8Var.getContext();
            cb3 cb3Var = this.d;
            c8 c8Var = new c8(0, cb3Var, context2, false, false);
            jn8Var.h3 = c8Var;
            c8Var.k(xo6.M0(2131744721, null), 2131232383, null);
            jn8Var.a1(true);
            jn8Var.h3.setMinimumWidth(cn.M(196.0f));
            jn8Var.h3.setRightIcon(2131232074);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(jn8Var.h3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) jn8Var.h3.getLayoutParams();
            if (xo6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = cn.M(48.0f);
            jn8Var.h3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) jn8Var.g3.b);
            c8 c8Var2 = jn8Var.h3;
            c8Var2.T = new ym8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new zm8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(l8c.B8, cb3Var, jn8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, mgf.o(-1, 8));
                return;
            }
            return;
        }
        jn8Var.g3 = null;
        jn8Var.h3 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat N0;
        jn8 jn8Var = this.x;
        if (jn8Var.h1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (N0 = pq7.v1(jn8Var.g2).N0(Long.valueOf(-jn8Var.f1))) != null) {
            TLRPC.ChatFull O0 = pq7.v1(jn8Var.g2).O0(N0.id);
            if (O0 == null) {
                O0 = et7.a0(jn8Var.g2).H0(N0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (O0 != null && O0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232393, xo6.M0(2131742985, null), false, this.d).setOnClickListener(new xh(this, storyItem, this.e, N0, (byte) 14));
            }
        }
    }
}
