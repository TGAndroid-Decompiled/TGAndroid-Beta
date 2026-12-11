package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class oa2 extends e implements nu7 {
    public final Paint E;
    public whc F;
    public final ArrayList G;
    public final ArrayList H;
    public final LinkedHashMap I;
    public final ArrayList J;
    public final LinkedHashMap K;
    public final ArrayList L;
    public boolean M;
    public int N;
    public final int O;
    public boolean P;
    public boolean Q;
    public on0 R;
    public final TLRPC.ChatFull S;
    public final long T;
    public int U;
    public int V;
    public TLRPC.Chat W;
    public TL_stories.TL_premium_boostsStatus X;
    public int Y;
    public int Z;
    public boolean a;
    public boolean a0;
    public ma2 b;
    public final ga2 b0;
    public jd c;
    public re0 d;
    public ftb e;
    public rtb f;
    public la2 h;
    public gva n;
    public ftb r;
    public ric s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public oa2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().n4.c2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new ga2(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void c0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    @Override
    public final boolean canBeginSlide() {
        if (e0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa2.createView(android.content.Context):android.view.View");
    }

    public final void d0(an anVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(anVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            an[] anVarArr = (an[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), an.class);
            for (an anVar2 : anVarArr) {
                anVar2.setAnimateChanges();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            iq5 iq5Var = this.parentLayout;
            if (iq5Var != null && iq5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final boolean e0(boolean z) {
        boolean z2 = !this.I.keySet().equals(this.K.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.Y) {
            z2 = false;
        }
        if (this.M != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = jh6.M0(2131743409, "UnsavedChanges");
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131746065, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(jh6.M0(2131754201, "ApplyTheme"), new ud(this) {
                public final oa2 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i) {
                    byte b = r2;
                    oa2 oa2Var = this.b;
                    switch (b) {
                        case 0:
                            oa2Var.s.performClick();
                            return;
                        default:
                            oa2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131751365, null), new ud(this) {
                public final oa2 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i) {
                    byte b = r2;
                    oa2 oa2Var = this.b;
                    switch (b) {
                        case 0:
                            oa2Var.s.performClick();
                            return;
                        default:
                            oa2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void f0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = i0(true).size();
        this.Y = size;
        if (this.X.level < size) {
            if (z) {
                m41.b0(this).Q(2131623982, 36, am.V2(jh6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
            }
            this.s.setLvlRequiredState(this.Y);
            return;
        }
        this.s.g(null, true);
    }

    public final void g0() {
        if (this.P) {
            this.P = false;
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            } else {
                this.h.clearFocus();
            }
            ru7.e().k(ru7.l1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final boolean h0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        an[] anVarArr = (an[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, an.class);
        for (an anVar : anVarArr) {
            this.I.remove(Long.valueOf(anVar.documentId));
            this.J.remove(Long.valueOf(anVar.documentId));
            this.b.A(Long.valueOf(anVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        f0(false);
        return true;
    }

    public final ArrayList i0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.J;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.L;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj2;
                        if (l.longValue() == tL_availableReaction.activate_animation.id) {
                            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                            tL_reactionEmoji.emoticon = tL_availableReaction.reaction;
                            arrayList.add(tL_reactionEmoji);
                            break;
                        }
                    } else {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji.document_id = l.longValue();
                        arrayList.add(tL_reactionCustomEmoji);
                        arrayList2.add(tL_reactionCustomEmoji);
                        break;
                    }
                }
            }
        }
        if (z) {
            return arrayList2;
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, boolean z, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        if (this.Z != i || this.a != z) {
            this.a = z;
            if (i != 1 && i != 0 && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.e.setChecked(z3);
            if (z3) {
                i2 = jwb.f6;
            } else {
                i2 = jwb.e6;
            }
            int x0 = jwb.x0(null, i2, false);
            ftb ftbVar = this.e;
            if (z2) {
                if (z3) {
                    ftbVar.b(x0, true);
                } else {
                    ftbVar.setBackgroundColorAnimatedReverse(x0);
                }
            } else {
                if (z3) {
                    i3 = jwb.f6;
                } else {
                    i3 = jwb.e6;
                }
                hxb.h(i3, null, ftbVar);
            }
            this.Z = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    g0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63.f).setListener(new l91(this, (byte) 22)).start();
                    this.h.setFocusableInTouchMode(false);
                    this.F.h3.O(true);
                    return;
                }
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(false);
                return;
            }
            this.w.setVisibility(0);
            this.F.h3.O(z2);
            if (z2) {
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(r63.f).start();
                this.F.post(new ga2(this, (byte) 1));
                LinkedHashMap linkedHashMap = this.I;
                if (linkedHashMap.isEmpty()) {
                    this.b.L.clear();
                    this.h.setText("");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    ArrayList arrayList = this.L;
                    int size = arrayList.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < size) {
                        int i6 = i5 + 1;
                        vc9.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.O) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    d8a d8aVar = this.b.q0;
                    if (d8aVar != null) {
                        d8aVar.f();
                    }
                    f0(false);
                }
            }
        }
    }

    public final void k0(float f) {
        float a = i2f.a(f, 0.0f, 1.0f);
        jd jdVar = this.c;
        if (jdVar != null && this.w != null) {
            jdVar.setTranslationY((1.0f - a) * jdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        m0();
        o0();
    }

    public final void l0() {
        ftb ftbVar = this.r;
        boolean z = ftbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            ftbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            an anVar = (an) linkedHashMap.remove(-1L);
            if (anVar != null) {
                anVar.setRemoved(new gz1(this, anVar, (byte) 22));
            }
            d0(anVar);
            this.b.x(-1L, true);
            f0(false);
            this.h.setMaxLength(i);
            j0(this.Z, this.a, true);
        } else {
            ftbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                na2 na2Var = new na2(this);
                na2Var.cacheType = pm.f();
                na2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, na2Var);
                spannableString.setSpan(na2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                f0(true);
                d0(na2Var);
            } catch (Exception e) {
                lf4.g(e, true);
            }
            j0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void m0() {
        float f;
        if (this.w != null && this.s != null) {
            on0 on0Var = this.R;
            if (on0Var != null) {
                f = on0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = am.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = am.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void n0() {
        if (this.c != null) {
            this.E.setColor(jwb.w0(jwb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void o0() {
        float f;
        if (this.F == null) {
            return;
        }
        on0 on0Var = this.R;
        if (on0Var != null) {
            f = on0Var.e;
        } else {
            f = 0.0f;
        }
        int X1 = am.X1(f, am.M(72.0f), am.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        whc whcVar = this.F;
        xv5 xv5Var = this.mSystemInsets;
        oh0.i(whcVar, xv5Var.b, xv5Var.d, a.getCurrentActionBarHeight(), X1);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                g0();
                return false;
            }
        } else if (!e0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        li7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        if (M0 == null) {
            TLRPC.Chat Q = zk7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ha2(this, (byte) 0));
            getNotificationCenter().b(this, ru7.a5);
            this.L.addAll(getMediaDataController().n);
            ru7.e().k(ru7.l1, 512);
            getNotificationCenter().b(this, ru7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        am.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, i0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, ru7.a5);
        getNotificationCenter().n(this, ru7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        m0();
        n0();
        o0();
    }

    @Override
    public final void onPause() {
        this.a0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a0) {
            this.a0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.P) {
                this.h.L(false);
                am.g3(new ga2(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            ftb ftbVar = this.e;
            if (ftbVar != null && (ftbVar.getBackground() instanceof ColorDrawable)) {
                ftb ftbVar2 = this.e;
                if (ftbVar2.e.h) {
                    i = jwb.f6;
                } else {
                    i = jwb.e6;
                }
                ftbVar2.setBackgroundColor(jwb.x0(null, i, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && this.Z != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.Q = true;
            if (!z2) {
                if (this.b == null) {
                    ma2 ma2Var = new ma2(this, this, getParentActivity(), getResourceProvider(), jwb.w0(jwb.G6, getResourceProvider()));
                    this.b = ma2Var;
                    ma2Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    hxb.h(jwb.d6, null, this.b);
                    this.c.addView(this.b, b1f.e(-1, -2, 80));
                    re0 re0Var = new re0(getParentActivity(), getResourceProvider());
                    this.d = re0Var;
                    re0Var.setOnBackspace(new ha2(this, (byte) 1));
                    this.c.addView(this.d, b1f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.J;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.x((Long) obj, false);
                    }
                }
                am.g3(new uc((byte) 22), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
