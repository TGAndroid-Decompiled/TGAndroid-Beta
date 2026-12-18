package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class sl8 extends i9 {
    public boolean c;
    public final y93 d;
    public final kub e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final vl8 s;
    public final boolean[] w;
    public final xl8 x;

    public sl8(xl8 xl8Var, Context context, y93 y93Var, y93 y93Var2, kub kubVar, boolean z, boolean z2, boolean z3, Context context2, vl8 vl8Var, boolean[] zArr) {
        super(context, y93Var, true);
        this.x = xl8Var;
        this.d = y93Var2;
        this.e = kubVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = vl8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            cm.f3(new jl8(this, (byte) 3));
        }
        xl8 xl8Var = this.x;
        xl8Var.X0 = null;
        xl8Var.W0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        wl8 wl8Var;
        boolean z2 = this.f;
        xl8 xl8Var = this.x;
        if (z2 && ((wl8Var = xl8Var.s1) == null || wl8Var.b == null)) {
            Context context = xl8Var.getContext();
            uy8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final lu4 lu4Var = new lu4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
            p97 p97Var = new p97((byte) 25);
            c8[] c8VarArr = new c8[5];
            p97Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            p97Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232071, on6.M0(2131753742, null), false, null);
            c.setOnClickListener(new r80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(cm.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (on6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = cm.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            p97Var.c = x7Var;
            x7Var.setMinimumWidth(cm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new ob2(lu4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, zdf.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(cm.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (on6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = cm.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, on6.M0(2131744787, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lu4 lu4Var2 = lu4Var;
                    switch (b) {
                        case 0:
                            lu4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            lu4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            lu4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            lu4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            lu4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, on6.M0(2131744790, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lu4 lu4Var2 = lu4Var;
                    switch (b) {
                        case 0:
                            lu4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            lu4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            lu4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            lu4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            lu4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232386, on6.M0(2131744791, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lu4 lu4Var2 = lu4Var;
                    switch (b) {
                        case 0:
                            lu4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            lu4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            lu4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            lu4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            lu4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, on6.M0(2131744794, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lu4 lu4Var2 = lu4Var;
                    switch (b) {
                        case 0:
                            lu4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            lu4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            lu4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            lu4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            lu4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, on6.M0(2131744788, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    lu4 lu4Var2 = lu4Var;
                    switch (b) {
                        case 0:
                            lu4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            lu4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            lu4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            lu4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            lu4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            xl8Var.g3 = p97Var;
            p97Var.F0(true, kub.E1);
            Context context2 = xl8Var.getContext();
            y93 y93Var = this.d;
            c8 c8Var = new c8(0, y93Var, context2, false, false);
            xl8Var.h3 = c8Var;
            c8Var.k(on6.M0(2131744795, null), 2131232382, null);
            xl8Var.a1(true);
            xl8Var.h3.setMinimumWidth(cm.M(196.0f));
            xl8Var.h3.setRightIcon(2131232073);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(xl8Var.h3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) xl8Var.h3.getLayoutParams();
            if (on6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = cm.M(48.0f);
            xl8Var.h3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) xl8Var.g3.b);
            c8 c8Var2 = xl8Var.h3;
            c8Var2.T = new ml8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new nl8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(j6c.B8, y93Var, xl8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, zdf.o(-1, 8));
                return;
            }
            return;
        }
        xl8Var.g3 = null;
        xl8Var.h3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        xl8 xl8Var = this.x;
        if (xl8Var.h1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = ep7.s1(xl8Var.g2).M0(Long.valueOf(-xl8Var.f1))) != null) {
            TLRPC.ChatFull N0 = ep7.s1(xl8Var.g2).N0(M0.id);
            if (N0 == null) {
                N0 = sr7.a0(xl8Var.g2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232392, on6.M0(2131743061, null), false, this.d).setOnClickListener(new xg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
