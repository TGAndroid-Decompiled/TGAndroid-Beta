package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class h88 extends f9 {
    public boolean c;
    public final g63 d;
    public final cfb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final k88 s;
    public final boolean[] w;
    public final m88 x;

    public h88(m88 m88Var, Context context, g63 g63Var, g63 g63Var2, cfb cfbVar, boolean z, boolean z2, boolean z3, Context context2, k88 k88Var, boolean[] zArr) {
        super(context, g63Var, true);
        this.x = m88Var;
        this.d = g63Var2;
        this.e = cfbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = k88Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h88.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            gl.d3(new x78(this, (byte) 3));
        }
        m88 m88Var = this.x;
        m88Var.d1 = null;
        m88Var.c1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        l88 l88Var;
        boolean z2 = this.f;
        m88 m88Var = this.x;
        if (z2 && ((l88Var = m88Var.y1) == null || l88Var.b == null)) {
            Context context = m88Var.getContext();
            hl8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final rn4 rn4Var = new rn4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 18);
            vy6 vy6Var = new vy6((byte) 22);
            a8[] a8VarArr = new a8[5];
            vy6Var.d = a8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            vy6Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, sc6.M0(2131753741, null), false, null);
            c.setOnClickListener(new x60(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(gl.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (sc6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = gl.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            v7 v7Var = new v7(context, null);
            vy6Var.c = v7Var;
            v7Var.setMinimumWidth(gl.M(196.0f));
            v7Var.setDrawShadow(false);
            v7Var.setBackgroundColor(-14540254);
            v7Var.setTextColor(-1);
            v7Var.setOnValueChange(new t82(rn4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, que.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(gl.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (sc6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = gl.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232377, sc6.M0(2131744912, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rn4 rn4Var2 = rn4Var;
                    switch (b) {
                        case 0:
                            rn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            rn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            rn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            rn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            rn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            a8VarArr[0] = c2;
            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232381, sc6.M0(2131744915, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rn4 rn4Var2 = rn4Var;
                    switch (b) {
                        case 0:
                            rn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            rn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            rn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            rn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            rn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            a8VarArr[1] = c3;
            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, sc6.M0(2131744916, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rn4 rn4Var2 = rn4Var;
                    switch (b) {
                        case 0:
                            rn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            rn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            rn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            rn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            rn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            a8VarArr[2] = c4;
            a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, sc6.M0(2131744919, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rn4 rn4Var2 = rn4Var;
                    switch (b) {
                        case 0:
                            rn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            rn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            rn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            rn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            rn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            a8VarArr[3] = c5;
            a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, sc6.M0(2131744913, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rn4 rn4Var2 = rn4Var;
                    switch (b) {
                        case 0:
                            rn4Var2.a0(true, true, 0.2f);
                            return;
                        case 1:
                            rn4Var2.a0(true, true, 0.5f);
                            return;
                        case 2:
                            rn4Var2.a0(true, true, 1.0f);
                            return;
                        case 3:
                            rn4Var2.a0(true, true, 1.5f);
                            return;
                        default:
                            rn4Var2.a0(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            a8VarArr[4] = c6;
            m88Var.m3 = vy6Var;
            vy6Var.C0(true, cfb.B1);
            Context context2 = m88Var.getContext();
            g63 g63Var = this.d;
            a8 a8Var = new a8(0, g63Var, context2, false, false);
            m88Var.n3 = a8Var;
            a8Var.j(sc6.M0(2131744920, null), 2131232376, null);
            m88Var.g1(true);
            m88Var.n3.setMinimumWidth(gl.M(196.0f));
            m88Var.n3.setRightIcon(2131232067);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(m88Var.n3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) m88Var.n3.getLayoutParams();
            if (sc6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = gl.M(48.0f);
            m88Var.n3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) m88Var.m3.b);
            a8 a8Var2 = m88Var.n3;
            a8Var2.Q = new b88(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            a8Var2.setOnClickListener(new c88(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                j8 j8Var = new j8(pqb.H8, g63Var, m88Var.getContext());
                j8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, que.o(-1, 8));
                return;
            }
            return;
        }
        m88Var.m3 = null;
        m88Var.n3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        m88 m88Var = this.x;
        if (m88Var.n1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = ce7.s1(m88Var.m2).M0(Long.valueOf(-m88Var.l1))) != null) {
            TLRPC.ChatFull N0 = ce7.s1(m88Var.m2).N0(M0.id);
            if (N0 == null) {
                N0 = rg7.a0(m88Var.m2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232386, sc6.M0(2131743186, null), false, this.d).setOnClickListener(new bg(this, storyItem, this.e, M0, (byte) 13));
            }
        }
    }
}
