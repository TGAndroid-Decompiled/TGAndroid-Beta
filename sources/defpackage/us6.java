package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class us6 extends e implements gsa, zo4, kv7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public yp6 K;
    public final n55[] L;
    public int M;
    public FrameLayout N;
    public o61 O;
    public on0 P;
    public View Q;
    public mg7 R;
    public ts6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public fsa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public fva s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public us6(Bundle bundle, fsa fsaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new n55[2];
        this.M = -1;
        this.b = fsaVar;
    }

    public static sw5 a0(us6 us6Var) {
        return us6Var.mSystemInsets;
    }

    public static int b0(us6 us6Var) {
        return us6Var.classGuid;
    }

    @Override
    public final List E() {
        String str;
        Activity parentActivity = getParentActivity();
        rr3 rr3Var = cma.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new yo4(str.concat(" shape detector learning debug"), new ps6(this, (byte) 1)));
    }

    @Override
    public final void R() {
        fsa fsaVar;
        ts6 ts6Var = this.S;
        if (ts6Var != null && (fsaVar = this.b) != null) {
            ts6Var.setNewMediaCounts(fsaVar.c);
        }
        g0();
    }

    public final void c0() {
        int i;
        if (this.S == null) {
            return;
        }
        int i2 = 0;
        if (this.K != null) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        ts6 ts6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = nsa.y2;
        ts6Var.m1(oh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - bm.M(6.666f), oh0.g(this.mSystemInsets.b), oh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.Q.getLayoutParams().height != topPanelShift) {
                this.Q.getLayoutParams().height = topPanelShift;
                this.Q.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = this.mSystemInsets.d;
            layoutParams.height = i3 + i;
            View view2 = this.navigationBarFadeView;
            if (i3 < bm.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        d0();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.S.y0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        oh0 oh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 8));
        q86 q86Var = new q86((byte) 4, context, this);
        this.fragmentView = q86Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        ts6 ts6Var = new ts6(this, context, this.e, this.b, this.c, this.d, this.T, this, new ss6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = ts6Var;
        ts6Var.setOnTopPanelShiftChanged(new ps6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        q86Var.addView(this.S, x2f.c(-1.0f, -1));
        if (e0()) {
            fva a = this.simpleActionBar.D().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(fi6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232448, fi6.M0(2131748368, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final us6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rfb rfbVar;
                    rfb rfbVar2;
                    rfb rfbVar3;
                    rfb rfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    us6 us6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = us6Var.S.T1(null, null);
                            if (T1 != null) {
                                us6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = us6Var.S.U1(null, null);
                            if (U1 != null) {
                                us6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = us6Var.E;
                            if (z2 && !us6Var.F) {
                                gy0Var.a();
                                c8 c8Var = us6Var.x;
                                int i4 = -us6Var.G;
                                us6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = us6Var.x;
                            boolean z3 = !z2;
                            us6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ts6 ts6Var2 = us6Var.S;
                            boolean z4 = us6Var.E;
                            boolean z5 = us6Var.F;
                            vqa vqaVar = ts6Var2.f0;
                            if (vqaVar != null && (rfbVar2 = vqaVar.s) != null) {
                                rfbVar2.n = z4;
                                rfbVar2.o = z5;
                                rfbVar2.d(true);
                            }
                            gpa gpaVar = ts6Var2.h0;
                            if (gpaVar != null && (rfbVar = gpaVar.s) != null) {
                                rfbVar.n = z4;
                                rfbVar.o = z5;
                                rfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = us6Var.F;
                            if (z6 && !us6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = us6Var.y;
                                int i5 = -us6Var.G;
                                us6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = us6Var.y;
                            boolean z7 = !z6;
                            us6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ts6 ts6Var3 = us6Var.S;
                            boolean z8 = us6Var.E;
                            boolean z9 = us6Var.F;
                            vqa vqaVar2 = ts6Var3.f0;
                            if (vqaVar2 != null && (rfbVar4 = vqaVar2.s) != null) {
                                rfbVar4.n = z8;
                                rfbVar4.o = z9;
                                rfbVar4.d(true);
                            }
                            gpa gpaVar2 = ts6Var3.h0;
                            if (gpaVar2 != null && (rfbVar3 = gpaVar2.s) != null) {
                                rfbVar3.n = z8;
                                rfbVar3.o = z9;
                                rfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            us6 us6Var2 = this.b;
                            mg7 mg7Var = us6Var2.R;
                            if (mg7Var != null) {
                                mg7Var.run();
                                us6Var2.R = null;
                            }
                            e41.e();
                            if (us6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (us6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < us6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) us6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            us6Var2.S.F(false);
                            if (z) {
                                us6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                us6Var2.getMessagesController().O1().q0(us6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                us6Var2.R = new mg7(us6Var2, arrayList, z, (byte) 28);
                                eb5 eb5Var = new eb5(us6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(us6Var2).L(2131623990, fi6.G(i3, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743445, null), eb5Var).j();
                                } else {
                                    j = m41.b0(us6Var2).J(2131623980, fi6.G(i3, "StoryArchived", new Object[0]), fi6.M0(2131743445, null), 5000, false, eb5Var).j();
                                }
                                j.w = new lo6(us6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232449, fi6.M0(2131748367, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final us6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rfb rfbVar;
                    rfb rfbVar2;
                    rfb rfbVar3;
                    rfb rfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    us6 us6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = us6Var.S.T1(null, null);
                            if (T1 != null) {
                                us6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = us6Var.S.U1(null, null);
                            if (U1 != null) {
                                us6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = us6Var.E;
                            if (z2 && !us6Var.F) {
                                gy0Var.a();
                                c8 c8Var = us6Var.x;
                                int i4 = -us6Var.G;
                                us6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = us6Var.x;
                            boolean z3 = !z2;
                            us6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ts6 ts6Var2 = us6Var.S;
                            boolean z4 = us6Var.E;
                            boolean z5 = us6Var.F;
                            vqa vqaVar = ts6Var2.f0;
                            if (vqaVar != null && (rfbVar2 = vqaVar.s) != null) {
                                rfbVar2.n = z4;
                                rfbVar2.o = z5;
                                rfbVar2.d(true);
                            }
                            gpa gpaVar = ts6Var2.h0;
                            if (gpaVar != null && (rfbVar = gpaVar.s) != null) {
                                rfbVar.n = z4;
                                rfbVar.o = z5;
                                rfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = us6Var.F;
                            if (z6 && !us6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = us6Var.y;
                                int i5 = -us6Var.G;
                                us6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = us6Var.y;
                            boolean z7 = !z6;
                            us6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ts6 ts6Var3 = us6Var.S;
                            boolean z8 = us6Var.E;
                            boolean z9 = us6Var.F;
                            vqa vqaVar2 = ts6Var3.f0;
                            if (vqaVar2 != null && (rfbVar4 = vqaVar2.s) != null) {
                                rfbVar4.n = z8;
                                rfbVar4.o = z9;
                                rfbVar4.d(true);
                            }
                            gpa gpaVar2 = ts6Var3.h0;
                            if (gpaVar2 != null && (rfbVar3 = gpaVar2.s) != null) {
                                rfbVar3.n = z8;
                                rfbVar3.o = z9;
                                rfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            us6 us6Var2 = this.b;
                            mg7 mg7Var = us6Var2.R;
                            if (mg7Var != null) {
                                mg7Var.run();
                                us6Var2.R = null;
                            }
                            e41.e();
                            if (us6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (us6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < us6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) us6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            us6Var2.S.F(false);
                            if (z) {
                                us6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                us6Var2.getMessagesController().O1().q0(us6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                us6Var2.R = new mg7(us6Var2, arrayList, z, (byte) 28);
                                eb5 eb5Var = new eb5(us6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(us6Var2).L(2131623990, fi6.G(i3, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743445, null), eb5Var).j();
                                } else {
                                    j = m41.b0(us6Var2).J(2131623980, fi6.G(i3, "StoryArchived", new Object[0]), fi6.M0(2131743445, null), 5000, false, eb5Var).j();
                                }
                                j.w = new lo6(us6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232087, fi6.M0(2131752617, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            fva fvaVar = this.s;
            c8 d = fvaVar.d(6, 0, null, fi6.M0(2131748371, null), true, true, fvaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final us6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rfb rfbVar;
                    rfb rfbVar2;
                    rfb rfbVar3;
                    rfb rfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    us6 us6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = us6Var.S.T1(null, null);
                            if (T1 != null) {
                                us6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = us6Var.S.U1(null, null);
                            if (U1 != null) {
                                us6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = us6Var.E;
                            if (z2 && !us6Var.F) {
                                gy0Var.a();
                                c8 c8Var = us6Var.x;
                                int i4 = -us6Var.G;
                                us6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = us6Var.x;
                            boolean z3 = !z2;
                            us6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ts6 ts6Var2 = us6Var.S;
                            boolean z4 = us6Var.E;
                            boolean z5 = us6Var.F;
                            vqa vqaVar = ts6Var2.f0;
                            if (vqaVar != null && (rfbVar2 = vqaVar.s) != null) {
                                rfbVar2.n = z4;
                                rfbVar2.o = z5;
                                rfbVar2.d(true);
                            }
                            gpa gpaVar = ts6Var2.h0;
                            if (gpaVar != null && (rfbVar = gpaVar.s) != null) {
                                rfbVar.n = z4;
                                rfbVar.o = z5;
                                rfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = us6Var.F;
                            if (z6 && !us6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = us6Var.y;
                                int i5 = -us6Var.G;
                                us6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = us6Var.y;
                            boolean z7 = !z6;
                            us6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ts6 ts6Var3 = us6Var.S;
                            boolean z8 = us6Var.E;
                            boolean z9 = us6Var.F;
                            vqa vqaVar2 = ts6Var3.f0;
                            if (vqaVar2 != null && (rfbVar4 = vqaVar2.s) != null) {
                                rfbVar4.n = z8;
                                rfbVar4.o = z9;
                                rfbVar4.d(true);
                            }
                            gpa gpaVar2 = ts6Var3.h0;
                            if (gpaVar2 != null && (rfbVar3 = gpaVar2.s) != null) {
                                rfbVar3.n = z8;
                                rfbVar3.o = z9;
                                rfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            us6 us6Var2 = this.b;
                            mg7 mg7Var = us6Var2.R;
                            if (mg7Var != null) {
                                mg7Var.run();
                                us6Var2.R = null;
                            }
                            e41.e();
                            if (us6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (us6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < us6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) us6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            us6Var2.S.F(false);
                            if (z) {
                                us6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                us6Var2.getMessagesController().O1().q0(us6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                us6Var2.R = new mg7(us6Var2, arrayList, z, (byte) 28);
                                eb5 eb5Var = new eb5(us6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(us6Var2).L(2131623990, fi6.G(i3, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743445, null), eb5Var).j();
                                } else {
                                    j = m41.b0(us6Var2).J(2131623980, fi6.G(i3, "StoryArchived", new Object[0]), fi6.M0(2131743445, null), 5000, false, eb5Var).j();
                                }
                                j.w = new lo6(us6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            fva fvaVar2 = this.s;
            c8 d2 = fvaVar2.d(7, 0, null, fi6.M0(2131748370, null), true, true, fvaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final us6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rfb rfbVar;
                    rfb rfbVar2;
                    rfb rfbVar3;
                    rfb rfbVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    us6 us6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = us6Var.S.T1(null, null);
                            if (T1 != null) {
                                us6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = us6Var.S.U1(null, null);
                            if (U1 != null) {
                                us6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = us6Var.E;
                            if (z2 && !us6Var.F) {
                                gy0Var.a();
                                c8 c8Var = us6Var.x;
                                int i4 = -us6Var.G;
                                us6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = us6Var.x;
                            boolean z3 = !z2;
                            us6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ts6 ts6Var2 = us6Var.S;
                            boolean z4 = us6Var.E;
                            boolean z5 = us6Var.F;
                            vqa vqaVar = ts6Var2.f0;
                            if (vqaVar != null && (rfbVar2 = vqaVar.s) != null) {
                                rfbVar2.n = z4;
                                rfbVar2.o = z5;
                                rfbVar2.d(true);
                            }
                            gpa gpaVar = ts6Var2.h0;
                            if (gpaVar != null && (rfbVar = gpaVar.s) != null) {
                                rfbVar.n = z4;
                                rfbVar.o = z5;
                                rfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = us6Var.F;
                            if (z6 && !us6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = us6Var.y;
                                int i5 = -us6Var.G;
                                us6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = us6Var.y;
                            boolean z7 = !z6;
                            us6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ts6 ts6Var3 = us6Var.S;
                            boolean z8 = us6Var.E;
                            boolean z9 = us6Var.F;
                            vqa vqaVar2 = ts6Var3.f0;
                            if (vqaVar2 != null && (rfbVar4 = vqaVar2.s) != null) {
                                rfbVar4.n = z8;
                                rfbVar4.o = z9;
                                rfbVar4.d(true);
                            }
                            gpa gpaVar2 = ts6Var3.h0;
                            if (gpaVar2 != null && (rfbVar3 = gpaVar2.s) != null) {
                                rfbVar3.n = z8;
                                rfbVar3.o = z9;
                                rfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            us6 us6Var2 = this.b;
                            mg7 mg7Var = us6Var2.R;
                            if (mg7Var != null) {
                                mg7Var.run();
                                us6Var2.R = null;
                            }
                            e41.e();
                            if (us6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (us6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < us6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) us6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            us6Var2.S.F(false);
                            if (z) {
                                us6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                us6Var2.getMessagesController().O1().q0(us6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                us6Var2.R = new mg7(us6Var2, arrayList, z, (byte) 28);
                                eb5 eb5Var = new eb5(us6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(us6Var2).L(2131623990, fi6.G(i3, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743445, null), eb5Var).j();
                                } else {
                                    j = m41.b0(us6Var2).J(2131623980, fi6.G(i3, "StoryArchived", new Object[0]), fi6.M0(2131743445, null), 5000, false, eb5Var).j();
                                }
                                j.w = new lo6(us6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        n55[] n55VarArr = this.L;
        if (i3 == 1) {
            yp6 yp6Var = new yp6(context, getResourceProvider());
            this.K = yp6Var;
            yp6Var.setClipChildren(false);
            this.K.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            n55VarArr[0] = n55.c(context, getResourceProvider(), m55.S, 2131746293);
            n55VarArr[1] = n55.c(context, getResourceProvider(), m55.T, 2131746269);
            for (int i4 = 0; i4 < n55VarArr.length; i4++) {
                n55VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 12));
                this.K.addView(n55VarArr[i4]);
                this.K.j(n55VarArr[i4], true, false);
            }
            oh0Var = baseSimpleGlass;
            rm0 c = oh0Var.c.c(this.K, g4e.g(getResourceProvider()), false);
            zs8.s(c, bm.M(28.0f), 7.666f);
            this.K.setBackground(c);
            q86Var.addView(this.K, x2f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
            o61 o61Var = new o61(getResourceProvider(), context, true);
            this.O = o61Var;
            o61Var.i(fi6.M0(2131745549, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final us6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rfb rfbVar;
                    rfb rfbVar2;
                    rfb rfbVar3;
                    rfb rfbVar4;
                    boolean z;
                    int i32;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    us6 us6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = us6Var.S.T1(null, null);
                            if (T1 != null) {
                                us6Var.i0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = us6Var.S.U1(null, null);
                            if (U1 != null) {
                                us6Var.i0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = us6Var.E;
                            if (z2 && !us6Var.F) {
                                gy0Var.a();
                                c8 c8Var = us6Var.x;
                                int i42 = -us6Var.G;
                                us6Var.G = i42;
                                bm.D3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = us6Var.x;
                            boolean z3 = !z2;
                            us6Var.E = z3;
                            c8Var2.setChecked(z3);
                            ts6 ts6Var2 = us6Var.S;
                            boolean z4 = us6Var.E;
                            boolean z5 = us6Var.F;
                            vqa vqaVar = ts6Var2.f0;
                            if (vqaVar != null && (rfbVar2 = vqaVar.s) != null) {
                                rfbVar2.n = z4;
                                rfbVar2.o = z5;
                                rfbVar2.d(true);
                            }
                            gpa gpaVar = ts6Var2.h0;
                            if (gpaVar != null && (rfbVar = gpaVar.s) != null) {
                                rfbVar.n = z4;
                                rfbVar.o = z5;
                                rfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = us6Var.F;
                            if (z6 && !us6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = us6Var.y;
                                int i5 = -us6Var.G;
                                us6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = us6Var.y;
                            boolean z7 = !z6;
                            us6Var.F = z7;
                            c8Var4.setChecked(z7);
                            ts6 ts6Var3 = us6Var.S;
                            boolean z8 = us6Var.E;
                            boolean z9 = us6Var.F;
                            vqa vqaVar2 = ts6Var3.f0;
                            if (vqaVar2 != null && (rfbVar4 = vqaVar2.s) != null) {
                                rfbVar4.n = z8;
                                rfbVar4.o = z9;
                                rfbVar4.d(true);
                            }
                            gpa gpaVar2 = ts6Var3.h0;
                            if (gpaVar2 != null && (rfbVar3 = gpaVar2.s) != null) {
                                rfbVar3.n = z8;
                                rfbVar3.o = z9;
                                rfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            us6 us6Var2 = this.b;
                            mg7 mg7Var = us6Var2.R;
                            if (mg7Var != null) {
                                mg7Var.run();
                                us6Var2.R = null;
                            }
                            e41.e();
                            if (us6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (us6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < us6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((xa7) us6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            us6Var2.S.F(false);
                            if (z) {
                                us6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                us6Var2.getMessagesController().O1().q0(us6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                us6Var2.R = new mg7(us6Var2, arrayList, z, (byte) 28);
                                eb5 eb5Var = new eb5(us6Var2, zArr2, arrayList, zArr, (byte) 23);
                                if (z) {
                                    j = m41.b0(us6Var2).L(2131623990, fi6.G(i32, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743445, null), eb5Var).j();
                                } else {
                                    j = m41.b0(us6Var2).J(2131623980, fi6.G(i32, "StoryArchived", new Object[0]), fi6.M0(2131743445, null), 5000, false, eb5Var).j();
                                }
                                j.w = new lo6(us6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, x2f.c(56.0f, -1));
            this.N.setVisibility(4);
            q86Var.addView(this.N, x2f.e(-1, 72, 80));
            this.P = new on0(0, new rs6(this, (byte) 0), f73.h, 320L, false);
            setBulletinDelegate(new dz(this, (byte) 13));
        } else {
            oh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(oh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(oh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        yp6 yp6Var2 = this.K;
        if (yp6Var2 != null) {
            childCount = q86Var.indexOfChild(yp6Var2);
        } else {
            childCount = q86Var.getChildCount();
        }
        q86Var.addView(view4, childCount, x2f.e(-1, 0, 80));
        oh0Var.k(q86Var, this.simpleActionBar, getResourceProvider());
        oh0Var.p = new nh0(this, q86Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        h0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(fi6.H(' ', "FoundStories", i));
        }
        c0();
        g0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            yp6 yp6Var3 = this.K;
            if (yp6Var3 != null && this.M != i2) {
                this.M = i2;
                yp6Var3.r(n55VarArr[i2], false);
            }
        }
        return q86Var;
    }

    public final void d0() {
        int i;
        int i2;
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = bm.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        yp6 yp6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        yp6Var.setVisibility(i2);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        FrameLayout frameLayout = this.N;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            ts6 ts6Var = this.S;
            if (ts6Var != null) {
                ts6Var.setUserInfo(userFull);
            }
        }
    }

    public final boolean e0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void f0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void g0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        ts6 ts6Var = this.S;
        if (ts6Var != null && this.simpleActionBar != null) {
            int closestTab = ts6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = fi6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        f0(fi6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    f0(fi6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    f0(fi6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    f0(fi6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                f0(fi6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                f0(fi6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                f0(fi6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                f0(fi6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                f0(fi6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                f0(fi6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                ii7 L0 = ij7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                f0(fi6.G(size2, "Channels", new Object[0]));
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
                }
                c8 c8Var = this.J;
                float f3 = 0.5f;
                if (c8Var != null) {
                    c8Var.setEnabled(this.S.w());
                    c8 c8Var2 = this.J;
                    if (c8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    c8Var2.setAlpha(f2);
                }
                c8 c8Var3 = this.I;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.S.t());
                    c8 c8Var4 = this.I;
                    if (c8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    c8Var4.setAlpha(f);
                }
                int Y = this.S.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        f0(fi6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = fi6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    f0(str2);
                } else {
                    if (Y > 0) {
                        str = fi6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    f0(str);
                }
                h0(true);
                fva fvaVar = this.s;
                if (fvaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fvaVar.Y(z2, true);
                }
                o61 o61Var = this.O;
                if (o61Var != null) {
                    if (!z3 && this.V == closestTab) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        if (sparseArray == null) {
                            size = 0;
                        } else {
                            size = sparseArray.size();
                        }
                        o61Var.i(fi6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        o61Var.i(fi6.M0(2131745549, null), z, true);
                    }
                    this.V = closestTab;
                }
                c8 c8Var5 = this.H;
                if (c8Var5 != null) {
                    if (Y <= 0) {
                        z4 = false;
                    }
                    c8Var5.setEnabled(z4);
                    c8 c8Var6 = this.H;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    c8Var6.setAlpha(f3);
                }
            }
        }
    }

    @Override
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().x()) {
            return getLastStoryViewer().e(navigationBarColor);
        }
        return navigationBarColor;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.S.getThemeDescriptions());
        return arrayList;
    }

    public final void h0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746276;
            if (i == 2) {
                str = fi6.M0(2131746276, null);
            } else if (i == 1) {
                ts6 ts6Var = this.S;
                if (ts6Var != null && ts6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746297;
                }
                str = fi6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = fi6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = fi6.M0(2131748014, null);
                } else if (ri3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = by2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (ri3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = fi6.M0(2131745541, null);
                        } else {
                            str = by2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    str = null;
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                    if (M0 != null) {
                        str = M0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = fi6.M0(2131745049, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        yua yuaVar = this.simpleActionBar;
        if (z) {
            yuaVar.getClass();
            f73 f73Var = f73.h;
            if (!yuaVar.N()) {
                yuaVar.setTitle(str2);
                return;
            } else {
                yuaVar.c.f(str2, z3, 320L, f73Var);
                return;
            }
        }
        yuaVar.setTitle(str2);
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        this.J.setEnabled(z);
        ViewPropertyAnimator animate = this.J.animate();
        float f2 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        this.I.setEnabled(z2);
        ViewPropertyAnimator animate2 = this.I.animate();
        if (z2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).start();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.S.y0()) {
            return false;
        }
        ts6 ts6Var = this.S;
        if (ts6Var.getSelectedTab() != ts6Var.L0.getFirstTabId()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            ts6 ts6Var = this.S;
            if (ts6Var.F1) {
                if (z) {
                    ts6Var.F(false);
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        this.a = getArguments().getInt("type", 0);
        this.e = getArguments().getLong("dialog_id");
        this.f = getArguments().getLong("topic_id", 0L);
        this.h = getArguments().getString("hashtag", "");
        this.n = getArguments().getString("username", "");
        this.r = getArguments().getInt("storiesCount", -1);
        int i2 = this.a;
        if (i2 == 2) {
            i = 9;
        } else if (i2 == 1) {
            i = 8;
        } else {
            i = 0;
        }
        this.T = getArguments().getInt("start_from", i);
        getNotificationCenter().b(this, ov7.G0);
        getNotificationCenter().b(this, ov7.k5);
        getNotificationCenter().b(this, ov7.c3);
        if (ri3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (klc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        fsa fsaVar = this.b;
        if (fsaVar == null) {
            fsaVar = new fsa(this);
            this.b = fsaVar;
        }
        fsaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.G0);
        getNotificationCenter().n(this, ov7.k5);
        getNotificationCenter().n(this, ov7.c3);
        mg7 mg7Var = this.R;
        if (mg7Var != null) {
            this.R = null;
            bm.f3(mg7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
