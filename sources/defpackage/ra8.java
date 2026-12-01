package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ra8 extends f9 {
    public boolean c;
    public final d73 d;
    public final nhb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final va8 s;
    public final boolean[] w;
    public final xa8 x;

    public ra8(xa8 xa8Var, Context context, d73 d73Var, d73 d73Var2, nhb nhbVar, boolean z, boolean z2, boolean z3, Context context2, va8 va8Var, boolean[] zArr) {
        super(context, d73Var, true);
        this.x = xa8Var;
        this.d = d73Var2;
        this.e = nhbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = va8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            gl.d3(new ha8(this, (byte) 3));
        }
        xa8 xa8Var = this.x;
        xa8Var.j1 = null;
        xa8Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        wa8 wa8Var;
        boolean z2 = this.f;
        xa8 xa8Var = this.x;
        if (z2 && ((wa8Var = xa8Var.E1) == null || wa8Var.b == null)) {
            Context context = xa8Var.getContext();
            wn8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final ap4 ap4Var = new ap4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
            v07 v07Var = new v07((byte) 22);
            a8[] a8VarArr = new a8[5];
            v07Var.d = a8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            v07Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, ve6.M0(2131753741, null), false, null);
            c.setOnClickListener(new h70(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(gl.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (ve6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = gl.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            v7 v7Var = new v7(context, null);
            v07Var.c = v7Var;
            v7Var.setMinimumWidth(gl.M(196.0f));
            v7Var.setDrawShadow(false);
            v7Var.setBackgroundColor(-14540254);
            v7Var.setTextColor(-1);
            v7Var.setOnValueChange(new o92(ap4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, uxe.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(gl.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (ve6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = gl.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232377, ve6.M0(2131744912, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b) {
                        case 0:
                            ap4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            ap4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            ap4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            ap4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            ap4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            a8VarArr[0] = c2;
            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232381, ve6.M0(2131744915, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b) {
                        case 0:
                            ap4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            ap4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            ap4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            ap4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            ap4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            a8VarArr[1] = c3;
            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, ve6.M0(2131744916, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b) {
                        case 0:
                            ap4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            ap4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            ap4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            ap4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            ap4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            a8VarArr[2] = c4;
            a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, ve6.M0(2131744919, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b) {
                        case 0:
                            ap4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            ap4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            ap4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            ap4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            ap4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            a8VarArr[3] = c5;
            a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, ve6.M0(2131744913, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ap4 ap4Var2 = ap4Var;
                    switch (b) {
                        case 0:
                            ap4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            ap4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            ap4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            ap4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            ap4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            a8VarArr[4] = c6;
            xa8Var.s3 = v07Var;
            v07Var.E0(true, nhb.B1);
            Context context2 = xa8Var.getContext();
            d73 d73Var = this.d;
            a8 a8Var = new a8(0, d73Var, context2, false, false);
            xa8Var.t3 = a8Var;
            a8Var.j(ve6.M0(2131744920, null), 2131232376, null);
            xa8Var.g1(true);
            xa8Var.t3.setMinimumWidth(gl.M(196.0f));
            xa8Var.t3.setRightIcon(2131232067);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(xa8Var.t3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) xa8Var.t3.getLayoutParams();
            if (ve6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = gl.M(48.0f);
            xa8Var.t3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) xa8Var.s3.b);
            a8 a8Var2 = xa8Var.t3;
            a8Var2.Q = new ka8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            a8Var2.setOnClickListener(new la8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                j8 j8Var = new j8(ctb.H8, d73Var, xa8Var.getContext());
                j8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, uxe.o(-1, 8));
                return;
            }
            return;
        }
        xa8Var.s3 = null;
        xa8Var.t3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        xa8 xa8Var = this.x;
        if (xa8Var.t1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = fg7.s1(xa8Var.s2).M0(Long.valueOf(-xa8Var.r1))) != null) {
            TLRPC.ChatFull N0 = fg7.s1(xa8Var.s2).N0(M0.id);
            if (N0 == null) {
                N0 = vi7.a0(xa8Var.s2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232386, ve6.M0(2131743186, null), false, this.d).setOnClickListener(new bg(this, storyItem, this.e, M0, (byte) 13));
            }
        }
    }
}
