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
public final class n0c extends e {
    public cv1 E;
    public int F;
    public on G;
    public long a;
    public long b;
    public long c;
    public knb d;
    public EditTextBoldCursor e;
    public m0c f;
    public de0[] h;
    public String n;
    public boolean r;
    public in2 s;
    public gd9 w;
    public TLRPC.TL_forumTopic x;
    public mp4 y;

    public static n0c d0(long j, long j2) {
        Bundle k = uv6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new de0[2];
        eVar.n = "";
        eVar.G = new on(null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        de0[] de0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(sc6.M0(2131751173, null));
        } else {
            aVar.setTitle(sc6.M0(2131747997, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new j0c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.u().e(1, sc6.M0(2131751710, null));
        } else {
            aVar2.u().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = pqb.a7;
        nrb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        jpa jpaVar = new jpa(context, null);
        this.fragmentView = jpaVar;
        nrb.h(i, getResourceProvider(), jpaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        jpaVar.addView(linearLayout);
        kg5 kg5Var = new kg5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            kg5Var.setText(sc6.M0(2131751706, null));
        } else {
            kg5Var.setText(sc6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(sc6.M0(2131751070, null));
        nrb.A(this.e, pqb.Me, getResourceProvider());
        nrb.X(this.e, pqb.Le, getResourceProvider());
        this.e.setPadding(gl.M(0.0f), this.e.getPaddingTop(), gl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, que.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new si6(this, (byte) 19));
        l0c l0cVar = new l0c(context, (byte) 0);
        l0cVar.setOnClickListener(new View.OnClickListener(this) {
            public final n0c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                knb knbVar;
                byte b = r2;
                n0c n0cVar = this.b;
                switch (b) {
                    case 0:
                        if (n0cVar.b == 0 && n0cVar.x == null) {
                            mp4 mp4Var = n0cVar.y;
                            int i2 = mp4Var.e + 1;
                            mp4Var.e = i2;
                            int[] iArr = mp4.k;
                            if (i2 > 5) {
                                mp4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = mp4Var.h;
                            int i3 = iArr[i2];
                            mp4Var.i = i3;
                            mp4Var.h = (int[]) mp4.l.get(i3);
                            if (pqb.I.o()) {
                                mp4Var.h = new int[]{en2.f(0.2f, mp4Var.h[0], -1), en2.f(0.2f, mp4Var.h[1], -1)};
                            }
                            mp4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new kk(mp4Var, iArr2, (byte) 15));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            n0cVar.F = iArr[mp4Var.e];
                            return;
                        }
                        return;
                    default:
                        n0cVar.d.setChecked(!knbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            de0 de0Var = new de0(context);
            de0VarArr[i2] = de0Var;
            l0cVar.addView(de0Var, que.e(28, 28, 17));
        }
        frameLayout.addView(l0cVar, que.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(kg5Var);
        linearLayout2.addView(frameLayout);
        int M = gl.M(16.0f);
        int i3 = pqb.d6;
        Drawable d0 = pqb.d0(M, getThemedColor(i3));
        jrb M2 = nrb.M(i3);
        kqb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        nrb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, que.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = me4.k(context, 2131232152);
            nrb.s(k, pqb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            l0cVar.addView(k, que.e(22, 22, 17));
            frameLayout2.addView(new View(context), que.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = pqb.d0(gl.M(16.0f), getThemedColor(i3));
            jrb M3 = nrb.M(i3);
            kqb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            nrb.j(frameLayout3, d02, M3, null, resourceProvider2);
            knb knbVar = new knb(context);
            this.d = knbVar;
            knbVar.getCheckBox().setDrawIconType(0);
            this.d.d(sc6.M0(2131751172, null), !this.x.hidden, false, false);
            knb knbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = pqb.i6;
            nrb.R(knbVar2, pqb.Z(themedColor, getThemedColor(i4), 16, 16), nrb.M(i3), nrb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final n0c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    knb knbVar3;
                    byte b = r2;
                    n0c n0cVar = this.b;
                    switch (b) {
                        case 0:
                            if (n0cVar.b == 0 && n0cVar.x == null) {
                                mp4 mp4Var = n0cVar.y;
                                int i22 = mp4Var.e + 1;
                                mp4Var.e = i22;
                                int[] iArr = mp4.k;
                                if (i22 > 5) {
                                    mp4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = mp4Var.h;
                                int i32 = iArr[i22];
                                mp4Var.i = i32;
                                mp4Var.h = (int[]) mp4.l.get(i32);
                                if (pqb.I.o()) {
                                    mp4Var.h = new int[]{en2.f(0.2f, mp4Var.h[0], -1), en2.f(0.2f, mp4Var.h[1], -1)};
                                }
                                mp4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new kk(mp4Var, iArr2, (byte) 15));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                n0cVar.F = iArr[mp4Var.e];
                                return;
                            }
                            return;
                        default:
                            n0cVar.d.setChecked(!knbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, que.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, que.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            xnb xnbVar = new xnb(context);
            xnbVar.setText(sc6.M0(2131751171, null));
            frameLayout2.addView(xnbVar, que.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            m0c m0cVar = new m0c(this, this, getParentActivity());
            this.f = m0cVar;
            m0cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, que.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            in2 e = pp4.e(this.F, "");
            this.y = (mp4) e.a;
            this.w = new gd9(context);
            in2 in2Var = new in2(e, this.w, 0, 0);
            in2Var.x = true;
            this.f.setForumIconDrawable(in2Var);
            this.s = in2Var;
            gd9 gd9Var = this.w;
            de0 de0Var2 = de0VarArr[0];
            ArrayList arrayList = gd9Var.n;
            if (!arrayList.contains(de0Var2)) {
                arrayList.add(de0Var2);
            }
            gd9 gd9Var2 = this.w;
            de0 de0Var3 = de0VarArr[1];
            ArrayList arrayList2 = gd9Var2.n;
            if (!arrayList2.contains(de0Var3)) {
                arrayList2.add(de0Var3);
            }
            de0VarArr[0].setImageDrawable(this.s);
            gl.U3(de0VarArr[0], true, 1.0f, true, false);
            gl.U3(de0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(de0VarArr[0]);
            this.y.d.add(de0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, que.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            e0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            e0(0L, true);
        }
        return this.fragmentView;
    }

    public final void e0(Long l, boolean z) {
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
                    TLRPC.Document e = vl.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        e31.b0(this).r(e, gl.T2(sc6.M0(2131743511, null)), sc6.M0(2131746754, null), new i0c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    vl vlVar = new vl(10, this.currentAccount, longValue);
                    vlVar.setColorFilter(pqb.v3);
                    de0VarArr[1].setAnimatedEmojiDrawable(vlVar);
                    de0VarArr[1].setImageDrawable(null);
                } else {
                    u36 u36Var = new u36(1, null);
                    u36Var.a(this.n);
                    this.w.b(u36Var, false);
                    de0VarArr[1].setImageDrawable(this.s);
                    de0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                de0 de0Var = de0VarArr[0];
                de0 de0Var2 = de0VarArr[1];
                de0VarArr[0] = de0Var2;
                de0VarArr[1] = de0Var;
                gl.U3(de0Var2, true, 0.5f, true, true);
                gl.U3(de0VarArr[1], false, 0.5f, true, true);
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
            this.F = mp4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        gl.F3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        m0c m0cVar = this.f;
        if (m0cVar != null) {
            m0cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
