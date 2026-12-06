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
public final class r5c extends e {
    public gw1 E;
    public int F;
    public io G;
    public long a;
    public long b;
    public long c;
    public nsb d;
    public EditTextBoldCursor e;
    public q5c f;
    public gf0[] h;
    public String n;
    public boolean r;
    public uo2 s;
    public yh9 w;
    public TLRPC.TL_forumTopic x;
    public sr4 y;

    public static r5c f0(long j, long j2) {
        Bundle k = ez6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new gf0[2];
        eVar.n = "";
        eVar.G = new io((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        gf0[] gf0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(fg6.M0(2131751174, null));
        } else {
            aVar.setTitle(fg6.M0(2131747995, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new n5c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().e(1, fg6.M0(2131751711, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = svb.a7;
        qwb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        kua kuaVar = new kua(context, null);
        this.fragmentView = kuaVar;
        qwb.h(i, getResourceProvider(), kuaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        kuaVar.addView(linearLayout);
        vj5 vj5Var = new vj5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            vj5Var.setText(fg6.M0(2131751707, null));
        } else {
            vj5Var.setText(fg6.M0(2131751659, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(fg6.M0(2131751071, null));
        qwb.A(this.e, svb.Me, getResourceProvider());
        qwb.X(this.e, svb.Le, getResourceProvider());
        this.e.setPadding(ul.M(0.0f), this.e.getPaddingTop(), ul.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, n0f.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new fm6(this, (byte) 19));
        p5c p5cVar = new p5c(context, (byte) 0);
        p5cVar.setOnClickListener(new View.OnClickListener(this) {
            public final r5c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nsb nsbVar;
                byte b = r2;
                r5c r5cVar = this.b;
                switch (b) {
                    case 0:
                        if (r5cVar.b == 0 && r5cVar.x == null) {
                            sr4 sr4Var = r5cVar.y;
                            int i2 = sr4Var.e + 1;
                            sr4Var.e = i2;
                            int[] iArr = sr4.k;
                            if (i2 > 5) {
                                sr4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = sr4Var.h;
                            int i3 = iArr[i2];
                            sr4Var.i = i3;
                            sr4Var.h = (int[]) sr4.l.get(i3);
                            if (svb.I.o()) {
                                sr4Var.h = new int[]{qo2.f(0.2f, sr4Var.h[0], -1), qo2.f(0.2f, sr4Var.h[1], -1)};
                            }
                            sr4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new zk(sr4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            r5cVar.F = iArr[sr4Var.e];
                            return;
                        }
                        return;
                    default:
                        r5cVar.d.setChecked(!nsbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            gf0 gf0Var = new gf0(context);
            gf0VarArr[i2] = gf0Var;
            p5cVar.addView(gf0Var, n0f.e(28, 28, 17));
        }
        frameLayout.addView(p5cVar, n0f.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(vj5Var);
        linearLayout2.addView(frameLayout);
        int M = ul.M(16.0f);
        int i3 = svb.d6;
        Drawable d0 = svb.d0(M, getThemedColor(i3));
        mwb M2 = qwb.M(i3);
        nvb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        qwb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, n0f.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = xg4.k(context, 2131232152);
            qwb.s(k, svb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            p5cVar.addView(k, n0f.e(22, 22, 17));
            frameLayout2.addView(new View(context), n0f.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = svb.d0(ul.M(16.0f), getThemedColor(i3));
            mwb M3 = qwb.M(i3);
            nvb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            qwb.j(frameLayout3, d02, M3, null, resourceProvider2);
            nsb nsbVar = new nsb(context);
            this.d = nsbVar;
            nsbVar.getCheckBox().setDrawIconType(0);
            this.d.d(fg6.M0(2131751173, null), !this.x.hidden, false, false);
            nsb nsbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = svb.i6;
            qwb.R(nsbVar2, svb.Z(themedColor, getThemedColor(i4), 16, 16), qwb.M(i3), qwb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final r5c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    nsb nsbVar3;
                    byte b = r2;
                    r5c r5cVar = this.b;
                    switch (b) {
                        case 0:
                            if (r5cVar.b == 0 && r5cVar.x == null) {
                                sr4 sr4Var = r5cVar.y;
                                int i22 = sr4Var.e + 1;
                                sr4Var.e = i22;
                                int[] iArr = sr4.k;
                                if (i22 > 5) {
                                    sr4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = sr4Var.h;
                                int i32 = iArr[i22];
                                sr4Var.i = i32;
                                sr4Var.h = (int[]) sr4.l.get(i32);
                                if (svb.I.o()) {
                                    sr4Var.h = new int[]{qo2.f(0.2f, sr4Var.h[0], -1), qo2.f(0.2f, sr4Var.h[1], -1)};
                                }
                                sr4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new zk(sr4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                r5cVar.F = iArr[sr4Var.e];
                                return;
                            }
                            return;
                        default:
                            r5cVar.d.setChecked(!nsbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, n0f.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, n0f.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            atb atbVar = new atb(context);
            atbVar.setText(fg6.M0(2131751172, null));
            frameLayout2.addView(atbVar, n0f.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            q5c q5cVar = new q5c(this, this, getParentActivity());
            this.f = q5cVar;
            q5cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, n0f.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            uo2 e = vr4.e(this.F, "");
            this.y = (sr4) e.a;
            this.w = new yh9(context);
            uo2 uo2Var = new uo2(e, this.w, 0, 0);
            uo2Var.x = true;
            this.f.setForumIconDrawable(uo2Var);
            this.s = uo2Var;
            yh9 yh9Var = this.w;
            gf0 gf0Var2 = gf0VarArr[0];
            ArrayList arrayList = yh9Var.n;
            if (!arrayList.contains(gf0Var2)) {
                arrayList.add(gf0Var2);
            }
            yh9 yh9Var2 = this.w;
            gf0 gf0Var3 = gf0VarArr[1];
            ArrayList arrayList2 = yh9Var2.n;
            if (!arrayList2.contains(gf0Var3)) {
                arrayList2.add(gf0Var3);
            }
            gf0VarArr[0].setImageDrawable(this.s);
            ul.V3(gf0VarArr[0], true, 1.0f, true, false);
            ul.V3(gf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(gf0VarArr[0]);
            this.y.d.add(gf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, n0f.c(-1.0f, -1));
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
        gf0[] gf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = jm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        h41.b0(this).r(e, ul.U2(fg6.M0(2131743461, null)), fg6.M0(2131746710, null), new m5c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    jm jmVar = new jm(10, this.currentAccount, longValue);
                    jmVar.setColorFilter(svb.v3);
                    gf0VarArr[1].setAnimatedEmojiDrawable(jmVar);
                    gf0VarArr[1].setImageDrawable(null);
                } else {
                    e76 e76Var = new e76(1, null);
                    e76Var.a(this.n);
                    this.w.b(e76Var, false);
                    gf0VarArr[1].setImageDrawable(this.s);
                    gf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                gf0 gf0Var = gf0VarArr[0];
                gf0 gf0Var2 = gf0VarArr[1];
                gf0VarArr[0] = gf0Var2;
                gf0VarArr[1] = gf0Var;
                ul.V3(gf0Var2, true, 0.5f, true, true);
                ul.V3(gf0VarArr[1], false, 0.5f, true, true);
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
            this.F = sr4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        ul.G3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        q5c q5cVar = this.f;
        if (q5cVar != null) {
            q5cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
