package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class qg8 extends i9 {
    public boolean c;
    public final n83 d;
    public final qob e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final tg8 s;
    public final boolean[] w;
    public final vg8 x;

    public qg8(vg8 vg8Var, Context context, n83 n83Var, n83 n83Var2, qob qobVar, boolean z, boolean z2, boolean z3, Context context2, tg8 tg8Var, boolean[] zArr) {
        super(context, n83Var, true);
        this.x = vg8Var;
        this.d = n83Var2;
        this.e = qobVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = tg8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.g3(new hg8(this, (byte) 3));
        }
        vg8 vg8Var = this.x;
        vg8Var.U0 = null;
        vg8Var.T0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        ug8 ug8Var;
        boolean z2 = this.f;
        vg8 vg8Var = this.x;
        if (z2 && ((ug8Var = vg8Var.p1) == null || ug8Var.b == null)) {
            Context context = vg8Var.getContext();
            tt8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final xq4 xq4Var = new xq4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
            b57 b57Var = new b57((byte) 23);
            c8[] c8VarArr = new c8[5];
            b57Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            b57Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232071, wi6.M0(2131753742, null), false, null);
            c.setOnClickListener(new g80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(bm.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (wi6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = bm.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            b57Var.c = x7Var;
            x7Var.setMinimumWidth(bm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new ka2(xq4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, n6f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(bm.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (wi6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = bm.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, wi6.M0(2131744744, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xq4 xq4Var2 = xq4Var;
                    switch (b) {
                        case 0:
                            xq4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            xq4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            xq4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            xq4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            xq4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, wi6.M0(2131744747, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xq4 xq4Var2 = xq4Var;
                    switch (b) {
                        case 0:
                            xq4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            xq4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            xq4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            xq4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            xq4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232386, wi6.M0(2131744748, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xq4 xq4Var2 = xq4Var;
                    switch (b) {
                        case 0:
                            xq4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            xq4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            xq4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            xq4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            xq4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, wi6.M0(2131744751, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xq4 xq4Var2 = xq4Var;
                    switch (b) {
                        case 0:
                            xq4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            xq4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            xq4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            xq4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            xq4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, wi6.M0(2131744745, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    xq4 xq4Var2 = xq4Var;
                    switch (b) {
                        case 0:
                            xq4Var2.k0(true, true, 0.2f);
                            return;
                        case 1:
                            xq4Var2.k0(true, true, 0.5f);
                            return;
                        case 2:
                            xq4Var2.k0(true, true, 1.0f);
                            return;
                        case 3:
                            xq4Var2.k0(true, true, 1.5f);
                            return;
                        default:
                            xq4Var2.k0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            vg8Var.d3 = b57Var;
            b57Var.B0(true, qob.B1);
            Context context2 = vg8Var.getContext();
            n83 n83Var = this.d;
            c8 c8Var = new c8(0, n83Var, context2, false, false);
            vg8Var.e3 = c8Var;
            c8Var.k(wi6.M0(2131744752, null), 2131232382, null);
            vg8Var.a1(true);
            vg8Var.e3.setMinimumWidth(bm.M(196.0f));
            vg8Var.e3.setRightIcon(2131232073);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(vg8Var.e3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) vg8Var.e3.getLayoutParams();
            if (wi6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = bm.M(48.0f);
            vg8Var.e3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) vg8Var.d3.b);
            c8 c8Var2 = vg8Var.e3;
            c8Var2.Q = new kg8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new lg8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(p0c.B8, n83Var, vg8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n6f.o(-1, 8));
                return;
            }
            return;
        }
        vg8Var.d3 = null;
        vg8Var.e3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        vg8 vg8Var = this.x;
        if (vg8Var.e1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = pk7.u1(vg8Var.d2).M0(Long.valueOf(-vg8Var.c1))) != null) {
            TLRPC.ChatFull N0 = pk7.u1(vg8Var.d2).N0(M0.id);
            if (N0 == null) {
                N0 = en7.a0(vg8Var.d2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232392, wi6.M0(2131743016, null), false, this.d).setOnClickListener(new wg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
