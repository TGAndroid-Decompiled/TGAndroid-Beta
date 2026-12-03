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
public final class v3c extends e {
    public bw1 E;
    public int F;
    public bo G;
    public long a;
    public long b;
    public long c;
    public sqb d;
    public EditTextBoldCursor e;
    public u3c f;
    public af0[] h;
    public String n;
    public boolean r;
    public po2 s;
    public hg9 w;
    public TLRPC.TL_forumTopic x;
    public gr4 y;

    public static v3c f0(long j, long j2) {
        Bundle k = my6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new af0[2];
        eVar.n = "";
        eVar.G = new bo((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        af0[] af0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(of6.M0(2131751173, null));
        } else {
            aVar.setTitle(of6.M0(2131747994, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new r3c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.w().e(1, of6.M0(2131751710, null));
        } else {
            aVar2.w().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = wtb.a7;
        uub.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        osa osaVar = new osa(context, null);
        this.fragmentView = osaVar;
        uub.h(i, getResourceProvider(), osaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        osaVar.addView(linearLayout);
        fj5 fj5Var = new fj5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            fj5Var.setText(of6.M0(2131751706, null));
        } else {
            fj5Var.setText(of6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(of6.M0(2131751070, null));
        uub.A(this.e, wtb.Me, getResourceProvider());
        uub.X(this.e, wtb.Le, getResourceProvider());
        this.e.setPadding(ol.M(0.0f), this.e.getPaddingTop(), ol.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, sye.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new ol6(this, (byte) 19));
        t3c t3cVar = new t3c(context, (byte) 0);
        t3cVar.setOnClickListener(new View.OnClickListener(this) {
            public final v3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                sqb sqbVar;
                byte b = r2;
                v3c v3cVar = this.b;
                switch (b) {
                    case 0:
                        if (v3cVar.b == 0 && v3cVar.x == null) {
                            gr4 gr4Var = v3cVar.y;
                            int i2 = gr4Var.e + 1;
                            gr4Var.e = i2;
                            int[] iArr = gr4.k;
                            if (i2 > 5) {
                                gr4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = gr4Var.h;
                            int i3 = iArr[i2];
                            gr4Var.i = i3;
                            gr4Var.h = (int[]) gr4.l.get(i3);
                            if (wtb.I.o()) {
                                gr4Var.h = new int[]{lo2.f(0.2f, gr4Var.h[0], -1), lo2.f(0.2f, gr4Var.h[1], -1)};
                            }
                            gr4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new sk(gr4Var, iArr2, (byte) 16));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            v3cVar.F = iArr[gr4Var.e];
                            return;
                        }
                        return;
                    default:
                        v3cVar.d.setChecked(!sqbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            af0 af0Var = new af0(context);
            af0VarArr[i2] = af0Var;
            t3cVar.addView(af0Var, sye.e(28, 28, 17));
        }
        frameLayout.addView(t3cVar, sye.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(fj5Var);
        linearLayout2.addView(frameLayout);
        int M = ol.M(16.0f);
        int i3 = wtb.d6;
        Drawable d0 = wtb.d0(M, getThemedColor(i3));
        qub M2 = uub.M(i3);
        rtb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        uub.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, sye.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = ig4.k(context, 2131232152);
            uub.s(k, wtb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            t3cVar.addView(k, sye.e(22, 22, 17));
            frameLayout2.addView(new View(context), sye.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = wtb.d0(ol.M(16.0f), getThemedColor(i3));
            qub M3 = uub.M(i3);
            rtb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            uub.j(frameLayout3, d02, M3, null, resourceProvider2);
            sqb sqbVar = new sqb(context);
            this.d = sqbVar;
            sqbVar.getCheckBox().setDrawIconType(0);
            this.d.d(of6.M0(2131751172, null), !this.x.hidden, false, false);
            sqb sqbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = wtb.i6;
            uub.R(sqbVar2, wtb.Z(themedColor, getThemedColor(i4), 16, 16), uub.M(i3), uub.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final v3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    sqb sqbVar3;
                    byte b = r2;
                    v3c v3cVar = this.b;
                    switch (b) {
                        case 0:
                            if (v3cVar.b == 0 && v3cVar.x == null) {
                                gr4 gr4Var = v3cVar.y;
                                int i22 = gr4Var.e + 1;
                                gr4Var.e = i22;
                                int[] iArr = gr4.k;
                                if (i22 > 5) {
                                    gr4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = gr4Var.h;
                                int i32 = iArr[i22];
                                gr4Var.i = i32;
                                gr4Var.h = (int[]) gr4.l.get(i32);
                                if (wtb.I.o()) {
                                    gr4Var.h = new int[]{lo2.f(0.2f, gr4Var.h[0], -1), lo2.f(0.2f, gr4Var.h[1], -1)};
                                }
                                gr4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new sk(gr4Var, iArr2, (byte) 16));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                v3cVar.F = iArr[gr4Var.e];
                                return;
                            }
                            return;
                        default:
                            v3cVar.d.setChecked(!sqbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, sye.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, sye.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            frb frbVar = new frb(context);
            frbVar.setText(of6.M0(2131751171, null));
            frameLayout2.addView(frbVar, sye.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            u3c u3cVar = new u3c(this, this, getParentActivity());
            this.f = u3cVar;
            u3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, sye.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            po2 e = jr4.e(this.F, "");
            this.y = (gr4) e.a;
            this.w = new hg9(context);
            po2 po2Var = new po2(e, this.w, 0, 0);
            po2Var.x = true;
            this.f.setForumIconDrawable(po2Var);
            this.s = po2Var;
            hg9 hg9Var = this.w;
            af0 af0Var2 = af0VarArr[0];
            ArrayList arrayList = hg9Var.n;
            if (!arrayList.contains(af0Var2)) {
                arrayList.add(af0Var2);
            }
            hg9 hg9Var2 = this.w;
            af0 af0Var3 = af0VarArr[1];
            ArrayList arrayList2 = hg9Var2.n;
            if (!arrayList2.contains(af0Var3)) {
                arrayList2.add(af0Var3);
            }
            af0VarArr[0].setImageDrawable(this.s);
            ol.U3(af0VarArr[0], true, 1.0f, true, false);
            ol.U3(af0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(af0VarArr[0]);
            this.y.d.add(af0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, sye.c(-1.0f, -1));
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
        af0[] af0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = dm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        b41.b0(this).r(e, ol.T2(of6.M0(2131743505, null)), of6.M0(2131746749, null), new q3c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    dm dmVar = new dm(10, this.currentAccount, longValue);
                    dmVar.setColorFilter(wtb.v3);
                    af0VarArr[1].setAnimatedEmojiDrawable(dmVar);
                    af0VarArr[1].setImageDrawable(null);
                } else {
                    o66 o66Var = new o66(1, null);
                    o66Var.a(this.n);
                    this.w.b(o66Var, false);
                    af0VarArr[1].setImageDrawable(this.s);
                    af0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                af0 af0Var = af0VarArr[0];
                af0 af0Var2 = af0VarArr[1];
                af0VarArr[0] = af0Var2;
                af0VarArr[1] = af0Var;
                ol.U3(af0Var2, true, 0.5f, true, true);
                ol.U3(af0VarArr[1], false, 0.5f, true, true);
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
            this.F = gr4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        ol.F3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        u3c u3cVar = this.f;
        if (u3cVar != null) {
            u3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
