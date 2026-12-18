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
public final class qgc extends e {
    public zw1 H;
    public int I;
    public ro J;
    public long a;
    public long b;
    public long c;
    public e3c d;
    public EditTextBoldCursor e;
    public pgc f;
    public xf0[] h;
    public String n;
    public boolean r;
    public pq2 s;
    public xq9 w;
    public TLRPC.TL_forumTopic x;
    public iw4 y;

    public static qgc m0(long j, long j2) {
        Bundle i = ny6.i(j, "chat_id");
        i.putLong("topic_id", j2);
        ?? eVar = new e(i);
        eVar.h = new xf0[2];
        eVar.n = "";
        eVar.J = new ro((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        xf0[] xf0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(on6.M0(2131751175, null));
        } else {
            aVar.setTitle(on6.M0(2131747926, null));
        }
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setActionBarMenuOnItemClick(new mgc(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.w().d(1, on6.M0(2131751712, null));
        } else {
            aVar2.w().a(2, 2131231250);
        }
        a aVar3 = this.actionBar;
        int i = j6c.U6;
        m7c.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        l4b l4bVar = new l4b(context, null);
        this.fragmentView = l4bVar;
        m7c.h(i, getResourceProvider(), l4bVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        l4bVar.addView(linearLayout);
        qq5 qq5Var = new qq5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            qq5Var.setText(on6.M0(2131751708, null));
        } else {
            qq5Var.setText(on6.M0(2131751660, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(on6.M0(2131751072, null));
        m7c.A(this.e, j6c.Ge, getResourceProvider());
        m7c.X(this.e, j6c.Fe, getResourceProvider());
        this.e.setPadding(cm.M(0.0f), this.e.getPaddingTop(), cm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, zdf.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new xr6(this, (byte) 21));
        ogc ogcVar = new ogc(context, (byte) 0);
        ogcVar.setOnClickListener(new View.OnClickListener(this) {
            public final qgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e3c e3cVar;
                byte b = r2;
                qgc qgcVar = this.b;
                switch (b) {
                    case 0:
                        if (qgcVar.b == 0 && qgcVar.x == null) {
                            iw4 iw4Var = qgcVar.y;
                            int i2 = iw4Var.e + 1;
                            iw4Var.e = i2;
                            int[] iArr = iw4.k;
                            if (i2 > 5) {
                                iw4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = iw4Var.h;
                            int i3 = iArr[i2];
                            iw4Var.i = i3;
                            iw4Var.h = (int[]) iw4.l.get(i3);
                            if (j6c.I.o()) {
                                iw4Var.h = new int[]{lq2.f(0.2f, iw4Var.h[0], -1), lq2.f(0.2f, iw4Var.h[1], -1)};
                            }
                            iw4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new gl(iw4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            qgcVar.I = iArr[iw4Var.e];
                            return;
                        }
                        return;
                    default:
                        qgcVar.d.setChecked(!e3cVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            xf0 xf0Var = new xf0(context);
            xf0VarArr[i2] = xf0Var;
            ogcVar.addView(xf0Var, zdf.e(28, 28, 17));
        }
        frameLayout.addView(ogcVar, zdf.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(qq5Var);
        linearLayout2.addView(frameLayout);
        int M = cm.M(16.0f);
        int i3 = j6c.X5;
        Drawable a0 = j6c.a0(M, getThemedColor(i3));
        i7c M2 = m7c.M(i3);
        f6c resourceProvider = getResourceProvider();
        linearLayout2.setBackground(a0);
        m7c.j(linearLayout2, a0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, zdf.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView l = nk4.l(context, 2131232158);
            m7c.s(l, j6c.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ogcVar.addView(l, zdf.e(22, 22, 17));
            frameLayout2.addView(new View(context), zdf.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable a02 = j6c.a0(cm.M(16.0f), getThemedColor(i3));
            i7c M3 = m7c.M(i3);
            f6c resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(a02);
            m7c.j(frameLayout3, a02, M3, null, resourceProvider2);
            e3c e3cVar = new e3c(context);
            this.d = e3cVar;
            e3cVar.getCheckBox().setDrawIconType(0);
            this.d.d(on6.M0(2131751174, null), !this.x.hidden, false, false);
            e3c e3cVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = j6c.c6;
            m7c.R(e3cVar2, j6c.W(themedColor, getThemedColor(i4), 16, 16), m7c.M(i3), m7c.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final qgc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    e3c e3cVar3;
                    byte b = r2;
                    qgc qgcVar = this.b;
                    switch (b) {
                        case 0:
                            if (qgcVar.b == 0 && qgcVar.x == null) {
                                iw4 iw4Var = qgcVar.y;
                                int i22 = iw4Var.e + 1;
                                iw4Var.e = i22;
                                int[] iArr = iw4.k;
                                if (i22 > 5) {
                                    iw4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = iw4Var.h;
                                int i32 = iArr[i22];
                                iw4Var.i = i32;
                                iw4Var.h = (int[]) iw4.l.get(i32);
                                if (j6c.I.o()) {
                                    iw4Var.h = new int[]{lq2.f(0.2f, iw4Var.h[0], -1), lq2.f(0.2f, iw4Var.h[1], -1)};
                                }
                                iw4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new gl(iw4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                qgcVar.I = iArr[iw4Var.e];
                                return;
                            }
                            return;
                        default:
                            qgcVar.d.setChecked(!e3cVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, zdf.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, zdf.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            r3c r3cVar = new r3c(context);
            r3cVar.setText(on6.M0(2131751173, null));
            frameLayout2.addView(r3cVar, zdf.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            pgc pgcVar = new pgc(this, this, getParentActivity());
            this.f = pgcVar;
            pgcVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, zdf.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            pq2 d = lw4.d(this.I, "");
            this.y = (iw4) d.a;
            this.w = new xq9(context);
            pq2 pq2Var = new pq2(d, this.w, 0, 0);
            pq2Var.x = true;
            this.f.setForumIconDrawable(pq2Var);
            this.s = pq2Var;
            xq9 xq9Var = this.w;
            xf0 xf0Var2 = xf0VarArr[0];
            ArrayList arrayList = xq9Var.n;
            if (!arrayList.contains(xf0Var2)) {
                arrayList.add(xf0Var2);
            }
            xq9 xq9Var2 = this.w;
            xf0 xf0Var3 = xf0VarArr[1];
            ArrayList arrayList2 = xq9Var2.n;
            if (!arrayList2.contains(xf0Var3)) {
                arrayList2.add(xf0Var3);
            }
            xf0VarArr[0].setImageDrawable(this.s);
            cm.W3(xf0VarArr[0], true, 1.0f, true, false);
            cm.W3(xf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(xf0VarArr[0]);
            this.y.d.add(xf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, zdf.c(-1.0f, -1));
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
        xf0[] xf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = rm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        d51.b0(this).r(e, cm.V2(on6.M0(2131743386, null)), on6.M0(2131746641, null), new lgc(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    rm rmVar = new rm(10, this.currentAccount, longValue);
                    rmVar.setColorFilter(j6c.p3);
                    xf0VarArr[1].setAnimatedEmojiDrawable(rmVar);
                    xf0VarArr[1].setImageDrawable(null);
                } else {
                    oe6 oe6Var = new oe6(1, null);
                    oe6Var.a(this.n);
                    this.w.b(oe6Var, false);
                    xf0VarArr[1].setImageDrawable(this.s);
                    xf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                xf0 xf0Var = xf0VarArr[0];
                xf0 xf0Var2 = xf0VarArr[1];
                xf0VarArr[0] = xf0Var2;
                xf0VarArr[1] = xf0Var;
                cm.W3(xf0Var2, true, 0.5f, true, true);
                cm.W3(xf0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().m4.f(-this.a, this.c);
            this.x = f;
            if (f == null) {
                return false;
            }
            this.I = f.icon_color;
        } else {
            this.I = iw4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        cm.H3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        pgc pgcVar = this.f;
        if (pgcVar != null) {
            pgcVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
