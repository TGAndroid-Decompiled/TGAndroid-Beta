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
public final class l6c extends e {
    public kw1 E;
    public int F;
    public po G;
    public long a;
    public long b;
    public long c;
    public jtb d;
    public EditTextBoldCursor e;
    public k6c f;
    public lf0[] h;
    public String n;
    public boolean r;
    public zo2 s;
    public bj9 w;
    public TLRPC.TL_forumTopic x;
    public yr4 y;

    public static l6c f0(long j, long j2) {
        Bundle k = j07.k(j, "chat_id");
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
            aVar.setTitle(kh6.M0(2131751174, null));
        } else {
            aVar.setTitle(kh6.M0(2131747986, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new h6c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().e(1, kh6.M0(2131751711, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = nwb.a7;
        lxb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        hva hvaVar = new hva(context, null);
        this.fragmentView = hvaVar;
        lxb.h(i, getResourceProvider(), hvaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        hvaVar.addView(linearLayout);
        zk5 zk5Var = new zk5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            zk5Var.setText(kh6.M0(2131751707, null));
        } else {
            zk5Var.setText(kh6.M0(2131751659, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(kh6.M0(2131751071, null));
        lxb.A(this.e, nwb.Me, getResourceProvider());
        lxb.X(this.e, nwb.Le, getResourceProvider());
        this.e.setPadding(bm.M(0.0f), this.e.getPaddingTop(), bm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, k1f.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new sl6(this, (byte) 21));
        j6c j6cVar = new j6c(context, (byte) 0);
        j6cVar.setOnClickListener(new View.OnClickListener(this) {
            public final l6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jtb jtbVar;
                byte b = r2;
                l6c l6cVar = this.b;
                switch (b) {
                    case 0:
                        if (l6cVar.b == 0 && l6cVar.x == null) {
                            yr4 yr4Var = l6cVar.y;
                            int i2 = yr4Var.e + 1;
                            yr4Var.e = i2;
                            int[] iArr = yr4.k;
                            if (i2 > 5) {
                                yr4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = yr4Var.h;
                            int i3 = iArr[i2];
                            yr4Var.i = i3;
                            yr4Var.h = (int[]) yr4.l.get(i3);
                            if (nwb.I.o()) {
                                yr4Var.h = new int[]{vo2.f(0.2f, yr4Var.h[0], -1), vo2.f(0.2f, yr4Var.h[1], -1)};
                            }
                            yr4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new fl(yr4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            l6cVar.F = iArr[yr4Var.e];
                            return;
                        }
                        return;
                    default:
                        l6cVar.d.setChecked(!jtbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            lf0 lf0Var = new lf0(context);
            lf0VarArr[i2] = lf0Var;
            j6cVar.addView(lf0Var, k1f.e(28, 28, 17));
        }
        frameLayout.addView(j6cVar, k1f.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(zk5Var);
        linearLayout2.addView(frameLayout);
        int M = bm.M(16.0f);
        int i3 = nwb.d6;
        Drawable d0 = nwb.d0(M, getThemedColor(i3));
        hxb M2 = lxb.M(i3);
        iwb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        lxb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, k1f.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = bh4.k(context, 2131232154);
            lxb.s(k, nwb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            j6cVar.addView(k, k1f.e(22, 22, 17));
            frameLayout2.addView(new View(context), k1f.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = nwb.d0(bm.M(16.0f), getThemedColor(i3));
            hxb M3 = lxb.M(i3);
            iwb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            lxb.j(frameLayout3, d02, M3, null, resourceProvider2);
            jtb jtbVar = new jtb(context);
            this.d = jtbVar;
            jtbVar.getCheckBox().setDrawIconType(0);
            this.d.d(kh6.M0(2131751173, null), !this.x.hidden, false, false);
            jtb jtbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = nwb.i6;
            lxb.R(jtbVar2, nwb.Z(themedColor, getThemedColor(i4), 16, 16), lxb.M(i3), lxb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final l6c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    jtb jtbVar3;
                    byte b = r2;
                    l6c l6cVar = this.b;
                    switch (b) {
                        case 0:
                            if (l6cVar.b == 0 && l6cVar.x == null) {
                                yr4 yr4Var = l6cVar.y;
                                int i22 = yr4Var.e + 1;
                                yr4Var.e = i22;
                                int[] iArr = yr4.k;
                                if (i22 > 5) {
                                    yr4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = yr4Var.h;
                                int i32 = iArr[i22];
                                yr4Var.i = i32;
                                yr4Var.h = (int[]) yr4.l.get(i32);
                                if (nwb.I.o()) {
                                    yr4Var.h = new int[]{vo2.f(0.2f, yr4Var.h[0], -1), vo2.f(0.2f, yr4Var.h[1], -1)};
                                }
                                yr4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new fl(yr4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                l6cVar.F = iArr[yr4Var.e];
                                return;
                            }
                            return;
                        default:
                            l6cVar.d.setChecked(!jtbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, k1f.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, k1f.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            wtb wtbVar = new wtb(context);
            wtbVar.setText(kh6.M0(2131751172, null));
            frameLayout2.addView(wtbVar, k1f.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            k6c k6cVar = new k6c(this, this, getParentActivity());
            this.f = k6cVar;
            k6cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, k1f.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            zo2 e = bs4.e(this.F, "");
            this.y = (yr4) e.a;
            this.w = new bj9(context);
            zo2 zo2Var = new zo2(e, this.w, 0, 0);
            zo2Var.x = true;
            this.f.setForumIconDrawable(zo2Var);
            this.s = zo2Var;
            bj9 bj9Var = this.w;
            lf0 lf0Var2 = lf0VarArr[0];
            ArrayList arrayList = bj9Var.n;
            if (!arrayList.contains(lf0Var2)) {
                arrayList.add(lf0Var2);
            }
            bj9 bj9Var2 = this.w;
            lf0 lf0Var3 = lf0VarArr[1];
            ArrayList arrayList2 = bj9Var2.n;
            if (!arrayList2.contains(lf0Var3)) {
                arrayList2.add(lf0Var3);
            }
            lf0VarArr[0].setImageDrawable(this.s);
            bm.W3(lf0VarArr[0], true, 1.0f, true, false);
            bm.W3(lf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(lf0VarArr[0]);
            this.y.d.add(lf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, k1f.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            g0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            g0(0L, true);
        }
        return this.fragmentView;
    }

    public final void g0(Long l, boolean z) {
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
                    TLRPC.Document e = qm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        m41.b0(this).r(e, bm.V2(kh6.M0(2131743452, null)), kh6.M0(2131746701, null), new g6c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    qm qmVar = new qm(10, this.currentAccount, longValue);
                    qmVar.setColorFilter(nwb.v3);
                    lf0VarArr[1].setAnimatedEmojiDrawable(qmVar);
                    lf0VarArr[1].setImageDrawable(null);
                } else {
                    l86 l86Var = new l86(1, null);
                    l86Var.a(this.n);
                    this.w.b(l86Var, false);
                    lf0VarArr[1].setImageDrawable(this.s);
                    lf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                lf0 lf0Var = lf0VarArr[0];
                lf0 lf0Var2 = lf0VarArr[1];
                lf0VarArr[0] = lf0Var2;
                lf0VarArr[1] = lf0Var;
                bm.W3(lf0Var2, true, 0.5f, true, true);
                bm.W3(lf0VarArr[1], false, 0.5f, true, true);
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
            this.F = yr4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        bm.H3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        k6c k6cVar = this.f;
        if (k6cVar != null) {
            k6cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
