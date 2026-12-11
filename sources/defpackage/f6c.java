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
public final class f6c extends e {
    public hw1 E;
    public int F;
    public po G;
    public long a;
    public long b;
    public long c;
    public etb d;
    public EditTextBoldCursor e;
    public e6c f;
    public lf0[] h;
    public String n;
    public boolean r;
    public zo2 s;
    public si9 w;
    public TLRPC.TL_forumTopic x;
    public wr4 y;

    public static f6c g0(long j, long j2) {
        Bundle k = xz6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new lf0[2];
        eVar.n = "";
        eVar.G = new po((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        lf0[] lf0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(jh6.M0(2131751175, null));
        } else {
            aVar.setTitle(jh6.M0(2131747978, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new b6c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().d(1, jh6.M0(2131751712, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = jwb.a7;
        hxb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        bva bvaVar = new bva(context, null);
        this.fragmentView = bvaVar;
        hxb.h(i, getResourceProvider(), bvaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        bvaVar.addView(linearLayout);
        yk5 yk5Var = new yk5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            yk5Var.setText(jh6.M0(2131751708, null));
        } else {
            yk5Var.setText(jh6.M0(2131751660, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(jh6.M0(2131751072, null));
        hxb.A(this.e, jwb.Me, getResourceProvider());
        hxb.X(this.e, jwb.Le, getResourceProvider());
        this.e.setPadding(am.M(0.0f), this.e.getPaddingTop(), am.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, b1f.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new rl6(this, (byte) 21));
        d6c d6cVar = new d6c(context, (byte) 0);
        d6cVar.setOnClickListener(new View.OnClickListener(this) {
            public final f6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                etb etbVar;
                byte b = r2;
                f6c f6cVar = this.b;
                switch (b) {
                    case 0:
                        if (f6cVar.b == 0 && f6cVar.x == null) {
                            wr4 wr4Var = f6cVar.y;
                            int i2 = wr4Var.e + 1;
                            wr4Var.e = i2;
                            int[] iArr = wr4.k;
                            if (i2 > 5) {
                                wr4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = wr4Var.h;
                            int i3 = iArr[i2];
                            wr4Var.i = i3;
                            wr4Var.h = (int[]) wr4.l.get(i3);
                            if (jwb.I.o()) {
                                wr4Var.h = new int[]{vo2.f(0.2f, wr4Var.h[0], -1), vo2.f(0.2f, wr4Var.h[1], -1)};
                            }
                            wr4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new el(wr4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            f6cVar.F = iArr[wr4Var.e];
                            return;
                        }
                        return;
                    default:
                        f6cVar.d.setChecked(!etbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            lf0 lf0Var = new lf0(context);
            lf0VarArr[i2] = lf0Var;
            d6cVar.addView(lf0Var, b1f.e(28, 28, 17));
        }
        frameLayout.addView(d6cVar, b1f.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(yk5Var);
        linearLayout2.addView(frameLayout);
        int M = am.M(16.0f);
        int i3 = jwb.d6;
        Drawable d0 = jwb.d0(M, getThemedColor(i3));
        dxb M2 = hxb.M(i3);
        ewb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        hxb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, b1f.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = ah4.k(context, 2131232154);
            hxb.s(k, jwb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            d6cVar.addView(k, b1f.e(22, 22, 17));
            frameLayout2.addView(new View(context), b1f.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = jwb.d0(am.M(16.0f), getThemedColor(i3));
            dxb M3 = hxb.M(i3);
            ewb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            hxb.j(frameLayout3, d02, M3, null, resourceProvider2);
            etb etbVar = new etb(context);
            this.d = etbVar;
            etbVar.getCheckBox().setDrawIconType(0);
            this.d.d(jh6.M0(2131751174, null), !this.x.hidden, false, false);
            etb etbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = jwb.i6;
            hxb.R(etbVar2, jwb.Z(themedColor, getThemedColor(i4), 16, 16), hxb.M(i3), hxb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final f6c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    etb etbVar3;
                    byte b = r2;
                    f6c f6cVar = this.b;
                    switch (b) {
                        case 0:
                            if (f6cVar.b == 0 && f6cVar.x == null) {
                                wr4 wr4Var = f6cVar.y;
                                int i22 = wr4Var.e + 1;
                                wr4Var.e = i22;
                                int[] iArr = wr4.k;
                                if (i22 > 5) {
                                    wr4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = wr4Var.h;
                                int i32 = iArr[i22];
                                wr4Var.i = i32;
                                wr4Var.h = (int[]) wr4.l.get(i32);
                                if (jwb.I.o()) {
                                    wr4Var.h = new int[]{vo2.f(0.2f, wr4Var.h[0], -1), vo2.f(0.2f, wr4Var.h[1], -1)};
                                }
                                wr4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new el(wr4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                f6cVar.F = iArr[wr4Var.e];
                                return;
                            }
                            return;
                        default:
                            f6cVar.d.setChecked(!etbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, b1f.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, b1f.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            rtb rtbVar = new rtb(context);
            rtbVar.setText(jh6.M0(2131751173, null));
            frameLayout2.addView(rtbVar, b1f.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            e6c e6cVar = new e6c(this, this, getParentActivity());
            this.f = e6cVar;
            e6cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, b1f.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            zo2 e = zr4.e(this.F, "");
            this.y = (wr4) e.a;
            this.w = new si9(context);
            zo2 zo2Var = new zo2(e, this.w, 0, 0);
            zo2Var.x = true;
            this.f.setForumIconDrawable(zo2Var);
            this.s = zo2Var;
            si9 si9Var = this.w;
            lf0 lf0Var2 = lf0VarArr[0];
            ArrayList arrayList = si9Var.n;
            if (!arrayList.contains(lf0Var2)) {
                arrayList.add(lf0Var2);
            }
            si9 si9Var2 = this.w;
            lf0 lf0Var3 = lf0VarArr[1];
            ArrayList arrayList2 = si9Var2.n;
            if (!arrayList2.contains(lf0Var3)) {
                arrayList2.add(lf0Var3);
            }
            lf0VarArr[0].setImageDrawable(this.s);
            am.W3(lf0VarArr[0], true, 1.0f, true, false);
            am.W3(lf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(lf0VarArr[0]);
            this.y.d.add(lf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, b1f.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            h0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            h0(0L, true);
        }
        return this.fragmentView;
    }

    public final void h0(Long l, boolean z) {
        long longValue;
        lf0[] lf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = pm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        m41.b0(this).r(e, am.V2(jh6.M0(2131743438, null)), jh6.M0(2131746693, null), new a6c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    pm pmVar = new pm(10, this.currentAccount, longValue);
                    pmVar.setColorFilter(jwb.v3);
                    lf0VarArr[1].setAnimatedEmojiDrawable(pmVar);
                    lf0VarArr[1].setImageDrawable(null);
                } else {
                    j86 j86Var = new j86(1, null);
                    j86Var.a(this.n);
                    this.w.b(j86Var, false);
                    lf0VarArr[1].setImageDrawable(this.s);
                    lf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                lf0 lf0Var = lf0VarArr[0];
                lf0 lf0Var2 = lf0VarArr[1];
                lf0VarArr[0] = lf0Var2;
                lf0VarArr[1] = lf0Var;
                am.W3(lf0Var2, true, 0.5f, true, true);
                am.W3(lf0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-this.a, this.c);
            this.x = f;
            if (f == null) {
                return false;
            }
            this.F = f.icon_color;
        } else {
            this.F = wr4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        am.H3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        e6c e6cVar = this.f;
        if (e6cVar != null) {
            e6cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
