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
public final class a2e extends e {
    public rx1 H;
    public int I;
    public pp J;
    public long a;
    public long b;
    public long c;
    public kod d;
    public EditTextBoldCursor e;
    public z1e f;
    public vg0[] h;
    public String n;
    public boolean r;
    public kr2 s;
    public js9 w;
    public TLRPC.TL_forumTopic x;
    public gx4 y;

    public static a2e n0(long j, long j2) {
        Bundle j3 = qz6.j(j, "chat_id");
        j3.putLong("topic_id", j2);
        ?? eVar = new e(j3);
        eVar.h = new vg0[2];
        eVar.n = "";
        eVar.J = new pp((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        vg0[] vg0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(qo6.M0(2131751139, null));
        } else {
            aVar.setTitle(qo6.M0(2131747885, null));
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new w1e(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.y().d(1, qo6.M0(2131751676, null));
        } else {
            aVar2.y().a(2, 2131231251);
        }
        a aVar3 = this.actionBar;
        int i = ord.U6;
        qsd.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        b6b b6bVar = new b6b(context, null);
        this.fragmentView = b6bVar;
        qsd.h(i, getResourceProvider(), b6bVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        b6bVar.addView(linearLayout);
        or5 or5Var = new or5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            or5Var.setText(qo6.M0(2131751672, null));
        } else {
            or5Var.setText(qo6.M0(2131751624, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(qo6.M0(2131751036, null));
        qsd.A(this.e, ord.Ge, getResourceProvider());
        qsd.X(this.e, ord.Fe, getResourceProvider());
        this.e.setPadding(an.M(0.0f), this.e.getPaddingTop(), an.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, tzg.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new is6(this, (byte) 23));
        y1e y1eVar = new y1e(context, (byte) 0);
        y1eVar.setOnClickListener(new View.OnClickListener(this) {
            public final a2e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                kod kodVar;
                byte b = r2;
                a2e a2eVar = this.b;
                switch (b) {
                    case 0:
                        if (a2eVar.b == 0 && a2eVar.x == null) {
                            gx4 gx4Var = a2eVar.y;
                            int i2 = gx4Var.e + 1;
                            gx4Var.e = i2;
                            int[] iArr = gx4.k;
                            if (i2 > 5) {
                                gx4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = gx4Var.h;
                            int i3 = iArr[i2];
                            gx4Var.i = i3;
                            gx4Var.h = (int[]) gx4.l.get(i3);
                            if (ord.I.o()) {
                                gx4Var.h = new int[]{gr2.f(0.2f, gx4Var.h[0], -1), gr2.f(0.2f, gx4Var.h[1], -1)};
                            }
                            gx4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new em(gx4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            a2eVar.I = iArr[gx4Var.e];
                            return;
                        }
                        return;
                    default:
                        a2eVar.d.setChecked(!kodVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            vg0 vg0Var = new vg0(context);
            vg0VarArr[i2] = vg0Var;
            y1eVar.addView(vg0Var, tzg.e(28, 28, 17));
        }
        frameLayout.addView(y1eVar, tzg.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(or5Var);
        linearLayout2.addView(frameLayout);
        int M = an.M(16.0f);
        int i3 = ord.X5;
        Drawable b0 = ord.b0(M, getThemedColor(i3));
        msd M2 = qsd.M(i3);
        krd resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        qsd.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, tzg.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView l = kl4.l(context, 2131232159);
            qsd.s(l, ord.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            y1eVar.addView(l, tzg.e(22, 22, 17));
            frameLayout2.addView(new View(context), tzg.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = ord.b0(an.M(16.0f), getThemedColor(i3));
            msd M3 = qsd.M(i3);
            krd resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            qsd.j(frameLayout3, b02, M3, null, resourceProvider2);
            kod kodVar = new kod(context);
            this.d = kodVar;
            kodVar.getCheckBox().setDrawIconType(0);
            this.d.d(qo6.M0(2131751138, null), !this.x.hidden, false, false);
            kod kodVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = ord.c6;
            qsd.R(kodVar2, ord.X(themedColor, getThemedColor(i4), 16, 16), qsd.M(i3), qsd.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final a2e b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    kod kodVar3;
                    byte b = r2;
                    a2e a2eVar = this.b;
                    switch (b) {
                        case 0:
                            if (a2eVar.b == 0 && a2eVar.x == null) {
                                gx4 gx4Var = a2eVar.y;
                                int i22 = gx4Var.e + 1;
                                gx4Var.e = i22;
                                int[] iArr = gx4.k;
                                if (i22 > 5) {
                                    gx4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = gx4Var.h;
                                int i32 = iArr[i22];
                                gx4Var.i = i32;
                                gx4Var.h = (int[]) gx4.l.get(i32);
                                if (ord.I.o()) {
                                    gx4Var.h = new int[]{gr2.f(0.2f, gx4Var.h[0], -1), gr2.f(0.2f, gx4Var.h[1], -1)};
                                }
                                gx4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new em(gx4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                a2eVar.I = iArr[gx4Var.e];
                                return;
                            }
                            return;
                        default:
                            a2eVar.d.setChecked(!kodVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, tzg.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, tzg.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            xod xodVar = new xod(context);
            xodVar.setText(qo6.M0(2131751137, null));
            frameLayout2.addView(xodVar, tzg.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            z1e z1eVar = new z1e(this, this, getParentActivity());
            this.f = z1eVar;
            z1eVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, tzg.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            kr2 d = jx4.d(this.I, "");
            this.y = (gx4) d.a;
            this.w = new js9(context);
            kr2 kr2Var = new kr2(d, this.w, 0, 0);
            kr2Var.x = true;
            this.f.setForumIconDrawable(kr2Var);
            this.s = kr2Var;
            js9 js9Var = this.w;
            vg0 vg0Var2 = vg0VarArr[0];
            ArrayList arrayList = js9Var.n;
            if (!arrayList.contains(vg0Var2)) {
                arrayList.add(vg0Var2);
            }
            js9 js9Var2 = this.w;
            vg0 vg0Var3 = vg0VarArr[1];
            ArrayList arrayList2 = js9Var2.n;
            if (!arrayList2.contains(vg0Var3)) {
                arrayList2.add(vg0Var3);
            }
            vg0VarArr[0].setImageDrawable(this.s);
            an.Y3(vg0VarArr[0], true, 1.0f, true, false);
            an.Y3(vg0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(vg0VarArr[0]);
            this.y.d.add(vg0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, tzg.c(-1.0f, -1));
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
        vg0[] vg0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = pn.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        x51.b0(this).r(e, an.X2(qo6.M0(2131743313, null)), qo6.M0(2131746599, null), new u1e(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    pn pnVar = new pn(10, this.currentAccount, longValue);
                    pnVar.setColorFilter(ord.p3);
                    vg0VarArr[1].setAnimatedEmojiDrawable(pnVar);
                    vg0VarArr[1].setImageDrawable(null);
                } else {
                    pf6 pf6Var = new pf6(1, null);
                    pf6Var.a(this.n);
                    this.w.b(pf6Var, false);
                    vg0VarArr[1].setImageDrawable(this.s);
                    vg0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                vg0 vg0Var = vg0VarArr[0];
                vg0 vg0Var2 = vg0VarArr[1];
                vg0VarArr[0] = vg0Var2;
                vg0VarArr[1] = vg0Var;
                an.Y3(vg0Var2, true, 0.5f, true, true);
                an.Y3(vg0VarArr[1], false, 0.5f, true, true);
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
            this.I = gx4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        an.J3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        z1e z1eVar = this.f;
        if (z1eVar != null) {
            z1eVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
