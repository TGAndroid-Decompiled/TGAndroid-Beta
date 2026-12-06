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
public final class qo8 extends e implements ut7, jua {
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
    public rmb R;
    public w44 S;
    public c26 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public t7 a;
    public int a0;
    public oo8 b;
    public boolean b0;
    public iwb c;
    public to8 c0;
    public l96 d;
    public final boolean d0;
    public mz0 e;
    public final boolean e0;
    public final gw1 f;
    public po8 f0;
    public boolean g0;
    public vk5 h;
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
    public final q97 z0;

    public qo8(gw1 gw1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = ul.M(3.0f);
        this.h0 = -1;
        this.z0 = new q97(this, (byte) 10);
        this.e0 = true;
        int f = getMessagesController().n4.I3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = gw1Var;
        this.d0 = uic.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    public static a e0(qo8 qo8Var) {
        return qo8Var.actionBar;
    }

    public static a f0(qo8 qo8Var) {
        return qo8Var.actionBar;
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.d0) {
            if (i > ul.M(50.0f) && this.Z && !ul.E && !ul.Q1()) {
                if (z) {
                    this.Y = i;
                    qh7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    qh7.d1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                if (z) {
                    i2 = this.Y;
                } else {
                    i2 = this.X;
                }
                if (this.C0) {
                    i2 += ul.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = ul.q.x;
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
                            M = -ul.M(120.0f);
                        } else {
                            M = ul.M(120.0f);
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
                to8 to8Var = this.c0;
                if (to8Var != null) {
                    if (to8Var.getEditField().isFocused() && this.T.c() && i > 0) {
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
                    ul.r(this.z0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.Ki));
        hashSet.add(Integer.valueOf(svb.H6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        qwb.h(svb.d6, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = svb.G6;
        qwb.l(aVar, 1, i3, getResourceProvider());
        qwb.b(this.actionBar, i3, getResourceProvider(), true);
        qwb.l(this.actionBar, 3, svb.z8, getResourceProvider());
        qwb.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.e0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.J) {
                i2 = 2131743701;
            } else {
                i2 = 2131743669;
            }
            aVar2.setTitle(fg6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.O == 1) {
                aVar3.setTitle(fg6.M0(2131748008, null));
            } else {
                aVar3.setTitle(fg6.M0(2131748009, null));
            }
        }
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new io8(this));
        s6 x = this.actionBar.x();
        if (z) {
            if (this.J) {
                i = 2131743702;
            } else {
                i = 2131743670;
            }
            upperCase = fg6.M0(i, null);
        } else {
            upperCase = fg6.M0(2131751711, null).toUpperCase();
        }
        this.a = x.e(1, upperCase);
        this.b = new oo8(this, context);
        mz0 mz0Var = new mz0(this, context, (byte) 4);
        this.e = mz0Var;
        mz0Var.setDelegate(this);
        mz0 mz0Var2 = this.e;
        this.fragmentView = mz0Var2;
        qwb.h(svb.a7, null, mz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new iwb(context, null, (byte) 10);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((ee3) this.c.getItemAnimator()).C = false;
        l96 l96Var = new l96(1, false);
        this.d = l96Var;
        this.c.setLayoutManager(l96Var);
        new yy5(new v20(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, n0f.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new hk4(this, (byte) 20));
        this.c.setOnScrollListener(new wr7(this, (byte) 3));
        vk5 vk5Var = new vk5(context, 4);
        this.h = vk5Var;
        vk5Var.setText(fg6.M0(2131746830, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, n0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            yt7.e().b(this, yt7.n4);
            rmb rmbVar = new rmb(context, this.currentAccount, null, this.resourceProvider);
            this.R = rmbVar;
            rmbVar.E = true;
            rmbVar.F = true;
            rmbVar.setHorizontalPadding(ul.M(24.0f));
            frameLayout.addView(this.R, n0f.e(-2, 160, 51));
        }
        this.T = new c26(this.e, false, null);
        k0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            w44 w44Var = this.S;
            if (w44Var != null) {
                w44Var.Q.m1();
            }
            to8 to8Var = this.c0;
            if (to8Var != null) {
                int currentTextColor = to8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void h0() {
        int i;
        rmb rmbVar = this.R;
        if (rmbVar != null) {
            rmbVar.setDelegate(null);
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
            this.b.r(this.p0);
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
        ofFloat.addUpdateListener(new xn1(this, f, (byte) 6));
        ofFloat.addListener(new jo8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(jb.w);
        ofFloat.start();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int x0 = svb.x0(null, svb.d6, false);
            if (this.actionBar.C()) {
                x0 = svb.x0(null, svb.w8, false);
            }
            if (qo2.h(x0) > 0.699999988079071d) {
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
            if ((!this.J && !TextUtils.equals(todoList.title.text, t82.m0(this.F))) || i3 != todoList.list.size()) {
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
            boolean isEmpty = TextUtils.isEmpty(t82.m0(this.F));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.E && (isEmpty = TextUtils.isEmpty(t82.m0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            if (z5) {
                i = 2131752541;
            } else {
                i = 2131752547;
            }
            String M0 = fg6.M0(i, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            if (z5) {
                i2 = 2131752542;
            } else {
                i2 = 2131752548;
            }
            wdVar.U = fg6.M0(i2, null);
            alertDialog$Builder.j(fg6.M0(2131747255, null), new z58(this, (byte) 9));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar);
        }
        return z4;
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo8.k0():void");
    }

    public final void l0() {
        if (this.C0) {
            this.S.s(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= ul.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            i0(-ul.M(120.0f));
        }
    }

    public final void m0(boolean z) {
        if (this.d0) {
            if (this.Q) {
                w44 w44Var = this.S;
                w44Var.Q.G0();
                w44Var.J.scrollTo(0, 0);
                w44Var.D(1);
                w44Var.R.g1(0, 0);
                this.S.s(false);
                if (z) {
                    this.S.z();
                }
                this.C0 = false;
                u0(0);
            }
            if (z) {
                w44 w44Var2 = this.S;
                if (w44Var2 != null && w44Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                    ofFloat.addUpdateListener(new ho8(this, (byte) 1));
                    ofFloat.addListener(new jo8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(jb.w);
                    ofFloat.start();
                    return;
                }
                n0();
            }
        }
    }

    public final void n0() {
        w44 w44Var;
        o02 emojiButton;
        if (!this.Q && (w44Var = this.S) != null && w44Var.getVisibility() != 8) {
            to8 to8Var = this.c0;
            if (to8Var != null && (emojiButton = to8Var.getEmojiButton()) != null) {
                emojiButton.j(m02.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    public final void o0(to8 to8Var, boolean z) {
        ef9 U;
        if (this.d0 && z) {
            if (this.c0 == to8Var && this.Q && this.C0) {
                l0();
                this.Q = false;
            }
            to8 to8Var2 = this.c0;
            this.c0 = to8Var;
            to8Var.setEmojiButtonVisibility(true);
            o02 emojiButton = to8Var.getEmojiButton();
            m02 m02Var = m02.e;
            emojiButton.j(m02Var, false);
            iwb iwbVar = this.c;
            View G = iwbVar.G(to8Var);
            if (G == null) {
                U = null;
            } else {
                U = iwbVar.U(G);
            }
            rmb rmbVar = this.R;
            if (rmbVar != null) {
                rmbVar.f();
                rmb rmbVar2 = this.R;
                if (rmbVar2 != null && U != null) {
                    View view = U.a;
                    if ((view instanceof to8) && rmbVar2.getDelegate() != view) {
                        this.R.setDelegate((to8) view);
                    }
                }
            }
            if (to8Var2 != null && to8Var2 != to8Var) {
                if (this.Q) {
                    l0();
                    m0(false);
                    q0();
                }
                to8Var2.setEmojiButtonVisibility(false);
                to8Var2.getEmojiButton().j(m02Var, false);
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
            if (view instanceof to8) {
                ul.f3(new l(((to8) view).getTextView(), (byte) 5), 300L);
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
            yt7.e().n(this, yt7.n4);
            w44 w44Var = this.S;
            if (w44Var != null) {
                this.e.removeView(w44Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            m0(false);
            rmb rmbVar = this.R;
            if (rmbVar != null) {
                rmbVar.f();
            }
            to8 to8Var = this.c0;
            if (to8Var != null) {
                to8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                ul.v1(this.c0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        oo8 oo8Var = this.b;
        if (oo8Var != null) {
            oo8Var.f();
        }
        ul.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        uz uzVar;
        float f;
        super.onThemeColorsChanged();
        try {
            iwb iwbVar = this.c;
            if (iwbVar != null) {
                for (int i2 = 0; i2 < iwbVar.getChildCount(); i2++) {
                    View childAt = iwbVar.getChildAt(i2);
                    ef9 U = iwbVar.U(childAt);
                    if (U != null && (((i = U.f) == 4 || i == 5) && (childAt instanceof to8) && (uzVar = ((to8) childAt).d) != null)) {
                        int themedColor = getThemedColor(svb.G6);
                        if (uzVar.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        uzVar.setTextColor(svb.r1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0(to8 to8Var) {
        this.c0 = to8Var;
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
        ul.G3(editField);
        if (ul.D) {
            i = 0;
        } else {
            i = 2;
        }
        u0(i);
        if (!ul.D && !this.Z && !ul.E && !ul.Q1()) {
            this.U = true;
            q97 q97Var = this.z0;
            ul.r(q97Var);
            ul.f3(q97Var, 100L);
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
            textPaint.setTextSize(ul.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = yx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable C5 = k97.C5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = C5;
            k97.b(C5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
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
                CharSequence m2 = yx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable C52 = k97.C5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = C52;
                k97.b(C52, tL_textWithEntities.entities, false, false, false, false, 0);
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
        if (view instanceof to8) {
            to8 to8Var = (to8) view;
            int i9 = this.j0;
            boolean z = this.e0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().n4.S2.f();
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
                        i2 = getMessagesController().n4.T2.f();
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
                to8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                tta textView2 = to8Var.getTextView2();
                if (i4 < 0) {
                    i7 = svb.p7;
                } else {
                    i7 = svb.A6;
                }
                qwb.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            to8Var.setText2("");
        }
    }

    public final void u0(int i) {
        boolean z;
        to8 to8Var;
        if (this.d0) {
            if (i == 1) {
                w44 w44Var = this.S;
                if (w44Var != null && w44Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                w44 w44Var2 = this.S;
                if (w44Var2 != null && w44Var2.d1 != uic.t0) {
                    this.e.removeView(w44Var2);
                    w44Var2 = null;
                    this.S = null;
                }
                if (w44Var2 == null) {
                    w44 w44Var3 = new w44(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.S = w44Var3;
                    w44Var3.x2 = false;
                    w44Var3.V0 = false;
                    w44Var3.setVisibility(8);
                    if (ul.Q1()) {
                        this.S.setForseMultiwindowLayout(true);
                    }
                    this.S.setDelegate(new ko8(this));
                    this.e.addView(this.S);
                }
                this.S.setVisibility(0);
                this.Q = true;
                w44 w44Var4 = this.S;
                if (this.X <= 0) {
                    if (ul.Q1()) {
                        this.X = ul.M(150.0f);
                    } else {
                        this.X = qh7.d1().getInt("kbd_height", ul.M(200.0f));
                    }
                }
                int i2 = this.Y;
                if (i2 <= 0) {
                    if (ul.Q1()) {
                        i2 = ul.M(150.0f);
                        this.Y = i2;
                    } else {
                        i2 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
                        this.Y = i2;
                    }
                }
                Point point = ul.q;
                if (point.x <= point.y) {
                    i2 = this.X;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w44Var4.getLayoutParams();
                layoutParams.height = i2;
                w44Var4.setLayoutParams(layoutParams);
                if (!ul.E && !ul.Q1() && (to8Var = this.c0) != null) {
                    ul.v1(to8Var.getEditField());
                }
                this.W = i2;
                this.T.a();
                this.e.requestLayout();
                o02 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(m02.d, true);
                }
                if (!z && !this.Z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
                    ofFloat.addUpdateListener(new ho8(this, (byte) 0));
                    ofFloat.addListener(new jo8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(jb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            o02 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(m02.e, true);
            }
            w44 w44Var5 = this.S;
            if (w44Var5 != null) {
                this.Q = false;
                this.C0 = false;
                if (ul.D || ul.E) {
                    w44Var5.setVisibility(8);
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
            if (!se2.T(chat) || chat.megagroup) {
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
