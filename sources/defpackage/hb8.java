package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class hb8 extends f9 {
    public boolean c;
    public final w73 d;
    public final gib e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final lb8 s;
    public final boolean[] w;
    public final nb8 x;

    public hb8(nb8 nb8Var, Context context, w73 w73Var, w73 w73Var2, gib gibVar, boolean z, boolean z2, boolean z3, Context context2, lb8 lb8Var, boolean[] zArr) {
        super(context, w73Var, true);
        this.x = nb8Var;
        this.d = w73Var2;
        this.e = gibVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = lb8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            ol.d3(new xa8(this, (byte) 3));
        }
        nb8 nb8Var = this.x;
        nb8Var.n1 = null;
        nb8Var.m1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        mb8 mb8Var;
        boolean z2 = this.f;
        nb8 nb8Var = this.x;
        if (z2 && ((mb8Var = nb8Var.I1) == null || mb8Var.b == null)) {
            Context context = nb8Var.getContext();
            lo8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final sp4 sp4Var = new sp4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
            n17 n17Var = new n17((byte) 22);
            a8[] a8VarArr = new a8[5];
            n17Var.d = a8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            n17Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, of6.M0(2131753741, null), false, null);
            c.setOnClickListener(new u70(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(ol.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (of6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = ol.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            v7 v7Var = new v7(context, null);
            n17Var.c = v7Var;
            v7Var.setMinimumWidth(ol.M(196.0f));
            v7Var.setDrawShadow(false);
            v7Var.setBackgroundColor(-14540254);
            v7Var.setTextColor(-1);
            v7Var.setOnValueChange(new ba2(sp4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, sye.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(ol.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (of6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = ol.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232377, of6.M0(2131744906, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    sp4 sp4Var2 = sp4Var;
                    switch (b) {
                        case 0:
                            sp4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            sp4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            sp4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            sp4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            sp4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            a8VarArr[0] = c2;
            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232381, of6.M0(2131744909, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    sp4 sp4Var2 = sp4Var;
                    switch (b) {
                        case 0:
                            sp4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            sp4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            sp4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            sp4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            sp4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            a8VarArr[1] = c3;
            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, of6.M0(2131744910, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    sp4 sp4Var2 = sp4Var;
                    switch (b) {
                        case 0:
                            sp4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            sp4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            sp4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            sp4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            sp4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            a8VarArr[2] = c4;
            a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, of6.M0(2131744913, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    sp4 sp4Var2 = sp4Var;
                    switch (b) {
                        case 0:
                            sp4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            sp4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            sp4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            sp4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            sp4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            a8VarArr[3] = c5;
            a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, of6.M0(2131744907, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    sp4 sp4Var2 = sp4Var;
                    switch (b) {
                        case 0:
                            sp4Var2.c0(true, true, 0.2f);
                            return;
                        case 1:
                            sp4Var2.c0(true, true, 0.5f);
                            return;
                        case 2:
                            sp4Var2.c0(true, true, 1.0f);
                            return;
                        case 3:
                            sp4Var2.c0(true, true, 1.5f);
                            return;
                        default:
                            sp4Var2.c0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            a8VarArr[4] = c6;
            nb8Var.w3 = n17Var;
            n17Var.E0(true, gib.B1);
            Context context2 = nb8Var.getContext();
            w73 w73Var = this.d;
            a8 a8Var = new a8(0, w73Var, context2, false, false);
            nb8Var.x3 = a8Var;
            a8Var.j(of6.M0(2131744914, null), 2131232376, null);
            nb8Var.i1(true);
            nb8Var.x3.setMinimumWidth(ol.M(196.0f));
            nb8Var.x3.setRightIcon(2131232067);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(nb8Var.x3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) nb8Var.x3.getLayoutParams();
            if (of6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = ol.M(48.0f);
            nb8Var.x3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) nb8Var.w3.b);
            a8 a8Var2 = nb8Var.x3;
            a8Var2.Q = new bb8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            a8Var2.setOnClickListener(new cb8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                j8 j8Var = new j8(wtb.H8, w73Var, nb8Var.getContext());
                j8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
                return;
            }
            return;
        }
        nb8Var.w3 = null;
        nb8Var.x3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        nb8 nb8Var = this.x;
        if (nb8Var.x1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = yg7.s1(nb8Var.w2).M0(Long.valueOf(-nb8Var.v1))) != null) {
            TLRPC.ChatFull N0 = yg7.s1(nb8Var.w2).N0(M0.id);
            if (N0 == null) {
                N0 = oj7.a0(nb8Var.w2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232386, of6.M0(2131743180, null), false, this.d).setOnClickListener(new jg(this, storyItem, this.e, M0, (byte) 13));
            }
        }
    }
}
