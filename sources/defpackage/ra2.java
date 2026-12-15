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
public final class ra2 extends e implements nv7 {
    public final Paint E;
    public wjc F;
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
    public pa2 b;
    public final ja2 b0;
    public kd c;
    public se0 d;
    public avb e;
    public mvb f;
    public oa2 h;
    public rwa n;
    public avb r;
    public rkc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ra2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().n4.b2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new ja2(this, (byte) 6);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra2.createView(android.content.Context):android.view.View");
    }

    public final void d0(bn bnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(bnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            bn[] bnVarArr = (bn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), bn.class);
            for (bn bnVar2 : bnVarArr) {
                bnVar2.setAnimateChanges();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            fr5 fr5Var = this.parentLayout;
            if (fr5Var != null && fr5Var.getLastFragment() == this) {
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
            String M0 = hi6.M0(2131743393, "UnsavedChanges");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131746049, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(hi6.M0(2131754201, "ApplyTheme"), new vd(this) {
                public final ra2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    ra2 ra2Var = this.b;
                    switch (b) {
                        case 0:
                            ra2Var.s.performClick();
                            return;
                        default:
                            ra2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(hi6.M0(2131751365, null), new vd(this) {
                public final ra2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    ra2 ra2Var = this.b;
                    switch (b) {
                        case 0:
                            ra2Var.s.performClick();
                            return;
                        default:
                            ra2Var.finishFragment();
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
                m41.b0(this).Q(2131623982, 36, bm.V2(hi6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            rv7.e().k(rv7.l1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final boolean h0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, bn.class);
        for (bn bnVar : bnVarArr) {
            this.I.remove(Long.valueOf(bnVar.documentId));
            this.J.remove(Long.valueOf(bnVar.documentId));
            this.b.A(Long.valueOf(bnVar.documentId));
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
                i2 = cyb.Z5;
            } else {
                i2 = cyb.Y5;
            }
            int v0 = cyb.v0(null, i2, false);
            avb avbVar = this.e;
            if (z2) {
                if (z3) {
                    avbVar.b(v0, true);
                } else {
                    avbVar.setBackgroundColorAnimatedReverse(v0);
                }
            } else {
                if (z3) {
                    i3 = cyb.Z5;
                } else {
                    i3 = cyb.Y5;
                }
                ezb.h(i3, null, avbVar);
            }
            this.Z = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    g0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73.f).setListener(new o91(this, (byte) 22)).start();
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
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73.f).start();
                this.F.post(new ja2(this, (byte) 1));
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
                        ae9.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.O) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    k9a k9aVar = this.b.q0;
                    if (k9aVar != null) {
                        k9aVar.f();
                    }
                    f0(false);
                }
            }
        }
    }

    public final void k0(float f) {
        float a = m4f.a(f, 0.0f, 1.0f);
        kd kdVar = this.c;
        if (kdVar != null && this.w != null) {
            kdVar.setTranslationY((1.0f - a) * kdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        m0();
        o0();
    }

    public final void l0() {
        avb avbVar = this.r;
        boolean z = avbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            avbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            bn bnVar = (bn) linkedHashMap.remove(-1L);
            if (bnVar != null) {
                bnVar.setRemoved(new kz1(this, bnVar, (byte) 20));
            }
            d0(bnVar);
            this.b.x(-1L, true);
            f0(false);
            this.h.setMaxLength(i);
            j0(this.Z, this.a, true);
        } else {
            avbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                qa2 qa2Var = new qa2(this);
                qa2Var.cacheType = qm.f();
                qa2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, qa2Var);
                spannableString.setSpan(qa2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                f0(true);
                d0(qa2Var);
            } catch (Exception e) {
                bg4.g(e, true);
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
            layoutParams.height = bm.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = bm.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void n0() {
        if (this.c != null) {
            this.E.setColor(cyb.u0(cyb.X5, this.resourceProvider));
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
        int X1 = bm.X1(f, bm.M(72.0f), bm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        wjc wjcVar = this.F;
        uw5 uw5Var = this.mSystemInsets;
        oh0.i(wjcVar, uw5Var.b, uw5Var.d, a.getCurrentActionBarHeight(), X1);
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
        lj7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        if (M0 == null) {
            TLRPC.Chat Q = zl7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ka2(this, (byte) 0));
            getNotificationCenter().b(this, rv7.a5);
            this.L.addAll(getMediaDataController().n);
            rv7.e().k(rv7.l1, 512);
            getNotificationCenter().b(this, rv7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bm.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, i0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, rv7.a5);
        getNotificationCenter().n(this, rv7.A1);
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
                bm.g3(new ja2(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            avb avbVar = this.e;
            if (avbVar != null && (avbVar.getBackground() instanceof ColorDrawable)) {
                avb avbVar2 = this.e;
                if (avbVar2.e.h) {
                    i = cyb.Z5;
                } else {
                    i = cyb.Y5;
                }
                avbVar2.setBackgroundColor(cyb.v0(null, i, false));
            }
        } catch (Exception e) {
            bg4.g(e, true);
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
                    pa2 pa2Var = new pa2(this, this, getParentActivity(), getResourceProvider(), cyb.u0(cyb.A6, getResourceProvider()));
                    this.b = pa2Var;
                    pa2Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    ezb.h(cyb.X5, null, this.b);
                    this.c.addView(this.b, h3f.e(-1, -2, 80));
                    se0 se0Var = new se0(getParentActivity(), getResourceProvider());
                    this.d = se0Var;
                    se0Var.setOnBackspace(new ka2(this, (byte) 1));
                    this.c.addView(this.d, h3f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.J;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.x((Long) obj, false);
                    }
                }
                bm.g3(new vc((byte) 22), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
