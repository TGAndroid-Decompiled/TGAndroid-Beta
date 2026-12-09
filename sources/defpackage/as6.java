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
public final class as6 extends e implements dra, mo4, zu7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public fp6 K;
    public final y45[] L;
    public int M;
    public FrameLayout N;
    public l61 O;
    public nn0 P;
    public View Q;
    public bg7 R;
    public zr6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public cra b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public eua s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public as6(Bundle bundle, cra craVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new y45[2];
        this.M = -1;
        this.b = craVar;
    }

    public static yv5 Z(as6 as6Var) {
        return as6Var.mSystemInsets;
    }

    public static int a0(as6 as6Var) {
        return as6Var.classGuid;
    }

    @Override
    public final List F() {
        String str;
        Activity parentActivity = getParentActivity();
        er3 er3Var = zka.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new lo4(str.concat(" shape detector learning debug"), new wr6(this, (byte) 1)));
    }

    @Override
    public final void R() {
        cra craVar;
        zr6 zr6Var = this.S;
        if (zr6Var != null && (craVar = this.b) != null) {
            zr6Var.setNewMediaCounts(craVar.c);
        }
        f0();
    }

    public final void b0() {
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
        zr6 zr6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = kra.y2;
        zr6Var.m1(nh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - bm.M(6.666f), nh0.g(this.mSystemInsets.b), nh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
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
        c0();
    }

    public final void c0() {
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
        fp6 fp6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        fp6Var.setVisibility(i2);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        FrameLayout frameLayout = this.N;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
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
        nh0 nh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 8));
        i46 i46Var = new i46((byte) 5, context, this);
        this.fragmentView = i46Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        zr6 zr6Var = new zr6(this, context, this.e, this.b, this.c, this.d, this.T, this, new yr6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = zr6Var;
        zr6Var.setOnTopPanelShiftChanged(new wr6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        i46Var.addView(this.S, k1f.c(-1.0f, -1));
        if (d0()) {
            eua a = this.simpleActionBar.E().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(kh6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232448, kh6.M0(2131748385, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final as6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    keb kebVar;
                    keb kebVar2;
                    keb kebVar3;
                    keb kebVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    as6 as6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = as6Var.S.T1(null, null);
                            if (T1 != null) {
                                as6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = as6Var.S.U1(null, null);
                            if (U1 != null) {
                                as6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = as6Var.E;
                            if (z2 && !as6Var.F) {
                                gy0Var.a();
                                c8 c8Var = as6Var.x;
                                int i4 = -as6Var.G;
                                as6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = as6Var.x;
                            boolean z3 = !z2;
                            as6Var.E = z3;
                            c8Var2.setChecked(z3);
                            zr6 zr6Var2 = as6Var.S;
                            boolean z4 = as6Var.E;
                            boolean z5 = as6Var.F;
                            tpa tpaVar = zr6Var2.f0;
                            if (tpaVar != null && (kebVar2 = tpaVar.s) != null) {
                                kebVar2.n = z4;
                                kebVar2.o = z5;
                                kebVar2.d(true);
                            }
                            eoa eoaVar = zr6Var2.h0;
                            if (eoaVar != null && (kebVar = eoaVar.s) != null) {
                                kebVar.n = z4;
                                kebVar.o = z5;
                                kebVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = as6Var.F;
                            if (z6 && !as6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = as6Var.y;
                                int i5 = -as6Var.G;
                                as6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = as6Var.y;
                            boolean z7 = !z6;
                            as6Var.F = z7;
                            c8Var4.setChecked(z7);
                            zr6 zr6Var3 = as6Var.S;
                            boolean z8 = as6Var.E;
                            boolean z9 = as6Var.F;
                            tpa tpaVar2 = zr6Var3.f0;
                            if (tpaVar2 != null && (kebVar4 = tpaVar2.s) != null) {
                                kebVar4.n = z8;
                                kebVar4.o = z9;
                                kebVar4.d(true);
                            }
                            eoa eoaVar2 = zr6Var3.h0;
                            if (eoaVar2 != null && (kebVar3 = eoaVar2.s) != null) {
                                kebVar3.n = z8;
                                kebVar3.o = z9;
                                kebVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            as6 as6Var2 = this.b;
                            bg7 bg7Var = as6Var2.R;
                            if (bg7Var != null) {
                                bg7Var.run();
                                as6Var2.R = null;
                            }
                            e41.e();
                            if (as6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (as6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < as6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((pa7) as6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            as6Var2.S.F(false);
                            if (z) {
                                as6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                as6Var2.getMessagesController().O1().q0(as6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                as6Var2.R = new bg7(as6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(as6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(as6Var2).L(2131623990, kh6.G(i3, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743475, null), tb5Var).j();
                                } else {
                                    j = m41.b0(as6Var2).J(2131623980, kh6.G(i3, "StoryArchived", new Object[0]), kh6.M0(2131743475, null), 5000, false, tb5Var).j();
                                }
                                j.w = new qn6(as6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232449, kh6.M0(2131748384, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final as6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    keb kebVar;
                    keb kebVar2;
                    keb kebVar3;
                    keb kebVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    as6 as6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = as6Var.S.T1(null, null);
                            if (T1 != null) {
                                as6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = as6Var.S.U1(null, null);
                            if (U1 != null) {
                                as6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = as6Var.E;
                            if (z2 && !as6Var.F) {
                                gy0Var.a();
                                c8 c8Var = as6Var.x;
                                int i4 = -as6Var.G;
                                as6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = as6Var.x;
                            boolean z3 = !z2;
                            as6Var.E = z3;
                            c8Var2.setChecked(z3);
                            zr6 zr6Var2 = as6Var.S;
                            boolean z4 = as6Var.E;
                            boolean z5 = as6Var.F;
                            tpa tpaVar = zr6Var2.f0;
                            if (tpaVar != null && (kebVar2 = tpaVar.s) != null) {
                                kebVar2.n = z4;
                                kebVar2.o = z5;
                                kebVar2.d(true);
                            }
                            eoa eoaVar = zr6Var2.h0;
                            if (eoaVar != null && (kebVar = eoaVar.s) != null) {
                                kebVar.n = z4;
                                kebVar.o = z5;
                                kebVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = as6Var.F;
                            if (z6 && !as6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = as6Var.y;
                                int i5 = -as6Var.G;
                                as6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = as6Var.y;
                            boolean z7 = !z6;
                            as6Var.F = z7;
                            c8Var4.setChecked(z7);
                            zr6 zr6Var3 = as6Var.S;
                            boolean z8 = as6Var.E;
                            boolean z9 = as6Var.F;
                            tpa tpaVar2 = zr6Var3.f0;
                            if (tpaVar2 != null && (kebVar4 = tpaVar2.s) != null) {
                                kebVar4.n = z8;
                                kebVar4.o = z9;
                                kebVar4.d(true);
                            }
                            eoa eoaVar2 = zr6Var3.h0;
                            if (eoaVar2 != null && (kebVar3 = eoaVar2.s) != null) {
                                kebVar3.n = z8;
                                kebVar3.o = z9;
                                kebVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            as6 as6Var2 = this.b;
                            bg7 bg7Var = as6Var2.R;
                            if (bg7Var != null) {
                                bg7Var.run();
                                as6Var2.R = null;
                            }
                            e41.e();
                            if (as6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (as6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < as6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((pa7) as6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            as6Var2.S.F(false);
                            if (z) {
                                as6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                as6Var2.getMessagesController().O1().q0(as6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                as6Var2.R = new bg7(as6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(as6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(as6Var2).L(2131623990, kh6.G(i3, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743475, null), tb5Var).j();
                                } else {
                                    j = m41.b0(as6Var2).J(2131623980, kh6.G(i3, "StoryArchived", new Object[0]), kh6.M0(2131743475, null), 5000, false, tb5Var).j();
                                }
                                j.w = new qn6(as6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232087, kh6.M0(2131752616, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            eua euaVar = this.s;
            c8 d = euaVar.d(6, 0, null, kh6.M0(2131748388, null), true, true, euaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final as6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    keb kebVar;
                    keb kebVar2;
                    keb kebVar3;
                    keb kebVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    as6 as6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = as6Var.S.T1(null, null);
                            if (T1 != null) {
                                as6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = as6Var.S.U1(null, null);
                            if (U1 != null) {
                                as6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = as6Var.E;
                            if (z2 && !as6Var.F) {
                                gy0Var.a();
                                c8 c8Var = as6Var.x;
                                int i4 = -as6Var.G;
                                as6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = as6Var.x;
                            boolean z3 = !z2;
                            as6Var.E = z3;
                            c8Var2.setChecked(z3);
                            zr6 zr6Var2 = as6Var.S;
                            boolean z4 = as6Var.E;
                            boolean z5 = as6Var.F;
                            tpa tpaVar = zr6Var2.f0;
                            if (tpaVar != null && (kebVar2 = tpaVar.s) != null) {
                                kebVar2.n = z4;
                                kebVar2.o = z5;
                                kebVar2.d(true);
                            }
                            eoa eoaVar = zr6Var2.h0;
                            if (eoaVar != null && (kebVar = eoaVar.s) != null) {
                                kebVar.n = z4;
                                kebVar.o = z5;
                                kebVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = as6Var.F;
                            if (z6 && !as6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = as6Var.y;
                                int i5 = -as6Var.G;
                                as6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = as6Var.y;
                            boolean z7 = !z6;
                            as6Var.F = z7;
                            c8Var4.setChecked(z7);
                            zr6 zr6Var3 = as6Var.S;
                            boolean z8 = as6Var.E;
                            boolean z9 = as6Var.F;
                            tpa tpaVar2 = zr6Var3.f0;
                            if (tpaVar2 != null && (kebVar4 = tpaVar2.s) != null) {
                                kebVar4.n = z8;
                                kebVar4.o = z9;
                                kebVar4.d(true);
                            }
                            eoa eoaVar2 = zr6Var3.h0;
                            if (eoaVar2 != null && (kebVar3 = eoaVar2.s) != null) {
                                kebVar3.n = z8;
                                kebVar3.o = z9;
                                kebVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            as6 as6Var2 = this.b;
                            bg7 bg7Var = as6Var2.R;
                            if (bg7Var != null) {
                                bg7Var.run();
                                as6Var2.R = null;
                            }
                            e41.e();
                            if (as6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (as6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < as6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((pa7) as6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            as6Var2.S.F(false);
                            if (z) {
                                as6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                as6Var2.getMessagesController().O1().q0(as6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                as6Var2.R = new bg7(as6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(as6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(as6Var2).L(2131623990, kh6.G(i3, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743475, null), tb5Var).j();
                                } else {
                                    j = m41.b0(as6Var2).J(2131623980, kh6.G(i3, "StoryArchived", new Object[0]), kh6.M0(2131743475, null), 5000, false, tb5Var).j();
                                }
                                j.w = new qn6(as6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            eua euaVar2 = this.s;
            c8 d2 = euaVar2.d(7, 0, null, kh6.M0(2131748387, null), true, true, euaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final as6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    keb kebVar;
                    keb kebVar2;
                    keb kebVar3;
                    keb kebVar4;
                    boolean z;
                    int i3;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    as6 as6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = as6Var.S.T1(null, null);
                            if (T1 != null) {
                                as6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = as6Var.S.U1(null, null);
                            if (U1 != null) {
                                as6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = as6Var.E;
                            if (z2 && !as6Var.F) {
                                gy0Var.a();
                                c8 c8Var = as6Var.x;
                                int i4 = -as6Var.G;
                                as6Var.G = i4;
                                bm.D3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = as6Var.x;
                            boolean z3 = !z2;
                            as6Var.E = z3;
                            c8Var2.setChecked(z3);
                            zr6 zr6Var2 = as6Var.S;
                            boolean z4 = as6Var.E;
                            boolean z5 = as6Var.F;
                            tpa tpaVar = zr6Var2.f0;
                            if (tpaVar != null && (kebVar2 = tpaVar.s) != null) {
                                kebVar2.n = z4;
                                kebVar2.o = z5;
                                kebVar2.d(true);
                            }
                            eoa eoaVar = zr6Var2.h0;
                            if (eoaVar != null && (kebVar = eoaVar.s) != null) {
                                kebVar.n = z4;
                                kebVar.o = z5;
                                kebVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = as6Var.F;
                            if (z6 && !as6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = as6Var.y;
                                int i5 = -as6Var.G;
                                as6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = as6Var.y;
                            boolean z7 = !z6;
                            as6Var.F = z7;
                            c8Var4.setChecked(z7);
                            zr6 zr6Var3 = as6Var.S;
                            boolean z8 = as6Var.E;
                            boolean z9 = as6Var.F;
                            tpa tpaVar2 = zr6Var3.f0;
                            if (tpaVar2 != null && (kebVar4 = tpaVar2.s) != null) {
                                kebVar4.n = z8;
                                kebVar4.o = z9;
                                kebVar4.d(true);
                            }
                            eoa eoaVar2 = zr6Var3.h0;
                            if (eoaVar2 != null && (kebVar3 = eoaVar2.s) != null) {
                                kebVar3.n = z8;
                                kebVar3.o = z9;
                                kebVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            as6 as6Var2 = this.b;
                            bg7 bg7Var = as6Var2.R;
                            if (bg7Var != null) {
                                bg7Var.run();
                                as6Var2.R = null;
                            }
                            e41.e();
                            if (as6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (as6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < as6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((pa7) as6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            as6Var2.S.F(false);
                            if (z) {
                                as6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                as6Var2.getMessagesController().O1().q0(as6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                as6Var2.R = new bg7(as6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(as6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(as6Var2).L(2131623990, kh6.G(i3, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743475, null), tb5Var).j();
                                } else {
                                    j = m41.b0(as6Var2).J(2131623980, kh6.G(i3, "StoryArchived", new Object[0]), kh6.M0(2131743475, null), 5000, false, tb5Var).j();
                                }
                                j.w = new qn6(as6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        y45[] y45VarArr = this.L;
        if (i3 == 1) {
            fp6 fp6Var = new fp6(context, getResourceProvider());
            this.K = fp6Var;
            fp6Var.setClipChildren(false);
            this.K.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            y45VarArr[0] = y45.c(context, getResourceProvider(), x45.S, 2131746317);
            y45VarArr[1] = y45.c(context, getResourceProvider(), x45.T, 2131746293);
            for (int i4 = 0; i4 < y45VarArr.length; i4++) {
                y45VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 12));
                this.K.addView(y45VarArr[i4]);
                this.K.j(y45VarArr[i4], true, false);
            }
            nh0Var = baseSimpleGlass;
            qm0 c = nh0Var.c.c(this.K, v2e.g(getResourceProvider()), false);
            js8.r(c, bm.M(28.0f), 7.666f);
            this.K.setBackground(c);
            i46Var.addView(this.K, k1f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
            l61 l61Var = new l61(getResourceProvider(), context, true);
            this.O = l61Var;
            l61Var.i(kh6.M0(2131745573, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final as6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    keb kebVar;
                    keb kebVar2;
                    keb kebVar3;
                    keb kebVar4;
                    boolean z;
                    int i32;
                    e41 j;
                    byte b = r2;
                    gy0 gy0Var = gy0.APP_ERROR;
                    as6 as6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = as6Var.S.T1(null, null);
                            if (T1 != null) {
                                as6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = as6Var.S.U1(null, null);
                            if (U1 != null) {
                                as6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = as6Var.E;
                            if (z2 && !as6Var.F) {
                                gy0Var.a();
                                c8 c8Var = as6Var.x;
                                int i42 = -as6Var.G;
                                as6Var.G = i42;
                                bm.D3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = as6Var.x;
                            boolean z3 = !z2;
                            as6Var.E = z3;
                            c8Var2.setChecked(z3);
                            zr6 zr6Var2 = as6Var.S;
                            boolean z4 = as6Var.E;
                            boolean z5 = as6Var.F;
                            tpa tpaVar = zr6Var2.f0;
                            if (tpaVar != null && (kebVar2 = tpaVar.s) != null) {
                                kebVar2.n = z4;
                                kebVar2.o = z5;
                                kebVar2.d(true);
                            }
                            eoa eoaVar = zr6Var2.h0;
                            if (eoaVar != null && (kebVar = eoaVar.s) != null) {
                                kebVar.n = z4;
                                kebVar.o = z5;
                                kebVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = as6Var.F;
                            if (z6 && !as6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = as6Var.y;
                                int i5 = -as6Var.G;
                                as6Var.G = i5;
                                bm.D3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = as6Var.y;
                            boolean z7 = !z6;
                            as6Var.F = z7;
                            c8Var4.setChecked(z7);
                            zr6 zr6Var3 = as6Var.S;
                            boolean z8 = as6Var.E;
                            boolean z9 = as6Var.F;
                            tpa tpaVar2 = zr6Var3.f0;
                            if (tpaVar2 != null && (kebVar4 = tpaVar2.s) != null) {
                                kebVar4.n = z8;
                                kebVar4.o = z9;
                                kebVar4.d(true);
                            }
                            eoa eoaVar2 = zr6Var3.h0;
                            if (eoaVar2 != null && (kebVar3 = eoaVar2.s) != null) {
                                kebVar3.n = z8;
                                kebVar3.o = z9;
                                kebVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            as6 as6Var2 = this.b;
                            bg7 bg7Var = as6Var2.R;
                            if (bg7Var != null) {
                                bg7Var.run();
                                as6Var2.R = null;
                            }
                            e41.e();
                            if (as6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (as6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < as6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((pa7) as6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            as6Var2.S.F(false);
                            if (z) {
                                as6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                as6Var2.getMessagesController().O1().q0(as6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                as6Var2.R = new bg7(as6Var2, arrayList, z, (byte) 28);
                                tb5 tb5Var = new tb5(as6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = m41.b0(as6Var2).L(2131623990, kh6.G(i32, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743475, null), tb5Var).j();
                                } else {
                                    j = m41.b0(as6Var2).J(2131623980, kh6.G(i32, "StoryArchived", new Object[0]), kh6.M0(2131743475, null), 5000, false, tb5Var).j();
                                }
                                j.w = new qn6(as6Var2, zArr2, (byte) 3);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, k1f.c(56.0f, -1));
            this.N.setVisibility(4);
            i46Var.addView(this.N, k1f.e(-1, 72, 80));
            this.P = new nn0(0, new dp6(this, (byte) 1), t63.h, 320L, false);
            setBulletinDelegate(new ez(this, (byte) 12));
        } else {
            nh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(nh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(nh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        fp6 fp6Var2 = this.K;
        if (fp6Var2 != null) {
            childCount = i46Var.indexOfChild(fp6Var2);
        } else {
            childCount = i46Var.getChildCount();
        }
        i46Var.addView(view4, childCount, k1f.e(-1, 0, 80));
        nh0Var.k(i46Var, this.simpleActionBar, getResourceProvider());
        nh0Var.p = new mh0(this, i46Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(kh6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            fp6 fp6Var3 = this.K;
            if (fp6Var3 != null && this.M != i2) {
                this.M = i2;
                fp6Var3.r(y45VarArr[i2], false);
            }
        }
        return i46Var;
    }

    public final boolean d0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            zr6 zr6Var = this.S;
            if (zr6Var != null) {
                zr6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        zr6 zr6Var = this.S;
        if (zr6Var != null && this.simpleActionBar != null) {
            int closestTab = zr6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = kh6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        e0(kh6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    e0(kh6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    e0(kh6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    e0(kh6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                e0(kh6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                e0(kh6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                e0(kh6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                e0(kh6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                e0(kh6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                e0(kh6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                zh7 L0 = xi7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                e0(kh6.G(size2, "Channels", new Object[0]));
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
                    c8Var.setEnabled(this.S.u());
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
                        e0(kh6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = kh6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    e0(str2);
                } else {
                    if (Y > 0) {
                        str = kh6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    e0(str);
                }
                g0(true);
                eua euaVar = this.s;
                if (euaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    euaVar.Y(z2, true);
                }
                l61 l61Var = this.O;
                if (l61Var != null) {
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
                        l61Var.i(kh6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        l61Var.i(kh6.M0(2131745573, null), z, true);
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

    public final void g0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746300;
            if (i == 2) {
                str = kh6.M0(2131746300, null);
            } else if (i == 1) {
                zr6 zr6Var = this.S;
                if (zr6Var != null && zr6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746321;
                }
                str = kh6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = kh6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = kh6.M0(2131748038, null);
                } else if (gi3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = sx2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (gi3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = kh6.M0(2131745565, null);
                        } else {
                            str = sx2.m(0, X1.first_name, X1.last_name);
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
                    str = kh6.M0(2131745079, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        xta xtaVar = this.simpleActionBar;
        if (z) {
            xtaVar.getClass();
            t63 t63Var = t63.h;
            if (!xtaVar.N()) {
                xtaVar.setTitle(str2);
                return;
            } else {
                xtaVar.c.e(str2, z3, 320L, t63Var);
                return;
            }
        }
        xtaVar.setTitle(str2);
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

    public final void h0(boolean z, boolean z2) {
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
        zr6 zr6Var = this.S;
        if (zr6Var.getSelectedTab() != zr6Var.L0.getFirstTabId()) {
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
            zr6 zr6Var = this.S;
            if (zr6Var.F1) {
                if (z) {
                    zr6Var.F(false);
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
        getNotificationCenter().b(this, dv7.G0);
        getNotificationCenter().b(this, dv7.k5);
        getNotificationCenter().b(this, dv7.c3);
        if (gi3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (bkc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        cra craVar = this.b;
        if (craVar == null) {
            craVar = new cra(this);
            this.b = craVar;
        }
        craVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.G0);
        getNotificationCenter().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.c3);
        bg7 bg7Var = this.R;
        if (bg7Var != null) {
            this.R = null;
            bm.f3(bg7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        b0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
