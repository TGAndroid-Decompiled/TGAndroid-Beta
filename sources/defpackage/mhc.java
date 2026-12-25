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
public final class mhc extends e {
    public wx1 H;
    public int I;
    public rp J;
    public long a;
    public long b;
    public long c;
    public z3c d;
    public EditTextBoldCursor e;
    public lhc f;
    public yg0[] h;
    public String n;
    public boolean r;
    public qr2 s;
    public pr9 w;
    public TLRPC.TL_forumTopic x;
    public kx4 y;

    public static mhc m0(long j, long j2) {
        Bundle j3 = jz6.j(j, "chat_id");
        j3.putLong("topic_id", j2);
        ?? eVar = new e(j3);
        eVar.h = new yg0[2];
        eVar.n = "";
        eVar.J = new rp((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        yg0[] yg0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(uo6.M0(2131751139, null));
        } else {
            aVar.setTitle(uo6.M0(2131747885, null));
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new ihc(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.z().d(1, uo6.M0(2131751676, null));
        } else {
            aVar2.z().a(2, 2131231251);
        }
        a aVar3 = this.actionBar;
        int i = d7c.U6;
        f8c.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        j5b j5bVar = new j5b(context, null);
        this.fragmentView = j5bVar;
        f8c.h(i, getResourceProvider(), j5bVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        j5bVar.addView(linearLayout);
        tr5 tr5Var = new tr5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            tr5Var.setText(uo6.M0(2131751672, null));
        } else {
            tr5Var.setText(uo6.M0(2131751624, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(uo6.M0(2131751036, null));
        f8c.A(this.e, d7c.Ge, getResourceProvider());
        f8c.X(this.e, d7c.Fe, getResourceProvider());
        this.e.setPadding(cn.M(0.0f), this.e.getPaddingTop(), cn.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, eff.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new ms6(this, (byte) 22));
        khc khcVar = new khc(context, (byte) 0);
        khcVar.setOnClickListener(new View.OnClickListener(this) {
            public final mhc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                z3c z3cVar;
                byte b = r2;
                mhc mhcVar = this.b;
                switch (b) {
                    case 0:
                        if (mhcVar.b == 0 && mhcVar.x == null) {
                            kx4 kx4Var = mhcVar.y;
                            int i2 = kx4Var.e + 1;
                            kx4Var.e = i2;
                            int[] iArr = kx4.k;
                            if (i2 > 5) {
                                kx4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = kx4Var.h;
                            int i3 = iArr[i2];
                            kx4Var.i = i3;
                            kx4Var.h = (int[]) kx4.l.get(i3);
                            if (d7c.I.o()) {
                                kx4Var.h = new int[]{mr2.f(0.2f, kx4Var.h[0], -1), mr2.f(0.2f, kx4Var.h[1], -1)};
                            }
                            kx4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new gm(kx4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            mhcVar.I = iArr[kx4Var.e];
                            return;
                        }
                        return;
                    default:
                        mhcVar.d.setChecked(!z3cVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            yg0 yg0Var = new yg0(context);
            yg0VarArr[i2] = yg0Var;
            khcVar.addView(yg0Var, eff.e(28, 28, 17));
        }
        frameLayout.addView(khcVar, eff.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(tr5Var);
        linearLayout2.addView(frameLayout);
        int M = cn.M(16.0f);
        int i3 = d7c.X5;
        Drawable b0 = d7c.b0(M, getThemedColor(i3));
        b8c M2 = f8c.M(i3);
        z6c resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        f8c.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, eff.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView l = pl4.l(context, 2131232159);
            f8c.s(l, d7c.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            khcVar.addView(l, eff.e(22, 22, 17));
            frameLayout2.addView(new View(context), eff.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = d7c.b0(cn.M(16.0f), getThemedColor(i3));
            b8c M3 = f8c.M(i3);
            z6c resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            f8c.j(frameLayout3, b02, M3, null, resourceProvider2);
            z3c z3cVar = new z3c(context);
            this.d = z3cVar;
            z3cVar.getCheckBox().setDrawIconType(0);
            this.d.d(uo6.M0(2131751138, null), !this.x.hidden, false, false);
            z3c z3cVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = d7c.c6;
            f8c.R(z3cVar2, d7c.X(themedColor, getThemedColor(i4), 16, 16), f8c.M(i3), f8c.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final mhc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    z3c z3cVar3;
                    byte b = r2;
                    mhc mhcVar = this.b;
                    switch (b) {
                        case 0:
                            if (mhcVar.b == 0 && mhcVar.x == null) {
                                kx4 kx4Var = mhcVar.y;
                                int i22 = kx4Var.e + 1;
                                kx4Var.e = i22;
                                int[] iArr = kx4.k;
                                if (i22 > 5) {
                                    kx4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = kx4Var.h;
                                int i32 = iArr[i22];
                                kx4Var.i = i32;
                                kx4Var.h = (int[]) kx4.l.get(i32);
                                if (d7c.I.o()) {
                                    kx4Var.h = new int[]{mr2.f(0.2f, kx4Var.h[0], -1), mr2.f(0.2f, kx4Var.h[1], -1)};
                                }
                                kx4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new gm(kx4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                mhcVar.I = iArr[kx4Var.e];
                                return;
                            }
                            return;
                        default:
                            mhcVar.d.setChecked(!z3cVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, eff.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, eff.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            m4c m4cVar = new m4c(context);
            m4cVar.setText(uo6.M0(2131751137, null));
            frameLayout2.addView(m4cVar, eff.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            lhc lhcVar = new lhc(this, this, getParentActivity());
            this.f = lhcVar;
            lhcVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, eff.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            qr2 d = nx4.d(this.I, "");
            this.y = (kx4) d.a;
            this.w = new pr9(context);
            qr2 qr2Var = new qr2(d, this.w, 0, 0);
            qr2Var.x = true;
            this.f.setForumIconDrawable(qr2Var);
            this.s = qr2Var;
            pr9 pr9Var = this.w;
            yg0 yg0Var2 = yg0VarArr[0];
            ArrayList arrayList = pr9Var.n;
            if (!arrayList.contains(yg0Var2)) {
                arrayList.add(yg0Var2);
            }
            pr9 pr9Var2 = this.w;
            yg0 yg0Var3 = yg0VarArr[1];
            ArrayList arrayList2 = pr9Var2.n;
            if (!arrayList2.contains(yg0Var3)) {
                arrayList2.add(yg0Var3);
            }
            yg0VarArr[0].setImageDrawable(this.s);
            cn.X3(yg0VarArr[0], true, 1.0f, true, false);
            cn.X3(yg0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(yg0VarArr[0]);
            this.y.d.add(yg0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, eff.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            n0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            n0(0L, true);
        }
        return this.fragmentView;
    }

    public final void n0(Long l, boolean z) {
        long longValue;
        yg0[] yg0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = rn.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        b61.b0(this).r(e, cn.W2(uo6.M0(2131743313, null)), uo6.M0(2131746599, null), new hhc(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    rn rnVar = new rn(10, this.currentAccount, longValue);
                    rnVar.setColorFilter(d7c.p3);
                    yg0VarArr[1].setAnimatedEmojiDrawable(rnVar);
                    yg0VarArr[1].setImageDrawable(null);
                } else {
                    uf6 uf6Var = new uf6(1, null);
                    uf6Var.a(this.n);
                    this.w.b(uf6Var, false);
                    yg0VarArr[1].setImageDrawable(this.s);
                    yg0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                yg0 yg0Var = yg0VarArr[0];
                yg0 yg0Var2 = yg0VarArr[1];
                yg0VarArr[0] = yg0Var2;
                yg0VarArr[1] = yg0Var;
                cn.X3(yg0Var2, true, 0.5f, true, true);
                cn.X3(yg0VarArr[1], false, 0.5f, true, true);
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
            this.I = kx4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        cn.I3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        lhc lhcVar = this.f;
        if (lhcVar != null) {
            lhcVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
