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
public final class k5c extends e {
    public bw1 E;
    public int F;
    public co G;
    public long a;
    public long b;
    public long c;
    public gsb d;
    public EditTextBoldCursor e;
    public j5c f;
    public bf0[] h;
    public String n;
    public boolean r;
    public qo2 s;
    public nh9 w;
    public TLRPC.TL_forumTopic x;
    public qr4 y;

    public static k5c f0(long j, long j2) {
        Bundle k = wx6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new bf0[2];
        eVar.n = "";
        eVar.G = new co((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        bf0[] bf0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(ag6.M0(2131751173, null));
        } else {
            aVar.setTitle(ag6.M0(2131747994, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new g5c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.w().e(1, ag6.M0(2131751710, null));
        } else {
            aVar2.w().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = lvb.a7;
        jwb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        bua buaVar = new bua(context, null);
        this.fragmentView = buaVar;
        jwb.h(i, getResourceProvider(), buaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        buaVar.addView(linearLayout);
        pj5 pj5Var = new pj5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            pj5Var.setText(ag6.M0(2131751706, null));
        } else {
            pj5Var.setText(ag6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(ag6.M0(2131751070, null));
        jwb.A(this.e, lvb.Me, getResourceProvider());
        jwb.X(this.e, lvb.Le, getResourceProvider());
        this.e.setPadding(pl.M(0.0f), this.e.getPaddingTop(), pl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, j0f.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new am6(this, (byte) 19));
        i5c i5cVar = new i5c(context, (byte) 0);
        i5cVar.setOnClickListener(new View.OnClickListener(this) {
            public final k5c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                gsb gsbVar;
                byte b = r2;
                k5c k5cVar = this.b;
                switch (b) {
                    case 0:
                        if (k5cVar.b == 0 && k5cVar.x == null) {
                            qr4 qr4Var = k5cVar.y;
                            int i2 = qr4Var.e + 1;
                            qr4Var.e = i2;
                            int[] iArr = qr4.k;
                            if (i2 > 5) {
                                qr4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = qr4Var.h;
                            int i3 = iArr[i2];
                            qr4Var.i = i3;
                            qr4Var.h = (int[]) qr4.l.get(i3);
                            if (lvb.I.o()) {
                                qr4Var.h = new int[]{mo2.f(0.2f, qr4Var.h[0], -1), mo2.f(0.2f, qr4Var.h[1], -1)};
                            }
                            qr4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new tk(qr4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            k5cVar.F = iArr[qr4Var.e];
                            return;
                        }
                        return;
                    default:
                        k5cVar.d.setChecked(!gsbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            bf0 bf0Var = new bf0(context);
            bf0VarArr[i2] = bf0Var;
            i5cVar.addView(bf0Var, j0f.e(28, 28, 17));
        }
        frameLayout.addView(i5cVar, j0f.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(pj5Var);
        linearLayout2.addView(frameLayout);
        int M = pl.M(16.0f);
        int i3 = lvb.d6;
        Drawable d0 = lvb.d0(M, getThemedColor(i3));
        fwb M2 = jwb.M(i3);
        hvb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        jwb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, j0f.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = tg4.k(context, 2131232152);
            jwb.s(k, lvb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            i5cVar.addView(k, j0f.e(22, 22, 17));
            frameLayout2.addView(new View(context), j0f.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = lvb.d0(pl.M(16.0f), getThemedColor(i3));
            fwb M3 = jwb.M(i3);
            hvb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            jwb.j(frameLayout3, d02, M3, null, resourceProvider2);
            gsb gsbVar = new gsb(context);
            this.d = gsbVar;
            gsbVar.getCheckBox().setDrawIconType(0);
            this.d.d(ag6.M0(2131751172, null), !this.x.hidden, false, false);
            gsb gsbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = lvb.i6;
            jwb.R(gsbVar2, lvb.Z(themedColor, getThemedColor(i4), 16, 16), jwb.M(i3), jwb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final k5c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    gsb gsbVar3;
                    byte b = r2;
                    k5c k5cVar = this.b;
                    switch (b) {
                        case 0:
                            if (k5cVar.b == 0 && k5cVar.x == null) {
                                qr4 qr4Var = k5cVar.y;
                                int i22 = qr4Var.e + 1;
                                qr4Var.e = i22;
                                int[] iArr = qr4.k;
                                if (i22 > 5) {
                                    qr4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = qr4Var.h;
                                int i32 = iArr[i22];
                                qr4Var.i = i32;
                                qr4Var.h = (int[]) qr4.l.get(i32);
                                if (lvb.I.o()) {
                                    qr4Var.h = new int[]{mo2.f(0.2f, qr4Var.h[0], -1), mo2.f(0.2f, qr4Var.h[1], -1)};
                                }
                                qr4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new tk(qr4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                k5cVar.F = iArr[qr4Var.e];
                                return;
                            }
                            return;
                        default:
                            k5cVar.d.setChecked(!gsbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, j0f.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, j0f.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            tsb tsbVar = new tsb(context);
            tsbVar.setText(ag6.M0(2131751171, null));
            frameLayout2.addView(tsbVar, j0f.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            j5c j5cVar = new j5c(this, this, getParentActivity());
            this.f = j5cVar;
            j5cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, j0f.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            qo2 e = tr4.e(this.F, "");
            this.y = (qr4) e.a;
            this.w = new nh9(context);
            qo2 qo2Var = new qo2(e, this.w, 0, 0);
            qo2Var.x = true;
            this.f.setForumIconDrawable(qo2Var);
            this.s = qo2Var;
            nh9 nh9Var = this.w;
            bf0 bf0Var2 = bf0VarArr[0];
            ArrayList arrayList = nh9Var.n;
            if (!arrayList.contains(bf0Var2)) {
                arrayList.add(bf0Var2);
            }
            nh9 nh9Var2 = this.w;
            bf0 bf0Var3 = bf0VarArr[1];
            ArrayList arrayList2 = nh9Var2.n;
            if (!arrayList2.contains(bf0Var3)) {
                arrayList2.add(bf0Var3);
            }
            bf0VarArr[0].setImageDrawable(this.s);
            pl.V3(bf0VarArr[0], true, 1.0f, true, false);
            pl.V3(bf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(bf0VarArr[0]);
            this.y.d.add(bf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, j0f.c(-1.0f, -1));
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
        bf0[] bf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = em.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        c41.b0(this).r(e, pl.U2(ag6.M0(2131743460, null)), ag6.M0(2131746709, null), new f5c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    em emVar = new em(10, this.currentAccount, longValue);
                    emVar.setColorFilter(lvb.v3);
                    bf0VarArr[1].setAnimatedEmojiDrawable(emVar);
                    bf0VarArr[1].setImageDrawable(null);
                } else {
                    z66 z66Var = new z66(1, null);
                    z66Var.a(this.n);
                    this.w.b(z66Var, false);
                    bf0VarArr[1].setImageDrawable(this.s);
                    bf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                bf0 bf0Var = bf0VarArr[0];
                bf0 bf0Var2 = bf0VarArr[1];
                bf0VarArr[0] = bf0Var2;
                bf0VarArr[1] = bf0Var;
                pl.V3(bf0Var2, true, 0.5f, true, true);
                pl.V3(bf0VarArr[1], false, 0.5f, true, true);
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
            this.F = qr4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        pl.G3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        j5c j5cVar = this.f;
        if (j5cVar != null) {
            j5cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
