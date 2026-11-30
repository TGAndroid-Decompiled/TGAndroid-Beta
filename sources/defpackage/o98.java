package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class o98 extends f9 {
    public boolean c;
    public final j63 d;
    public final jgb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final r98 s;
    public final boolean[] w;
    public final t98 x;

    public o98(t98 t98Var, Context context, j63 j63Var, j63 j63Var2, jgb jgbVar, boolean z, boolean z2, boolean z3, Context context2, r98 r98Var, boolean[] zArr) {
        super(context, j63Var, true);
        this.x = t98Var;
        this.d = j63Var2;
        this.e = jgbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = r98Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o98.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            hl.d3(new e98(this, (byte) 3));
        }
        t98 t98Var = this.x;
        t98Var.j1 = null;
        t98Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        s98 s98Var;
        boolean z2 = this.f;
        t98 t98Var = this.x;
        if (z2 && ((s98Var = t98Var.E1) == null || s98Var.b == null)) {
            Context context = t98Var.getContext();
            rm8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final wn4 wn4Var = new wn4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 18);
            wz6 wz6Var = new wz6((byte) 22);
            a8[] a8VarArr = new a8[5];
            wz6Var.d = a8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            wz6Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, xd6.M0(2131753741, null), false, null);
            c.setOnClickListener(new x60(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(hl.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (xd6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = hl.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            v7 v7Var = new v7(context, null);
            wz6Var.c = v7Var;
            v7Var.setMinimumWidth(hl.M(196.0f));
            v7Var.setDrawShadow(false);
            v7Var.setBackgroundColor(-14540254);
            v7Var.setTextColor(-1);
            v7Var.setOnValueChange(new u82(wn4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, rwe.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(hl.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (xd6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = hl.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232377, xd6.M0(2131744912, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b) {
                        case 0:
                            wn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            wn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            wn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            wn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            wn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            a8VarArr[0] = c2;
            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232381, xd6.M0(2131744915, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b) {
                        case 0:
                            wn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            wn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            wn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            wn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            wn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            a8VarArr[1] = c3;
            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, xd6.M0(2131744916, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b) {
                        case 0:
                            wn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            wn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            wn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            wn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            wn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            a8VarArr[2] = c4;
            a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, xd6.M0(2131744919, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b) {
                        case 0:
                            wn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            wn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            wn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            wn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            wn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            a8VarArr[3] = c5;
            a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, xd6.M0(2131744913, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b) {
                        case 0:
                            wn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            wn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            wn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            wn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            wn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            a8VarArr[4] = c6;
            t98Var.s3 = wz6Var;
            wz6Var.A0(true, jgb.B1);
            Context context2 = t98Var.getContext();
            j63 j63Var = this.d;
            a8 a8Var = new a8(0, j63Var, context2, false, false);
            t98Var.t3 = a8Var;
            a8Var.j(xd6.M0(2131744920, null), 2131232376, null);
            t98Var.g1(true);
            t98Var.t3.setMinimumWidth(hl.M(196.0f));
            t98Var.t3.setRightIcon(2131232067);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(t98Var.t3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) t98Var.t3.getLayoutParams();
            if (xd6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = hl.M(48.0f);
            t98Var.t3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) t98Var.s3.b);
            a8 a8Var2 = t98Var.t3;
            a8Var2.Q = new i98(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            a8Var2.setOnClickListener(new j98(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                j8 j8Var = new j8(xrb.H8, j63Var, t98Var.getContext());
                j8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, rwe.o(-1, 8));
                return;
            }
            return;
        }
        t98Var.s3 = null;
        t98Var.t3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        t98 t98Var = this.x;
        if (t98Var.t1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = ef7.s1(t98Var.s2).M0(Long.valueOf(-t98Var.r1))) != null) {
            TLRPC.ChatFull N0 = ef7.s1(t98Var.s2).N0(M0.id);
            if (N0 == null) {
                N0 = uh7.a0(t98Var.s2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232386, xd6.M0(2131743186, null), false, this.d).setOnClickListener(new cg(this, storyItem, this.e, M0, (byte) 13));
            }
        }
    }
}
