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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class la2 extends e implements uv7 {
    public final Paint H;
    public t4f I;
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
    public fo0 U;
    public final vub V;
    public final long W;
    public int X;
    public int Y;
    public tub Z;
    public boolean a;
    public ahd a0;
    public ja2 b;
    public int b0;
    public ie c;
    public int c0;
    public if0 d;
    public boolean d0;
    public xfe e;
    public final da2 e0;
    public jge f;
    public ia2 h;
    public eva n;
    public xfe r;
    public q5f s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public la2(long j, vub vubVar) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.i2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new da2(this, (byte) 1);
        this.W = j;
        this.V = vubVar;
    }

    public static boolean h0(la2 la2Var) {
        return la2Var.inPreviewMode;
    }

    public static boolean i0(la2 la2Var) {
        return la2Var.inBubbleMode;
    }

    @Override
    public final boolean canBeginSlide() {
        if (l0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var != null && jr5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.I;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    public final void k0(nn nnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(nnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            nn[] nnVarArr = (nn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), nn.class);
            for (nn nnVar2 : nnVarArr) {
                nnVar2.setAnimateChanges();
            }
        }
    }

    public final boolean l0(boolean z) {
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        ahd ahdVar = this.a0;
        if (ahdVar != null && ahdVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = ki6.M0(2131743284, "UnsavedChanges");
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131745971, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(ki6.M0(2131754169, "ApplyTheme"), new re(this) {
                public final la2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    la2 la2Var = this.b;
                    switch (b) {
                        case 0:
                            la2Var.finishFragment();
                            return;
                        default:
                            la2Var.s.performClick();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131751329, null), new re(this) {
                public final la2 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    la2 la2Var = this.b;
                    switch (b) {
                        case 0:
                            la2Var.finishFragment();
                            return;
                        default:
                            la2Var.s.performClick();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void m0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = p0(true).size();
        this.b0 = size;
        if (this.a0.level < size) {
            if (z) {
                u41.b0(this).Q(2131623982, 36, nm.X2(ki6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
            }
            this.s.setLvlRequiredState(this.b0);
            return;
        }
        this.s.g(null, true);
    }

    public final void n0() {
        if (this.S) {
            this.S = false;
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            } else {
                this.h.clearFocus();
            }
            yv7.e().k(yv7.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean o0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, nn.class);
        for (nn nnVar : nnVarArr) {
            this.L.remove(Long.valueOf(nnVar.documentId));
            this.M.remove(Long.valueOf(nnVar.documentId));
            this.b.z(Long.valueOf(nnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        m0(false);
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.S) {
            if (z) {
                n0();
                return false;
            }
        } else if (!l0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        gj7 messagesController = getMessagesController();
        long j = this.W;
        tub O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        if (O0 == null) {
            tub R = xl7.b0(this.currentAccount).R(j);
            this.Z = R;
            if (R != null) {
                getMessagesController().h4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new ea2(this, (byte) 0));
            getNotificationCenter().b(this, yv7.e5);
            this.O.addAll(getMediaDataController().n);
            yv7.e().k(yv7.l1, 512);
            getNotificationCenter().b(this, yv7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().a5(this.W, this.c0, p0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, yv7.e5);
        getNotificationCenter().n(this, yv7.A1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        t0();
        u0();
        v0();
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
                nm.i3(new da2(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            xfe xfeVar = this.e;
            if (xfeVar != null && (xfeVar.getBackground() instanceof ColorDrawable)) {
                xfe xfeVar2 = this.e;
                if (xfeVar2.e.h) {
                    i = aje.Z5;
                } else {
                    i = aje.Y5;
                }
                xfeVar2.setBackgroundColor(aje.v0(null, i, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
                    ja2 ja2Var = new ja2(this, this, getParentActivity(), getResourceProvider(), aje.u0(aje.A6, getResourceProvider()));
                    this.b = ja2Var;
                    ja2Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    cke.h(aje.X5, null, this.b);
                    this.c.addView(this.b, nqh.e(-1, -2, 80));
                    if0 if0Var = new if0(getParentActivity(), getResourceProvider());
                    this.d = if0Var;
                    if0Var.setOnBackspace(new ea2(this, (byte) 1));
                    this.c.addView(this.d, nqh.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.M;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.w((Long) obj, false);
                    }
                }
                nm.i3(new sd((byte) 22), 200L);
            }
        }
    }

    public final ArrayList p0(boolean z) {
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
                        dqb dqbVar = (dqb) obj2;
                        if (l.longValue() == dqbVar.activate_animation.id) {
                            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                            tL_reactionEmoji.emoticon = dqbVar.reaction;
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

    public final void q0(int i, boolean z, boolean z2) {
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
                i2 = aje.Z5;
            } else {
                i2 = aje.Y5;
            }
            int v0 = aje.v0(null, i2, false);
            xfe xfeVar = this.e;
            if (z2) {
                if (z3) {
                    xfeVar.b(v0, true);
                } else {
                    xfeVar.setBackgroundColorAnimatedReverse(v0);
                }
            } else {
                if (z3) {
                    i3 = aje.Z5;
                } else {
                    i3 = aje.Y5;
                }
                cke.h(i3, null, xfeVar);
            }
            this.c0 = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    n0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63.f).setListener(new sz0(this, (byte) 24)).start();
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
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(h63.f).start();
                this.I.post(new da2(this, (byte) 2));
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
                        ld9.a((dqb) arrayList.get(i5), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.R) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    v8a v8aVar = this.b.t0;
                    if (v8aVar != null) {
                        v8aVar.f();
                    }
                    m0(false);
                }
            }
        }
    }

    public final void r0(float f) {
        float a = trh.a(f, 0.0f, 1.0f);
        ie ieVar = this.c;
        if (ieVar != null && this.w != null) {
            ieVar.setTranslationY((1.0f - a) * ieVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        xfe xfeVar = this.r;
        boolean z = xfeVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            xfeVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            nn nnVar = (nn) linkedHashMap.remove(-1L);
            if (nnVar != null) {
                nnVar.setRemoved(new az1(this, nnVar, (byte) 22));
            }
            k0(nnVar);
            this.b.w(-1L, true);
            m0(false);
            this.h.setMaxLength(i);
            q0(this.c0, this.a, true);
        } else {
            xfeVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                ka2 ka2Var = new ka2(this);
                ka2Var.cacheType = cn.f();
                ka2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, ka2Var);
                spannableString.setSpan(ka2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                m0(true);
                k0(ka2Var);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            q0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void t0() {
        float f;
        if (this.w != null && this.s != null) {
            fo0 fo0Var = this.U;
            if (fo0Var != null) {
                f = fo0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = nm.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = nm.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void u0() {
        if (this.c != null) {
            this.H.setColor(aje.u0(aje.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        float f;
        if (this.I == null) {
            return;
        }
        fo0 fo0Var = this.U;
        if (fo0Var != null) {
            f = fo0Var.e;
        } else {
            f = 0.0f;
        }
        int Y1 = nm.Y1(f, nm.M(72.0f), nm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        t4f t4fVar = this.I;
        dx5 dx5Var = this.mSystemInsets;
        di0.i(t4fVar, dx5Var.b, dx5Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
