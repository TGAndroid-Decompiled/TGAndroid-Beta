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
public final class nc2 extends e implements a38 {
    public final Paint H;
    public cee I;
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
    public bp0 U;
    public final TLRPC.ChatFull V;
    public final long W;
    public int X;
    public int Y;
    public TLRPC.Chat Z;
    public boolean a;
    public opc a0;
    public lc2 b;
    public int b0;
    public me c;
    public int c0;
    public bg0 d;
    public boolean d0;
    public lod e;
    public final fc2 e0;
    public xod f;
    public kc2 h;
    public g6b n;
    public lod r;
    public afe s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public nc2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.j2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new fc2(this, (byte) 6);
        this.W = j;
        this.V = chatFull;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && yw5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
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

    public final void k0(ao aoVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(aoVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            ao[] aoVarArr = (ao[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), ao.class);
            for (ao aoVar2 : aoVarArr) {
                aoVar2.setAnimateChanges();
            }
        }
    }

    public final boolean l0(boolean z) {
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        opc opcVar = this.a0;
        if (opcVar != null && opcVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = qo6.M0(2131743284, "UnsavedChanges");
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131745971, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(qo6.M0(2131754169, "ApplyTheme"), new ve(this) {
                public final nc2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i) {
                    byte b = r2;
                    nc2 nc2Var = this.b;
                    switch (b) {
                        case 0:
                            nc2Var.s.performClick();
                            return;
                        default:
                            nc2Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qo6.M0(2131751329, null), new ve(this) {
                public final nc2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i) {
                    byte b = r2;
                    nc2 nc2Var = this.b;
                    switch (b) {
                        case 0:
                            nc2Var.s.performClick();
                            return;
                        default:
                            nc2Var.finishFragment();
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
                x51.b0(this).Q(2131623982, 36, an.X2(qo6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            e38.e().k(e38.l1, 512);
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
        ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, ao.class);
        for (ao aoVar : aoVarArr) {
            this.L.remove(Long.valueOf(aoVar.documentId));
            this.M.remove(Long.valueOf(aoVar.documentId));
            this.b.z(Long.valueOf(aoVar.documentId));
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
        kq7 messagesController = getMessagesController();
        long j = this.W;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        if (O0 == null) {
            TLRPC.Chat R = at7.b0(this.currentAccount).R(j);
            this.Z = R;
            if (R != null) {
                getMessagesController().h4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new gc2(this, (byte) 0));
            getNotificationCenter().b(this, e38.e5);
            this.O.addAll(getMediaDataController().n);
            e38.e().k(e38.l1, 512);
            getNotificationCenter().b(this, e38.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        an.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().a5(this.W, this.c0, p0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, e38.e5);
        getNotificationCenter().n(this, e38.A1);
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
                an.i3(new fc2(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            lod lodVar = this.e;
            if (lodVar != null && (lodVar.getBackground() instanceof ColorDrawable)) {
                lod lodVar2 = this.e;
                if (lodVar2.e.h) {
                    i = ord.Z5;
                } else {
                    i = ord.Y5;
                }
                lodVar2.setBackgroundColor(ord.v0(null, i, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
                    lc2 lc2Var = new lc2(this, this, getParentActivity(), getResourceProvider(), ord.u0(ord.A6, getResourceProvider()));
                    this.b = lc2Var;
                    lc2Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    qsd.h(ord.X5, null, this.b);
                    this.c.addView(this.b, tzg.e(-1, -2, 80));
                    bg0 bg0Var = new bg0(getParentActivity(), getResourceProvider());
                    this.d = bg0Var;
                    bg0Var.setOnBackspace(new gc2(this, (byte) 1));
                    this.c.addView(this.d, tzg.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.M;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.w((Long) obj, false);
                    }
                }
                an.i3(new wd((byte) 22), 200L);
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
                i2 = ord.Z5;
            } else {
                i2 = ord.Y5;
            }
            int v0 = ord.v0(null, i2, false);
            lod lodVar = this.e;
            if (z2) {
                if (z3) {
                    lodVar.b(v0, true);
                } else {
                    lodVar.setBackgroundColorAnimatedReverse(v0);
                }
            } else {
                if (z3) {
                    i3 = ord.Z5;
                } else {
                    i3 = ord.Y5;
                }
                qsd.h(i3, null, lodVar);
            }
            this.c0 = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    n0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93.f).setListener(new k01(this, (byte) 25)).start();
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
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(d93.f).start();
                this.I.post(new fc2(this, (byte) 1));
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
                        mm9.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.R) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    pia piaVar = this.b.t0;
                    if (piaVar != null) {
                        piaVar.f();
                    }
                    m0(false);
                }
            }
        }
    }

    public final void r0(float f) {
        float a = x0h.a(f, 0.0f, 1.0f);
        me meVar = this.c;
        if (meVar != null && this.w != null) {
            meVar.setTranslationY((1.0f - a) * meVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        lod lodVar = this.r;
        boolean z = lodVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            lodVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            ao aoVar = (ao) linkedHashMap.remove(-1L);
            if (aoVar != null) {
                aoVar.setRemoved(new v02(this, aoVar, (byte) 22));
            }
            k0(aoVar);
            this.b.w(-1L, true);
            m0(false);
            this.h.setMaxLength(i);
            q0(this.c0, this.a, true);
        } else {
            lodVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                mc2 mc2Var = new mc2(this);
                mc2Var.cacheType = pn.f();
                mc2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, mc2Var);
                spannableString.setSpan(mc2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                m0(true);
                k0(mc2Var);
            } catch (Exception e) {
                mk4.g(e, true);
            }
            q0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void t0() {
        float f;
        if (this.w != null && this.s != null) {
            bp0 bp0Var = this.U;
            if (bp0Var != null) {
                f = bp0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = an.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = an.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void u0() {
        if (this.c != null) {
            this.H.setColor(ord.u0(ord.X5, this.resourceProvider));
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
        bp0 bp0Var = this.U;
        if (bp0Var != null) {
            f = bp0Var.e;
        } else {
            f = 0.0f;
        }
        int Y1 = an.Y1(f, an.M(72.0f), an.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        cee ceeVar = this.I;
        t26 t26Var = this.mSystemInsets;
        wi0.i(ceeVar, t26Var.b, t26Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
