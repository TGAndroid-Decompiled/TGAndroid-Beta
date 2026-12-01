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
public final class b3c extends e {
    public ov1 E;
    public int F;
    public on G;
    public long a;
    public long b;
    public long c;
    public ypb d;
    public EditTextBoldCursor e;
    public a3c f;
    public ne0[] h;
    public String n;
    public boolean r;
    public co2 s;
    public rf9 w;
    public TLRPC.TL_forumTopic x;
    public oq4 y;

    public static b3c e0(long j, long j2) {
        Bundle k = sw6.k(j, "chat_id");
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
            aVar.setTitle(ve6.M0(2131751173, null));
        } else {
            aVar.setTitle(ve6.M0(2131747997, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new x2c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().e(1, ve6.M0(2131751710, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = ctb.a7;
        aub.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        vra vraVar = new vra(context, null);
        this.fragmentView = vraVar;
        aub.h(i, getResourceProvider(), vraVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        vraVar.addView(linearLayout);
        mi5 mi5Var = new mi5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            mi5Var.setText(ve6.M0(2131751706, null));
        } else {
            mi5Var.setText(ve6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(ve6.M0(2131751070, null));
        aub.A(this.e, ctb.Me, getResourceProvider());
        aub.X(this.e, ctb.Le, getResourceProvider());
        this.e.setPadding(gl.M(0.0f), this.e.getPaddingTop(), gl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, uxe.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new vk6(this, (byte) 19));
        z2c z2cVar = new z2c(context, (byte) 0);
        z2cVar.setOnClickListener(new View.OnClickListener(this) {
            public final b3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ypb ypbVar;
                byte b = r2;
                b3c b3cVar = this.b;
                switch (b) {
                    case 0:
                        if (b3cVar.b == 0 && b3cVar.x == null) {
                            oq4 oq4Var = b3cVar.y;
                            int i2 = oq4Var.e + 1;
                            oq4Var.e = i2;
                            int[] iArr = oq4.k;
                            if (i2 > 5) {
                                oq4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = oq4Var.h;
                            int i3 = iArr[i2];
                            oq4Var.i = i3;
                            oq4Var.h = (int[]) oq4.l.get(i3);
                            if (ctb.I.o()) {
                                oq4Var.h = new int[]{yn2.f(0.2f, oq4Var.h[0], -1), yn2.f(0.2f, oq4Var.h[1], -1)};
                            }
                            oq4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new kk(oq4Var, iArr2, (byte) 16));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            b3cVar.F = iArr[oq4Var.e];
                            return;
                        }
                        return;
                    default:
                        b3cVar.d.setChecked(!ypbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            ne0 ne0Var = new ne0(context);
            ne0VarArr[i2] = ne0Var;
            z2cVar.addView(ne0Var, uxe.e(28, 28, 17));
        }
        frameLayout.addView(z2cVar, uxe.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(mi5Var);
        linearLayout2.addView(frameLayout);
        int M = gl.M(16.0f);
        int i3 = ctb.d6;
        Drawable d0 = ctb.d0(M, getThemedColor(i3));
        wtb M2 = aub.M(i3);
        ysb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        aub.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, uxe.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = of4.k(context, 2131232152);
            aub.s(k, ctb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            z2cVar.addView(k, uxe.e(22, 22, 17));
            frameLayout2.addView(new View(context), uxe.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = ctb.d0(gl.M(16.0f), getThemedColor(i3));
            wtb M3 = aub.M(i3);
            ysb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            aub.j(frameLayout3, d02, M3, null, resourceProvider2);
            ypb ypbVar = new ypb(context);
            this.d = ypbVar;
            ypbVar.getCheckBox().setDrawIconType(0);
            this.d.d(ve6.M0(2131751172, null), !this.x.hidden, false, false);
            ypb ypbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = ctb.i6;
            aub.R(ypbVar2, ctb.Z(themedColor, getThemedColor(i4), 16, 16), aub.M(i3), aub.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final b3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    ypb ypbVar3;
                    byte b = r2;
                    b3c b3cVar = this.b;
                    switch (b) {
                        case 0:
                            if (b3cVar.b == 0 && b3cVar.x == null) {
                                oq4 oq4Var = b3cVar.y;
                                int i22 = oq4Var.e + 1;
                                oq4Var.e = i22;
                                int[] iArr = oq4.k;
                                if (i22 > 5) {
                                    oq4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = oq4Var.h;
                                int i32 = iArr[i22];
                                oq4Var.i = i32;
                                oq4Var.h = (int[]) oq4.l.get(i32);
                                if (ctb.I.o()) {
                                    oq4Var.h = new int[]{yn2.f(0.2f, oq4Var.h[0], -1), yn2.f(0.2f, oq4Var.h[1], -1)};
                                }
                                oq4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new kk(oq4Var, iArr2, (byte) 16));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                b3cVar.F = iArr[oq4Var.e];
                                return;
                            }
                            return;
                        default:
                            b3cVar.d.setChecked(!ypbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, uxe.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, uxe.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            lqb lqbVar = new lqb(context);
            lqbVar.setText(ve6.M0(2131751171, null));
            frameLayout2.addView(lqbVar, uxe.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            a3c a3cVar = new a3c(this, this, getParentActivity());
            this.f = a3cVar;
            a3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, uxe.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            co2 e = rq4.e(this.F, "");
            this.y = (oq4) e.a;
            this.w = new rf9(context);
            co2 co2Var = new co2(e, this.w, 0, 0);
            co2Var.x = true;
            this.f.setForumIconDrawable(co2Var);
            this.s = co2Var;
            rf9 rf9Var = this.w;
            ne0 ne0Var2 = ne0VarArr[0];
            ArrayList arrayList = rf9Var.n;
            if (!arrayList.contains(ne0Var2)) {
                arrayList.add(ne0Var2);
            }
            rf9 rf9Var2 = this.w;
            ne0 ne0Var3 = ne0VarArr[1];
            ArrayList arrayList2 = rf9Var2.n;
            if (!arrayList2.contains(ne0Var3)) {
                arrayList2.add(ne0Var3);
            }
            ne0VarArr[0].setImageDrawable(this.s);
            gl.U3(ne0VarArr[0], true, 1.0f, true, false);
            gl.U3(ne0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(ne0VarArr[0]);
            this.y.d.add(ne0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, uxe.c(-1.0f, -1));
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
                        p31.b0(this).r(e, gl.T2(ve6.M0(2131743511, null)), ve6.M0(2131746754, null), new w2c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    vl vlVar = new vl(10, this.currentAccount, longValue);
                    vlVar.setColorFilter(ctb.v3);
                    ne0VarArr[1].setAnimatedEmojiDrawable(vlVar);
                    ne0VarArr[1].setImageDrawable(null);
                } else {
                    v56 v56Var = new v56(1, null);
                    v56Var.a(this.n);
                    this.w.b(v56Var, false);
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
            this.F = oq4.k[Math.abs(Utilities.b.nextInt() % 6)];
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
        a3c a3cVar = this.f;
        if (a3cVar != null) {
            a3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
