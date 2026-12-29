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
public final class cwe extends e {
    public yv1 H;
    public int I;
    public cp J;
    public long a;
    public long b;
    public long c;
    public sie d;
    public EditTextBoldCursor e;
    public bwe f;
    public cg0[] h;
    public String n;
    public boolean r;
    public wo2 s;
    public xk9 w;
    public TLRPC.TL_forumTopic x;
    public it4 y;

    public static cwe n0(long j, long j2) {
        Bundle k = zt6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new cg0[2];
        eVar.n = "";
        eVar.J = new cp((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        cg0[] cg0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(fj6.M0(2131751139, null));
        } else {
            aVar.setTitle(fj6.M0(2131747852, null));
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new yve(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.y().d(1, fj6.M0(2131751676, null));
        } else {
            aVar2.y().a(2, 2131231251);
        }
        a aVar3 = this.actionBar;
        int i = yle.U6;
        ane.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        uwa uwaVar = new uwa(context, null);
        this.fragmentView = uwaVar;
        ane.h(i, getResourceProvider(), uwaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        uwaVar.addView(linearLayout);
        bm5 bm5Var = new bm5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            bm5Var.setText(fj6.M0(2131751672, null));
        } else {
            bm5Var.setText(fj6.M0(2131751624, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(fj6.M0(2131751036, null));
        ane.A(this.e, yle.Ge, getResourceProvider());
        ane.X(this.e, yle.Fe, getResourceProvider());
        this.e.setPadding(nm.M(0.0f), this.e.getPaddingTop(), nm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, euh.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new i25(this, (byte) 28));
        awe aweVar = new awe(context, (byte) 0);
        aweVar.setOnClickListener(new View.OnClickListener(this) {
            public final cwe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                sie sieVar;
                byte b = r2;
                cwe cweVar = this.b;
                switch (b) {
                    case 0:
                        if (cweVar.b == 0 && cweVar.x == null) {
                            it4 it4Var = cweVar.y;
                            int i2 = it4Var.e + 1;
                            it4Var.e = i2;
                            int[] iArr = it4.k;
                            if (i2 > 5) {
                                it4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = it4Var.h;
                            int i3 = iArr[i2];
                            it4Var.i = i3;
                            it4Var.h = (int[]) it4.l.get(i3);
                            if (yle.I.o()) {
                                it4Var.h = new int[]{so2.f(0.2f, it4Var.h[0], -1), so2.f(0.2f, it4Var.h[1], -1)};
                            }
                            it4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new rl(it4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            cweVar.I = iArr[it4Var.e];
                            return;
                        }
                        return;
                    default:
                        cweVar.d.setChecked(!sieVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            cg0 cg0Var = new cg0(context);
            cg0VarArr[i2] = cg0Var;
            aweVar.addView(cg0Var, euh.e(28, 28, 17));
        }
        frameLayout.addView(aweVar, euh.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(bm5Var);
        linearLayout2.addView(frameLayout);
        int M = nm.M(16.0f);
        int i3 = yle.X5;
        Drawable b0 = yle.b0(M, getThemedColor(i3));
        wme M2 = ane.M(i3);
        ule resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        ane.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, euh.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView l = sh4.l(context, 2131232159);
            ane.s(l, yle.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            aweVar.addView(l, euh.e(22, 22, 17));
            frameLayout2.addView(new View(context), euh.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = yle.b0(nm.M(16.0f), getThemedColor(i3));
            wme M3 = ane.M(i3);
            ule resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            ane.j(frameLayout3, b02, M3, null, resourceProvider2);
            sie sieVar = new sie(context);
            this.d = sieVar;
            sieVar.getCheckBox().setDrawIconType(0);
            this.d.d(fj6.M0(2131751138, null), !this.x.hidden, false, false);
            sie sieVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = yle.c6;
            ane.R(sieVar2, yle.X(themedColor, getThemedColor(i4), 16, 16), ane.M(i3), ane.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final cwe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    sie sieVar3;
                    byte b = r2;
                    cwe cweVar = this.b;
                    switch (b) {
                        case 0:
                            if (cweVar.b == 0 && cweVar.x == null) {
                                it4 it4Var = cweVar.y;
                                int i22 = it4Var.e + 1;
                                it4Var.e = i22;
                                int[] iArr = it4.k;
                                if (i22 > 5) {
                                    it4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = it4Var.h;
                                int i32 = iArr[i22];
                                it4Var.i = i32;
                                it4Var.h = (int[]) it4.l.get(i32);
                                if (yle.I.o()) {
                                    it4Var.h = new int[]{so2.f(0.2f, it4Var.h[0], -1), so2.f(0.2f, it4Var.h[1], -1)};
                                }
                                it4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new rl(it4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                cweVar.I = iArr[it4Var.e];
                                return;
                            }
                            return;
                        default:
                            cweVar.d.setChecked(!sieVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, euh.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, euh.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            fje fjeVar = new fje(context);
            fjeVar.setText(fj6.M0(2131751137, null));
            frameLayout2.addView(fjeVar, euh.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            bwe bweVar = new bwe(this, this, getParentActivity());
            this.f = bweVar;
            bweVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, euh.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            wo2 d = lt4.d(this.I, "");
            this.y = (it4) d.a;
            this.w = new xk9(context);
            wo2 wo2Var = new wo2(d, this.w, 0, 0);
            wo2Var.x = true;
            this.f.setForumIconDrawable(wo2Var);
            this.s = wo2Var;
            xk9 xk9Var = this.w;
            cg0 cg0Var2 = cg0VarArr[0];
            ArrayList arrayList = xk9Var.n;
            if (!arrayList.contains(cg0Var2)) {
                arrayList.add(cg0Var2);
            }
            xk9 xk9Var2 = this.w;
            cg0 cg0Var3 = cg0VarArr[1];
            ArrayList arrayList2 = xk9Var2.n;
            if (!arrayList2.contains(cg0Var3)) {
                arrayList2.add(cg0Var3);
            }
            cg0VarArr[0].setImageDrawable(this.s);
            nm.Y3(cg0VarArr[0], true, 1.0f, true, false);
            nm.Y3(cg0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(cg0VarArr[0]);
            this.y.d.add(cg0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, euh.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            o0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            o0(0L, true);
        }
        return this.fragmentView;
    }

    public final void o0(Long l, boolean z) {
        long longValue;
        cg0[] cg0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = cn.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        v41.b0(this).r(e, nm.X2(fj6.M0(2131743279, null)), fj6.M0(2131746566, null), new wve(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    cn cnVar = new cn(10, this.currentAccount, longValue);
                    cnVar.setColorFilter(yle.p3);
                    cg0VarArr[1].setAnimatedEmojiDrawable(cnVar);
                    cg0VarArr[1].setImageDrawable(null);
                } else {
                    r96 r96Var = new r96(1, null);
                    r96Var.a(this.n);
                    this.w.b(r96Var, false);
                    cg0VarArr[1].setImageDrawable(this.s);
                    cg0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                cg0 cg0Var = cg0VarArr[0];
                cg0 cg0Var2 = cg0VarArr[1];
                cg0VarArr[0] = cg0Var2;
                cg0VarArr[1] = cg0Var;
                nm.Y3(cg0Var2, true, 0.5f, true, true);
                nm.Y3(cg0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.a, this.c);
            this.x = g;
            if (g == null) {
                return false;
            }
            this.I = g.icon_color;
        } else {
            this.I = it4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        nm.J3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        bwe bweVar = this.f;
        if (bweVar != null) {
            bweVar.setAnimationsEnabled(this.fragmentBeginToShow);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z) {
            this.J.d();
        }
    }
}
