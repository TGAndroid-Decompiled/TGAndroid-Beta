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
public final class kx8 extends e implements r18, k4b {
    public int A0;
    public int B0;
    public final zi7 C0;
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
    public gxb U;
    public i84 V;
    public k96 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public ix8 b;
    public int b0;
    public a7c c;
    public boolean c0;
    public ug6 d;
    public int d0;
    public f01 e;
    public boolean e0;
    public final zw1 f;
    public nx8 f0;
    public final boolean g0;
    public qr5 h;
    public final boolean h0;
    public jx8 i0;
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

    public kx8(zw1 zw1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = cm.M(3.0f);
        this.k0 = -1;
        this.C0 = new zi7(this, (byte) 9);
        this.h0 = true;
        int f = getMessagesController().q4.H3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = zw1Var;
        this.g0 = ztc.h(k5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public static a l0(kx8 kx8Var) {
        return kx8Var.actionBar;
    }

    public static a m0(kx8 kx8Var) {
        return kx8Var.actionBar;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        int i3;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(cm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable H5 = ug7.H5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = H5;
            ug7.b(H5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i4 = 0;
            while (true) {
                i2 = this.H;
                todoList = tL_messageMediaToDo.todo;
                if (i4 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = todoList.list.get(i4).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i4] = spannableStringBuilder2;
                CharSequence m2 = m14.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable H52 = ug7.H5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = H52;
                ug7.b(H52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i4] = tL_messageMediaToDo.todo.list.get(i4).id;
                this.s = Math.max(this.s, this.r[i4]);
                i4++;
            }
            this.N = todoList.others_can_complete;
            this.L = todoList.others_can_append;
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
        if (view instanceof nx8) {
            nx8 nx8Var = (nx8) view;
            int i9 = this.m0;
            boolean z = this.h0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().q4.R2.f();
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
                        i2 = getMessagesController().q4.S2.f();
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
                nx8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                t3b textView2 = nx8Var.getTextView2();
                if (i4 < 0) {
                    i7 = j6c.j7;
                } else {
                    i7 = j6c.u6;
                }
                m7c.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            nx8Var.setText2("");
        }
    }

    public final void C0(int i) {
        boolean z;
        nx8 nx8Var;
        if (this.g0) {
            if (i == 1) {
                i84 i84Var = this.V;
                if (i84Var != null && i84Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                i84 i84Var2 = this.V;
                if (i84Var2 != null && i84Var2.g1 != ztc.w0) {
                    this.e.removeView(i84Var2);
                    i84Var2 = null;
                    this.V = null;
                }
                if (i84Var2 == null) {
                    i84 i84Var3 = new i84(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.V = i84Var3;
                    i84Var3.z2 = false;
                    i84Var3.Y0 = false;
                    i84Var3.setVisibility(8);
                    if (cm.R1()) {
                        this.V.setForseMultiwindowLayout(true);
                    }
                    this.V.setDelegate(new ex8(this));
                    this.e.addView(this.V);
                }
                this.V.setVisibility(0);
                this.T = true;
                i84 i84Var4 = this.V;
                if (this.a0 <= 0) {
                    if (cm.R1()) {
                        this.a0 = cm.M(150.0f);
                    } else {
                        this.a0 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                    }
                }
                int i2 = this.b0;
                if (i2 <= 0) {
                    if (cm.R1()) {
                        i2 = cm.M(150.0f);
                        this.b0 = i2;
                    } else {
                        i2 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                        this.b0 = i2;
                    }
                }
                Point point = cm.q;
                if (point.x <= point.y) {
                    i2 = this.a0;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i84Var4.getLayoutParams();
                layoutParams.height = i2;
                i84Var4.setLayoutParams(layoutParams);
                if (!cm.E && !cm.R1() && (nx8Var = this.f0) != null) {
                    cm.w1(nx8Var.getEditField());
                }
                this.Z = i2;
                this.W.a();
                this.e.requestLayout();
                r12 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(p12.d, true);
                }
                if (!z && !this.c0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
                    ofFloat.addUpdateListener(new bx8(this, (byte) 0));
                    ofFloat.addListener(new dx8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            r12 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(p12.e, true);
            }
            i84 i84Var5 = this.V;
            if (i84Var5 != null) {
                this.T = false;
                this.F0 = false;
                if (cm.D || cm.E) {
                    i84Var5.setVisibility(8);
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
            TLRPC.Chat chat = this.f.e;
            if (!dg2.T(chat) || chat.megagroup) {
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
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.g0) {
            if (i > cm.M(50.0f) && this.c0 && !cm.E && !cm.R1()) {
                if (z) {
                    this.b0 = i;
                    ep7.d1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    ep7.d1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                if (z) {
                    i2 = this.b0;
                } else {
                    i2 = this.a0;
                }
                if (this.F0) {
                    i2 += cm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = cm.q.x;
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
                            M = -cm.M(120.0f);
                        } else {
                            M = cm.M(120.0f);
                        }
                        p0(M);
                    }
                    this.E0 = this.F0;
                }
            }
            if (this.d0 != i || this.e0 != z) {
                this.d0 = i;
                this.e0 = z;
                boolean z5 = this.c0;
                nx8 nx8Var = this.f0;
                if (nx8Var != null) {
                    if (nx8Var.getEditField().isFocused() && this.W.c() && i > 0) {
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
                    cm.r(this.C0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Ei));
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        m7c.h(j6c.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = j6c.A6;
        m7c.l(aVar, 1, i3, getResourceProvider());
        m7c.b(this.actionBar, i3, getResourceProvider(), true);
        m7c.l(this.actionBar, 3, j6c.t8, getResourceProvider());
        m7c.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231248);
        boolean z = this.h0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.M) {
                i2 = 2131743626;
            } else {
                i2 = 2131743594;
            }
            aVar2.setTitle(on6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.R == 1) {
                aVar3.setTitle(on6.M0(2131747939, null));
            } else {
                aVar3.setTitle(on6.M0(2131747940, null));
            }
        }
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new cx8(this));
        s6 w = this.actionBar.w();
        if (z) {
            if (this.M) {
                i = 2131743627;
            } else {
                i = 2131743595;
            }
            upperCase = on6.M0(i, null);
        } else {
            upperCase = on6.M0(2131751712, null).toUpperCase();
        }
        this.a = w.d(1, upperCase);
        this.b = new ix8(this, context);
        f01 f01Var = new f01(this, context, (byte) 4);
        this.e = f01Var;
        f01Var.setDelegate(this);
        f01 f01Var2 = this.e;
        this.fragmentView = f01Var2;
        m7c.h(j6c.U6, null, f01Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new a7c(context, null, (byte) 10);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((pg3) this.c.getItemAnimator()).C = false;
        ug6 ug6Var = new ug6(1, false);
        this.d = ug6Var;
        this.c.setLayoutManager(ug6Var);
        new e66(new j30(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, zdf.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new qo4(this, (byte) 21));
        this.c.setOnScrollListener(new xu7(this, (byte) 4));
        qr5 qr5Var = new qr5(context, 4);
        this.h = qr5Var;
        qr5Var.setText(on6.M0(2131746761, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, zdf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            v18.e().b(this, v18.n4);
            gxb gxbVar = new gxb(context, this.currentAccount, null, this.resourceProvider);
            this.U = gxbVar;
            gxbVar.H = true;
            gxbVar.I = true;
            gxbVar.setHorizontalPadding(cm.M(24.0f));
            frameLayout.addView(this.U, zdf.e(-2, 160, 51));
        }
        this.W = new k96(this.e, false, null);
        r0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            i84 i84Var = this.V;
            if (i84Var != null) {
                i84Var.T.m1();
            }
            nx8 nx8Var = this.f0;
            if (nx8Var != null) {
                int currentTextColor = nx8Var.getEditField().getCurrentTextColor();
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
            int v0 = j6c.v0(null, j6c.X5, false);
            if (this.actionBar.B()) {
                v0 = j6c.v0(null, j6c.q8, false);
            }
            if (lq2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void o0() {
        int i;
        gxb gxbVar = this.U;
        if (gxbVar != null) {
            gxbVar.setDelegate(null);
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

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.T) {
            if (z) {
                t0(true);
                return false;
            }
            return false;
        }
        return q0(z);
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
            if (view instanceof nx8) {
                cm.g3(new k(((nx8) view).getTextView(), (byte) 5), 300L);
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
            v18.e().n(this, v18.n4);
            i84 i84Var = this.V;
            if (i84Var != null) {
                this.e.removeView(i84Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            t0(false);
            gxb gxbVar = this.U;
            if (gxbVar != null) {
                gxbVar.f();
            }
            nx8 nx8Var = this.f0;
            if (nx8Var != null) {
                nx8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                cm.w1(this.f0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ix8 ix8Var = this.b;
        if (ix8Var != null) {
            ix8Var.f();
        }
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        g00 g00Var;
        float f;
        super.onThemeColorsChanged();
        try {
            a7c a7cVar = this.c;
            if (a7cVar != null) {
                for (int i2 = 0; i2 < a7cVar.getChildCount(); i2++) {
                    View childAt = a7cVar.getChildAt(i2);
                    co9 W = a7cVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof nx8) && (g00Var = ((nx8) childAt).d) != null)) {
                        int themedColor = getThemedColor(j6c.A6);
                        if (g00Var.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        g00Var.setTextColor(j6c.p1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new to1(this, f, (byte) 7));
        ofFloat.addListener(new dx8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean q0(boolean z) {
        int i;
        int i2;
        boolean z2;
        TLRPC.MessageMedia messageMedia = this.D0;
        boolean z3 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z4 = false;
        if (z3) {
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i3 = 0;
            for (int i4 = 0; i4 < Math.min(this.H, charSequenceArr.length); i4++) {
                if (!TextUtils.isEmpty(charSequenceArr[i4])) {
                    i3++;
                }
            }
            if ((!this.M && !TextUtils.equals(todoList.title.text, y92.m0(this.I))) || i3 != todoList.list.size()) {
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
            boolean isEmpty = TextUtils.isEmpty(y92.m0(this.I));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.H && (isEmpty = TextUtils.isEmpty(y92.m0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            if (z5) {
                i = 2131752542;
            } else {
                i = 2131752548;
            }
            String M0 = on6.M0(i, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (z5) {
                i2 = 2131752543;
            } else {
                i2 = 2131752549;
            }
            eeVar.X = on6.M0(i2, null);
            alertDialog$Builder.j(on6.M0(2131747186, null), new td8(this, (byte) 11));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
        }
        return z4;
    }

    public final void r0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx8.r0():void");
    }

    public final void s0() {
        if (this.F0) {
            this.V.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
            layoutParams.height -= cm.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            p0(-cm.M(120.0f));
        }
    }

    public final void t0(boolean z) {
        if (this.g0) {
            if (this.T) {
                i84 i84Var = this.V;
                i84Var.T.I0();
                i84Var.M.scrollTo(0, 0);
                i84Var.C(1);
                i84Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                i84 i84Var2 = this.V;
                if (i84Var2 != null && i84Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                    ofFloat.addUpdateListener(new bx8(this, (byte) 1));
                    ofFloat.addListener(new dx8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                u0();
            }
        }
    }

    public final void u0() {
        i84 i84Var;
        r12 emojiButton;
        if (!this.T && (i84Var = this.V) != null && i84Var.getVisibility() != 8) {
            nx8 nx8Var = this.f0;
            if (nx8Var != null && (emojiButton = nx8Var.getEmojiButton()) != null) {
                emojiButton.j(p12.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void v0(nx8 nx8Var, boolean z) {
        co9 W;
        if (this.g0 && z) {
            if (this.f0 == nx8Var && this.T && this.F0) {
                s0();
                this.T = false;
            }
            nx8 nx8Var2 = this.f0;
            this.f0 = nx8Var;
            nx8Var.setEmojiButtonVisibility(true);
            r12 emojiButton = nx8Var.getEmojiButton();
            p12 p12Var = p12.e;
            emojiButton.j(p12Var, false);
            a7c a7cVar = this.c;
            View I = a7cVar.I(nx8Var);
            if (I == null) {
                W = null;
            } else {
                W = a7cVar.W(I);
            }
            gxb gxbVar = this.U;
            if (gxbVar != null) {
                gxbVar.f();
                gxb gxbVar2 = this.U;
                if (gxbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof nx8) && gxbVar2.getDelegate() != view) {
                        this.U.setDelegate((nx8) view);
                    }
                }
            }
            if (nx8Var2 != null && nx8Var2 != nx8Var) {
                if (this.T) {
                    s0();
                    t0(false);
                    x0();
                }
                nx8Var2.setEmojiButtonVisibility(false);
                nx8Var2.getEmojiButton().j(p12Var, false);
            }
        }
    }

    public final void w0(nx8 nx8Var) {
        this.f0 = nx8Var;
        if (this.T) {
            s0();
            x0();
            return;
        }
        C0(1);
    }

    public final void x0() {
        int i;
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        cm.H3(editField);
        if (cm.D) {
            i = 0;
        } else {
            i = 2;
        }
        C0(i);
        if (!cm.D && !this.c0 && !cm.E && !cm.R1()) {
            this.X = true;
            zi7 zi7Var = this.C0;
            cm.r(zi7Var);
            cm.g3(zi7Var, 100L);
        }
    }

    public final void y0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
