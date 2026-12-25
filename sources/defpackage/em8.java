package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class em8 extends i9 {
    public boolean c;
    public final ab3 d;
    public final nvb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final hm8 s;
    public final boolean[] w;
    public final jm8 x;

    public em8(jm8 jm8Var, Context context, ab3 ab3Var, ab3 ab3Var2, nvb nvbVar, boolean z, boolean z2, boolean z3, Context context2, hm8 hm8Var, boolean[] zArr) {
        super(context, ab3Var, true);
        this.x = jm8Var;
        this.d = ab3Var2;
        this.e = nvbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = hm8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            cn.g3(new vl8(this, (byte) 3));
        }
        jm8 jm8Var = this.x;
        jm8Var.X0 = null;
        jm8Var.W0 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        im8 im8Var;
        boolean z2 = this.f;
        jm8 jm8Var = this.x;
        if (z2 && ((im8Var = jm8Var.s1) == null || im8Var.b == null)) {
            Context context = jm8Var.getContext();
            iz8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final at4 at4Var = new at4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
            ma7 ma7Var = new ma7((byte) 26);
            c8[] c8VarArr = new c8[5];
            ma7Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            ma7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, uo6.M0(2131753710, null), false, null);
            c.setOnClickListener(new r90(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(cn.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (uo6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = cn.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            ma7Var.c = x7Var;
            x7Var.setMinimumWidth(cn.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new nc2(at4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, eff.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(cn.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (uo6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = cn.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, uo6.M0(2131744716, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    at4 at4Var2 = at4Var;
                    switch (b) {
                        case 0:
                            at4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            at4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            at4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            at4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            at4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, uo6.M0(2131744719, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    at4 at4Var2 = at4Var;
                    switch (b) {
                        case 0:
                            at4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            at4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            at4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            at4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            at4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, uo6.M0(2131744720, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    at4 at4Var2 = at4Var;
                    switch (b) {
                        case 0:
                            at4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            at4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            at4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            at4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            at4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232385, uo6.M0(2131744723, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    at4 at4Var2 = at4Var;
                    switch (b) {
                        case 0:
                            at4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            at4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            at4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            at4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            at4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232389, uo6.M0(2131744717, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    at4 at4Var2 = at4Var;
                    switch (b) {
                        case 0:
                            at4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            at4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            at4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            at4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            at4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            jm8Var.g3 = ma7Var;
            ma7Var.H0(true, nvb.E1);
            Context context2 = jm8Var.getContext();
            ab3 ab3Var = this.d;
            c8 c8Var = new c8(0, ab3Var, context2, false, false);
            jm8Var.h3 = c8Var;
            c8Var.k(uo6.M0(2131744724, null), 2131232383, null);
            jm8Var.a1(true);
            jm8Var.h3.setMinimumWidth(cn.M(196.0f));
            jm8Var.h3.setRightIcon(2131232074);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(jm8Var.h3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) jm8Var.h3.getLayoutParams();
            if (uo6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = cn.M(48.0f);
            jm8Var.h3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) jm8Var.g3.b);
            c8 c8Var2 = jm8Var.h3;
            c8Var2.T = new yl8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new zl8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(d7c.B8, ab3Var, jm8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, eff.o(-1, 8));
                return;
            }
            return;
        }
        jm8Var.g3 = null;
        jm8Var.h3 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat O0;
        jm8 jm8Var = this.x;
        if (jm8Var.h1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (O0 = cq7.w1(jm8Var.g2).O0(Long.valueOf(-jm8Var.f1))) != null) {
            TLRPC.ChatFull P0 = cq7.w1(jm8Var.g2).P0(O0.id);
            if (P0 == null) {
                P0 = qs7.a0(jm8Var.g2).H0(O0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232393, uo6.M0(2131742988, null), false, this.d).setOnClickListener(new xh(this, storyItem, this.e, O0, (byte) 14));
            }
        }
    }
}
