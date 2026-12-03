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
public final class ia2 extends e implements as7 {
    public final Paint E;
    public qfc F;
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
    public dn0 R;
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
    public ga2 b;
    public final aa2 b0;
    public hd c;
    public he0 d;
    public uqb e;
    public grb f;
    public fa2 h;
    public usa n;
    public uqb r;
    public mgc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ia2(long j, TLRPC.ChatFull chatFull) {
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
        this.b0 = new aa2(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(pm pmVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(pmVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            pm[] pmVarArr = (pm[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), pm.class);
            for (pm pmVar2 : pmVarArr) {
                pmVar2.setAnimateChanges();
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        if (d0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final android.view.View createView(android.content.Context r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia2.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(boolean z) {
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
            String M0 = qf6.M0(2131743473, "UnsavedChanges");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131746121, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(qf6.M0(2131754201, "ApplyTheme"), new nd(this) {
                public final ia2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
                    byte b = r2;
                    ia2 ia2Var = this.b;
                    switch (b) {
                        case 0:
                            ia2Var.s.performClick();
                            return;
                        default:
                            ia2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qf6.M0(2131751363, null), new nd(this) {
                public final ia2 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
                    byte b = r2;
                    ia2 ia2Var = this.b;
                    switch (b) {
                        case 0:
                            ia2Var.s.performClick();
                            return;
                        default:
                            ia2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            so5 so5Var = this.parentLayout;
            if (so5Var != null && so5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = h0(true).size();
        this.Y = size;
        if (this.X.level < size) {
            if (z) {
                c41.b0(this).Q(2131623982, 36, pl.U2(qf6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
            }
            this.s.setLvlRequiredState(this.Y);
            return;
        }
        this.s.g(null, true);
    }

    public final void f0() {
        if (this.P) {
            this.P = false;
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            } else {
                this.h.clearFocus();
            }
            es7.e().k(es7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    public final boolean g0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, pm.class);
        for (pm pmVar : pmVarArr) {
            this.I.remove(Long.valueOf(pmVar.documentId));
            this.J.remove(Long.valueOf(pmVar.documentId));
            this.b.A(Long.valueOf(pmVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final ArrayList h0(boolean z) {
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

    public final void i0(int i, boolean z, boolean z2) {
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
                i2 = wtb.f6;
            } else {
                i2 = wtb.e6;
            }
            int w0 = wtb.w0(null, i2, false);
            uqb uqbVar = this.e;
            if (z2) {
                if (z3) {
                    uqbVar.b(w0, true);
                } else {
                    uqbVar.setBackgroundColorAnimatedReverse(w0);
                }
            } else {
                if (z3) {
                    i3 = wtb.f6;
                } else {
                    i3 = wtb.e6;
                }
                uub.h(i3, null, uqbVar);
            }
            this.Z = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    f0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(k63.f).setListener(new a91(this, (byte) 22)).start();
                    this.h.setFocusableInTouchMode(false);
                    this.F.g3.O(true);
                    return;
                }
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(false);
                return;
            }
            this.w.setVisibility(0);
            this.F.g3.O(z2);
            if (z2) {
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(k63.f).start();
                this.F.post(new aa2(this, (byte) 1));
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
                        ja9.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.O) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    x5a x5aVar = this.b.q0;
                    if (x5aVar != null) {
                        x5aVar.f();
                    }
                    e0(false);
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(float f) {
        float a = yze.a(f, 0.0f, 1.0f);
        hd hdVar = this.c;
        if (hdVar != null && this.w != null) {
            hdVar.setTranslationY((1.0f - a) * hdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        uqb uqbVar = this.r;
        boolean z = uqbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            uqbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            pm pmVar = (pm) linkedHashMap.remove(-1L);
            if (pmVar != null) {
                pmVar.setRemoved(new gz1(this, pmVar, (byte) 21));
            }
            c0(pmVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            uqbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                ha2 ha2Var = new ha2(this);
                ha2Var.cacheType = em.f();
                ha2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, ha2Var);
                spannableString.setSpan(ha2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(ha2Var);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        float f;
        if (this.w != null && this.s != null) {
            dn0 dn0Var = this.R;
            if (dn0Var != null) {
                f = dn0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = pl.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = pl.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(wtb.v0(wtb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        float f;
        if (this.F == null) {
            return;
        }
        dn0 dn0Var = this.R;
        if (dn0Var != null) {
            f = dn0Var.e;
        } else {
            f = 0.0f;
        }
        int W1 = pl.W1(f, pl.M(72.0f), pl.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        qfc qfcVar = this.F;
        gu5 gu5Var = this.mSystemInsets;
        dh0.i(qfcVar, gu5Var.b, gu5Var.d, a.getCurrentActionBarHeight(), W1);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                f0();
                return false;
            }
        } else if (!d0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ah7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        if (M0 == null) {
            TLRPC.Chat Q = pj7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ba2(this, (byte) 0));
            getNotificationCenter().b(this, es7.Y4);
            this.L.addAll(getMediaDataController().n);
            es7.e().k(es7.j1, 512);
            getNotificationCenter().b(this, es7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pl.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, es7.Y4);
        getNotificationCenter().n(this, es7.y1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        l0();
        m0();
        n0();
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
                pl.f3(new aa2(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            uqb uqbVar = this.e;
            if (uqbVar != null && (uqbVar.getBackground() instanceof ColorDrawable)) {
                uqb uqbVar2 = this.e;
                if (uqbVar2.e.h) {
                    i = wtb.f6;
                } else {
                    i = wtb.e6;
                }
                uqbVar2.setBackgroundColor(wtb.w0(null, i, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
                    ga2 ga2Var = new ga2(this, this, getParentActivity(), getResourceProvider(), wtb.v0(wtb.G6, getResourceProvider()));
                    this.b = ga2Var;
                    ga2Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    uub.h(wtb.d6, null, this.b);
                    this.c.addView(this.b, sye.e(-1, -2, 80));
                    he0 he0Var = new he0(getParentActivity(), getResourceProvider());
                    this.d = he0Var;
                    he0Var.setOnBackspace(new ba2(this, (byte) 1));
                    this.c.addView(this.d, sye.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.J;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.x((Long) obj, false);
                    }
                }
                pl.f3(new sc((byte) 22), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
