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
public final class vc2 extends e implements f38 {
    public final Paint H;
    public yuc I;
    public final ArrayList J;
    public final ArrayList K;
    public final LinkedHashMap L;
    public final ArrayList M;
    public final LinkedHashMap N;
    public final ArrayList O;
    public boolean P;
    public int Q;
    public final int R;
    public boolean S;
    public boolean T;
    public fp0 U;
    public final TLRPC.ChatFull V;
    public final long W;
    public int X;
    public int Y;
    public TLRPC.Chat Z;
    public boolean a;
    public TL_stories.TL_premium_boostsStatus a0;
    public tc2 b;
    public int b0;
    public me c;
    public int c0;
    public dg0 d;
    public boolean d0;
    public g5c e;
    public final nc2 e0;
    public s5c f;
    public sc2 h;
    public n6b n;
    public g5c r;
    public vvc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public vc2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.h2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new nc2(this, (byte) 6);
        this.W = j;
        this.V = chatFull;
    }

    @Override
    public final boolean canBeginSlide() {
        if (k0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && hx5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.I;
    }

    public final void i0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(co coVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(coVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            co[] coVarArr = (co[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), co.class);
            for (co coVar2 : coVarArr) {
                coVar2.setAnimateChanges();
            }
        }
    }

    public final boolean k0(boolean z) {
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a0;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = xo6.M0(2131743281, "UnsavedChanges");
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131745968, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(xo6.M0(2131754169, "ApplyTheme"), new we(this) {
                public final vc2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    vc2 vc2Var = this.b;
                    switch (b) {
                        case 0:
                            vc2Var.s.performClick();
                            return;
                        default:
                            vc2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(xo6.M0(2131751329, null), new we(this) {
                public final vc2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    vc2 vc2Var = this.b;
                    switch (b) {
                        case 0:
                            vc2Var.s.performClick();
                            return;
                        default:
                            vc2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void l0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = o0(true).size();
        this.b0 = size;
        if (this.a0.level < size) {
            if (z) {
                d61.b0(this).Q(2131623982, 36, cn.W2(xo6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
            }
            this.s.setLvlRequiredState(this.b0);
            return;
        }
        this.s.g(null, true);
    }

    public final void m0() {
        if (this.S) {
            this.S = false;
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            } else {
                this.h.clearFocus();
            }
            j38.e().k(j38.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean n0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        co[] coVarArr = (co[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, co.class);
        for (co coVar : coVarArr) {
            this.L.remove(Long.valueOf(coVar.documentId));
            this.M.remove(Long.valueOf(coVar.documentId));
            this.b.z(Long.valueOf(coVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        l0(false);
        return true;
    }

    public final ArrayList o0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.M;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.O;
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
    public final boolean onBackPressed(boolean z) {
        if (this.S) {
            if (z) {
                m0();
                return false;
            }
        } else if (!k0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        pq7 messagesController = getMessagesController();
        long j = this.W;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        this.Z = N0;
        if (N0 == null) {
            TLRPC.Chat Q = et7.a0(this.currentAccount).Q(j);
            this.Z = Q;
            if (Q != null) {
                getMessagesController().f4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().H0().a(-j, new oc2(this, (byte) 0));
            getNotificationCenter().b(this, j38.e5);
            this.O.addAll(getMediaDataController().n);
            j38.e().k(j38.l1, 512);
            getNotificationCenter().b(this, j38.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cn.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().Y4(this.W, this.c0, o0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, j38.e5);
        getNotificationCenter().n(this, j38.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        s0();
        t0();
        u0();
    }

    @Override
    public final void onPause() {
        this.d0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.d0) {
            this.d0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.S) {
                this.h.L(false);
                cn.h3(new nc2(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            g5c g5cVar = this.e;
            if (g5cVar != null && (g5cVar.getBackground() instanceof ColorDrawable)) {
                g5c g5cVar2 = this.e;
                if (g5cVar2.e.h) {
                    i = l8c.Z5;
                } else {
                    i = l8c.Y5;
                }
                g5cVar2.setBackgroundColor(l8c.v0(null, i, false));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && this.c0 != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.T = true;
            if (!z2) {
                if (this.b == null) {
                    tc2 tc2Var = new tc2(this, this, getParentActivity(), getResourceProvider(), l8c.u0(l8c.A6, getResourceProvider()));
                    this.b = tc2Var;
                    tc2Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    n9c.h(l8c.X5, null, this.b);
                    this.c.addView(this.b, mgf.e(-1, -2, 80));
                    dg0 dg0Var = new dg0(getParentActivity(), getResourceProvider());
                    this.d = dg0Var;
                    dg0Var.setOnBackspace(new oc2(this, (byte) 1));
                    this.c.addView(this.d, mgf.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.M;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.w((Long) obj, false);
                    }
                }
                cn.h3(new wd((byte) 22), 200L);
            }
        }
    }

    public final void p0(int i, boolean z, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        if (this.c0 != i || this.a != z) {
            this.a = z;
            if (i != 1 && i != 0 && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.e.setChecked(z3);
            if (z3) {
                i2 = l8c.Z5;
            } else {
                i2 = l8c.Y5;
            }
            int v0 = l8c.v0(null, i2, false);
            g5c g5cVar = this.e;
            if (z2) {
                if (z3) {
                    g5cVar.b(v0, true);
                } else {
                    g5cVar.setBackgroundColorAnimatedReverse(v0);
                }
            } else {
                if (z3) {
                    i3 = l8c.Z5;
                } else {
                    i3 = l8c.Y5;
                }
                n9c.h(i3, null, g5cVar);
            }
            this.c0 = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    m0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93.f).setListener(new q01(this, (byte) 25)).start();
                    this.h.setFocusableInTouchMode(false);
                    this.I.j3.O(true);
                    return;
                }
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(false);
                return;
            }
            this.w.setVisibility(0);
            this.I.j3.O(z2);
            if (z2) {
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(m93.f).start();
                this.I.post(new nc2(this, (byte) 1));
                LinkedHashMap linkedHashMap = this.L;
                if (linkedHashMap.isEmpty()) {
                    this.b.O.clear();
                    this.h.setText("");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    ArrayList arrayList = this.O;
                    int size = arrayList.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < size) {
                        int i6 = i5 + 1;
                        sm9.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.R) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    xia xiaVar = this.b.t0;
                    if (xiaVar != null) {
                        xiaVar.f();
                    }
                    l0(false);
                }
            }
        }
    }

    public final void q0(float f) {
        float a = qhf.a(f, 0.0f, 1.0f);
        me meVar = this.c;
        if (meVar != null && this.w != null) {
            meVar.setTranslationY((1.0f - a) * meVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        s0();
        u0();
    }

    public final void r0() {
        g5c g5cVar = this.r;
        boolean z = g5cVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            g5cVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            co coVar = (co) linkedHashMap.remove(-1L);
            if (coVar != null) {
                coVar.setRemoved(new c12(this, coVar, (byte) 22));
            }
            j0(coVar);
            this.b.w(-1L, true);
            l0(false);
            this.h.setMaxLength(i);
            p0(this.c0, this.a, true);
        } else {
            g5cVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                uc2 uc2Var = new uc2(this);
                uc2Var.cacheType = rn.f();
                uc2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, uc2Var);
                spannableString.setSpan(uc2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                l0(true);
                j0(uc2Var);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            p0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void s0() {
        float f;
        if (this.w != null && this.s != null) {
            fp0 fp0Var = this.U;
            if (fp0Var != null) {
                f = fp0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = cn.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = cn.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void t0() {
        if (this.c != null) {
            this.H.setColor(l8c.u0(l8c.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void u0() {
        float f;
        if (this.I == null) {
            return;
        }
        fp0 fp0Var = this.U;
        if (fp0Var != null) {
            f = fp0Var.e;
        } else {
            f = 0.0f;
        }
        int Y1 = cn.Y1(f, cn.M(72.0f), cn.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        yuc yucVar = this.I;
        b36 b36Var = this.mSystemInsets;
        zi0.i(yucVar, b36Var.b, b36Var.d, a.getCurrentActionBarHeight(), Y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
