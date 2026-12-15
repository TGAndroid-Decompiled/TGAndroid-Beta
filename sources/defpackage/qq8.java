package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qq8 extends e implements nv7, lwa {
    public TLRPC.MessageMedia A0;
    public boolean B0;
    public boolean C0;
    public int E;
    public CharSequence F;
    public Editable G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final byte O;
    public int P;
    public boolean Q;
    public bpb R;
    public o54 S;
    public d46 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public t7 a;
    public int a0;
    public oq8 b;
    public boolean b0;
    public syb c;
    public tq8 c0;
    public nb6 d;
    public final boolean d0;
    public rz0 e;
    public final boolean e0;
    public final gw1 f;
    public pq8 f0;
    public boolean g0;
    public vm5 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public final int n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int[] r;
    public int r0;
    public int s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final CharSequence[] w;
    public int w0;
    public final boolean[] x;
    public int x0;
    public int y;
    public int y0;
    public final gd7 z0;

    public qq8(gw1 gw1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = bm.M(3.0f);
        this.h0 = -1;
        this.z0 = new gd7(this, (byte) 9);
        this.e0 = true;
        int f = getMessagesController().n4.G3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = gw1Var;
        this.d0 = dlc.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    public static a f0(qq8 qq8Var) {
        return qq8Var.actionBar;
    }

    public static a g0(qq8 qq8Var) {
        return qq8Var.actionBar;
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.d0) {
            if (i > bm.M(50.0f) && this.Z && !bm.E && !bm.R1()) {
                if (z) {
                    this.Y = i;
                    lj7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    lj7.d1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                if (z) {
                    i2 = this.Y;
                } else {
                    i2 = this.X;
                }
                if (this.C0) {
                    i2 += bm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = bm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.B0 != this.C0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.S.setLayoutParams(layoutParams);
                    this.W = layoutParams.height;
                    this.T.a();
                    this.e.requestLayout();
                    boolean z4 = this.B0;
                    if (z4 != this.C0) {
                        if (z4) {
                            M = -bm.M(120.0f);
                        } else {
                            M = bm.M(120.0f);
                        }
                        j0(M);
                    }
                    this.B0 = this.C0;
                }
            }
            if (this.a0 != i || this.b0 != z) {
                this.a0 = i;
                this.b0 = z;
                boolean z5 = this.Z;
                tq8 tq8Var = this.c0;
                if (tq8Var != null) {
                    if (tq8Var.getEditField().isFocused() && this.T.c() && i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.Z = z2;
                } else {
                    this.Z = false;
                    z2 = false;
                }
                if (z2 && this.Q) {
                    v0(0);
                }
                if (this.W != 0 && !(z3 = this.Z) && z3 != z5 && !this.Q) {
                    this.W = 0;
                    this.T.a();
                    this.e.requestLayout();
                }
                if (this.Z && this.U) {
                    this.U = false;
                    bm.r(this.z0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.Ei));
        hashSet.add(Integer.valueOf(cyb.B6));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        ezb.h(cyb.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = cyb.A6;
        ezb.l(aVar, 1, i3, getResourceProvider());
        ezb.b(this.actionBar, i3, getResourceProvider(), true);
        ezb.l(this.actionBar, 3, cyb.t8, getResourceProvider());
        ezb.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.e0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.J) {
                i2 = 2131743662;
            } else {
                i2 = 2131743630;
            }
            aVar2.setTitle(hi6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.O == 1) {
                aVar3.setTitle(hi6.M0(2131747975, null));
            } else {
                aVar3.setTitle(hi6.M0(2131747976, null));
            }
        }
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new iq8(this));
        s6 x = this.actionBar.x();
        if (z) {
            if (this.J) {
                i = 2131743663;
            } else {
                i = 2131743631;
            }
            upperCase = hi6.M0(i, null);
        } else {
            upperCase = hi6.M0(2131751712, null).toUpperCase();
        }
        this.a = x.d(1, upperCase);
        this.b = new oq8(this, context);
        rz0 rz0Var = new rz0(this, context, (byte) 4);
        this.e = rz0Var;
        rz0Var.setDelegate(this);
        rz0 rz0Var2 = this.e;
        this.fragmentView = rz0Var2;
        ezb.h(cyb.U6, null, rz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new syb(context, null, (byte) 10);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((ve3) this.c.getItemAnimator()).C = false;
        nb6 nb6Var = new nb6(1, false);
        this.d = nb6Var;
        this.c.setLayoutManager(nb6Var);
        new y06(new z20(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, h3f.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new zk4(this, (byte) 21));
        this.c.setOnScrollListener(new zo7(this, (byte) 4));
        vm5 vm5Var = new vm5(context, 4);
        this.h = vm5Var;
        vm5Var.setText(hi6.M0(2131746797, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, h3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            rv7.e().b(this, rv7.n4);
            bpb bpbVar = new bpb(context, this.currentAccount, null, this.resourceProvider);
            this.R = bpbVar;
            bpbVar.E = true;
            bpbVar.F = true;
            bpbVar.setHorizontalPadding(bm.M(24.0f));
            frameLayout.addView(this.R, h3f.e(-2, 160, 51));
        }
        this.T = new d46(this.e, false, null);
        l0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.n4) {
            o54 o54Var = this.S;
            if (o54Var != null) {
                o54Var.Q.m1();
            }
            tq8 tq8Var = this.c0;
            if (tq8Var != null) {
                int currentTextColor = tq8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        if (this.h0 < 0) {
            return true;
        }
        return false;
    }

    public final void i0() {
        int i;
        bpb bpbVar = this.R;
        if (bpbVar != null) {
            bpbVar.setDelegate(null);
            this.R.f();
        }
        int i2 = this.E;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.E = i3;
        if (this.r != null) {
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int[] iArr2 = this.r;
                if (i4 < iArr2.length) {
                    i = iArr2[i4];
                } else {
                    i = this.s + 1;
                    this.s = i;
                }
                iArr[i4] = i;
            }
            this.r = iArr;
        }
        if (this.E == this.w.length) {
            this.b.s(this.p0);
        }
        this.b.i(this.p0);
        w0();
        this.g0 = false;
        this.h0 = (this.o0 + this.E) - 1;
        this.b.g(this.q0);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int v0 = cyb.v0(null, cyb.X5, false);
            if (this.actionBar.C()) {
                v0 = cyb.v0(null, cyb.q8, false);
            }
            if (hp2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void j0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new yn1(this, f, (byte) 6));
        ofFloat.addListener(new jq8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean k0(boolean z) {
        int i;
        int i2;
        boolean z2;
        TLRPC.MessageMedia messageMedia = this.A0;
        boolean z3 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z4 = false;
        if (z3) {
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i3 = 0;
            for (int i4 = 0; i4 < Math.min(this.E, charSequenceArr.length); i4++) {
                if (!TextUtils.isEmpty(charSequenceArr[i4])) {
                    i3++;
                }
            }
            if ((!this.J && !TextUtils.equals(todoList.title.text, v82.n0(this.F))) || i3 != todoList.list.size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                for (int i5 = 0; i5 < i3; i5++) {
                    if (!TextUtils.equals(charSequenceArr[i5].toString(), todoList.list.get(i5).title.text)) {
                        break;
                    }
                }
            }
            z4 = z2;
        } else {
            boolean isEmpty = TextUtils.isEmpty(v82.n0(this.F));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.E && (isEmpty = TextUtils.isEmpty(v82.n0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            if (z5) {
                i = 2131752542;
            } else {
                i = 2131752548;
            }
            String M0 = hi6.M0(i, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (z5) {
                i2 = 2131752543;
            } else {
                i2 = 2131752549;
            }
            deVar.U = hi6.M0(i2, null);
            alertDialog$Builder.j(hi6.M0(2131747222, null), new x78(this, (byte) 9));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            showDialog(deVar);
        }
        return z4;
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq8.l0():void");
    }

    public final void m0() {
        if (this.C0) {
            this.S.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= bm.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            j0(-bm.M(120.0f));
        }
    }

    public final void n0(boolean z) {
        if (this.d0) {
            if (this.Q) {
                o54 o54Var = this.S;
                o54Var.Q.H0();
                o54Var.J.scrollTo(0, 0);
                o54Var.D(1);
                o54Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.z();
                }
                this.C0 = false;
                v0(0);
            }
            if (z) {
                o54 o54Var2 = this.S;
                if (o54Var2 != null && o54Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                    ofFloat.addUpdateListener(new hq8(this, (byte) 1));
                    ofFloat.addListener(new jq8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                o0();
            }
        }
    }

    public final void o0() {
        o54 o54Var;
        p02 emojiButton;
        if (!this.Q && (o54Var = this.S) != null && o54Var.getVisibility() != 8) {
            tq8 tq8Var = this.c0;
            if (tq8Var != null && (emojiButton = tq8Var.getEmojiButton()) != null) {
                emojiButton.j(n02.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                n0(true);
                return false;
            }
            return false;
        }
        return k0(z);
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (this.g0 && this.h0 >= 0) {
            int i = 0;
            while (true) {
                if (i < this.c.getChildCount()) {
                    view = this.c.getChildAt(i);
                    this.c.getClass();
                    if (RecyclerView.T(view) == this.h0) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view instanceof tq8) {
                bm.g3(new l(((tq8) view).getTextView(), (byte) 5), 300L);
                this.h0 = -1;
            }
            this.g0 = false;
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        w0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.V = true;
        if (this.d0) {
            rv7.e().n(this, rv7.n4);
            o54 o54Var = this.S;
            if (o54Var != null) {
                this.e.removeView(o54Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            n0(false);
            bpb bpbVar = this.R;
            if (bpbVar != null) {
                bpbVar.f();
            }
            tq8 tq8Var = this.c0;
            if (tq8Var != null) {
                tq8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                bm.w1(this.c0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        oq8 oq8Var = this.b;
        if (oq8Var != null) {
            oq8Var.f();
        }
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        a00 a00Var;
        float f;
        super.onThemeColorsChanged();
        try {
            syb sybVar = this.c;
            if (sybVar != null) {
                for (int i2 = 0; i2 < sybVar.getChildCount(); i2++) {
                    View childAt = sybVar.getChildAt(i2);
                    eh9 V = sybVar.V(childAt);
                    if (V != null && (((i = V.f) == 4 || i == 5) && (childAt instanceof tq8) && (a00Var = ((tq8) childAt).d) != null)) {
                        int themedColor = getThemedColor(cyb.A6);
                        if (a00Var.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        a00Var.setTextColor(cyb.p1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void p0(tq8 tq8Var, boolean z) {
        eh9 V;
        if (this.d0 && z) {
            if (this.c0 == tq8Var && this.Q && this.C0) {
                m0();
                this.Q = false;
            }
            tq8 tq8Var2 = this.c0;
            this.c0 = tq8Var;
            tq8Var.setEmojiButtonVisibility(true);
            p02 emojiButton = tq8Var.getEmojiButton();
            n02 n02Var = n02.e;
            emojiButton.j(n02Var, false);
            syb sybVar = this.c;
            View H = sybVar.H(tq8Var);
            if (H == null) {
                V = null;
            } else {
                V = sybVar.V(H);
            }
            bpb bpbVar = this.R;
            if (bpbVar != null) {
                bpbVar.f();
                bpb bpbVar2 = this.R;
                if (bpbVar2 != null && V != null) {
                    View view = V.a;
                    if ((view instanceof tq8) && bpbVar2.getDelegate() != view) {
                        this.R.setDelegate((tq8) view);
                    }
                }
            }
            if (tq8Var2 != null && tq8Var2 != tq8Var) {
                if (this.Q) {
                    m0();
                    n0(false);
                    r0();
                }
                tq8Var2.setEmojiButtonVisibility(false);
                tq8Var2.getEmojiButton().j(n02Var, false);
            }
        }
    }

    public final void q0(tq8 tq8Var) {
        this.c0 = tq8Var;
        if (this.Q) {
            m0();
            r0();
            return;
        }
        v0(1);
    }

    public final void r0() {
        int i;
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        bm.H3(editField);
        if (bm.D) {
            i = 0;
        } else {
            i = 2;
        }
        v0(i);
        if (!bm.D && !this.Z && !bm.E && !bm.R1()) {
            this.U = true;
            gd7 gd7Var = this.z0;
            bm.r(gd7Var);
            bm.g3(gd7Var, 100L);
        }
    }

    public final void s0(TLRPC.MessageMedia messageMedia, boolean z) {
        t0(messageMedia, z, -1);
    }

    public final void t0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        int i3;
        this.A0 = messageMedia;
        this.J = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(bm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = qy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable E5 = ab7.E5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = E5;
            ab7.b(E5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.E = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i4 = 0;
            while (true) {
                i2 = this.E;
                todoList = tL_messageMediaToDo.todo;
                if (i4 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = todoList.list.get(i4).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i4] = spannableStringBuilder2;
                CharSequence m2 = qy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable E52 = ab7.E5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = E52;
                ab7.b(E52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i4] = tL_messageMediaToDo.todo.list.get(i4).id;
                this.s = Math.max(this.s, this.r[i4]);
                i4++;
            }
            this.K = todoList.others_can_complete;
            this.I = todoList.others_can_append;
            if (this.J) {
                this.E = i2 + 1;
                w0();
                this.g0 = true;
                int i5 = this.o0;
                if (i < 0) {
                    i3 = this.E - 1;
                } else {
                    i3 = i;
                }
                this.h0 = i5 + i3;
            }
        }
    }

    public final void u0(int i, View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (view instanceof tq8) {
            tq8 tq8Var = (tq8) view;
            int i9 = this.j0;
            boolean z = this.e0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().n4.Q2.f();
                } else {
                    i5 = 255;
                }
                CharSequence charSequence = this.F;
                if (charSequence != null) {
                    i8 = charSequence.length();
                } else {
                    i8 = 0;
                }
                i4 = i5 - i8;
            } else if (i == this.k0) {
                Editable editable = this.G;
                if (editable != null) {
                    i6 = editable.length();
                } else {
                    i6 = 0;
                }
                i5 = 200;
                i4 = 200 - i6;
            } else {
                int i10 = this.o0;
                if (i >= i10 && i < this.E + i10) {
                    int i11 = i - i10;
                    if (z) {
                        i2 = getMessagesController().n4.R2.f();
                    } else {
                        i2 = 100;
                    }
                    CharSequence charSequence2 = this.w[i11];
                    if (charSequence2 != null) {
                        i3 = charSequence2.length();
                    } else {
                        i3 = 0;
                    }
                    i4 = i2 - i3;
                    i5 = i2;
                } else {
                    return;
                }
            }
            float f = i5;
            if (i4 <= f - (0.7f * f)) {
                tq8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                vva textView2 = tq8Var.getTextView2();
                if (i4 < 0) {
                    i7 = cyb.j7;
                } else {
                    i7 = cyb.u6;
                }
                ezb.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            tq8Var.setText2("");
        }
    }

    public final void v0(int i) {
        boolean z;
        tq8 tq8Var;
        if (this.d0) {
            if (i == 1) {
                o54 o54Var = this.S;
                if (o54Var != null && o54Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                o54 o54Var2 = this.S;
                if (o54Var2 != null && o54Var2.d1 != dlc.t0) {
                    this.e.removeView(o54Var2);
                    o54Var2 = null;
                    this.S = null;
                }
                if (o54Var2 == null) {
                    o54 o54Var3 = new o54(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.S = o54Var3;
                    o54Var3.x2 = false;
                    o54Var3.V0 = false;
                    o54Var3.setVisibility(8);
                    if (bm.R1()) {
                        this.S.setForseMultiwindowLayout(true);
                    }
                    this.S.setDelegate(new kq8(this));
                    this.e.addView(this.S);
                }
                this.S.setVisibility(0);
                this.Q = true;
                o54 o54Var4 = this.S;
                if (this.X <= 0) {
                    if (bm.R1()) {
                        this.X = bm.M(150.0f);
                    } else {
                        this.X = lj7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                int i2 = this.Y;
                if (i2 <= 0) {
                    if (bm.R1()) {
                        i2 = bm.M(150.0f);
                        this.Y = i2;
                    } else {
                        i2 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                        this.Y = i2;
                    }
                }
                Point point = bm.q;
                if (point.x <= point.y) {
                    i2 = this.X;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o54Var4.getLayoutParams();
                layoutParams.height = i2;
                o54Var4.setLayoutParams(layoutParams);
                if (!bm.E && !bm.R1() && (tq8Var = this.c0) != null) {
                    bm.w1(tq8Var.getEditField());
                }
                this.W = i2;
                this.T.a();
                this.e.requestLayout();
                p02 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(n02.d, true);
                }
                if (!z && !this.Z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
                    ofFloat.addUpdateListener(new hq8(this, (byte) 0));
                    ofFloat.addListener(new jq8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            p02 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            o54 o54Var5 = this.S;
            if (o54Var5 != null) {
                this.Q = false;
                this.C0 = false;
                if (bm.D || bm.E) {
                    o54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.W = 0;
            }
            this.T.a();
            this.e.requestLayout();
        }
    }

    public final void w0() {
        this.i0 = -1;
        this.j0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.u0 = -1;
        this.x0 = -1;
        this.r0 = -1;
        int i = 0;
        this.y0 = 0;
        boolean z = this.e0;
        if (!z || !this.J) {
            this.i0 = 0;
            this.j0 = 1;
            this.m0 = 2;
            this.y0 = 4;
            this.n0 = 3;
            i = 4;
        }
        int i2 = this.E;
        if (i2 != 0) {
            this.o0 = i;
            i += i2;
            this.y0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.y0 = i3;
            this.p0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.y0 = i4;
        this.q0 = i;
        if (!z || !this.J) {
            int i5 = i + 2;
            this.y0 = i5;
            this.r0 = i4;
            if (z) {
                int i6 = i + 3;
                this.y0 = i6;
                this.w0 = i5;
                if (this.K) {
                    this.y0 = i + 4;
                    this.v0 = i6;
                    return;
                }
                return;
            }
            TLRPC.Chat chat = this.f.e;
            if (!bf2.T(chat) || chat.megagroup) {
                int i7 = this.y0;
                this.y0 = i7 + 1;
                this.s0 = i7;
            }
            byte b = this.O;
            if (b != 1) {
                int i8 = this.y0;
                this.y0 = i8 + 1;
                this.t0 = i8;
            }
            if (b == 0) {
                int i9 = this.y0;
                this.y0 = i9 + 1;
                this.u0 = i9;
            }
            int i10 = this.y0;
            int i11 = i10 + 1;
            this.y0 = i11;
            this.x0 = i10;
            if (this.M) {
                this.k0 = i11;
                this.y0 = i10 + 3;
                this.l0 = i10 + 2;
            }
        }
    }
}
