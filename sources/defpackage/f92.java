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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class f92 extends e implements ss7 {
    public final Paint H;
    public pgf I;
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
    public zn0 U;
    public final lqb V;
    public final long W;
    public int X;
    public int Y;
    public iqb Z;
    public boolean a;
    public osd a0;
    public d92 b;
    public int b0;
    public ke c;
    public int c0;
    public cf0 d;
    public boolean d0;
    public vre e;
    public final x82 e0;
    public hse f;
    public c92 h;
    public hqa n;
    public vre r;
    public mhf s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public f92(long j, lqb lqbVar) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.k2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new x82(this, (byte) 1);
        this.W = j;
        this.V = lqbVar;
    }

    public static boolean e0(f92 f92Var) {
        return f92Var.inPreviewMode;
    }

    public static boolean f0(f92 f92Var) {
        return f92Var.inBubbleMode;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f92.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && fo5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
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

    public final void j0(pn pnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(pnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            pn[] pnVarArr = (pn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), pn.class);
            for (pn pnVar2 : pnVarArr) {
                pnVar2.setAnimateChanges();
            }
        }
    }

    public final boolean k0(boolean z) {
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        osd osdVar = this.a0;
        if (osdVar != null && osdVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = rf6.M0(2131743248, "UnsavedChanges");
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131745938, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(rf6.M0(2131754169, "ApplyTheme"), new te(this) {
                public final f92 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i) {
                    byte b = r2;
                    f92 f92Var = this.b;
                    switch (b) {
                        case 0:
                            f92Var.finishFragment();
                            return;
                        default:
                            f92Var.s.performClick();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131751329, null), new te(this) {
                public final f92 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i) {
                    byte b = r2;
                    f92 f92Var = this.b;
                    switch (b) {
                        case 0:
                            f92Var.finishFragment();
                            return;
                        default:
                            f92Var.s.performClick();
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
                j41.b0(this).Q(2131623982, 36, pm.X2(rf6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            ws7.e().k(ws7.l1, 512);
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
        pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, pn.class);
        for (pn pnVar : pnVarArr) {
            this.L.remove(Long.valueOf(pnVar.documentId));
            this.M.remove(Long.valueOf(pnVar.documentId));
            this.b.z(Long.valueOf(pnVar.documentId));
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
                        blb blbVar = (blb) obj2;
                        if (l.longValue() == blbVar.activate_animation.id) {
                            ?? tLObject = new TLObject();
                            tLObject.emoticon = blbVar.reaction;
                            arrayList.add(tLObject);
                            break;
                        }
                    } else {
                        ?? tLObject2 = new TLObject();
                        tLObject2.document_id = l.longValue();
                        arrayList.add(tLObject2);
                        arrayList2.add(tLObject2);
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
        gg7 messagesController = getMessagesController();
        long j = this.W;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        if (O0 == null) {
            iqb S = wi7.c0(this.currentAccount).S(j);
            this.Z = S;
            if (S != null) {
                getMessagesController().f4(true, this.Z);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().j(-j, new y82(this, (byte) 0));
            getNotificationCenter().b(this, ws7.e5);
            this.O.addAll(getMediaDataController().n);
            ws7.e().k(ws7.l1, 512);
            getNotificationCenter().b(this, ws7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().Y4(this.W, this.c0, o0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, ws7.e5);
        getNotificationCenter().n(this, ws7.A1);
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
                pm.i3(new x82(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            vre vreVar = this.e;
            if (vreVar != null && (vreVar.getBackground() instanceof ColorDrawable)) {
                vre vreVar2 = this.e;
                if (vreVar2.e.h) {
                    i = ave.Z5;
                } else {
                    i = ave.Y5;
                }
                vreVar2.setBackgroundColor(ave.v0(null, i, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
                    d92 d92Var = new d92(this, this, getParentActivity(), getResourceProvider(), ave.u0(ave.A6, getResourceProvider()));
                    this.b = d92Var;
                    d92Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    bwe.h(ave.X5, null, this.b);
                    this.c.addView(this.b, g2i.e(-1, -2, 80));
                    cf0 cf0Var = new cf0(getParentActivity(), getResourceProvider());
                    this.d = cf0Var;
                    cf0Var.setOnBackspace(new y82(this, (byte) 1));
                    this.c.addView(this.d, g2i.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.M;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.w((Long) obj, false);
                    }
                }
                pm.i3(new ud((byte) 22), 200L);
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
                i2 = ave.Z5;
            } else {
                i2 = ave.Y5;
            }
            int v0 = ave.v0(null, i2, false);
            vre vreVar = this.e;
            if (z2) {
                if (z3) {
                    vreVar.b(v0, true);
                } else {
                    vreVar.setBackgroundColorAnimatedReverse(v0);
                }
            } else {
                if (z3) {
                    i3 = ave.Z5;
                } else {
                    i3 = ave.Y5;
                }
                bwe.h(i3, null, vreVar);
            }
            this.c0 = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    m0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43.f).setListener(new hz0(this, (byte) 24)).start();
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
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43.f).start();
                this.I.post(new x82(this, (byte) 2));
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
                        s99.a((blb) arrayList.get(i5), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.R) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.K();
                    p4a p4aVar = this.b.t0;
                    if (p4aVar != null) {
                        p4aVar.f();
                    }
                    l0(false);
                }
            }
        }
    }

    public final void q0(float f) {
        float a = o3i.a(f, 0.0f, 1.0f);
        ke keVar = this.c;
        if (keVar != null && this.w != null) {
            keVar.setTranslationY((1.0f - a) * keVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        s0();
        u0();
    }

    public final void r0() {
        vre vreVar = this.r;
        boolean z = vreVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            vreVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            pn pnVar = (pn) linkedHashMap.remove(-1L);
            if (pnVar != null) {
                pnVar.setRemoved(new ay1(this, pnVar, (byte) 22));
            }
            j0(pnVar);
            this.b.w(-1L, true);
            l0(false);
            this.h.setMaxLength(i);
            p0(this.c0, this.a, true);
        } else {
            vreVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                e92 e92Var = new e92(this);
                e92Var.cacheType = en.f();
                e92Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, e92Var);
                spannableString.setSpan(e92Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                l0(true);
                j0(e92Var);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            p0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void s0() {
        float f;
        if (this.w != null && this.s != null) {
            zn0 zn0Var = this.U;
            if (zn0Var != null) {
                f = zn0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = pm.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = pm.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void t0() {
        if (this.c != null) {
            this.H.setColor(ave.u0(ave.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void u0() {
        float f;
        if (this.I == null) {
            return;
        }
        zn0 zn0Var = this.U;
        if (zn0Var != null) {
            f = zn0Var.e;
        } else {
            f = 0.0f;
        }
        int Y1 = pm.Y1(f, pm.M(72.0f), pm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        pgf pgfVar = this.I;
        ut5 ut5Var = this.mSystemInsets;
        xh0.i(pgfVar, ut5Var.b, ut5Var.d, a.getCurrentActionBarHeight(), Y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
