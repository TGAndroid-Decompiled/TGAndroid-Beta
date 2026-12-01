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
public final class d3c extends e {
    public ov1 E;
    public int F;
    public on G;
    public long a;
    public long b;
    public long c;
    public aqb d;
    public EditTextBoldCursor e;
    public c3c f;
    public ne0[] h;
    public String n;
    public boolean r;
    public co2 s;
    public sf9 w;
    public TLRPC.TL_forumTopic x;
    public nq4 y;

    public static d3c f0(long j, long j2) {
        Bundle k = rw6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new ne0[2];
        eVar.n = "";
        eVar.G = new on((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        ne0[] ne0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(ue6.M0(2131751173, null));
        } else {
            aVar.setTitle(ue6.M0(2131747997, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new z2c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().e(1, ue6.M0(2131751710, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = etb.a7;
        cub.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        wra wraVar = new wra(context, null);
        this.fragmentView = wraVar;
        cub.h(i, getResourceProvider(), wraVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        wraVar.addView(linearLayout);
        li5 li5Var = new li5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            li5Var.setText(ue6.M0(2131751706, null));
        } else {
            li5Var.setText(ue6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(ue6.M0(2131751070, null));
        cub.A(this.e, etb.Me, getResourceProvider());
        cub.X(this.e, etb.Le, getResourceProvider());
        this.e.setPadding(gl.M(0.0f), this.e.getPaddingTop(), gl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, vxe.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new uk6(this, (byte) 19));
        b3c b3cVar = new b3c(context, (byte) 0);
        b3cVar.setOnClickListener(new View.OnClickListener(this) {
            public final d3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                aqb aqbVar;
                byte b = r2;
                d3c d3cVar = this.b;
                switch (b) {
                    case 0:
                        if (d3cVar.b == 0 && d3cVar.x == null) {
                            nq4 nq4Var = d3cVar.y;
                            int i2 = nq4Var.e + 1;
                            nq4Var.e = i2;
                            int[] iArr = nq4.k;
                            if (i2 > 5) {
                                nq4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = nq4Var.h;
                            int i3 = iArr[i2];
                            nq4Var.i = i3;
                            nq4Var.h = (int[]) nq4.l.get(i3);
                            if (etb.I.o()) {
                                nq4Var.h = new int[]{yn2.f(0.2f, nq4Var.h[0], -1), yn2.f(0.2f, nq4Var.h[1], -1)};
                            }
                            nq4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new kk(nq4Var, iArr2, (byte) 16));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            d3cVar.F = iArr[nq4Var.e];
                            return;
                        }
                        return;
                    default:
                        d3cVar.d.setChecked(!aqbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            ne0 ne0Var = new ne0(context);
            ne0VarArr[i2] = ne0Var;
            b3cVar.addView(ne0Var, vxe.e(28, 28, 17));
        }
        frameLayout.addView(b3cVar, vxe.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(li5Var);
        linearLayout2.addView(frameLayout);
        int M = gl.M(16.0f);
        int i3 = etb.d6;
        Drawable d0 = etb.d0(M, getThemedColor(i3));
        ytb M2 = cub.M(i3);
        atb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        cub.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, vxe.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = nf4.k(context, 2131232152);
            cub.s(k, etb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            b3cVar.addView(k, vxe.e(22, 22, 17));
            frameLayout2.addView(new View(context), vxe.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = etb.d0(gl.M(16.0f), getThemedColor(i3));
            ytb M3 = cub.M(i3);
            atb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            cub.j(frameLayout3, d02, M3, null, resourceProvider2);
            aqb aqbVar = new aqb(context);
            this.d = aqbVar;
            aqbVar.getCheckBox().setDrawIconType(0);
            this.d.d(ue6.M0(2131751172, null), !this.x.hidden, false, false);
            aqb aqbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = etb.i6;
            cub.R(aqbVar2, etb.Z(themedColor, getThemedColor(i4), 16, 16), cub.M(i3), cub.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final d3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    aqb aqbVar3;
                    byte b = r2;
                    d3c d3cVar = this.b;
                    switch (b) {
                        case 0:
                            if (d3cVar.b == 0 && d3cVar.x == null) {
                                nq4 nq4Var = d3cVar.y;
                                int i22 = nq4Var.e + 1;
                                nq4Var.e = i22;
                                int[] iArr = nq4.k;
                                if (i22 > 5) {
                                    nq4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = nq4Var.h;
                                int i32 = iArr[i22];
                                nq4Var.i = i32;
                                nq4Var.h = (int[]) nq4.l.get(i32);
                                if (etb.I.o()) {
                                    nq4Var.h = new int[]{yn2.f(0.2f, nq4Var.h[0], -1), yn2.f(0.2f, nq4Var.h[1], -1)};
                                }
                                nq4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new kk(nq4Var, iArr2, (byte) 16));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                d3cVar.F = iArr[nq4Var.e];
                                return;
                            }
                            return;
                        default:
                            d3cVar.d.setChecked(!aqbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, vxe.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, vxe.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            nqb nqbVar = new nqb(context);
            nqbVar.setText(ue6.M0(2131751171, null));
            frameLayout2.addView(nqbVar, vxe.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            c3c c3cVar = new c3c(this, this, getParentActivity());
            this.f = c3cVar;
            c3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, vxe.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            co2 e = qq4.e(this.F, "");
            this.y = (nq4) e.a;
            this.w = new sf9(context);
            co2 co2Var = new co2(e, this.w, 0, 0);
            co2Var.x = true;
            this.f.setForumIconDrawable(co2Var);
            this.s = co2Var;
            sf9 sf9Var = this.w;
            ne0 ne0Var2 = ne0VarArr[0];
            ArrayList arrayList = sf9Var.n;
            if (!arrayList.contains(ne0Var2)) {
                arrayList.add(ne0Var2);
            }
            sf9 sf9Var2 = this.w;
            ne0 ne0Var3 = ne0VarArr[1];
            ArrayList arrayList2 = sf9Var2.n;
            if (!arrayList2.contains(ne0Var3)) {
                arrayList2.add(ne0Var3);
            }
            ne0VarArr[0].setImageDrawable(this.s);
            gl.U3(ne0VarArr[0], true, 1.0f, true, false);
            gl.U3(ne0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(ne0VarArr[0]);
            this.y.d.add(ne0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, vxe.c(-1.0f, -1));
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
        ne0[] ne0VarArr = this.h;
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
                        p31.b0(this).r(e, gl.T2(ue6.M0(2131743509, null)), ue6.M0(2131746752, null), new y2c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    vl vlVar = new vl(10, this.currentAccount, longValue);
                    vlVar.setColorFilter(etb.v3);
                    ne0VarArr[1].setAnimatedEmojiDrawable(vlVar);
                    ne0VarArr[1].setImageDrawable(null);
                } else {
                    u56 u56Var = new u56(1, null);
                    u56Var.a(this.n);
                    this.w.b(u56Var, false);
                    ne0VarArr[1].setImageDrawable(this.s);
                    ne0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                ne0 ne0Var = ne0VarArr[0];
                ne0 ne0Var2 = ne0VarArr[1];
                ne0VarArr[0] = ne0Var2;
                ne0VarArr[1] = ne0Var;
                gl.U3(ne0Var2, true, 0.5f, true, true);
                gl.U3(ne0VarArr[1], false, 0.5f, true, true);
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
            this.F = nq4.k[Math.abs(Utilities.b.nextInt() % 6)];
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
        c3c c3cVar = this.f;
        if (c3cVar != null) {
            c3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
