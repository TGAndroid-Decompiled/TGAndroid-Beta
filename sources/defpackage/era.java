package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public abstract class era extends FrameLayout implements bwb, nu7, th3, se9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ao4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final oe0 G0;
    public final spa G1;
    public final a H;
    public final ArrayList H0;
    public xl5 H1;
    public final qta I;
    public final ArrayList I0;
    public final ewb I1;
    public final xta J;
    public final ArrayList J0;
    public final s45 J1;
    public final jpa K;
    public final ArrayList K0;
    public final k7d K1;
    public final yqa L;
    public final zoa L0;
    public boolean L1;
    public final sqa M;
    public final woa M0;
    public final po M1;
    public final rqa N;
    public final mm1 N0;
    public ArrayList N1;
    public final rqa O;
    public AnimatorSet O0;
    public hz8 O1;
    public final rqa P;
    public final cna P0;
    public final tta P1;
    public final nqa Q;
    public final ArrayList Q0;
    public int Q1;
    public final tpa R;
    public float R0;
    public boolean R1;
    public final rpa S;
    public final dm3 S0;
    public int S1;
    public final ppa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final pqa U;
    public final voa U0;
    public final SparseArray U1;
    public final qqa V;
    public final int V0;
    public long V1;
    public final kpa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final gpa Y1;
    public sc9 Z0;
    public feb Z1;
    public boolean a;
    public final zna a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final aoa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final doa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final qpa d0;
    public int d1;
    public int d2;
    public int e;
    public final a06 e0;
    public boolean e1;
    public dqa e2;
    public int f;
    public final mpa f0;
    public long f1;
    public tm0 f2;
    public final bra g0;
    public TLRPC.ChatFull g1;
    public my8 g2;
    public float h;
    public final yna h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final bra i0;
    public AnimatorSet i1;
    public int i2;
    public final aqa j0;
    public boolean j1;
    public int j2;
    public final aqa k0;
    public boolean k1;
    public int k2;
    public final aqa l0;
    public boolean l1;
    public int l2;
    public final wpa m0;
    public final long m1;
    public y35 m2;
    public float n;
    public final ypa[] n0;
    public boolean n1;
    public float n2;
    public final t7 o0;
    public boolean o1;
    public final RectF o2;
    public final t7 p0;
    public final int[] p1;
    public Runnable p2;
    public final t7 q0;
    public float q1;
    public int q2;
    public boolean r;
    public float r0;
    public boolean r1;
    public final HashMap r2;
    public int s;
    public float s0;
    public int s1;
    public final HashMap s2;
    public final TextView t0;
    public int t1;
    public int t2;
    public final ImageView u0;
    public final joa u1;
    public int u2;
    public final ca9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final tqa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final wqa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final hi3 z2 = new hi3((byte) 3);
    public static final int A2 = am.M(7.0f);
    public static final int B2 = am.M(7.0f) + am.M(14.0f);

    public era(android.content.Context r34, long r35, defpackage.wqa r37, int r38, java.util.ArrayList r39, org.telegram.tgnet.TLRPC.ChatFull r40, org.telegram.tgnet.TLRPC.UserFull r41, int r42, int r43, org.telegram.ui.ActionBar.e r44, defpackage.spa r45, int r46, defpackage.ewb r47, defpackage.tm0 r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.<init>(android.content.Context, long, wqa, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, spa, int, ewb, tm0):void");
    }

    public static vi H(int i, long j, ewb ewbVar, Context context) {
        vi viVar = new vi(context, ewbVar);
        ImageView imageView = (ImageView) viVar.d;
        TextView textView = (TextView) viVar.c;
        if (i == 0) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747858, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747860, null));
            return viVar;
        } else if (i == 1) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747819, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747820, null));
            return viVar;
        } else if (i == 2) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747814, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747815, null));
            return viVar;
        } else if (i == 3) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747816, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747817, null));
            return viVar;
        } else if (i == 4) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747821, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747822, null));
            return viVar;
        } else if (i == 5) {
            if (fi3.B(j)) {
                textView.setText(jh6.M0(2131747818, null));
                return viVar;
            }
            textView.setText(jh6.M0(2131747870, null));
            return viVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(jh6.M0(2131747868, null));
            return viVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return viVar;
        }
    }

    public static int S(View view) {
        if (view instanceof hra) {
            return ((hra) view).getMessageId();
        }
        if (view instanceof wma) {
            return ((wma) view).getMessage().f1();
        }
        if (view instanceof rma) {
            return ((rma) view).getMessage().f1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab a0(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 8) {
                                    if (i != 14) {
                                        return null;
                                    }
                                    return new TLRPC.TL_profileTabGifts();
                                }
                                return new TLRPC.TL_profileTabPosts();
                            }
                            return new TLRPC.TL_profileTabGifs();
                        }
                        return new TLRPC.TL_profileTabMusic();
                    }
                    return new TLRPC.TL_profileTabLinks();
                }
                return new TLRPC.TL_profileTabVoice();
            }
            return new TLRPC.TL_profileTabFiles();
        }
        return new TLRPC.TL_profileTabMedia();
    }

    public static meb b(era eraVar) {
        return eraVar.getStoriesController();
    }

    public static int b0(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifs) {
            return 5;
        }
        return -1;
    }

    public long getPlaylistTopicId() {
        if (ve2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private bra getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public meb getStoriesController() {
        return li7.s1(this.y1.getCurrentAccount()).O1();
    }

    public static boolean m0(int i) {
        if (i != 8 && i != 9 && !x0(i)) {
            return false;
        }
        return true;
    }

    public static void o1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static void q1(ypa ypaVar, tqa[] tqaVarArr, boolean z) {
        nx9 nx9Var;
        if (z) {
            if (uma.q1 > 0 && ypaVar.G == null && !ypaVar.I && ypaVar.h.getFastScroll() != null && ypaVar.h.getFastScroll().b0 && ypaVar.h.getFastScroll().getVisibility() == 0 && tqaVarArr[0].e() >= 50) {
                int i = uma.q1;
                int i2 = i - 1;
                if (i != i2) {
                    uma.q1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", uma.q1).apply();
                }
                ypaVar.I = true;
                Context context = ypaVar.getContext();
                dz8 dz8Var = new dz8(context, (byte) 7);
                TextView textView = new TextView(context);
                ah4.u(14.0f, 2131745058, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = jwb.gg;
                hxb.X(textView, i3, null);
                int M = am.M(6.0f);
                int i4 = jwb.hg;
                ShapeDrawable b0 = jwb.b0(M, jwb.x0(null, i4, false));
                dxb M2 = hxb.M(i4);
                dz8Var.setBackground(b0);
                hxb.j(dz8Var, b0, M2, null, null);
                dz8Var.addView(textView, b1f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(vo2.o(jwb.x0(null, i3, false), 76));
                paint2.setColor(jwb.x0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, am.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, am.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                dz8Var.addView((View) view, b1f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                ypaVar.G = dz8Var;
                ypaVar.addView(dz8Var, b1f.c(-2.0f, -2));
                ypaVar.G.setAlpha(0.0f);
                ypaVar.G.setScaleX(0.8f);
                ypaVar.G.setScaleY(0.8f);
                ypaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                ypaVar.invalidate();
                nx9 nx9Var2 = new nx9(ypaVar, dz8Var, (byte) 26);
                ypaVar.H = nx9Var2;
                am.g3(nx9Var2, 4000L);
            }
        } else if (ypaVar.G != null && (nx9Var = ypaVar.H) != null) {
            am.r(nx9Var);
            ypaVar.H.run();
            ypaVar.H = null;
            ypaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        qta qtaVar = this.I;
        if (qtaVar != null) {
            qtaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(xpa xpaVar) {
        if (this.h2 && xpaVar != null) {
            xpaVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xpaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    xpaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        tta ttaVar = this.P1;
        if (ttaVar != null) {
            ttaVar.c(z, true);
            return;
        }
        TextView textView = this.t0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        ViewPropertyAnimator animate = textView.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.4f;
        }
        scaleX.scaleY(f3).withEndAction(new nna(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.q0;
        if (t7Var == null) {
            return;
        }
        if (this.I != null) {
            C(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static boolean x0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final void A(defpackage.ypa r34, defpackage.ye9 r35, defpackage.pa6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.A(ypa, ye9, pa6):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new wna(this, (byte) 0));
    }

    public final bra A1(int i) {
        dra z1;
        if (i == 8) {
            return this.f0;
        }
        if (i == 9) {
            return this.h0;
        }
        if (x0(i) && (z1 = z1(i)) != null) {
            return z1.c;
        }
        return null;
    }

    public final boolean B(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, geb gebVar) {
        getStoriesController().b(gebVar.a, this.m1, storyItem);
        am.g3(new nx9(this, gebVar, (byte) 28), 100L);
    }

    public final bra B1(int i) {
        dra z1;
        if (i == 8) {
            return this.g0;
        }
        if (i == 9) {
            return this.i0;
        }
        if (!x0(i) || (z1 = z1(i)) == null) {
            return null;
        }
        return z1.d;
    }

    public final void C(boolean z, boolean z3) {
        boolean z4;
        boolean z5;
        if (this.I != null) {
            int closestTab = getClosestTab();
            boolean z6 = false;
            if (this.v2 && !s0()) {
                z4 = true;
            } else {
                z4 = false;
            }
            t7 t7Var = this.q0;
            if (t7Var != null) {
                if (z4 && r() && (t0(closestTab) || (closestTab == 11 && k0()))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ((xta) t7Var).Y(z5, z);
            }
            xta xtaVar = this.J;
            if (xtaVar != null) {
                if (z4 && r() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                xtaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new yn9(this, storyItem, (byte) 8));
    }

    public final int C1(df9 df9Var) {
        if (df9Var == this.f0) {
            return 8;
        }
        if (df9Var == this.h0) {
            return 9;
        }
        for (dra draVar : this.r2.values()) {
            if (draVar.c == df9Var) {
                return draVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        char c;
        char c2;
        float abs;
        View childAt;
        int S;
        float f;
        float measuredWidth;
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[0];
        if (ypaVar != null && ypaVarArr[1] != null) {
            float f2 = 0.0f;
            doa doaVar = this.c0;
            if (doaVar != null) {
                if (m0(ypaVar.F) && ypaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (ypaVarArr[1].getVisibility() == 0) {
                    if (m0(ypaVarArr[1].F) && ypaVarArr[1].F != 9) {
                        c2 = 1;
                    } else {
                        c2 = 0;
                    }
                } else {
                    c2 = c;
                }
                if (c == c2) {
                    if (c != 0) {
                        measuredWidth = 0.0f;
                        abs = 1.0f;
                    } else {
                        measuredWidth = ypaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    doaVar.setTranslationX(measuredWidth);
                } else {
                    doaVar.setTranslationX(ypaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(doaVar.getTranslationX()) / doaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < ypaVarArr.length; i++) {
                    if (ypaVarArr[i].getVisibility() == 0) {
                        hoa hoaVar = ypaVarArr[i].h;
                        if (hoaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = hoaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - hoaVar.getPaddingTop();
                        } else if (hoaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -am.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (ypaVarArr[i].getTranslationX() / ypaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / am.O(48.0f)));
                float U1 = am.U1(0.9f, 1.0f, l);
                doaVar.setAlpha(l);
                doaVar.setScaleX(U1);
                doaVar.setScaleY(U1);
                doaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            dm3 dm3Var = this.S0;
            if (dm3Var != null) {
                dm3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, uz5 uz5Var, geb gebVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(gebVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(gebVar.a, j, storyItem);
            a0 = jh6.a0(null, null, 2131744307, gebVar.b);
        } else {
            meb storiesController = getStoriesController();
            int i = gebVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = jh6.a0(null, null, 2131744067, gebVar.b);
        }
        m41.b0(this.y1).Q(2131623990, 36, am.V2(a0)).j();
        uz5Var.v();
    }

    public final int D1(df9 df9Var) {
        if (df9Var == this.g0) {
            return 8;
        }
        if (df9Var == this.i0) {
            return 9;
        }
        for (dra draVar : this.r2.values()) {
            if (draVar.d == df9Var) {
                return draVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        ypa[] ypaVarArr;
        ypa[] ypaVarArr2;
        t7 t7Var;
        rf9 rf9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        rf9 rf9Var2;
        int i;
        int i2;
        boolean z6;
        boolean z7;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z8;
        rf9 rf9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        rf9 rf9Var4;
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            aoaVar.j();
        }
        int i13 = 0;
        while (true) {
            ypaVarArr = this.n0;
            if (i13 >= ypaVarArr.length) {
                break;
            }
            ypaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ypaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = am.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        df9 adapter = ypaVarArr[z ? 1 : 0].h.getAdapter();
        df9 df9Var = this.f0;
        a06 a06Var = this.e0;
        if (adapter == df9Var) {
            a06Var.h(null);
        }
        boolean z13 = this.Y0;
        qta qtaVar = this.I;
        spa spaVar = this.G1;
        a aVar = this.H;
        String str = "";
        nqa nqaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            ypa ypaVar = ypaVarArr[z ? 1 : 0];
            if (ypaVar.f == null) {
                ypaVar.f = new rf9();
            }
            ypa ypaVar2 = ypaVarArr[z ? 1 : 0];
            rf9 rf9Var5 = ypaVar2.f;
            qqa qqaVar = this.V;
            wpa wpaVar = this.m0;
            aqa aqaVar = this.k0;
            aqa aqaVar2 = this.l0;
            aqa aqaVar3 = this.j0;
            if (z) {
                int i15 = ypaVar2.F;
                if (i15 != 0) {
                    rf9Var4 = rf9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || spaVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = ypaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (aqaVar3 != null) {
                                aqaVar3.G(str2, false);
                                if (adapter != aqaVar3) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (aqaVar2 != null) {
                                aqaVar2.G(str2, false);
                                if (adapter != aqaVar2) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (aqaVar != null) {
                                aqaVar.G(str2, false);
                                if (adapter != aqaVar) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (wpaVar != null) {
                                wpaVar.F(str2, false);
                                if (adapter != wpaVar) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(wpaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (qqaVar != null) {
                                qqaVar.E(this.Z0, str2);
                                if (adapter != qqaVar) {
                                    h1(adapter);
                                    ypaVarArr[z ? 1 : 0].h.setAdapter(qqaVar);
                                }
                            }
                        } else if (i16 == 15 && nqaVar != null && adapter != nqaVar) {
                            h1(adapter);
                            hoa hoaVar = ypaVarArr[z ? 1 : 0].h;
                            nqaVar.r = hoaVar;
                            hoaVar.setAdapter(nqaVar);
                        }
                    }
                }
                this.Y0 = false;
                woa woaVar = this.M0;
                if (woaVar != null) {
                    woaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            rf9Var4 = rf9Var5;
            if (ypaVar2.h != null) {
                int i17 = ypaVar2.F;
                if (i17 == 1) {
                    if (adapter != aqaVar3) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar3);
                    }
                    aqaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != aqaVar2) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar2);
                    }
                    aqaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != aqaVar) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(aqaVar);
                    }
                    aqaVar.f();
                } else if (i17 == 7) {
                    if (adapter != wpaVar) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(wpaVar);
                    }
                    wpaVar.f();
                } else if (i17 == 11) {
                    if (adapter != qqaVar) {
                        h1(adapter);
                        ypaVarArr[z ? 1 : 0].h.setAdapter(qqaVar);
                    }
                    qqaVar.f();
                }
            }
            ypaVarArr2 = ypaVarArr;
            t7Var = t7Var2;
            rf9Var3 = rf9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            ypa ypaVar3 = ypaVarArr[z ? 1 : 0];
            if (ypaVar3.e == null) {
                ypaVar3.e = new rf9();
            }
            ypa ypaVar4 = ypaVarArr[z ? 1 : 0];
            rf9 rf9Var6 = ypaVar4.e;
            ypaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = ypaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = am.M(M0());
            }
            hoa hoaVar2 = ypaVarArr[z ? 1 : 0].h;
            int paddingLeft = hoaVar2.getPaddingLeft();
            ypa ypaVar5 = ypaVarArr[z ? 1 : 0];
            ypaVarArr2 = ypaVarArr;
            hoa hoaVar3 = ypaVar5.h;
            int V = V(ypaVar5.F);
            hoaVar3.i3 = V;
            int paddingRight = ypaVarArr2[z ? 1 : 0].h.getPaddingRight();
            hoa hoaVar4 = ypaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            hoaVar4.j3 = U;
            hoaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = ypaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            df9 df9Var2 = this.N;
            rpa rpaVar = this.S;
            pqa pqaVar = this.U;
            View view = this.a0;
            kpa kpaVar = this.W;
            t7Var = t7Var2;
            tqa[] tqaVarArr = this.w1;
            if (i19 == 0) {
                df9 df9Var3 = this.K;
                if (adapter != df9Var3) {
                    h1(adapter);
                    ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var3);
                }
                int i20 = -am.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                tqa tqaVar = tqaVarArr[0];
                if (tqaVar.h && !tqaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                ypaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                rf9Var = tqaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    tqa tqaVar2 = tqaVarArr[1];
                    if (tqaVar2.h && !tqaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != df9Var2) {
                        h1(adapter);
                        ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var2);
                    }
                } else if (i19 == 2) {
                    tqa tqaVar3 = tqaVarArr[2];
                    if (tqaVar3.h && !tqaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    df9 df9Var4 = this.O;
                    if (adapter != df9Var4) {
                        h1(adapter);
                        ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        df9 df9Var5 = this.M;
                        if (adapter != df9Var5) {
                            h1(adapter);
                            ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var5);
                        }
                    } else if (i19 == 4) {
                        tqa tqaVar4 = tqaVarArr[4];
                        if (tqaVar4.h && !tqaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        df9 df9Var6 = this.P;
                        if (adapter != df9Var6) {
                            h1(adapter);
                            ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            df9 df9Var7 = this.R;
                            if (adapter != df9Var7) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != nqaVar) {
                                h1(adapter);
                                hoa hoaVar5 = ypaVarArr2[z ? 1 : 0].h;
                                nqaVar.r = hoaVar5;
                                hoaVar5.setAdapter(nqaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != rpaVar) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(rpaVar);
                            }
                        } else if (i19 == 7) {
                            df9 df9Var8 = this.d0;
                            if (adapter != df9Var8) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var8);
                            }
                        } else if (m0(i19)) {
                            df9 A1 = A1(ypaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                ypaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                ypaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            ypa ypaVar6 = ypaVarArr2[z ? 1 : 0];
                            if (ypaVar6.F != 9) {
                                a06Var.h(ypaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = ypaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                df9 df9Var9 = this.T;
                                if (adapter != df9Var9) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(df9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != pqaVar) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(pqaVar);
                                    a06 a06Var2 = pqaVar.w;
                                    hoa hoaVar6 = ypaVarArr2[z ? 1 : 0].h;
                                    pqaVar.s = hoaVar6;
                                    a06Var2.h(hoaVar6);
                                }
                                rf9Var = pqaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (kpaVar.getParent() != ypaVarArr2[z ? 1 : 0]) {
                                    am.E2(kpaVar);
                                    ypaVarArr2[z ? 1 : 0].addView(kpaVar, b1f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(am.M(56.0f) + this.i2, kpaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != ypaVarArr2[z ? 1 : 0]) {
                                    am.E2(view);
                                    ypaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    ypaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (aoaVar != null && aoaVar.getParent() != ypaVarArr2[z ? 1 : 0]) {
                                    am.E2(aoaVar);
                                    ypaVarArr2[z ? 1 : 0].addView(aoaVar);
                                    ypaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        rf9Var = rf9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    rf9Var = rf9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                rf9Var = rf9Var6;
                z3 = true;
            }
            N1(ypaVarArr2[z ? 1 : 0]);
            if (z3) {
                ypaVarArr2[z ? 1 : 0].h.setSections(false);
                rf9Var2 = rf9Var;
            } else {
                hoa hoaVar7 = ypaVarArr2[z ? 1 : 0].h;
                hoaVar7.getClass();
                rf9Var2 = rf9Var;
                hxb.l(hoaVar7, 20, jwb.i6, hoaVar7.o2);
                hoaVar7.U2 = false;
                hoaVar7.I2 = null;
                hoaVar7.J2 = null;
                hoaVar7.M2 = 0.0f;
                hoaVar7.N2 = null;
                hoaVar7.O2 = null;
                hoaVar7.K2 = null;
                ke9 ke9Var = hoaVar7.H2;
                if (ke9Var != null) {
                    hoaVar7.t0(ke9Var);
                    hoaVar7.H2 = null;
                }
                jl0 jl0Var = hoaVar7.S2;
                if (jl0Var != null) {
                    hoaVar7.t0(jl0Var);
                    hoaVar7.S2 = null;
                }
            }
            M1(ypaVarArr2[z ? 1 : 0]);
            ypa ypaVar7 = ypaVarArr2[z ? 1 : 0];
            int i22 = ypaVar7.F;
            hoa hoaVar8 = ypaVar7.h;
            if (i22 == 11) {
                hoaVar8.setItemAnimator(ypaVar7.d);
            } else {
                hoaVar8.setItemAnimator(null);
                if (pqaVar != null && ypaVarArr2[z ? 1 : 0].h == pqaVar.s) {
                    a06 a06Var3 = pqaVar.w;
                    pqaVar.s = null;
                    a06Var3.h(null);
                }
            }
            if (kpaVar != null && ypaVarArr2[z ? 1 : 0].F != 12 && kpaVar.getParent() == ypaVarArr2[z ? 1 : 0]) {
                kpaVar.a.onRemoveFromParent();
                ypaVarArr2[z ? 1 : 0].removeView(kpaVar);
            }
            if (view != null && ypaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                ypa ypaVar8 = ypaVarArr2[z ? 1 : 0];
                if (parent == ypaVar8) {
                    ypaVar8.removeView(view);
                }
            }
            if (aoaVar != null && ypaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = aoaVar.getParent();
                ypa ypaVar9 = ypaVarArr2[z ? 1 : 0];
                if (parent2 == ypaVar9) {
                    ypaVar9.removeView(aoaVar);
                }
            }
            int i23 = ypaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = ypaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || spaVar.Y()) && (i9 = ypaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (qtaVar != null) {
                            z10 = qtaVar.N;
                        } else {
                            z10 = aVar.o0;
                        }
                        if (!z10) {
                            if (r()) {
                                this.A0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (w0()) {
                                    i11 = 8;
                                } else {
                                    i11 = 4;
                                }
                                setSearchItemVisibility(i11);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.r0 = X(f);
                            P1(1.0f - f);
                            z9 = false;
                        }
                    }
                    z9 = false;
                    this.A0 = (byte) 0;
                    this.r0 = 1.0f;
                } else {
                    z9 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (r()) {
                            this.A0 = (byte) 0;
                            this.r0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            if (w0()) {
                                i10 = 8;
                            } else {
                                i10 = 4;
                            }
                            setSearchItemVisibility(i10);
                            this.r0 = 0.0f;
                        }
                    }
                }
                L1(z9);
            } else if (z) {
                this.A0 = (byte) 2;
            } else {
                this.A0 = (byte) 0;
                if (t7Var != null) {
                    if (!w0() && !this.Y0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i24 = ypaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!rpaVar.e && !rpaVar.h && rpaVar.d.isEmpty()) {
                    rpaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    bra A12 = A1(ypaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        feb febVar = A12.s;
                        A12.Q();
                        toa toaVar = ypaVarArr2[z ? 1 : 0].w;
                        if (febVar != null && (febVar.k() || (f0() && febVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        toaVar.e(z6, z);
                        if (febVar != null && febVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = ypaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        tqa tqaVar5 = tqaVarArr[i25];
                        if (!tqaVar5.g && !tqaVar5.i[0] && tqaVar5.a.isEmpty()) {
                            tqaVarArr[i25].g = true;
                            df9Var2.f();
                            if (i25 == 0) {
                                byte b = tqaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), tqaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), tqaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = ypaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                ypa ypaVar10 = ypaVarArr2[z ? 1 : 0];
                if (ypaVar10.F == 9) {
                    if (v0()) {
                        ypaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        ypaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        ypaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        ypaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        ypaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        ypaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    ypaVarArr2[z ? 1 : 0].w.d.setText(jh6.M0(2131747908, null));
                    hc6 hc6Var = ypaVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = jh6.M0(2131747909, null);
                    }
                    hc6Var.setText(str);
                    i3 = 4;
                    ypaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new dna(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    ypaVar10.w.b.setVisibility(0);
                    ypaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    ypaVarArr2[z ? 1 : 0].w.d.setText(jh6.M0(2131747829, null));
                    ypaVarArr2[z ? 1 : 0].w.e.setText(jh6.M0(2131745463, null));
                    i5 = 8;
                    ypaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                ypa ypaVar11 = ypaVarArr2[z ? 1 : 0];
                toa toaVar2 = ypaVar11.w;
                boolean x0 = x0(ypaVar11.F);
                int x1 = x1(ypaVarArr2[z ? 1 : 0].F);
                lf0 lf0Var = toaVar2.b;
                l61 l61Var = toaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                lf0Var.setVisibility(i4);
                if (x0) {
                    l61Var.setVisibility(0);
                    l61Var.h(jh6.M0(2131744381, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    l61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    toaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    l61Var.setVisibility(i6);
                    l61Var.h(g(), false);
                }
                xxa xxaVar = toaVar2.d;
                if (x0) {
                    xxaVar.setText(jh6.M0(2131744359, null));
                    toaVar2.e.setText(jh6.M0(2131744360, null));
                } else {
                    if (!u0()) {
                        if (w0()) {
                            i7 = 2131747838;
                        } else {
                            i7 = 2131747809;
                        }
                    } else {
                        i7 = 2131747866;
                    }
                    xxaVar.setText(jh6.M0(i7, null));
                    hc6 hc6Var2 = toaVar2.e;
                    if (w0()) {
                        str = jh6.M0(2131747810, null);
                    }
                    hc6Var2.setText(str);
                }
                l61Var.setOnClickListener(new k19(this, x0, x1, (byte) 1));
            }
            z8 = false;
            ypaVarArr2[z ? 1 : 0].h.setVisibility(0);
            rf9Var3 = rf9Var2;
        }
        int i27 = i14;
        ypa ypaVar12 = ypaVarArr2[z ? 1 : 0];
        ypaVar12.b = z5;
        I1(ypaVar12, z8);
        ypaVarArr2[z ? 1 : 0].x.x1(i27);
        ypaVarArr2[z ? 1 : 0].h.c0();
        if (rf9Var3 != null) {
            ypaVarArr2[z ? 1 : 0].h.setRecycledViewPool(rf9Var3);
            ypaVarArr2[z ? 1 : 0].n.setRecycledViewPool(rf9Var3);
        }
        if (this.A0 == 2) {
            if (qtaVar != null) {
                z12 = qtaVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (qtaVar != null) {
                    qtaVar.x(true);
                } else {
                    aVar.s(true);
                }
                this.A0 = (byte) 0;
                this.r0 = 0.0f;
                if (t7Var != null) {
                    if (w0()) {
                        i12 = i5;
                    } else {
                        i12 = i3;
                    }
                    setSearchItemVisibility(i12);
                }
                L1(false);
            }
        }
    }

    public final boolean F(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.F1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.c1;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.d1 = 0;
        N0(sparseArrayArr[0]);
        zna znaVar = this.a0;
        if (znaVar != null) {
            znaVar.h();
            znaVar.j();
        }
        p1(false);
        O1(z);
        pqa pqaVar = this.U;
        if (pqaVar != null) {
            pqaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        hz8 hz8Var = new hz8(this, i, storyItem, (byte) 10);
        meb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(2131623980, am.V2(jh6.G(1, "StoryRemovedFromAlbumTitle", str)), jh6.M0(2131743459, null), hz8Var).j();
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            am.D3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 G(Context context, int i, int i2, String str) {
        t7 t7Var;
        qta qtaVar = this.I;
        if (qtaVar != null) {
            t7Var = qtaVar.A().a(i, i2);
        } else {
            int i3 = jwb.z8;
            int e0 = e0(i3);
            int i4 = jwb.y8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(am.M(54.0f), -1));
            this.Q0.add(t7Var2);
            ca9 iconView = t7Var2.getIconView();
            ewb ewbVar = this.I1;
            if (iconView != null) {
                hxb.s(t7Var2.getIconView(), i4, ewbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                dxb M = hxb.M(i3);
                t7Var2.setBackground(background);
                hxb.j(t7Var2, background, null, M, ewbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new kb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(2131623980, 5000, jh6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(jwb.y8);
                int e02 = e0(jwb.z8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                jwb.H1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new cna(this, (byte) 14));
            return;
        }
        jpa jpaVar = this.K;
        if (jpaVar != null) {
            jpaVar.f();
        }
        rqa rqaVar = this.N;
        if (rqaVar != null) {
            rqaVar.f();
        }
        rqa rqaVar2 = this.O;
        if (rqaVar2 != null) {
            rqaVar2.f();
        }
        sqa sqaVar = this.M;
        if (sqaVar != null) {
            sqaVar.X(false);
        }
        rqa rqaVar3 = this.P;
        if (rqaVar3 != null) {
            rqaVar3.f();
        }
        nqa nqaVar = this.Q;
        if (nqaVar != null) {
            nqaVar.f();
        }
        tpa tpaVar = this.R;
        if (tpaVar != null) {
            tpaVar.f();
        }
        mpa mpaVar = this.f0;
        if (mpaVar != null) {
            mpaVar.f();
        }
        for (dra draVar : this.r2.values()) {
            draVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof dk5;
    }

    public final void I0(int i, long j) {
        beb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = li7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((geb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(ypa ypaVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (ypaVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        fe9 fastScroll = ypaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = ypaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            ypaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            if (!z3) {
                i = 8;
            }
            fastScroll.setVisibility(i);
            if (!z3) {
                num = null;
            }
            fastScroll.setTag(num);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (z3) {
            if (fastScroll.getTag() == null) {
                fastScroll.animate().setListener(null).cancel();
                if (fastScroll.getVisibility() != 0) {
                    fastScroll.setVisibility(0);
                    fastScroll.setAlpha(0.0f);
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 1.0f);
                ypaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new ri4(fastScroll));
            ypaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        aoa aoaVar = this.b0;
        if (aoaVar != null && aoaVar.h()) {
            z19 currentPage = aoaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            aoaVar.m(false, false);
        }
        doa doaVar = this.c0;
        if (doaVar != null && doaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        beb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((geb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = li7.s1(i2).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i2).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void J1() {
        boolean z;
        float f;
        t7 t7Var = this.w0;
        if (t7Var != null) {
            if (!this.y1.getMessagesController().E2(this.m1) && !g0()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            t7Var.setAlpha(f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = jwb.z8;
                pg0 f0 = jwb.f0(e0(i), 5, -1);
                dxb M = hxb.M(i);
                t7Var.setBackground(f0);
                hxb.j(t7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        ypa[] ypaVarArr = this.n0;
        motionEvent.offsetLocation(x - ypaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - ypaVarArr[0].getY()) - ypaVarArr[0].h.getFastScroll().getY());
        return ypaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                tqa[] tqaVarArr = this.w1;
                if (!tqaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!fi3.B(j2)) {
                        tqaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = tqaVarArr[i3].q;
                            if (b == 1) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i3 == 1) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i3 == 2) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tL_messages_getSearchResultsPositions.limit = 100;
                        e eVar = this.y1;
                        tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j2);
                        if (i != 0 && eVar.getUserConfig().e() == j2) {
                            tL_messages_getSearchResultsPositions.flags |= 4;
                            tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new at6(this, tqaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void K1() {
        int i;
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            int M = am.M(48.0f) + this.i2;
            dm3 dm3Var = this.S0;
            if (dm3Var != null) {
                i = (int) dm3Var.c(am.M(7.0f));
            } else {
                i = 0;
            }
            aoaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        tqa[] tqaVarArr = this.x1.n;
        if (tqaVarArr == null) {
            return false;
        }
        tqa[] tqaVarArr2 = this.w1;
        if (i == 0) {
            tqa tqaVar = tqaVarArr2[i];
            if (!tqaVar.h) {
                int[] iArr = tqaVar.f;
                int[] iArr2 = tqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = tqaVarArr2[i].f;
            int[] iArr4 = tqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        tqaVarArr2[i].a.addAll(tqaVarArr[i].a);
        tqaVarArr2[i].c.addAll(tqaVarArr[i].c);
        for (Map.Entry entry : tqaVarArr[i].d.entrySet()) {
            tqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            tqaVarArr2[i].b[i2] = tqaVarArr[i].b[i2].clone();
            tqa tqaVar2 = tqaVarArr2[i];
            int[] iArr5 = tqaVar2.j;
            tqa tqaVar3 = tqaVarArr[i];
            iArr5[i2] = tqaVar3.j[i2];
            tqaVar2.i[i2] = tqaVar3.i[i2];
        }
        tqaVarArr2[i].e.addAll(tqaVarArr[i].e);
        return !tqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        tqa[] tqaVarArr = this.w1;
        if (i == 0) {
            byte b = tqaVarArr[0].q;
            if (b == 1) {
                i3 = 6;
            } else if (b == 2) {
                i3 = 7;
            } else {
                i2 = 0;
            }
            i2 = i3;
        } else if (i == 1) {
            i2 = 1;
        } else {
            if (i != 2) {
                i3 = 4;
                if (i != 4) {
                    i3 = 5;
                    if (i != 5) {
                        i3 = 3;
                    }
                }
            }
            i2 = i3;
        }
        tqaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, tqaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), tqaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        aoa aoaVar;
        doa doaVar;
        boolean z3 = true;
        C(true, true);
        ca9 ca9Var = this.v0;
        if (ca9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((aoaVar = this.b0) == null || !aoaVar.h()) && ((doaVar = this.c0) == null || !doaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        ca9Var.setAlpha(f);
        if (z) {
            if (W(1.0f) <= 0.5f) {
                z3 = false;
            }
            m(z3);
        } else if (this.A0 == 2) {
            if (this.s0 <= 0.1f) {
                z3 = false;
            }
            m(z3);
        } else {
            if (this.r0 >= 0.1f) {
                z3 = false;
            }
            m(z3);
        }
    }

    public final boolean M(int i, cqa cqaVar) {
        final ?? r14;
        cqa cqaVar2;
        cqa cqaVar3;
        boolean z;
        boolean z3;
        feb febVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zna znaVar;
        ?? r13;
        int i2;
        f5b f5bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        cqa cqaVar4;
        c8 c8Var2;
        c8 c8Var3;
        dra z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        li7 s1 = li7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            cqaVar.T(2131231771, new hna(this, i3, (byte) 0), jh6.M0(2131744374, null), false, true);
            h(cqaVar, eVar, this.m1, i3);
            cqaVar.T(2131232808, new hna(this, i3, (byte) 2), jh6.M0(2131744366, null), false, true);
            cqaVar.T(2131232118, new hna(this, i3, (byte) 3), jh6.M0(2131744372, null), true, true);
            cqaVar.B();
            i(cqaVar);
            return true;
        }
        if (i == 14) {
            aoa aoaVar = this.b0;
            if (aoaVar != null) {
                z19 currentPage = aoaVar.getCurrentPage();
                if (currentPage == null) {
                    f5bVar = null;
                } else {
                    f5bVar = currentPage.e;
                }
                if (f5bVar != null) {
                    long j2 = aoaVar.c;
                    int i4 = aoaVar.b;
                    if (j2 == djc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = ve2.w(5, li7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!f5bVar.c) {
                        str = 0;
                        c8Var = cqaVar.T(2131231898, new nx9(f5bVar, runnableArr, (byte) 27), jh6.M0(2131750150, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (aoaVar.b()) {
                        cqaVar.T(2131231833, new cna(this, (byte) 12), jh6.M0(2131750051, str), false, true);
                        z4 = true;
                    }
                    if (aoaVar.e.h()) {
                        if (f5bVar.i().isEmpty() && !currentPage.d) {
                            cqaVar4 = cqaVar;
                        } else {
                            cqaVar.T(2131232808, new cna(this, (byte) 13), jh6.M0(2131749985, str), false, true);
                            cqaVar4 = cqaVar;
                        }
                        z4 = true;
                    } else {
                        cqaVar4 = cqaVar;
                    }
                    if (z4) {
                        cqaVar4.B();
                    }
                    c8 E = cqaVar4.E(jh6.M0(2131750148, str));
                    c8 E2 = cqaVar4.E(jh6.M0(2131750152, str));
                    c8 E3 = cqaVar4.E(jh6.M0(2131750147, str));
                    c8 E4 = cqaVar4.E(jh6.M0(2131750149, str));
                    if (w) {
                        cqaVar4.B();
                        c8 E5 = cqaVar4.E(jh6.M0(2131750154, str));
                        c8Var3 = cqaVar4.E(jh6.M0(2131750153, str));
                        c8Var2 = E5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    f5b f5bVar2 = f5bVar;
                    v9a v9aVar = new v9a(c8Var, f5bVar2, E, E2, E3, E4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = v9aVar;
                    v9aVar.run();
                    d29.l(E, f5bVar2, runnableArr[0], 1);
                    d29.l(E2, f5bVar2, runnableArr[0], 2);
                    d29.l(E3, f5bVar2, runnableArr[0], 4);
                    d29.l(E4, f5bVar2, runnableArr[0], 8);
                    if (w) {
                        d29.l(c8Var4, f5bVar2, runnableArr[0], 256);
                        d29.l(c8Var5, f5bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (znaVar = this.a0) != null) {
            int itemsCount = znaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.C2.f()) {
                r13 = 0;
                cqaVar.T(2131232054, new cna(this, (byte) 5), jh6.M0(2131746375, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !znaVar.d()) {
                cqaVar.T(2131232808, new cna(this, (byte) 6), jh6.M0(2131746348, r13), false, true);
            }
            if (itemsCount > 0) {
                if (znaVar.d()) {
                    i2 = 2131746346;
                } else {
                    i2 = 2131746347;
                }
                cqaVar.T(2131232367, new cna(this, (byte) 7), jh6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(znaVar.getCurrentLang())) {
                cqaVar.T(2131232118, new cna(this, (byte) 8), jh6.a0(r13, r13, 2131746349, xbc.F0(znaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            cqaVar.T(2131232123, new cna(this, (byte) 9), jh6.M0(2131745520, null), false, true);
            cqaVar.B();
            cqaVar.T(2131232193, new cna(this, (byte) 10), jh6.M0(2131754383, null), false, true);
            cqaVar.T(2131232118, new cna(this, (byte) 11), jh6.M0(2131751549, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                cqaVar2 = cqaVar;
                cqaVar2.T(2131231773, new cna(this, (byte) 3), jh6.M0(2131744383, null), false, true);
                cqaVar2.B();
            } else {
                cqaVar2 = cqaVar;
                r14 = 1;
            }
            i(cqaVar2);
            if (!fi3.B(j)) {
                if (X1 == null || !X1.bot) {
                    cqaVar2.T(2131232087, new hna(this, i, r14), jh6.M0(2131752617, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = li7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        cqaVar3 = cqaVar;
                        cqaVar3.T(2131232061, new cna(this, (byte) 4), jh6.M0(2131747468, null), false, true);
                    } else {
                        cqaVar3 = cqaVar;
                    }
                    tqa[] tqaVarArr = this.w1;
                    if (!m0) {
                        tqa tqaVar = tqaVarArr[0];
                        if (!tqaVar.w || !tqaVar.v) {
                            boolean[] zArr = tqaVar.i;
                            if (zArr[0] && zArr[r14] && tqaVar.l) {
                                return r14;
                            }
                        }
                    }
                    cqaVar3.B();
                    final c8 E6 = cqaVar3.E(jh6.M0(2131748380, null));
                    final c8 E7 = cqaVar3.E(jh6.M0(2131748379, null));
                    if (m0) {
                        final bra A1 = A1(i);
                        if (A1 != null && (febVar = A1.s) != null) {
                            E6.setChecked(febVar.n);
                            E7.setChecked(A1.s.o);
                        }
                        E6.setOnClickListener(new View.OnClickListener(this) {
                            public final era b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final bra braVar = A1;
                                final c8 c8Var6 = E7;
                                final c8 c8Var7 = E6;
                                era eraVar = this.b;
                                switch (b) {
                                    case 0:
                                        eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                feb febVar2;
                                                feb febVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                bra braVar2 = braVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            febVar2.n = z5;
                                                            febVar2.o = z6;
                                                            febVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            febVar3.n = z7;
                                                            febVar3.o = z8;
                                                            febVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                feb febVar2;
                                                feb febVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                bra braVar2 = braVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            febVar2.n = z5;
                                                            febVar2.o = z6;
                                                            febVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            febVar3.n = z7;
                                                            febVar3.o = z8;
                                                            febVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        E7.setOnClickListener(new View.OnClickListener(this) {
                            public final era b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final bra braVar = A1;
                                final c8 c8Var6 = E6;
                                final c8 c8Var7 = E7;
                                era eraVar = this.b;
                                switch (b) {
                                    case 0:
                                        eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                feb febVar2;
                                                feb febVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                bra braVar2 = braVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            febVar2.n = z5;
                                                            febVar2.o = z6;
                                                            febVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            febVar3.n = z7;
                                                            febVar3.o = z8;
                                                            febVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                feb febVar2;
                                                feb febVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                bra braVar2 = braVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (braVar2 != null && (febVar2 = braVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            febVar2.n = z5;
                                                            febVar2.o = z6;
                                                            febVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (braVar2 != null && (febVar3 = braVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            febVar3.n = z7;
                                                            febVar3.o = z8;
                                                            febVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return r14;
                    }
                    byte b = tqaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    E6.setChecked(z);
                    byte b2 = tqaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    E7.setChecked(z3);
                    E6.setOnClickListener(new View.OnClickListener(this) {
                        public final era b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = E7;
                            final c8 c8Var7 = E6;
                            final era eraVar = this.b;
                            switch (b3) {
                                case 0:
                                    eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            era eraVar2 = eraVar;
                                            switch (b4) {
                                                case 0:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eraVar2.y();
                                                    return;
                                                default:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            era eraVar2 = eraVar;
                                            switch (b4) {
                                                case 0:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eraVar2.y();
                                                    return;
                                                default:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    E7.setOnClickListener(new View.OnClickListener(this) {
                        public final era b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = E6;
                            final c8 c8Var7 = E7;
                            final era eraVar = this.b;
                            switch (b3) {
                                case 0:
                                    eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            era eraVar2 = eraVar;
                                            switch (b4) {
                                                case 0:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eraVar2.y();
                                                    return;
                                                default:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    eraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            era eraVar2 = eraVar;
                                            switch (b4) {
                                                case 0:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    eraVar2.y();
                                                    return;
                                                default:
                                                    eraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    eraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r14;
                }
                return r14;
            }
            return r14;
        }
        return true;
    }

    public int M0() {
        return 0;
    }

    public final void M1(ypa ypaVar) {
        boolean z;
        boolean g1 = ypaVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                ypaVar.h.setSectionsDrawBackground(false);
                hoa hoaVar = ypaVar.h;
                hoaVar.setSectionsBackgroundDrawer(new n4a(this, hoaVar, (byte) 5));
            }
            ypaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                ypaVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && ypaVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            ypaVar.setDrawPageBackground(z);
        }
        if (ypaVar.F == 15) {
            Drawable drawable = ypaVar.P;
            if (drawable == null) {
                drawable = ypaVar.getBackground();
            }
            Drawable d = gu8.d(drawable, this.y1.getCurrentAccount(), this.m1, jwb.I.o());
            if (!this.h2) {
                ypaVar.setWallpaper(null);
                ypaVar.setBackground(d);
                ypaVar.setOutlineProvider(new rj((byte) 17));
                ypaVar.setClipToOutline(true);
                return;
            }
            ypaVar.setBackground(null);
            ypaVar.setClipToOutline(false);
            ypaVar.setWallpaper(d);
            return;
        }
        ypaVar.setClipToOutline(false);
        ypaVar.setBackground(null);
        ypaVar.setWallpaper(null);
    }

    public final void N(int i, ye9 ye9Var, boolean z) {
        eqa eqaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((pa6) ye9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((eqa) arrayList.get(i2)).b) {
                        eqaVar = (eqa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    eqaVar = null;
                    break;
                }
            }
            if (eqaVar == null) {
                eqaVar = (eqa) j10.g(1, arrayList);
            }
            if (eqaVar != null) {
                z0(i, eqaVar.d, eqaVar.b + 1, z);
            }
        }
    }

    public final void N1(ypa ypaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = ypaVar.F;
        if (i2 != 0 && !m0(i2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 12.0f;
        }
        if (z) {
            i = 8;
        } else {
            i = 12;
        }
        float f3 = i + 48;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
        }
        FrameLayout.LayoutParams d = b1f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(ypaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = ypaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        ypaVar.s.setLayoutParams(d);
    }

    public final void O() {
        ypa[] ypaVarArr;
        ypa ypaVar;
        boolean z;
        int i;
        df9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                ypaVarArr = this.n0;
                if (i2 < ypaVarArr.length) {
                    ypaVar = ypaVarArr[i2];
                    if (ypaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    ypaVar = null;
                    break;
                }
            }
            if (ypaVar != null) {
                boolean m0 = m0(ypaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                tqa[] tqaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        uma.A(i4);
                    } else if (Y(ypaVar.F) >= 5) {
                        uma.E(this.t1);
                    }
                    for (int i5 = 0; i5 < ypaVarArr.length; i5++) {
                        ypa ypaVar2 = ypaVarArr[i5];
                        if (ypaVar2 != null && ypaVar2.h != null && (((i = ypaVar2.F) == 0 || m0(i)) && (adapter = ypaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                tqaVarArr[0].g(false);
                            }
                            ypaVarArr[i5].n.setVisibility(8);
                            ypaVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            ypaVarArr[i5].h.c0();
                            ypaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                am.Y3(ypaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < ypaVarArr.length; i6++) {
                            ypa ypaVar3 = ypaVarArr[i6];
                            if (ypaVar3.F == this.s1) {
                                View m = ypaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                ypa ypaVar4 = ypaVarArr[i6];
                                ypaVar4.x.g1(this.s, (-ypaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        tqaVarArr[0].g(false);
                    }
                    ypaVar.n.setVisibility(8);
                    ypaVar.h.invalidate();
                } else {
                    if (f > 0.2f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        f2 = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                    ofFloat.addUpdateListener(new yoa(this, ypaVar, (byte) 0));
                    ofFloat.addListener(new pr1(this, z, m0 ? 1 : 0, ypaVar));
                    ofFloat.setInterpolator(r63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i < ypaVarArr.length) {
                int childCount = ypaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ypaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof wma) {
                        ((wma) childAt).b(false, z);
                    } else if (childAt instanceof hra) {
                        ((hra) childAt).i(false, z);
                    } else if (childAt instanceof zma) {
                        ((zma) childAt).f(false, z);
                    } else if (childAt instanceof rma) {
                        ((rma) childAt).e(false, z);
                    } else if (childAt instanceof zy2) {
                        ((zy2) childAt).c(false, z);
                    } else if (childAt instanceof xh3) {
                        ((xh3) childAt).c0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void P(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!am.R1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.D0.setTextSize(18);
            } else {
                this.D0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.K.f();
        }
    }

    public final void P0() {
        feb febVar;
        feb febVar2;
        this.K1.a();
        mpa mpaVar = this.f0;
        if (mpaVar != null && (febVar2 = mpaVar.s) != null && febVar2 != null) {
            febVar2.z(mpaVar.w);
        }
        yna ynaVar = this.h0;
        if (ynaVar != null && (febVar = ynaVar.s) != null && febVar != null) {
            febVar.z(ynaVar.w);
        }
        for (dra draVar : this.r2.values()) {
            cra craVar = draVar.c;
            feb febVar3 = craVar.s;
            if (febVar3 != null && febVar3 != null) {
                febVar3.z(craVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        float f2 = 0.0f;
        if (ypaVar != null && ypaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        ypa ypaVar2 = ypaVarArr[0];
        if (ypaVar2 != null && ypaVar2.F == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        if (f2 <= 0.01f) {
            i = 8;
        }
        t7Var.setVisibility(i);
    }

    public final String Q(boolean z) {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        zna znaVar;
        if (!o0()) {
            return jh6.M0(2131752992, null);
        }
        if (z && (znaVar = this.a0) != null) {
            return znaVar.getBotPreviewsSubtitle();
        }
        mpa mpaVar = this.f0;
        if (mpaVar != null && mpaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < mpaVar.s.i.size(); i3++) {
                ca7 ca7Var = (ca7) mpaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = ca7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (ca7.K4(messageMedia.document)) {
                        i2++;
                    } else if (ca7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return jh6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(jh6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(jh6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, ca7 ca7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (ca7Var != null && !this.r1) {
            doa doaVar = this.c0;
            if (doaVar == null || !doaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                feb febVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (ca7.B0(ca7Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(ca7Var.f1());
                            if (!ca7Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(ca7Var.f1(), ca7Var);
                                if (!ca7Var.s(null, false)) {
                                    this.d1++;
                                }
                            } else {
                                return;
                            }
                        }
                        N0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            p1(false);
                        } else {
                            n1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                            if (this.d1 == 0) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                            this.o0.setVisibility(i3);
                            t7 t7Var = this.x0;
                            if (t7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i4 = 0;
                                } else {
                                    i4 = 8;
                                }
                                t7Var.setVisibility(i4);
                            }
                            t7 t7Var2 = this.w0;
                            if (t7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i6 = 0;
                                }
                                t7Var2.setVisibility(i6);
                            }
                            R1();
                        }
                        this.e1 = false;
                        if (view instanceof wma) {
                            wma wmaVar = (wma) view;
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            wmaVar.b(z3, true);
                        } else if (view instanceof ira) {
                            ira iraVar = (ira) view;
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            iraVar.b(0, z, true);
                        } else if (view instanceof zma) {
                            zma zmaVar = (zma) view;
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            zmaVar.f(z4, true);
                        } else if (view instanceof rma) {
                            rma rmaVar = (rma) view;
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            rmaVar.e(z5, true);
                        } else if (view instanceof zy2) {
                            zy2 zy2Var = (zy2) view;
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            zy2Var.c(z6, true);
                        } else if (view instanceof hra) {
                            hra hraVar = (hra) view;
                            if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) >= 0) {
                                z7 = true;
                            }
                            hraVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    joa joaVar = this.u1;
                    tqa[] tqaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        tqa tqaVar = tqaVarArr[i2];
                        int i7 = i - tqaVar.m;
                        if (i7 >= 0 && i7 < tqaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(tqaVarArr[i2].a, i7, this.m1, this.f1, this.G, joaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = tqaVarArr[i2].a.indexOf(ca7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(ah4.t(ca7Var), 0, 0L, 0L, 0L, joaVar);
                            } else {
                                PhotoViewer.r0().n1(tqaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, joaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof wma) {
                                wma wmaVar2 = (wma) view;
                                TLRPC.Document F0 = ca7Var.F0();
                                if (wmaVar2.H) {
                                    if (ca7Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = tqaVarArr[i2].a.indexOf(ca7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(ah4.t(ca7Var), 0, 0L, 0L, 0L, joaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(tqaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, joaVar);
                                        return;
                                    }
                                    am.t2(ca7Var, eVar.getParentActivity(), eVar);
                                } else if (!wmaVar2.G) {
                                    ca7 message = wmaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    wmaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    wmaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (ca7.o1(ca7Var.k) != null) {
                                    webPage = ca7.o1(ca7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ca7Var) == null) {
                                            eVar.createArticleViewer(false).L(ca7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        tx3.D0(eVar, ca7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((zma) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            bra A1 = A1(i2);
                            if (A1 != null) {
                                febVar = A1.s;
                            }
                            if (febVar != null) {
                                ukb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = ca7Var.f1();
                                ueb a = ueb.a(this.n0[0].h);
                                a.e = new una(febVar, (byte) 0);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = am.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, febVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof rma) {
                        ((rma) view).a();
                    }
                }
                J1();
            }
        }
    }

    public final void Q1() {
        float f;
        float f2;
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        boolean z = true;
        ypa ypaVar = this.n0[1];
        if (ypaVar == null || ypaVar.F != 11) {
            z = false;
        }
        if (z) {
            t7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = t7Var.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.85f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.85f;
        }
        scaleX.scaleY(f3).withEndAction(new nna(this, z, (byte) 0)).setDuration(420L).setInterpolator(r63.h).start();
    }

    public final ypa R(int i) {
        int i2 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 < ypaVarArr.length) {
                ypa ypaVar = ypaVarArr[i2];
                if (ypaVar != null && ypaVar.F == i) {
                    return ypaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(ca7 ca7Var, View view, int i, boolean z) {
        doa doaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        mpa mpaVar;
        feb febVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && ca7Var != null && ((doaVar = this.c0) == null || !doaVar.f)) {
                am.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof hra) {
                        hra hraVar = (hra) view;
                        hraVar.k(hraVar.r, hraVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = ca7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        uz5 L = uz5.L(eVar, view);
                        uz5 M = L.M();
                        M.b(2131231246, jh6.M0(2131753742, null), new vo1(L, (byte) 0), false);
                        M.k();
                        uz5.e(M, getStoriesController().A(j, true), hashSet, true, new ep9(this, storyItem2, L, (byte) 22), new tv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231773, jh6.M0(2131744381, null), new j20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232367, jh6.M0(2131744365, null), new cka(this, ca7Var, view, i, (byte) 4), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232808, jh6.M0(2131744366, null), new hna(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232339, jh6.M0(2131744367, null), new cka(this, x1, storyItem, v, (byte) 5), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (mpaVar = this.f0) != null && (febVar = mpaVar.s) != null) {
                                if (febVar.m(storyItem.id)) {
                                    L.b(2131231007, jh6.M0(2131744363, null), new Runnable(this) {
                                        public final era b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            era eraVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                                    String M0 = jh6.M0(2131751446, null);
                                                    ce ceVar = alertDialog$Builder.a;
                                                    ceVar.S = M0;
                                                    ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                                    alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                                    ceVar.show();
                                                    ceVar.i();
                                                    return;
                                                case 1:
                                                    eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    eraVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, jh6.M0(2131744368, null), new Runnable(this) {
                                        public final era b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            era eraVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                                    String M0 = jh6.M0(2131751446, null);
                                                    ce ceVar = alertDialog$Builder.a;
                                                    ceVar.S = M0;
                                                    ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                                    alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                                    ceVar.show();
                                                    ceVar.i();
                                                    return;
                                                case 1:
                                                    eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    eraVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232061, jh6.M0(2131744373, null), new Runnable(this) {
                                public final era b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    era eraVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                            String M0 = jh6.M0(2131751446, null);
                                            ce ceVar = alertDialog$Builder.a;
                                            ceVar.S = M0;
                                            ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                            alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                            ceVar.show();
                                            ceVar.i();
                                            return;
                                        case 1:
                                            eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            eraVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232118, jh6.M0(2131751557, null), new Runnable(this) {
                            public final era b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                era eraVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eraVar.I1, eraVar.getContext());
                                        String M0 = jh6.M0(2131751446, null);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.S = M0;
                                        ceVar.U = jh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(jh6.M0(2131751557, null), new tna(eraVar, storyItem3));
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), new sma((byte) 4));
                                        ceVar.show();
                                        ceVar.i();
                                        return;
                                    case 1:
                                        eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        eraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        eraVar.G0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = am.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        L.U = min;
                        L.V = (min << 2) / 3;
                        L.t = true;
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        return true;
                    }
                } else {
                    if (ca7.B0(ca7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(ca7Var.f1(), ca7Var);
                    if (!ca7Var.s(null, false)) {
                        this.d1++;
                    }
                    if (this.d1 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    this.o0.setVisibility(i2);
                    t7 t7Var = this.x0;
                    if (t7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                        t7Var.setVisibility(i3);
                    }
                    t7 t7Var2 = this.w0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        }
                        t7Var2.setVisibility(i4);
                    }
                    n1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.Q0;
                        if (i5 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i5);
                        am.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof wma) {
                        ((wma) view).b(true, true);
                    } else if (view instanceof ira) {
                        ((ira) view).b(i, true, true);
                    } else if (view instanceof zma) {
                        ((zma) view).f(true, true);
                    } else if (view instanceof rma) {
                        ((rma) view).e(true, true);
                    } else if (view instanceof zy2) {
                        ((zy2) view).c(true, true);
                    } else if (view instanceof hra) {
                        ((hra) view).i(true, true);
                    }
                    if (!this.F1) {
                        p1(true);
                    }
                    N0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
            }
        }
        return false;
    }

    public final void R1() {
        boolean z;
        int i;
        feb febVar;
        boolean o0 = o0();
        t7 t7Var = this.z0;
        t7 t7Var2 = this.y0;
        int i2 = 8;
        if (o0) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 9) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 8) {
            int i3 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.c1;
                if (i3 < sparseArrayArr[0].size()) {
                    ca7 ca7Var = (ca7) sparseArrayArr[0].valueAt(i3);
                    mpa mpaVar = this.f0;
                    if (mpaVar != null && (febVar = mpaVar.s) != null && !febVar.m(ca7Var.f1())) {
                        z = true;
                        break;
                    }
                    i3++;
                } else {
                    z = false;
                    break;
                }
            }
            if (t7Var2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                t7Var2.setVisibility(i);
            }
            if (t7Var != null) {
                if (!z) {
                    i2 = 0;
                }
                t7Var.setVisibility(i2);
            }
        } else if (x0(getClosestTab())) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        }
    }

    public boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.S1(boolean):void");
    }

    public final int T(int i, int i2, boolean z) {
        int i3;
        int i4 = 1;
        if (!z) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        int i5 = i2 + i3;
        if (i5 > 6) {
            if (!z) {
                i5 = 9;
            } else {
                i5 = 6;
            }
        }
        return Utilities.j(i5, 9, (this.n1 && i == 1) ? 2 : 2);
    }

    public final void T0(float f) {
        ypa ypaVar;
        int i;
        int i2;
        ypa ypaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        ypa[] ypaVarArr = this.n0;
        if (i3 != 0 || ypaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                ypaVarArr[0].setTranslationX((-f) * ypaVar2.getMeasuredWidth());
                ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth() - (ypaVarArr[0].getMeasuredWidth() * f));
            } else {
                ypaVarArr[0].setTranslationX(ypaVar.getMeasuredWidth() * f);
                ypaVarArr[1].setTranslationX((ypaVarArr[0].getMeasuredWidth() * f) - ypaVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            int i4 = 4;
            if (W != 0.0f && r() && !n0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.u0.setVisibility(i);
            t7 t7Var = this.q0;
            if (t7Var != null && !r()) {
                if (w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = X(f);
                Q1();
            }
            L1(false);
            if (i3 == 0) {
                ypa ypaVar3 = ypaVarArr[0];
                ypaVarArr[0] = ypaVarArr[1];
                ypaVarArr[1] = ypaVar3;
                ypaVar3.setVisibility(8);
                if (t7Var != null && this.A0 == 2) {
                    if (w0()) {
                        i4 = 8;
                    }
                    setSearchItemVisibility(i4);
                }
                this.A0 = (byte) 0;
                u1();
            }
        }
    }

    public final Boolean T1(View view, View view2) {
        if (!this.r1) {
            ypa[] ypaVarArr = this.n0;
            boolean z = false;
            ypa ypaVar = ypaVarArr[0];
            if (ypaVar != null) {
                int i = ypaVar.F;
                this.s1 = i;
                boolean m0 = m0(i);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
                if (view != null && T == T(m0 ? 1 : 0, T, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[m0 ? 1 : 0] != T) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!m0) {
                        uma.A(T);
                    } else if (Y(ypaVarArr[0].F) >= 5 || x0(ypaVarArr[0].F)) {
                        uma.E(T);
                    }
                    n(T);
                }
                if (T != T(m0 ? 1 : 0, T, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final int U(boolean z) {
        int i;
        int i2 = this.d2 + this.k2;
        if (z) {
            i = am.M(52.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final Boolean U1(View view, View view2) {
        if (!this.r1) {
            ypa[] ypaVarArr = this.n0;
            boolean z = false;
            ypa ypaVar = ypaVarArr[0];
            if (ypaVar != null) {
                if (!this.n1 || !m0(ypaVar.F)) {
                    int i = ypaVarArr[0].F;
                    this.s1 = i;
                    boolean m0 = m0(i);
                    int[] iArr = this.p1;
                    int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
                    if (view2 != null && T == T(m0 ? 1 : 0, T, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[m0 ? 1 : 0] != T) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!m0) {
                            uma.A(T);
                        } else if (Y(ypaVarArr[0].F) >= 5 || x0(ypaVarArr[0].F)) {
                            uma.E(T);
                        }
                        n(T);
                    }
                    if (T != T(m0 ? 1 : 0, T, false)) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final int V(int i) {
        int i2;
        int i3 = this.i2 + this.j2;
        int Z = Z(i) + am.M(54.0f) + i3 + this.u2;
        if (i == 9) {
            i2 = am.M(64.0f);
        } else {
            i2 = 0;
        }
        return Z + i2;
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        if (ypaVar != null && h0(ypaVar.F)) {
            f2 = 0.0f + f;
        }
        ypa ypaVar2 = ypaVarArr[0];
        if (ypaVar2 != null && h0(ypaVar2.F)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void W0() {
        boolean z;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        if (!w0() && !n0()) {
            z = false;
        } else {
            z = true;
        }
        zqa zqaVar = this.h0.x;
        if (zqaVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            zqaVar.b(z5);
        }
        zqa zqaVar2 = this.f0.x;
        if (zqaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            zqaVar2.b(z4);
        }
        for (dra draVar : this.r2.values()) {
            cra craVar = draVar.c;
            if (craVar.s != null) {
                zqa zqaVar3 = craVar.x;
                if (z && getClosestTab() == draVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zqaVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            woa woaVar = this.M0;
            if (woaVar != null && woaVar.a() && getSelectedTab() == 11) {
                i = 2131745524;
            } else {
                i = 2131745492;
            }
            t7Var.setSearchFieldHint(jh6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        if (ypaVar != null && t0(ypaVar.F) && ypaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        ypa ypaVar2 = ypaVarArr[0];
        if (ypaVar2 != null && t0(ypaVar2.F) && ypaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        bra A1;
        feb febVar;
        if (m0(i) && (A1 = A1(i)) != null && (febVar = A1.s) != null) {
            return febVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new aaa(eVar, j, this.p1[1], new qs7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        doa doaVar = this.c0;
        if (doaVar != null && (x0(i) || i == 8)) {
            f = doaVar.getVisibilityFactor() * am.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        ck.s0(eVar, jh6.M0(2131751557, null), am.V2(jh6.a0(null, null, 2131744371, getStoriesController().v(i, j))), jh6.M0(2131751557, null), true, new gd2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        ewb resourceProvider = eVar.getResourceProvider();
        eg egVar = new eg(this, j, i, (byte) 6);
        Pattern pattern = ck.a;
        ck.O(context, eVar, jh6.M0(2131744358, null), jh6.M0(2131744357, null), jh6.M0(2131744356, null), v, 12, jh6.M0(2131745936, null), resourceProvider, egVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Ai));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.yi));
        hashSet.add(Integer.valueOf(jwb.zi));
        hashSet.add(Integer.valueOf(jwb.K6));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.qj));
        hashSet.add(Integer.valueOf(jwb.xi));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.ji));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.x7));
        hashSet.add(Integer.valueOf(jwb.t7));
        hashSet.add(Integer.valueOf(jwb.w7));
        hashSet.add(Integer.valueOf(jwb.be));
        hashSet.add(Integer.valueOf(jwb.nd));
    }

    public final void b1(int i, boolean z) {
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr[0].F == i) {
            return;
        }
        ypa ypaVar = ypaVarArr[1];
        ypaVar.F = i;
        ypaVar.setVisibility(0);
        j0();
        E1(true);
        this.k1 = z;
        W0();
        m(!t0(i));
        L1(true);
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 >= ypaVarArr.length) {
                break;
            }
            ypa ypaVar = ypaVarArr[i2];
            if (ypaVar != null) {
                int i4 = ypaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = ypaVarArr[i2].getTranslationX();
                }
            }
            i2++;
        }
        if (i3 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void c1(String str) {
        boolean G3 = am.G3(str);
        e eVar = this.y1;
        if (G3) {
            ck.n0(eVar, str, true, true);
        } else {
            v11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 < ypaVarArr.length) {
                ypa ypaVar = ypaVarArr[i2];
                if (ypaVar != null) {
                    int i3 = ypaVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(ypaVarArr[i2].getTranslationX() / getWidth())) + f;
                    }
                }
                i2++;
            } else {
                return f;
            }
        }
    }

    public int d1() {
        return -1;
    }

    @Override
    public final void didReceivedNotification(int r42, int r43, java.lang.Object... r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zoa zoaVar = this.L0;
        if (zoaVar != null) {
            canvas.save();
            canvas.translate(zoaVar.getX(), zoaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        voa voaVar = this.U0;
        if (voaVar != null) {
            int i = voaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(voaVar.getX(), voaVar.getY());
                voaVar.setDrawOverlay(true);
                voaVar.draw(canvas);
                voaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof ypa) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            ypa[] ypaVarArr = this.n0;
            float top = ypaVarArr[0].getTop();
            doa doaVar = this.c0;
            if (doaVar != null && ((i = ypaVarArr[0].F) == 8 || x0(i))) {
                top -= doaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + am.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final int e0(int i) {
        ewb ewbVar = this.I1;
        if (ewbVar != null) {
            return ewbVar.j(i);
        }
        return jwb.x0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        mpa mpaVar = this.f0;
        if (mpaVar != null && mpaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.z2.f()) {
                j10.v(jh6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
                return;
            }
            feb febVar = mpaVar.s;
            int i = febVar.c;
            ArrayList arrayList2 = febVar.g;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            boolean z5 = true;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Integer num = (Integer) arrayList.get(size);
                num.getClass();
                if (z) {
                    if (!arrayList3.contains(num)) {
                        arrayList3.add(0, num);
                    }
                } else if (arrayList3.contains(num)) {
                    arrayList3.remove(num);
                }
            }
            if (arrayList3.size() > li7.s1(i).n4.z2.f()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                if (arrayList2.size() != arrayList3.size()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z4) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList2.size()) {
                            break;
                        } else if (arrayList2.get(i2) != arrayList3.get(i2)) {
                            z4 = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (z4) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList3);
                    febVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = li7.s1(i).j1(febVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new vg2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                j10.v(jh6.G(eVar.getMessagesController().n4.z2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
            } else if (z) {
                m41.b0(eVar).I(2131624056, am.V2(jh6.G(arrayList.size(), "StoriesPinned", new Object[0])), jh6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                j10.v(jh6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        ypa[] ypaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(ypaVarArr[0]), indexOfChild(ypaVarArr[1])) + 1, b1f.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        if (this.y1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public final boolean f1(MotionEvent motionEvent, boolean z) {
        int i;
        ypa ypaVar;
        zna znaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        zoa zoaVar = this.L0;
        SparseIntArray sparseIntArray = zoaVar.P;
        int i4 = zoaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        doa doaVar = this.c0;
        if (doaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = doaVar.getCurrentAlbumId();
                }
            } else {
                brc brcVar = doaVar.b;
                SparseIntArray sparseIntArray2 = brcVar.c0;
                int i7 = brcVar.G;
                if (z) {
                    i3 = 1;
                } else {
                    i3 = -1;
                }
                i5 = sparseIntArray2.get(i7 + i3, -1);
            }
            if (i5 == 0) {
                i6 = 8;
            } else if (i5 > 0) {
                i6 = y1(i5).a;
            }
        }
        if (i6 >= 0) {
            if (this.q0 != null && !r()) {
                if (w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                setSearchItemVisibility(i2);
                this.r0 = 0.0f;
            } else {
                this.r0 = X(0.0f);
                P1(0.0f);
            }
            if ((!this.Y0 || getSelectedTab() != 11) && (!q() || !this.F1 || (getClosestTab() != 8 && !x0(getClosestTab())))) {
                ypa[] ypaVarArr = this.n0;
                ypa ypaVar2 = ypaVarArr[0];
                if (ypaVar2 != null && ypaVar2.F == 13 && (znaVar = this.a0) != null) {
                    ds0 ds0Var = znaVar.n;
                    if (!z) {
                    }
                }
                ypa ypaVar3 = ypaVarArr[0];
                aoa aoaVar = this.b0;
                if (ypaVar3 != null && ypaVar3.F == 14 && aoaVar != null) {
                    ds0 ds0Var2 = aoaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (ypaVar = ypaVarArr[0]) == null || ypaVar.F != 13) && ((aoaVar == null || !aoaVar.h()) && (doaVar == null || !doaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    zoaVar.setEnabled(false);
                    ypa ypaVar4 = ypaVarArr[1];
                    ypaVar4.F = i6;
                    ypaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth());
                    } else {
                        ypaVarArr[1].setTranslationX(-ypaVarArr[0].getMeasuredWidth());
                    }
                    X0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final SpannableStringBuilder g() {
        if (this.c2 == null) {
            this.c2 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.c2;
            if (o0) {
                spannableStringBuilder.append((CharSequence) jh6.M0(2131746360, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new wo2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131744385, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        ca7 ca7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                sparseArrayArr = this.c1;
                if (i2 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i2)));
                i2++;
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList.get(i3);
                i3++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (ca7Var = (ca7) sparseArrayArr[i].get(num.intValue())) != null && (message = ca7Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public SparseArray<ca7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        ypa ypaVar;
        ypa ypaVar2;
        boolean z;
        boolean z3;
        feb febVar;
        feb febVar2;
        float f = 1.0f;
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null && (ypaVar2 = ypaVarArr[1]) != null && ypaVar.w != null && ypaVar2.w != null) {
            int i = ypaVar.F;
            int i2 = ypaVar2.F;
            if (!x0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!x0(i2) && i2 != 8) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z || z3) {
                float visibilityFactor = 1.0f - ypaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - ypaVarArr[1].w.getVisibilityFactor();
                bra A1 = A1(ypaVarArr[0].F);
                if (i == 8 || (A1 != null && (febVar2 = A1.s) != null && febVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                bra A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (febVar = A12.s) == null || febVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return am.U1(visibilityFactor, f, Math.abs(ypaVarArr[0].getTranslationX() / ypaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        ypa[] ypaVarArr = this.n0;
        ypa ypaVar = ypaVarArr[1];
        if (ypaVar != null && ypaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return ypaVarArr[1].F;
            }
            if (Math.abs(ypaVarArr[1].getTranslationX()) < ypaVarArr[1].getMeasuredWidth() / 2.0f) {
                return ypaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public ye9 getCurrentListView() {
        kpa kpaVar;
        ypa ypaVar = this.n0[0];
        int i = ypaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (kpaVar = this.W) != null) {
            return kpaVar.a.A0;
        }
        return ypaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.w1[0].q;
    }

    public TextView getSaveItem() {
        return this.t0;
    }

    public t7 getSearchItem() {
        return this.q0;
    }

    public ca9 getSearchOptionsItem() {
        return this.v0;
    }

    public int getSectionContentAboveTop() {
        if (this.h2) {
            return Math.min(this.l2, this.j2);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.L0.getCurrentTabId();
        doa doaVar = this.c0;
        if (doaVar != null && currentTabId == 8) {
            int currentAlbumId = doaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return y1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i < ypaVarArr.length) {
                ypa ypaVar = ypaVarArr[i];
                if (ypaVar != null) {
                    f = ((1.0f - Math.abs(ypaVar.getTranslationX() / getWidth())) * ypaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        arrayList.add(new jxb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.z6));
        int i = jwb.z8;
        arrayList.add(new jxb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new jxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new jxb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = jwb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new jxb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (ixb) null, i2));
        arrayList.add(new jxb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ixb) null, jwb.vi));
        zoa zoaVar = this.L0;
        arrayList.add(new jxb(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ui));
        arrayList.add(new jxb(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ti));
        arrayList.add(new jxb(zoaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.wi));
        voa voaVar = this.U0;
        if (voaVar != null) {
            arrayList.add(new jxb(voaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.v7));
            arrayList.add(new jxb(voaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ixb) null, jwb.u7));
            arrayList.add(new jxb(voaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.y7));
            arrayList.add(new jxb(voaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (ixb) null, jwb.A7));
        }
        final int i3 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i3 < ypaVarArr.length) {
                ixb ixbVar = new ixb() {
                    @Override
                    public final void b() {
                        ypa[] ypaVarArr2 = era.this.n0;
                        int i4 = i3;
                        hoa hoaVar = ypaVarArr2[i4].h;
                        if (hoaVar != null) {
                            int childCount = hoaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = ypaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof ira) {
                                    ira iraVar = (ira) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        iraVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof b39) {
                                    ((b39) childAt).y(0);
                                } else if (childAt instanceof ajc) {
                                    ((ajc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new jxb(ypaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
                arrayList.add(new jxb(ypaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.i6));
                arrayList.add(new jxb(ypaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
                int i4 = jwb.h6;
                arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, i4));
                arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ixbVar, jwb.n6));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.O7));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.P7));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.Q7));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.R7));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.S7));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.T7));
                arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ixbVar, jwb.U7));
                int i5 = jwb.i7;
                arrayList.add(new jxb(ypaVarArr[i3].h, 8192, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
                int i6 = jwb.k7;
                arrayList.add(new jxb(ypaVarArr[i3].h, 16384, new Class[]{wma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i6));
                arrayList.add(new jxb(ypaVarArr[i3].h, 8, new Class[]{wma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ixb) null, jwb.oj));
                arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, i4));
                arrayList.add(new jxb(ypaVarArr[i3].h, 8192, new Class[]{rma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
                arrayList.add(new jxb(ypaVarArr[i3].h, 16384, new Class[]{rma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i6));
                arrayList.add(new jxb(ypaVarArr[i3].h, 8192, new Class[]{zma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i5));
                arrayList.add(new jxb(ypaVarArr[i3].h, 16384, new Class[]{zma.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i6));
                arrayList.add(new jxb(ypaVarArr[i3].h, 8192, new Class[]{ira.class}, (Paint) null, (Drawable[]) null, ixbVar, i5));
                arrayList.add(new jxb(ypaVarArr[i3].h, 16384, new Class[]{ira.class}, (Paint) null, (Drawable[]) null, ixbVar, i6));
                arrayList.add(new jxb(ypaVarArr[i3].h, 0, new Class[]{zy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (ixb) null, jwb.Ai));
                arrayList.add(new jxb(ypaVarArr[i3].h, 8192, new Class[]{zy2.class}, (Paint) null, (Drawable[]) null, ixbVar, i5));
                arrayList.add(new jxb(ypaVarArr[i3].h, 16384, new Class[]{zy2.class}, (Paint) null, (Drawable[]) null, ixbVar, i6));
                arrayList.add(new jxb(ypaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (ixb) null, jwb.b7));
                arrayList.add(new jxb(ypaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
                arrayList.add(new jxb(ypaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(cqa cqaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = rjc.p(li7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = ve2.K(li7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        xz6.u(sb, li7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        cqaVar.T(2131231765, new ep9((Object) this, sb2, (Object) eVar, (byte) 21), jh6.M0(2131744364, null), false, true);
    }

    public final boolean h0(int i) {
        if (i != 0) {
            if (((i != 8 && !x0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.b0 == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void h1(df9 df9Var) {
        if (df9Var instanceof yqa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (df9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            nqa nqaVar = this.Q;
            if (df9Var == nqaVar) {
                nqaVar.r = null;
            }
        }
    }

    public final void i(cqa cqaVar) {
        float f;
        final View[] viewArr = {cqaVar.T(2131232448, new Runnable(this) {
            public final era b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                era eraVar = this.b;
                switch (b) {
                    case 0:
                        eraVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        eraVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, jh6.M0(2131748377, null), false, false), cqaVar.T(2131232449, new Runnable(this) {
            public final era b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                era eraVar = this.b;
                switch (b) {
                    case 0:
                        eraVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        eraVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, jh6.M0(2131748376, null), false, false)};
        View view = viewArr[0];
        float f2 = 0.5f;
        if (view != null) {
            view.setEnabled(t());
            View view2 = viewArr[0];
            if (t()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view2.setAlpha(f);
        }
        View view3 = viewArr[1];
        if (view3 != null) {
            view3.setEnabled(u());
            View view4 = viewArr[1];
            if (u()) {
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public final boolean i0() {
        ArrayList arrayList;
        aoa aoaVar = this.b0;
        if (aoaVar != null && aoaVar.h()) {
            return aoaVar.g();
        }
        doa doaVar = this.c0;
        if (doaVar != null && doaVar.f) {
            if (!doaVar.a()) {
                bra reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.N1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void i1() {
        int i;
        int i2 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i2 < ypaVarArr.length) {
                hoa hoaVar = ypaVarArr[i2].h;
                if (hoaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < hoaVar.getChildCount(); i5++) {
                        View childAt = hoaVar.getChildAt(i5);
                        if (childAt instanceof hra) {
                            hra hraVar = (hra) childAt;
                            int messageId = hraVar.getMessageId();
                            i4 = hraVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof wma) {
                            wma wmaVar = (wma) childAt;
                            int f1 = wmaVar.getMessage().f1();
                            i4 = wmaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof rma) {
                            rma rmaVar = (rma) childAt;
                            i3 = rmaVar.getMessage().f1();
                            i4 = rmaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = ypaVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            bra A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((ca7) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            tqa[] tqaVarArr = this.w1;
                            if (i6 < tqaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= tqaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((ca7) tqaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = tqaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((pa6) hoaVar.getLayoutManager()).g1(i, (-ypaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                ypa ypaVar = ypaVarArr[i2];
                                ypaVar.r.g1(i, (-ypaVar.h.getPaddingTop()) + i4);
                            }
                        }
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void j(hoa hoaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = hoaVar.getChildCount();
        ao4 ao4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hoaVar.getChildAt(i2);
            if (childAt instanceof ao4) {
                ao4Var = childAt;
            }
        }
        if (ao4Var != null) {
            hoaVar.removeView(ao4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new epa(this, hoaVar, sparseBooleanArray, ao4Var, i));
    }

    public final void j0() {
        am.r(this.P0);
        mm1 mm1Var = this.N0;
        if (mm1Var.getTag() == null) {
            return;
        }
        mm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(mm1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(mm1Var, View.TRANSLATION_Y, (-am.M(48.0f)) + this.R0));
        this.O0.setInterpolator(r63.g);
        this.O0.addListener(new cpa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        zoa zoaVar;
        if (!this.R1 && (zoaVar = this.L0) != null) {
            zoaVar.h(null, i, zoaVar.Q.get(i));
        }
    }

    @Override
    public final void k(xh3 xh3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(xh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            ukb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = xh3Var.getDialogId();
            ueb a = ueb.a((ye9) xh3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = am.M(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public boolean k0() {
        return false;
    }

    public final void k1(float f, int i) {
        int i2;
        zoa zoaVar = this.L0;
        if (zoaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            zoaVar.j(f, i2);
        }
        doa doaVar = this.c0;
        if (doaVar != null) {
            brc brcVar = doaVar.b;
            if (x0(i)) {
                brcVar.h(f, x1(i));
            } else if (i == 8) {
                brcVar.h(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof dk5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i < ypaVarArr.length) {
                ypa ypaVar = ypaVarArr[i];
                if (ypaVar.F != 7 || ypaVar.h.getAdapter() == null || ypaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    qpa qpaVar = this.d0;
                    qpaVar.d = chatFull;
                    qpaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < ypaVarArr.length; i2++) {
                    ypa ypaVar2 = ypaVarArr[i2];
                    if (ypaVar2.F == 7 && ypaVar2.h.getAdapter() != null) {
                        am.s2(ypaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        ca9 ca9Var = this.v0;
        if (ca9Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && ca9Var.getAnimatedDrawable().b0 < 20) {
                ca9Var.getAnimatedDrawable().L(0);
            } else {
                z99 animatedDrawable = ca9Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            ca9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        ypa[] ypaVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            if (aoaVar.N != i2 || aoaVar.O != i3) {
                aoaVar.N = i2;
                aoaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                aoaVar.setClipChildren(z);
                ds0 ds0Var = aoaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ds0Var.setClipChildren(z3);
                aoaVar.q();
            }
            K1();
        }
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null) {
                ypaVar.setClipChildren(false);
                M1(ypaVar);
                setPageOverscan(ypaVar.h);
                setPageOverscan(ypaVar.n);
                int paddingTop = ypaVar.h.getPaddingTop();
                hoa hoaVar = ypaVar.h;
                int paddingLeft = hoaVar.getPaddingLeft();
                hoa hoaVar2 = ypaVar.h;
                int V = V(ypaVar.F);
                hoaVar2.i3 = V;
                int paddingRight = ypaVar.h.getPaddingRight();
                hoa hoaVar3 = ypaVar.h;
                int U = U(w0());
                hoaVar3.j3 = U;
                hoaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - ypaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    am.K(ypaVar.h, new gna(ypaVar, paddingTop2, (byte) 1));
                }
                ypaVar.w.setPadding(0, i, 0, i4);
                kpa kpaVar = this.W;
                if (kpaVar != null && kpaVar.getParent() == ypaVar) {
                    o1(am.M(56.0f) + i, kpaVar);
                }
                zna znaVar = this.a0;
                if (znaVar != null && znaVar.getParent() == ypaVar) {
                    o1(i, znaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        ypa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            xpa xpaVar = R.n;
            if (m0) {
                xpaVar.setAdapter(B1(this.s1));
            } else {
                xpaVar.setAdapter(this.L);
            }
            xpa xpaVar2 = R.n;
            int paddingLeft = xpaVar2.getPaddingLeft();
            xpa xpaVar3 = R.n;
            int V = V(R.F);
            xpaVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            xpa xpaVar4 = R.n;
            int U = U(w0());
            xpaVar4.j3 = U;
            xpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                ypa[] ypaVarArr = this.n0;
                if (i3 >= ypaVarArr.length) {
                    break;
                }
                ypa ypaVar = ypaVarArr[i3];
                if (ypaVar != null && ((i2 = ypaVar.F) == 0 || m0(i2))) {
                    am.Y3(ypaVarArr[i3].h);
                }
                i3++;
            }
            this.r1 = true;
            if (this.s1 == 0) {
                this.w1[0].g(true);
            }
            this.q1 = 0.0f;
            i1();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.M1.d();
            ofFloat.addUpdateListener(new yoa(this, R, (byte) 1));
            ofFloat.addListener(new ux0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(r63.f);
            ofFloat.setStartDelay(100L);
            ofFloat.setDuration(350L);
            ofFloat.start();
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(int i, boolean z) {
        this.D0.a(i, z);
        qta qtaVar = this.I;
        if (qtaVar != null) {
            qtaVar.Z(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = li7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i < ypaVarArr.length) {
                hoa hoaVar = ypaVarArr[i].h;
                if (hoaVar != null) {
                    hoaVar.getViewTreeObserver().addOnPreDrawListener(new fpa(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!E() && !this.L0.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        era eraVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        spa spaVar = this.G1;
        if (spaVar.d() != null) {
            i3 = spaVar.d().getHeight();
        } else {
            i3 = 0;
        }
        if (i3 == 0) {
            i3 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, i3);
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = this.getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt instanceof ypa) {
                    eraVar = this;
                    i4 = i;
                    eraVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    hoa hoaVar = ((ypa) childAt).h;
                    hoaVar.setPadding(0, hoaVar.g3, 0, hoaVar.h3);
                } else {
                    eraVar = this;
                    i4 = i;
                    i5 = i2;
                    eraVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = eraVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                eraVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = eraVar;
            i = i4;
            i2 = i5;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int i2;
        boolean z3 = false;
        if (!this.R1) {
            e eVar = this.y1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !E() && !this.a) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.E1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    xl5 xl5Var = this.H1;
                    if (xl5Var != null) {
                        xl5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= am.M(90.0f) + this.i2) {
                        this.z1 = motionEvent.getPointerId(0);
                        this.B1 = true;
                        this.C1 = (int) motionEvent.getX();
                        this.D1 = (int) motionEvent.getY();
                        this.E1.clear();
                        return this.A1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.z1) {
                    int x = (int) (motionEvent.getX() - this.C1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.D1);
                    boolean z4 = this.A1;
                    ypa[] ypaVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            ypaVarArr[0].setTranslationX(0.0f);
                            ypa ypaVar = ypaVarArr[1];
                            if (this.k1) {
                                i2 = ypaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -ypaVarArr[0].getMeasuredWidth();
                            }
                            ypaVar.setTranslationX(i2);
                            k1(0.0f, ypaVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= am.c1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z3 = true;
                            }
                            f1(motionEvent, z3);
                        }
                    } else if (this.A1) {
                        ypaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            ypaVarArr[1].setTranslationX(x - ypaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / ypaVarArr[0].getMeasuredWidth();
                        if (!r()) {
                            this.r0 = 0.0f;
                        } else {
                            this.r0 = X(abs2);
                            P1(abs2);
                            float W = W(abs2);
                            this.s0 = W;
                            if (W != 0.0f && r() && !n0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.u0.setVisibility(i);
                        }
                        L1(false);
                        k1(abs2, ypaVarArr[1].F);
                        X0(getTabProgress());
                        W0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.z1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    w1(motionEvent);
                }
                return this.A1;
            }
        }
        return false;
    }

    public final void p() {
        int i = this.i2;
        int i2 = this.u2;
        o1((am.M(6.666f) + i) - B2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(am.M(52.0f) + i + i2, this.N0);
        o1(am.M(4.0f) + i + i2, this.M0);
        o1(am.M(48.0f) + i + i2, this.c0);
        if (this.q2 != i2) {
            this.q2 = i2;
            Runnable runnable = this.p2;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean p0() {
        e eVar;
        if (this.g1 != null && (eVar = this.y1) != null) {
            return ve2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public void p1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            qta qtaVar = this.I;
            if (qtaVar != null) {
                if (z) {
                    R1();
                    qtaVar.g0();
                } else {
                    qtaVar.L();
                }
                C(true, true);
                return;
            }
            AnimatorSet animatorSet = this.T1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.E0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.T1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.T1.setDuration(180L);
            this.T1.addListener(new z8a((byte) 2, this, z));
            this.T1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean q() {
        boolean o0 = o0();
        long j = this.m1;
        e eVar = this.y1;
        if (o0) {
            TLRPC.User X1 = li7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            if (X1 == null || !X1.bot || !X1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!w0()) {
            if (eVar == null || !eVar.getMessagesController().O1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean q0() {
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i >= ypaVarArr.length) {
                return false;
            }
            ypa ypaVar = ypaVarArr[i];
            if (ypaVar != null) {
                hoa hoaVar = ypaVar.h;
                if (hoaVar == null || !hoaVar.e0()) {
                    xpa xpaVar = ypaVarArr[i].n;
                    if (xpaVar != null && xpaVar.e0()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            i++;
        }
    }

    public boolean r() {
        return !(this instanceof dk5);
    }

    public final boolean r0() {
        if (!s0()) {
            int closestTab = getClosestTab();
            if (q() && this.F1) {
                if (closestTab == 8 || closestTab == 13 || x0(closestTab)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void r1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.r1(int, boolean):void");
    }

    public final boolean s0() {
        aoa aoaVar = this.b0;
        if (aoaVar == null || !aoaVar.h()) {
            doa doaVar = this.c0;
            if (doaVar != null && doaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        doa doaVar = this.c0;
        if (x1 != i) {
            if (doaVar != null) {
                doaVar.b.f(i, doaVar.d.i(i));
                return;
            }
            return;
        }
        doaVar.setReorderingAlbums(true);
        dra y1 = y1(i);
        cra craVar = y1.c;
        ypa R = R(y1.a);
        if (R == null) {
            return;
        }
        hoa hoaVar = R.h;
        for (int i2 = 0; i2 < hoaVar.getChildCount(); i2++) {
            View childAt = hoaVar.getChildAt(i2);
            if (childAt instanceof hra) {
                ((hra) childAt).l(true, true);
            }
        }
        if (craVar != null) {
            if (!craVar.y) {
                craVar.y = true;
            }
            this.N1 = craVar.P();
        }
        L1(true);
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.g1;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.g1 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.f1 == 0) {
                this.f1 = -j;
                int i2 = 0;
                while (true) {
                    tqa[] tqaVarArr = this.w1;
                    if (i2 >= tqaVarArr.length) {
                        break;
                    }
                    if (tqaVarArr[i2].b[1].size() == 0) {
                        tqa tqaVar = tqaVarArr[i2];
                        tqaVar.j[1] = this.g1.migrated_from_max_id;
                        tqaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            zoa zoaVar = this.L0;
            if (zoaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                zoaVar.setInitialTabId(i);
            }
            S1(true);
            E1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.G == 0) {
            this.a1[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(xl5 xl5Var) {
        this.H1 = xl5Var;
    }

    public void setMergeDialogId(long j) {
        this.f1 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.a1;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            }
            i++;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        S1(true);
        z();
        if (iArr2[0] >= 0) {
            K0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.p2 = runnable;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.Q1 = i2;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i6 >= ypaVarArr.length) {
                break;
            }
            ypaVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        dm3 dm3Var = this.S0;
        if (dm3Var != null) {
            if (dm3Var != null) {
                dm3Var.setTranslationY(this.Q1);
            }
        } else {
            voa voaVar = this.U0;
            if (voaVar != null) {
                voaVar.setTranslationY(am.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        mm1 mm1Var = this.N0;
        if (mm1Var.getTag() == null) {
            i5 = -am.M(48.0f);
        }
        mm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(dqa dqaVar) {
        ypa[] ypaVarArr;
        this.e2 = dqaVar;
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null) {
                M1(ypaVar);
                ypaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(y35 y35Var) {
        ypa[] ypaVarArr;
        this.m2 = y35Var;
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            aoaVar.setGlassEngine(y35Var);
        }
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null) {
                ypaVar.h.setCaptureSectionsDecoratorAllowed(true);
                y35Var.b(ypaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            ypa[] ypaVarArr = this.n0;
            if (ypaVarArr != null) {
                for (ypa ypaVar : ypaVarArr) {
                    if (ypaVar != null) {
                        hoa hoaVar = ypaVar.h;
                        int paddingLeft = hoaVar.getPaddingLeft();
                        hoa hoaVar2 = ypaVar.h;
                        int i2 = hoaVar2.g3;
                        int paddingRight = hoaVar2.getPaddingRight();
                        hoa hoaVar3 = ypaVar.h;
                        int U = U(w0());
                        hoaVar3.j3 = U;
                        hoaVar.setPadding(paddingLeft, i2, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.l2 != i) {
            this.l2 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.d != z) {
            this.d = z;
            int i = 0;
            while (true) {
                ypa[] ypaVarArr = this.n0;
                if (i < ypaVarArr.length) {
                    I1(ypaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.h1;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = userFull;
        S1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            j1(8);
        }
    }

    public void setVisibleHeight(int i) {
        boolean z;
        int i2;
        float f;
        int M;
        this.S1 = i;
        int i3 = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i3 >= ypaVarArr.length) {
                break;
            }
            toa toaVar = ypaVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            ypa ypaVar = ypaVarArr[i3];
            toa toaVar2 = ypaVar.w;
            int i4 = ypaVar.F;
            if (i4 != 8 && !x0(i4)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = am.M(48.0f) + this.i2;
            if (z) {
                i2 = am.M(42.0f);
            } else {
                i2 = 0;
            }
            int M3 = am.M(12.0f) + M2 + i2;
            if (toaVar2.a.getMeasuredHeight() > 0) {
                M = toaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = am.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, am.M(30.0f) + (((M3 << 1) + M) - (toaVar2.getPaddingTop() - toaVar2.getPaddingBottom()))))) / 2.0f;
            toaVar.setTranslationY(f2);
            ypaVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        zna znaVar = this.a0;
        if (znaVar != null) {
            znaVar.setVisibleHeight(i);
        }
        aoa aoaVar = this.b0;
        if (aoaVar != null) {
            aoaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        ypa ypaVar;
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null) {
            boolean m0 = m0(ypaVar.F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0(int i) {
        if (i == 7) {
            return this.G1.Y();
        }
        if (!u0() && i != 0 && !m0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void t1(boolean z) {
        ypa[] ypaVarArr;
        ypa ypaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                ypaVarArr = this.n0;
                if (i < ypaVarArr.length) {
                    int i2 = ypaVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    ypaVar = null;
                    break;
                }
            }
            ypaVar = ypaVarArr[i];
            if (ypaVar != null) {
                int i3 = ypaVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        ypaVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        xpa xpaVar = ypaVar.n;
                        if (m02) {
                            xpaVar.setAdapter(B1(this.s1));
                        } else {
                            xpaVar.setAdapter(this.L);
                        }
                        xpa xpaVar2 = ypaVar.n;
                        xpaVar2.setPadding(xpaVar2.getPaddingLeft(), V(this.s1), ypaVar.n.getPaddingRight(), U(w0()));
                        ypaVar.r.x1(T);
                        ypaVar.n.c0();
                        ypaVar.r.O = new xoa(this, ypaVar, (byte) 0);
                        am.Y3(ypaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (ypa ypaVar2 : ypaVarArr) {
                                if (ypaVar2.F == this.s1) {
                                    ypaVar2.r.g1(this.s, this.w - ypaVar2.n.getPaddingTop());
                                }
                            }
                            return;
                        }
                        i1();
                    }
                }
            }
        }
    }

    public final boolean u() {
        ypa ypaVar;
        ypa[] ypaVarArr = this.n0;
        if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null && (!this.n1 || !m0(ypaVar.F))) {
            boolean m0 = m0(ypaVarArr[0].F);
            int i = this.p1[m0 ? 1 : 0];
            if (i != T(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public boolean u0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = this.n0;
            if (i < ypaVarArr.length) {
                int childCount = ypaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ypaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof zy2) {
                        ImageReceiver photoImage = ((zy2) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.u0 = true;
                            photoImage.w0(false);
                        } else {
                            photoImage.u0 = false;
                            photoImage.x0();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        ypa[] ypaVarArr;
        try {
            this.J1.a(e0(jwb.d6));
            oe0 oe0Var = this.G0;
            if (oe0Var != null) {
                oe0Var.a(e0(jwb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(jwb.y8));
            }
            G1();
            invalidate();
            for (ypa ypaVar : this.n0) {
                if (ypaVar != null && ypaVar.M) {
                    ypaVar.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z3;
        dra y1 = y1(x1(getClosestTab()));
        cra craVar = y1.c;
        if (craVar != null && craVar.s != null) {
            ArrayList P = craVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    craVar.s.C(P, true);
                }
            } else if (z3) {
                craVar.s.C(this.N1, false);
                craVar.f();
            }
        }
        this.N1 = null;
        doa doaVar = this.c0;
        if (z) {
            doaVar.setReorderingAlbums(false);
        } else {
            doaVar.d(false, false);
        }
        ypa R = R(y1.a);
        if (R != null) {
            hoa hoaVar = R.h;
            for (int i = 0; i < hoaVar.getChildCount(); i++) {
                View childAt = hoaVar.getChildAt(i);
                if (childAt instanceof hra) {
                    ((hra) childAt).l(false, true);
                }
            }
        }
        if (craVar != null && craVar.y) {
            craVar.y = false;
        }
    }

    public boolean w0() {
        return false;
    }

    public final void w1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        ypa ypaVar;
        ypa ypaVar2;
        int measuredWidth2;
        ypa ypaVar3;
        ypa ypaVar4;
        boolean z3;
        VelocityTracker velocityTracker = this.E1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.V0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.E1.getXVelocity();
                f2 = this.E1.getYVelocity();
                if (!this.A1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    f1(motionEvent, z3);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.A1) {
                ypa[] ypaVarArr = this.n0;
                float x = ypaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < ypaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new oaa(this, (byte) 7));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ypaVarArr[1], property, ypaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ypaVarArr[1], property, -ypaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = ypaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], property, -ypaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(ypaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ypaVarArr[0], property, ypaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(ypaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (am.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new cpa(this, (byte) 1));
                this.i1.start();
                this.j1 = true;
                this.A1 = false;
                W0();
            } else {
                this.B1 = false;
                setHeaderEnabled(true);
                this.L0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.E1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.E1 = null;
            }
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        ypa[] ypaVarArr;
        ye9 ye9Var;
        zna znaVar;
        kpa kpaVar;
        aoa aoaVar;
        View[] viewPages;
        for (ypa ypaVar : this.n0) {
            if (ypaVar != null && ypaVar.getVisibility() == 0) {
                if (ypaVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (frc.c(ypaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        ypaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (ypaVar.F == 14 && (aoaVar = this.b0) != null && aoaVar.getParent() == ypaVar) {
                    for (View view : aoaVar.h.getViewPages()) {
                        if ((view instanceof z19) && view.getVisibility() == 0) {
                            ya yaVar = ((z19) view).f;
                            em0.a(yaVar, canvas, rectF, yaVar, viewGroup);
                        }
                    }
                } else {
                    if (ypaVar.F == 12 && (kpaVar = this.W) != null && kpaVar.getParent() == ypaVar) {
                        ye9Var = kpaVar.a.A0;
                    } else if (ypaVar.F == 13 && (znaVar = this.a0) != null && znaVar.getParent() == ypaVar) {
                        ye9Var = znaVar.getCurrentListView();
                    } else {
                        ye9Var = ypaVar.h;
                    }
                    if (ye9Var != null && ye9Var.getVisibility() == 0) {
                        em0.a(ye9Var, canvas, rectF, ye9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        dra z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.era.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            aoa aoaVar = this.b0;
            if (aoaVar == null || !aoaVar.h()) {
                doa doaVar = this.c0;
                if ((doaVar == null || !doaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final dra y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        dra draVar = (dra) hashMap.get(valueOf);
        if (draVar == null) {
            dra draVar2 = new dra(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), draVar2);
            this.s2.put(Integer.valueOf(draVar2.a), Integer.valueOf(i));
            return draVar2;
        }
        return draVar;
    }

    public final void z() {
        zoa zoaVar = this.L0;
        if (!zoaVar.e(zoaVar.getCurrentTabId())) {
            int firstTabId = zoaVar.getFirstTabId();
            zoaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        tqa[] tqaVarArr = this.w1;
        tqaVarArr[i].a.clear();
        tqaVarArr[i].b[0].clear();
        tqaVarArr[i].b[1].clear();
        tqa tqaVar = tqaVarArr[i];
        tqaVar.j[0] = i2;
        tqaVar.i[0] = false;
        tqaVar.l = false;
        tqaVar.m = i3;
        tqaVar.n = (tqaVar.e() - i3) - 1;
        tqa tqaVar2 = tqaVarArr[i];
        if (tqaVar2.n < 0) {
            tqaVar2.n = 0;
        }
        tqaVar2.k = i2;
        tqaVar2.o = true;
        tqaVar2.g = false;
        tqaVar2.p++;
        ypa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                ypa[] ypaVarArr = this.n0;
                if (i4 < ypaVarArr.length) {
                    ypa ypaVar = ypaVarArr[i4];
                    if (ypaVar.F == i) {
                        ypaVar.x.g1(Math.min(tqaVarArr[i].e() - 1, tqaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final dra z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (dra) this.r2.get(num);
    }

    public void N0(SparseArray sparseArray) {
    }

    public void O0() {
    }

    public void U0() {
    }

    public void V0(boolean z) {
    }

    public int g1(int i) {
        return i;
    }

    @Override
    public final void o(xh3 xh3Var) {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void v(xh3 xh3Var) {
    }

    @Override
    public final void w(xh3 xh3Var) {
    }
}
