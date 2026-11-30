package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u1c extends e {
    public cv1 E;
    public int F;
    public pn G;
    public long a;
    public long b;
    public long c;
    public sob d;
    public EditTextBoldCursor e;
    public t1c f;
    public de0[] h;
    public String n;
    public boolean r;
    public jn2 s;
    public ne9 w;
    public TLRPC.TL_forumTopic x;
    public rp4 y;

    public static u1c e0(long j, long j2) {
        Bundle k = uv6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new de0[2];
        eVar.n = "";
        eVar.G = new pn((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        de0[] de0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(xd6.M0(2131751173, null));
        } else {
            aVar.setTitle(xd6.M0(2131747997, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new q1c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.t().e(1, xd6.M0(2131751710, null));
        } else {
            aVar2.t().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = xrb.a7;
        vsb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        rqa rqaVar = new rqa(context, null);
        this.fragmentView = rqaVar;
        vsb.h(i, getResourceProvider(), rqaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        rqaVar.addView(linearLayout);
        oh5 oh5Var = new oh5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            oh5Var.setText(xd6.M0(2131751706, null));
        } else {
            oh5Var.setText(xd6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(xd6.M0(2131751070, null));
        vsb.A(this.e, xrb.Me, getResourceProvider());
        vsb.X(this.e, xrb.Le, getResourceProvider());
        this.e.setPadding(hl.M(0.0f), this.e.getPaddingTop(), hl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, rwe.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new xj6(this, (byte) 19));
        s1c s1cVar = new s1c(context, (byte) 0);
        s1cVar.setOnClickListener(new View.OnClickListener(this) {
            public final u1c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                sob sobVar;
                byte b = r2;
                u1c u1cVar = this.b;
                switch (b) {
                    case 0:
                        if (u1cVar.b == 0 && u1cVar.x == null) {
                            rp4 rp4Var = u1cVar.y;
                            int i2 = rp4Var.e + 1;
                            rp4Var.e = i2;
                            int[] iArr = rp4.k;
                            if (i2 > 5) {
                                rp4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = rp4Var.h;
                            int i3 = iArr[i2];
                            rp4Var.i = i3;
                            rp4Var.h = (int[]) rp4.l.get(i3);
                            if (xrb.I.o()) {
                                rp4Var.h = new int[]{fn2.f(0.2f, rp4Var.h[0], -1), fn2.f(0.2f, rp4Var.h[1], -1)};
                            }
                            rp4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new lk(rp4Var, iArr2, (byte) 15));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            u1cVar.F = iArr[rp4Var.e];
                            return;
                        }
                        return;
                    default:
                        u1cVar.d.setChecked(!sobVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            de0 de0Var = new de0(context);
            de0VarArr[i2] = de0Var;
            s1cVar.addView(de0Var, rwe.e(28, 28, 17));
        }
        frameLayout.addView(s1cVar, rwe.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(oh5Var);
        linearLayout2.addView(frameLayout);
        int M = hl.M(16.0f);
        int i3 = xrb.d6;
        Drawable d0 = xrb.d0(M, getThemedColor(i3));
        rsb M2 = vsb.M(i3);
        trb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        vsb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, rwe.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = se4.k(context, 2131232152);
            vsb.s(k, xrb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            s1cVar.addView(k, rwe.e(22, 22, 17));
            frameLayout2.addView(new View(context), rwe.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = xrb.d0(hl.M(16.0f), getThemedColor(i3));
            rsb M3 = vsb.M(i3);
            trb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            vsb.j(frameLayout3, d02, M3, null, resourceProvider2);
            sob sobVar = new sob(context);
            this.d = sobVar;
            sobVar.getCheckBox().setDrawIconType(0);
            this.d.d(xd6.M0(2131751172, null), !this.x.hidden, false, false);
            sob sobVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = xrb.i6;
            vsb.R(sobVar2, xrb.Z(themedColor, getThemedColor(i4), 16, 16), vsb.M(i3), vsb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final u1c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    sob sobVar3;
                    byte b = r2;
                    u1c u1cVar = this.b;
                    switch (b) {
                        case 0:
                            if (u1cVar.b == 0 && u1cVar.x == null) {
                                rp4 rp4Var = u1cVar.y;
                                int i22 = rp4Var.e + 1;
                                rp4Var.e = i22;
                                int[] iArr = rp4.k;
                                if (i22 > 5) {
                                    rp4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = rp4Var.h;
                                int i32 = iArr[i22];
                                rp4Var.i = i32;
                                rp4Var.h = (int[]) rp4.l.get(i32);
                                if (xrb.I.o()) {
                                    rp4Var.h = new int[]{fn2.f(0.2f, rp4Var.h[0], -1), fn2.f(0.2f, rp4Var.h[1], -1)};
                                }
                                rp4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new lk(rp4Var, iArr2, (byte) 15));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                u1cVar.F = iArr[rp4Var.e];
                                return;
                            }
                            return;
                        default:
                            u1cVar.d.setChecked(!sobVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, rwe.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, rwe.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            fpb fpbVar = new fpb(context);
            fpbVar.setText(xd6.M0(2131751171, null));
            frameLayout2.addView(fpbVar, rwe.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            t1c t1cVar = new t1c(this, this, getParentActivity());
            this.f = t1cVar;
            t1cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, rwe.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            jn2 e = up4.e(this.F, "");
            this.y = (rp4) e.a;
            this.w = new ne9(context);
            jn2 jn2Var = new jn2(e, this.w, 0, 0);
            jn2Var.x = true;
            this.f.setForumIconDrawable(jn2Var);
            this.s = jn2Var;
            ne9 ne9Var = this.w;
            de0 de0Var2 = de0VarArr[0];
            ArrayList arrayList = ne9Var.n;
            if (!arrayList.contains(de0Var2)) {
                arrayList.add(de0Var2);
            }
            ne9 ne9Var2 = this.w;
            de0 de0Var3 = de0VarArr[1];
            ArrayList arrayList2 = ne9Var2.n;
            if (!arrayList2.contains(de0Var3)) {
                arrayList2.add(de0Var3);
            }
            de0VarArr[0].setImageDrawable(this.s);
            hl.U3(de0VarArr[0], true, 1.0f, true, false);
            hl.U3(de0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(de0VarArr[0]);
            this.y.d.add(de0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, rwe.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            f0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            f0(0L, true);
        }
        return this.fragmentView;
    }

    public final void f0(Long l, boolean z) {
        long longValue;
        de0[] de0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = wl.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        e31.b0(this).r(e, hl.T2(xd6.M0(2131743511, null)), xd6.M0(2131746754, null), new p1c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    wl wlVar = new wl(10, this.currentAccount, longValue);
                    wlVar.setColorFilter(xrb.v3);
                    de0VarArr[1].setAnimatedEmojiDrawable(wlVar);
                    de0VarArr[1].setImageDrawable(null);
                } else {
                    x46 x46Var = new x46(1, null);
                    x46Var.a(this.n);
                    this.w.b(x46Var, false);
                    de0VarArr[1].setImageDrawable(this.s);
                    de0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                de0 de0Var = de0VarArr[0];
                de0 de0Var2 = de0VarArr[1];
                de0VarArr[0] = de0Var2;
                de0VarArr[1] = de0Var;
                hl.U3(de0Var2, true, 0.5f, true, true);
                hl.U3(de0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-this.a, this.c);
            this.x = f;
            if (f == null) {
                return false;
            }
            this.F = f.icon_color;
        } else {
            this.F = rp4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        hl.F3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        t1c t1cVar = this.f;
        if (t1cVar != null) {
            t1cVar.setAnimationsEnabled(this.fragmentBeginToShow);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z) {
            this.G.d();
        }
    }
}
