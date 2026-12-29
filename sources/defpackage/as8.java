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
public final class as8 extends e implements ax7, twa {
    public int A0;
    public int B0;
    public final hw6 C0;
    public TLRPC.MessageMedia D0;
    public boolean E0;
    public boolean F0;
    public int H;
    public CharSequence I;
    public Editable J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public int S;
    public boolean T;
    public mpb U;
    public u54 V;
    public o46 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public r7 a;
    public int a0;
    public yr8 b;
    public int b0;
    public ome c;
    public boolean c0;
    public xb6 d;
    public int d0;
    public zz0 e;
    public boolean e0;
    public final yv1 f;
    public ds8 f0;
    public final boolean g0;
    public bn5 h;
    public final boolean h0;
    public zr8 i0;
    public boolean j0;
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
    public int z0;

    public as8(yv1 yv1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = nm.M(3.0f);
        this.k0 = -1;
        this.C0 = new hw6(this, (byte) 13);
        this.h0 = true;
        int f = getMessagesController().r4.P3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = yv1Var;
        this.g0 = t9f.h(j5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public static a m0(as8 as8Var) {
        return as8Var.actionBar;
    }

    public static a n0(as8 as8Var) {
        return as8Var.actionBar;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        hvc hvcVar;
        int i3;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(nm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable Q5 = dc7.Q5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = Q5;
            dc7.b(Q5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i4 = 0;
            while (true) {
                i2 = this.H;
                hvcVar = tL_messageMediaToDo.todo;
                if (i4 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = hvcVar.list.get(i4).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i4] = spannableStringBuilder2;
                CharSequence m2 = oz3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable Q52 = dc7.Q5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = Q52;
                dc7.b(Q52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i4] = tL_messageMediaToDo.todo.list.get(i4).id;
                this.s = Math.max(this.s, this.r[i4]);
                i4++;
            }
            this.N = hvcVar.others_can_complete;
            this.L = hvcVar.others_can_append;
            if (this.M) {
                this.H = i2 + 1;
                D0();
                this.j0 = true;
                int i5 = this.r0;
                if (i < 0) {
                    i3 = this.H - 1;
                } else {
                    i3 = i;
                }
                this.k0 = i5 + i3;
            }
        }
    }

    public final void B0(int i, View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (view instanceof ds8) {
            ds8 ds8Var = (ds8) view;
            int i9 = this.m0;
            boolean z = this.h0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().r4.Z2.f();
                } else {
                    i5 = 255;
                }
                CharSequence charSequence = this.I;
                if (charSequence != null) {
                    i8 = charSequence.length();
                } else {
                    i8 = 0;
                }
                i4 = i5 - i8;
            } else if (i == this.n0) {
                Editable editable = this.J;
                if (editable != null) {
                    i6 = editable.length();
                } else {
                    i6 = 0;
                }
                i5 = 200;
                i4 = 200 - i6;
            } else {
                int i10 = this.r0;
                if (i >= i10 && i < this.H + i10) {
                    int i11 = i - i10;
                    if (z) {
                        i2 = getMessagesController().r4.a3.f();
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
                ds8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                bwa textView2 = ds8Var.getTextView2();
                if (i4 < 0) {
                    i7 = yle.j7;
                } else {
                    i7 = yle.u6;
                }
                ane.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            ds8Var.setText2("");
        }
    }

    public final void C0(int i) {
        boolean z;
        ds8 ds8Var;
        if (this.g0) {
            if (i == 1) {
                u54 u54Var = this.V;
                if (u54Var != null && u54Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                u54 u54Var2 = this.V;
                if (u54Var2 != null && u54Var2.g1 != t9f.w0) {
                    this.e.removeView(u54Var2);
                    u54Var2 = null;
                    this.V = null;
                }
                if (u54Var2 == null) {
                    u54 u54Var3 = new u54(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.V = u54Var3;
                    u54Var3.z2 = false;
                    u54Var3.Y0 = false;
                    u54Var3.setVisibility(8);
                    if (nm.S1()) {
                        this.V.setForseMultiwindowLayout(true);
                    }
                    this.V.setDelegate(new ur8(this));
                    this.e.addView(this.V);
                }
                this.V.setVisibility(0);
                this.T = true;
                u54 u54Var4 = this.V;
                if (this.a0 <= 0) {
                    if (nm.S1()) {
                        this.a0 = nm.M(150.0f);
                    } else {
                        this.a0 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
                    }
                }
                int i2 = this.b0;
                if (i2 <= 0) {
                    if (nm.S1()) {
                        i2 = nm.M(150.0f);
                        this.b0 = i2;
                    } else {
                        i2 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                        this.b0 = i2;
                    }
                }
                Point point = nm.q;
                if (point.x <= point.y) {
                    i2 = this.a0;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u54Var4.getLayoutParams();
                layoutParams.height = i2;
                u54Var4.setLayoutParams(layoutParams);
                if (!nm.E && !nm.S1() && (ds8Var = this.f0) != null) {
                    nm.x1(ds8Var.getEditField());
                }
                this.Z = i2;
                this.W.a();
                this.e.requestLayout();
                n02 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(l02.d, true);
                }
                if (!z && !this.c0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
                    ofFloat.addUpdateListener(new rr8(this, (byte) 0));
                    ofFloat.addListener(new tr8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(ib.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            n02 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(l02.e, true);
            }
            u54 u54Var5 = this.V;
            if (u54Var5 != null) {
                this.T = false;
                this.F0 = false;
                if (nm.D || nm.E) {
                    u54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Z = 0;
            }
            this.W.a();
            this.e.requestLayout();
        }
    }

    public final void D0() {
        this.l0 = -1;
        this.m0 = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.x0 = -1;
        this.A0 = -1;
        this.u0 = -1;
        int i = 0;
        this.B0 = 0;
        boolean z = this.h0;
        if (!z || !this.M) {
            this.l0 = 0;
            this.m0 = 1;
            this.p0 = 2;
            this.B0 = 4;
            this.q0 = 3;
            i = 4;
        }
        int i2 = this.H;
        if (i2 != 0) {
            this.r0 = i;
            i += i2;
            this.B0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.B0 = i3;
            this.s0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.B0 = i4;
        this.t0 = i;
        if (!z || !this.M) {
            int i5 = i + 2;
            this.B0 = i5;
            this.u0 = i4;
            if (z) {
                int i6 = i + 3;
                this.B0 = i6;
                this.z0 = i5;
                if (this.N) {
                    this.B0 = i + 4;
                    this.y0 = i6;
                    return;
                }
                return;
            }
            bxb bxbVar = this.f.e;
            if (!qe2.T(bxbVar) || bxbVar.megagroup) {
                int i7 = this.B0;
                this.B0 = i7 + 1;
                this.v0 = i7;
            }
            byte b = this.R;
            if (b != 1) {
                int i8 = this.B0;
                this.B0 = i8 + 1;
                this.w0 = i8;
            }
            if (b == 0) {
                int i9 = this.B0;
                this.B0 = i9 + 1;
                this.x0 = i9;
            }
            int i10 = this.B0;
            int i11 = i10 + 1;
            this.B0 = i11;
            this.A0 = i10;
            if (this.P) {
                this.n0 = i11;
                this.B0 = i10 + 3;
                this.o0 = i10 + 2;
            }
        }
    }

    @Override
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.g0) {
            if (i > nm.M(50.0f) && this.c0 && !nm.E && !nm.S1()) {
                if (z) {
                    this.b0 = i;
                    mk7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    mk7.f1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                if (z) {
                    i2 = this.b0;
                } else {
                    i2 = this.a0;
                }
                if (this.F0) {
                    i2 += nm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = nm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        if (z4) {
                            M = -nm.M(120.0f);
                        } else {
                            M = nm.M(120.0f);
                        }
                        q0(M);
                    }
                    this.E0 = this.F0;
                }
            }
            if (this.d0 != i || this.e0 != z) {
                this.d0 = i;
                this.e0 = z;
                boolean z5 = this.c0;
                ds8 ds8Var = this.f0;
                if (ds8Var != null) {
                    if (ds8Var.getEditField().isFocused() && this.W.c() && i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.c0 = z2;
                } else {
                    this.c0 = false;
                    z2 = false;
                }
                if (z2 && this.T) {
                    C0(0);
                }
                if (this.Z != 0 && !(z3 = this.c0) && z3 != z5 && !this.T) {
                    this.Z = 0;
                    this.W.a();
                    this.e.requestLayout();
                }
                if (this.c0 && this.X) {
                    this.X = false;
                    nm.r(this.C0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Ei));
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        ane.h(yle.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = yle.A6;
        ane.l(aVar, 1, i3, getResourceProvider());
        ane.b(this.actionBar, i3, getResourceProvider(), true);
        ane.l(this.actionBar, 3, yle.t8, getResourceProvider());
        ane.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231249);
        boolean z = this.h0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.M) {
                i2 = 2131743519;
            } else {
                i2 = 2131743487;
            }
            aVar2.setTitle(fj6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.R == 1) {
                aVar3.setTitle(fj6.M0(2131747865, null));
            } else {
                aVar3.setTitle(fj6.M0(2131747866, null));
            }
        }
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new sr8(this));
        r6 y = this.actionBar.y();
        if (z) {
            if (this.M) {
                i = 2131743520;
            } else {
                i = 2131743488;
            }
            upperCase = fj6.M0(i, null);
        } else {
            upperCase = fj6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new yr8(this, context);
        zz0 zz0Var = new zz0(this, context, (byte) 4);
        this.e = zz0Var;
        zz0Var.setDelegate(this);
        zz0 zz0Var2 = this.e;
        this.fragmentView = zz0Var2;
        ane.h(yle.U6, null, zz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new ome(context, null, (byte) 10);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((re3) this.c.getItemAnimator()).C = false;
        xb6 xb6Var = new xb6(1, false);
        this.d = xb6Var;
        this.c.setLayoutManager(xb6Var);
        new n16(new t30(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, euh.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new el4(this, (byte) 22));
        this.c.setOnScrollListener(new xd7(this, (byte) 6));
        bn5 bn5Var = new bn5(context, 4);
        this.h = bn5Var;
        bn5Var.setText(fj6.M0(2131746686, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, euh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            ex7.e().b(this, ex7.r4);
            mpb mpbVar = new mpb(context, this.currentAccount, null, this.resourceProvider);
            this.U = mpbVar;
            mpbVar.H = true;
            mpbVar.I = true;
            mpbVar.setHorizontalPadding(nm.M(24.0f));
            frameLayout.addView(this.U, euh.e(-2, 160, 51));
        }
        this.W = new o46(this.e, false, null);
        s0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            u54 u54Var = this.V;
            if (u54Var != null) {
                u54Var.T.n1();
            }
            ds8 ds8Var = this.f0;
            if (ds8Var != null) {
                int currentTextColor = ds8Var.getEditField().getCurrentTextColor();
                this.f0.getEditField().setTextColor(-1);
                this.f0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        if (this.k0 < 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            int v0 = yle.v0(null, yle.X5, false);
            if (this.actionBar.D()) {
                v0 = yle.v0(null, yle.q8, false);
            }
            if (so2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.T) {
            if (z) {
                u0(true);
                return false;
            }
            return false;
        }
        return r0(z);
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (this.j0 && this.k0 >= 0) {
            int i = 0;
            while (true) {
                if (i < this.c.getChildCount()) {
                    view = this.c.getChildAt(i);
                    this.c.getClass();
                    if (RecyclerView.U(view) == this.k0) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view instanceof ds8) {
                nm.i3(new k(((ds8) view).getTextView(), (byte) 5), 300L);
                this.k0 = -1;
            }
            this.j0 = false;
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        D0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Y = true;
        if (this.g0) {
            ex7.e().n(this, ex7.r4);
            u54 u54Var = this.V;
            if (u54Var != null) {
                this.e.removeView(u54Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            u0(false);
            mpb mpbVar = this.U;
            if (mpbVar != null) {
                mpbVar.f();
            }
            ds8 ds8Var = this.f0;
            if (ds8Var != null) {
                ds8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                nm.x1(this.f0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        yr8 yr8Var = this.b;
        if (yr8Var != null) {
            yr8Var.f();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        p00 p00Var;
        float f;
        super.onThemeColorsChanged();
        try {
            ome omeVar = this.c;
            if (omeVar != null) {
                for (int i2 = 0; i2 < omeVar.getChildCount(); i2++) {
                    View childAt = omeVar.getChildAt(i2);
                    ci9 W = omeVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof ds8) && (p00Var = ((ds8) childAt).d) != null)) {
                        int themedColor = getThemedColor(yle.A6);
                        if (p00Var.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        p00Var.setTextColor(yle.q1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        mpb mpbVar = this.U;
        if (mpbVar != null) {
            mpbVar.setDelegate(null);
            this.U.f();
        }
        int i2 = this.H;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.H = i3;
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
        if (this.H == this.w.length) {
            this.b.s(this.s0);
        }
        this.b.i(this.s0);
        D0();
        this.j0 = false;
        this.k0 = (this.r0 + this.H) - 1;
        this.b.g(this.t0);
    }

    public final void q0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new bo1(this, f, (byte) 7));
        ofFloat.addListener(new tr8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(ib.w);
        ofFloat.start();
    }

    public final boolean r0(boolean z) {
        int i;
        int i2;
        boolean z2;
        TLRPC.MessageMedia messageMedia = this.D0;
        boolean z3 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z4 = false;
        if (z3) {
            hvc hvcVar = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i3 = 0;
            for (int i4 = 0; i4 < Math.min(this.H, charSequenceArr.length); i4++) {
                if (!TextUtils.isEmpty(charSequenceArr[i4])) {
                    i3++;
                }
            }
            if ((!this.M && !TextUtils.equals(hvcVar.title.text, p82.n0(this.I))) || i3 != hvcVar.list.size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                for (int i5 = 0; i5 < i3; i5++) {
                    if (!TextUtils.equals(charSequenceArr[i5].toString(), hvcVar.list.get(i5).title.text)) {
                        break;
                    }
                }
            }
            z4 = z2;
        } else {
            boolean isEmpty = TextUtils.isEmpty(p82.n0(this.I));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.H && (isEmpty = TextUtils.isEmpty(p82.n0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            if (z5) {
                i = 2131752510;
            } else {
                i = 2131752516;
            }
            String M0 = fj6.M0(i, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (z5) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            zeVar.X = fj6.M0(i2, null);
            alertDialog$Builder.j(fj6.M0(2131747112, null), new c18(this, (byte) 17));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
        }
        return z4;
    }

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as8.s0():void");
    }

    public final void t0() {
        if (this.F0) {
            this.V.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
            layoutParams.height -= nm.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            q0(-nm.M(120.0f));
        }
    }

    public final void u0(boolean z) {
        if (this.g0) {
            if (this.T) {
                u54 u54Var = this.V;
                u54Var.T.I0();
                u54Var.M.scrollTo(0, 0);
                u54Var.C(1);
                u54Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                u54 u54Var2 = this.V;
                if (u54Var2 != null && u54Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                    ofFloat.addUpdateListener(new rr8(this, (byte) 1));
                    ofFloat.addListener(new tr8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(ib.w);
                    ofFloat.start();
                    return;
                }
                v0();
            }
        }
    }

    public final void v0() {
        u54 u54Var;
        n02 emojiButton;
        if (!this.T && (u54Var = this.V) != null && u54Var.getVisibility() != 8) {
            ds8 ds8Var = this.f0;
            if (ds8Var != null && (emojiButton = ds8Var.getEmojiButton()) != null) {
                emojiButton.j(l02.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(ds8 ds8Var, boolean z) {
        ci9 W;
        if (this.g0 && z) {
            if (this.f0 == ds8Var && this.T && this.F0) {
                t0();
                this.T = false;
            }
            ds8 ds8Var2 = this.f0;
            this.f0 = ds8Var;
            ds8Var.setEmojiButtonVisibility(true);
            n02 emojiButton = ds8Var.getEmojiButton();
            l02 l02Var = l02.e;
            emojiButton.j(l02Var, false);
            ome omeVar = this.c;
            View I = omeVar.I(ds8Var);
            if (I == null) {
                W = null;
            } else {
                W = omeVar.W(I);
            }
            mpb mpbVar = this.U;
            if (mpbVar != null) {
                mpbVar.f();
                mpb mpbVar2 = this.U;
                if (mpbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof ds8) && mpbVar2.getDelegate() != view) {
                        this.U.setDelegate((ds8) view);
                    }
                }
            }
            if (ds8Var2 != null && ds8Var2 != ds8Var) {
                if (this.T) {
                    t0();
                    u0(false);
                    y0();
                }
                ds8Var2.setEmojiButtonVisibility(false);
                ds8Var2.getEmojiButton().j(l02Var, false);
            }
        }
    }

    public final void x0(ds8 ds8Var) {
        this.f0 = ds8Var;
        if (this.T) {
            t0();
            y0();
            return;
        }
        C0(1);
    }

    public final void y0() {
        int i;
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        nm.J3(editField);
        if (nm.D) {
            i = 0;
        } else {
            i = 2;
        }
        C0(i);
        if (!nm.D && !this.c0 && !nm.E && !nm.S1()) {
            this.X = true;
            hw6 hw6Var = this.C0;
            nm.r(hw6Var);
            nm.i3(hw6Var, 100L);
        }
    }

    public final void z0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
