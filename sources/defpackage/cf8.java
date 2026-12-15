package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class cf8 extends i9 {
    public boolean c;
    public final s83 d;
    public final smb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final ff8 s;
    public final boolean[] w;
    public final hf8 x;

    public cf8(hf8 hf8Var, Context context, s83 s83Var, s83 s83Var2, smb smbVar, boolean z, boolean z2, boolean z3, Context context2, ff8 ff8Var, boolean[] zArr) {
        super(context, s83Var, true);
        this.x = hf8Var;
        this.d = s83Var2;
        this.e = smbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = ff8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.f3(new te8(this, (byte) 3));
        }
        hf8 hf8Var = this.x;
        hf8Var.U0 = null;
        hf8Var.T0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        gf8 gf8Var;
        boolean z2 = this.f;
        hf8 hf8Var = this.x;
        if (z2 && ((gf8Var = hf8Var.p1) == null || gf8Var.b == null)) {
            Context context = hf8Var.getContext();
            ds8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final yt4 yt4Var = new yt4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
            y37 y37Var = new y37((byte) 22);
            c8[] c8VarArr = new c8[5];
            y37Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            y37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232067, ki6.M0(2131753742, null), false, null);
            c.setOnClickListener(new g80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(bm.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (ki6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = bm.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            y37Var.c = x7Var;
            x7Var.setMinimumWidth(bm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new la2(yt4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, l3f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(bm.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (ki6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = bm.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232379, ki6.M0(2131744823, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, ki6.M0(2131744826, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, ki6.M0(2131744827, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, ki6.M0(2131744830, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, ki6.M0(2131744824, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yt4 yt4Var2 = yt4Var;
                    switch (b) {
                        case 0:
                            yt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            yt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            yt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            yt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            yt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            hf8Var.d3 = y37Var;
            y37Var.x0(true, smb.B1);
            Context context2 = hf8Var.getContext();
            s83 s83Var = this.d;
            c8 c8Var = new c8(0, s83Var, context2, false, false);
            hf8Var.e3 = c8Var;
            c8Var.k(ki6.M0(2131744831, null), 2131232378, null);
            hf8Var.a1(true);
            hf8Var.e3.setMinimumWidth(bm.M(196.0f));
            hf8Var.e3.setRightIcon(2131232069);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(hf8Var.e3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) hf8Var.e3.getLayoutParams();
            if (ki6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = bm.M(48.0f);
            hf8Var.e3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) hf8Var.d3.b);
            c8 c8Var2 = hf8Var.e3;
            c8Var2.Q = new we8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new xe8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(gyb.B8, s83Var, hf8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, l3f.o(-1, 8));
                return;
            }
            return;
        }
        hf8Var.d3 = null;
        hf8Var.e3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        hf8 hf8Var = this.x;
        if (hf8Var.e1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = oj7.s1(hf8Var.d2).M0(Long.valueOf(-hf8Var.c1))) != null) {
            TLRPC.ChatFull N0 = oj7.s1(hf8Var.d2).N0(M0.id);
            if (N0 == null) {
                N0 = cm7.a0(hf8Var.d2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232388, ki6.M0(2131743097, null), false, this.d).setOnClickListener(new wg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
