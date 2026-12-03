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
public final class bn8 extends e implements zr7, nsa {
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
    public vkb R;
    public r44 S;
    public m16 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public r7 a;
    public int a0;
    public zm8 b;
    public boolean b0;
    public mub c;
    public en8 c0;
    public u86 d;
    public final boolean d0;
    public gz0 e;
    public final boolean e0;
    public final bw1 f;
    public an8 f0;
    public boolean g0;
    public fk5 h;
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
    public final y87 z0;

    public bn8(bw1 bw1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = ol.M(3.0f);
        this.h0 = -1;
        this.z0 = new y87(this, (byte) 10);
        this.e0 = true;
        int f = getMessagesController().l4.H3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = bw1Var;
        this.d0 = xgc.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    public static a e0(bn8 bn8Var) {
        return bn8Var.actionBar;
    }

    public static a f0(bn8 bn8Var) {
        return bn8Var.actionBar;
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.d0) {
            if (i > ol.M(50.0f) && this.Z && !ol.E && !ol.P1()) {
                if (z) {
                    this.Y = i;
                    yg7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    yg7.d1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                if (z) {
                    i2 = this.Y;
                } else {
                    i2 = this.X;
                }
                if (this.C0) {
                    i2 += ol.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = ol.q.x;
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
                            M = -ol.M(120.0f);
                        } else {
                            M = ol.M(120.0f);
                        }
                        i0(M);
                    }
                    this.B0 = this.C0;
                }
            }
            if (this.a0 != i || this.b0 != z) {
                this.a0 = i;
                this.b0 = z;
                boolean z5 = this.Z;
                en8 en8Var = this.c0;
                if (en8Var != null) {
                    if (en8Var.getEditField().isFocused() && this.T.c() && i > 0) {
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
                    u0(0);
                }
                if (this.W != 0 && !(z3 = this.Z) && z3 != z5 && !this.Q) {
                    this.W = 0;
                    this.T.a();
                    this.e.requestLayout();
                }
                if (this.Z && this.U) {
                    this.U = false;
                    ol.r(this.z0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.Mi));
        hashSet.add(Integer.valueOf(wtb.H6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        uub.h(wtb.d6, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = wtb.G6;
        uub.l(aVar, 1, i3, getResourceProvider());
        uub.b(this.actionBar, i3, getResourceProvider(), true);
        uub.l(this.actionBar, 3, wtb.z8, getResourceProvider());
        uub.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.e0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.J) {
                i2 = 2131743745;
            } else {
                i2 = 2131743713;
            }
            aVar2.setTitle(of6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.O == 1) {
                aVar3.setTitle(of6.M0(2131748007, null));
            } else {
                aVar3.setTitle(of6.M0(2131748008, null));
            }
        }
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new tm8(this));
        r6 w = this.actionBar.w();
        if (z) {
            if (this.J) {
                i = 2131743746;
            } else {
                i = 2131743714;
            }
            upperCase = of6.M0(i, null);
        } else {
            upperCase = of6.M0(2131751710, null).toUpperCase();
        }
        this.a = w.e(1, upperCase);
        this.b = new zm8(this, context);
        gz0 gz0Var = new gz0(this, context, (byte) 4);
        this.e = gz0Var;
        gz0Var.setDelegate(this);
        gz0 gz0Var2 = this.e;
        this.fragmentView = gz0Var2;
        uub.h(wtb.a7, null, gz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new mub(context, null, (byte) 10);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((yd3) this.c.getItemAnimator()).C = false;
        u86 u86Var = new u86(1, false);
        this.d = u86Var;
        this.c.setLayoutManager(u86Var);
        new hy5(new p20(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, sye.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new uj4(this, (byte) 20));
        this.c.setOnScrollListener(new lu7(this, (byte) 2));
        fk5 fk5Var = new fk5(context, 4);
        this.h = fk5Var;
        fk5Var.setText(of6.M0(2131746869, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, sye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            ds7.e().b(this, ds7.l4);
            vkb vkbVar = new vkb(context, this.currentAccount, null, this.resourceProvider);
            this.R = vkbVar;
            vkbVar.E = true;
            vkbVar.F = true;
            vkbVar.setHorizontalPadding(ol.M(24.0f));
            frameLayout.addView(this.R, sye.e(-2, 160, 51));
        }
        this.T = new m16(this.e, false, null);
        k0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            r44 r44Var = this.S;
            if (r44Var != null) {
                r44Var.Q.m1();
            }
            en8 en8Var = this.c0;
            if (en8Var != null) {
                int currentTextColor = en8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void h0() {
        int i;
        vkb vkbVar = this.R;
        if (vkbVar != null) {
            vkbVar.setDelegate(null);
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
        v0();
        this.g0 = false;
        this.h0 = (this.o0 + this.E) - 1;
        this.b.g(this.q0);
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        if (this.h0 < 0) {
            return true;
        }
        return false;
    }

    public final void i0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rn1(this, f, (byte) 6));
        ofFloat.addListener(new um8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(hb.w);
        ofFloat.start();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = wtb.w0(null, wtb.d6, false);
            if (this.actionBar.B()) {
                w0 = wtb.w0(null, wtb.w8, false);
            }
            if (lo2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final boolean j0(boolean z) {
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
            if ((!this.J && !TextUtils.equals(todoList.title.text, o82.m0(this.F))) || i3 != todoList.list.size()) {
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
            boolean isEmpty = TextUtils.isEmpty(o82.m0(this.F));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.E && (isEmpty = TextUtils.isEmpty(o82.m0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            if (z5) {
                i = 2131752540;
            } else {
                i = 2131752546;
            }
            String M0 = of6.M0(i, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (z5) {
                i2 = 2131752541;
            } else {
                i2 = 2131752547;
            }
            pdVar.U = of6.M0(i2, null);
            alertDialog$Builder.j(of6.M0(2131747294, null), new h48(this, (byte) 9));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            showDialog(pdVar);
        }
        return z4;
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn8.k0():void");
    }

    public final void l0() {
        if (this.C0) {
            this.S.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= ol.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            i0(-ol.M(120.0f));
        }
    }

    public final void m0(boolean z) {
        if (this.d0) {
            if (this.Q) {
                r44 r44Var = this.S;
                r44Var.Q.G0();
                r44Var.J.scrollTo(0, 0);
                r44Var.C(1);
                r44Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.y();
                }
                this.C0 = false;
                u0(0);
            }
            if (z) {
                r44 r44Var2 = this.S;
                if (r44Var2 != null && r44Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                    ofFloat.addUpdateListener(new sm8(this, (byte) 1));
                    ofFloat.addListener(new um8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                    return;
                }
                n0();
            }
        }
    }

    public final void n0() {
        r44 r44Var;
        j02 emojiButton;
        if (!this.Q && (r44Var = this.S) != null && r44Var.getVisibility() != 8) {
            en8 en8Var = this.c0;
            if (en8Var != null && (emojiButton = en8Var.getEmojiButton()) != null) {
                emojiButton.j(h02.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    public final void o0(en8 en8Var, boolean z) {
        od9 U;
        if (this.d0 && z) {
            if (this.c0 == en8Var && this.Q && this.C0) {
                l0();
                this.Q = false;
            }
            en8 en8Var2 = this.c0;
            this.c0 = en8Var;
            en8Var.setEmojiButtonVisibility(true);
            j02 emojiButton = en8Var.getEmojiButton();
            h02 h02Var = h02.e;
            emojiButton.j(h02Var, false);
            mub mubVar = this.c;
            View G = mubVar.G(en8Var);
            if (G == null) {
                U = null;
            } else {
                U = mubVar.U(G);
            }
            vkb vkbVar = this.R;
            if (vkbVar != null) {
                vkbVar.f();
                vkb vkbVar2 = this.R;
                if (vkbVar2 != null && U != null) {
                    View view = U.a;
                    if ((view instanceof en8) && vkbVar2.getDelegate() != view) {
                        this.R.setDelegate((en8) view);
                    }
                }
            }
            if (en8Var2 != null && en8Var2 != en8Var) {
                if (this.Q) {
                    l0();
                    m0(false);
                    q0();
                }
                en8Var2.setEmojiButtonVisibility(false);
                en8Var2.getEmojiButton().j(h02Var, false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                m0(true);
                return false;
            }
            return false;
        }
        return j0(z);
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
                    if (RecyclerView.S(view) == this.h0) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view instanceof en8) {
                ol.e3(new l(((en8) view).getTextView(), (byte) 5), 300L);
                this.h0 = -1;
            }
            this.g0 = false;
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.V = true;
        if (this.d0) {
            ds7.e().n(this, ds7.l4);
            r44 r44Var = this.S;
            if (r44Var != null) {
                this.e.removeView(r44Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            m0(false);
            vkb vkbVar = this.R;
            if (vkbVar != null) {
                vkbVar.f();
            }
            en8 en8Var = this.c0;
            if (en8Var != null) {
                en8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                ol.u1(this.c0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        zm8 zm8Var = this.b;
        if (zm8Var != null) {
            zm8Var.f();
        }
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        oz ozVar;
        float f;
        super.onThemeColorsChanged();
        try {
            mub mubVar = this.c;
            if (mubVar != null) {
                for (int i2 = 0; i2 < mubVar.getChildCount(); i2++) {
                    View childAt = mubVar.getChildAt(i2);
                    od9 U = mubVar.U(childAt);
                    if (U != null && (((i = U.f) == 4 || i == 5) && (childAt instanceof en8) && (ozVar = ((en8) childAt).d) != null)) {
                        int themedColor = getThemedColor(wtb.G6);
                        if (ozVar.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        ozVar.setTextColor(wtb.p1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0(en8 en8Var) {
        this.c0 = en8Var;
        if (this.Q) {
            l0();
            q0();
            return;
        }
        u0(1);
    }

    public final void q0() {
        int i;
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        ol.F3(editField);
        if (ol.D) {
            i = 0;
        } else {
            i = 2;
        }
        u0(i);
        if (!ol.D && !this.Z && !ol.E && !ol.P1()) {
            this.U = true;
            y87 y87Var = this.z0;
            ol.r(y87Var);
            ol.e3(y87Var, 100L);
        }
    }

    public final void r0(TLRPC.MessageMedia messageMedia, boolean z) {
        s0(messageMedia, z, -1);
    }

    public final void s0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        int i3;
        this.A0 = messageMedia;
        this.J = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(ol.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable B5 = s87.B5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = B5;
            s87.b(B5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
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
                CharSequence m2 = sx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable B52 = s87.B5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = B52;
                s87.b(B52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i4] = tL_messageMediaToDo.todo.list.get(i4).id;
                this.s = Math.max(this.s, this.r[i4]);
                i4++;
            }
            this.K = todoList.others_can_complete;
            this.I = todoList.others_can_append;
            if (this.J) {
                this.E = i2 + 1;
                v0();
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

    public final void t0(int i, View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (view instanceof en8) {
            en8 en8Var = (en8) view;
            int i9 = this.j0;
            boolean z = this.e0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().l4.R2.f();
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
                        i2 = getMessagesController().l4.S2.f();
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
                en8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                tra textView2 = en8Var.getTextView2();
                if (i4 < 0) {
                    i7 = wtb.p7;
                } else {
                    i7 = wtb.A6;
                }
                uub.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            en8Var.setText2("");
        }
    }

    public final void u0(int i) {
        boolean z;
        en8 en8Var;
        if (this.d0) {
            if (i == 1) {
                r44 r44Var = this.S;
                if (r44Var != null && r44Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                r44 r44Var2 = this.S;
                if (r44Var2 != null && r44Var2.d1 != xgc.t0) {
                    this.e.removeView(r44Var2);
                    r44Var2 = null;
                    this.S = null;
                }
                if (r44Var2 == null) {
                    r44 r44Var3 = new r44(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.S = r44Var3;
                    r44Var3.x2 = false;
                    r44Var3.V0 = false;
                    r44Var3.setVisibility(8);
                    if (ol.P1()) {
                        this.S.setForseMultiwindowLayout(true);
                    }
                    this.S.setDelegate(new vm8(this));
                    this.e.addView(this.S);
                }
                this.S.setVisibility(0);
                this.Q = true;
                r44 r44Var4 = this.S;
                if (this.X <= 0) {
                    if (ol.P1()) {
                        this.X = ol.M(150.0f);
                    } else {
                        this.X = yg7.d1().getInt("kbd_height", ol.M(200.0f));
                    }
                }
                int i2 = this.Y;
                if (i2 <= 0) {
                    if (ol.P1()) {
                        i2 = ol.M(150.0f);
                        this.Y = i2;
                    } else {
                        i2 = yg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
                        this.Y = i2;
                    }
                }
                Point point = ol.q;
                if (point.x <= point.y) {
                    i2 = this.X;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r44Var4.getLayoutParams();
                layoutParams.height = i2;
                r44Var4.setLayoutParams(layoutParams);
                if (!ol.E && !ol.P1() && (en8Var = this.c0) != null) {
                    ol.u1(en8Var.getEditField());
                }
                this.W = i2;
                this.T.a();
                this.e.requestLayout();
                j02 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(h02.d, true);
                }
                if (!z && !this.Z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
                    ofFloat.addUpdateListener(new sm8(this, (byte) 0));
                    ofFloat.addListener(new um8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            j02 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(h02.e, true);
            }
            r44 r44Var5 = this.S;
            if (r44Var5 != null) {
                this.Q = false;
                this.C0 = false;
                if (ol.D || ol.E) {
                    r44Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.W = 0;
            }
            this.T.a();
            this.e.requestLayout();
        }
    }

    public final void v0() {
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
            if (!ne2.T(chat) || chat.megagroup) {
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
