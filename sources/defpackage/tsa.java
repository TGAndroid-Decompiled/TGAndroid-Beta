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
public abstract class tsa extends FrameLayout implements zxb, qv7, gi3, ag9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final ro4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final pe0 G0;
    public final hra G1;
    public final a H;
    public final ArrayList H0;
    public xm5 H1;
    public final eva I;
    public final ArrayList I0;
    public final cyb I1;
    public final lva J;
    public final ArrayList J0;
    public final l55 J1;
    public final yqa K;
    public final ArrayList K0;
    public final s9d K1;
    public final nsa L;
    public final oqa L0;
    public boolean L1;
    public final hsa M;
    public final lqa M0;
    public final qo M1;
    public final gsa N;
    public final lm1 N0;
    public ArrayList N1;
    public final gsa O;
    public AnimatorSet O0;
    public ly8 O1;
    public final gsa P;
    public final roa P0;
    public final hva P1;
    public final csa Q;
    public final ArrayList Q0;
    public int Q1;
    public final ira R;
    public float R0;
    public boolean R1;
    public final gra S;
    public final rm3 S0;
    public int S1;
    public final era T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final esa U;
    public final kqa U0;
    public final SparseArray U1;
    public final fsa V;
    public final int V0;
    public long V1;
    public final zqa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final vqa Y1;
    public ae9 Z0;
    public xfb Z1;
    public boolean a;
    public final npa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final opa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final spa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final fra d0;
    public int d1;
    public int d2;
    public int e;
    public final b16 e0;
    public boolean e1;
    public sra e2;
    public int f;
    public final bra f0;
    public long f1;
    public tm0 f2;
    public final qsa g0;
    public TLRPC.ChatFull g1;
    public tz8 g2;
    public float h;
    public final mpa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final qsa i0;
    public AnimatorSet i1;
    public int i2;
    public final ora j0;
    public boolean j1;
    public int j2;
    public final ora k0;
    public boolean k1;
    public int k2;
    public final ora l0;
    public boolean l1;
    public int l2;
    public final lra m0;
    public final long m1;
    public o45 m2;
    public float n;
    public final nra[] n0;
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
    public final ypa u1;
    public int u2;
    public final jb9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final isa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final lsa x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ui3 z2 = new ui3((byte) 3);
    public static final int A2 = bm.M(7.0f);
    public static final int B2 = bm.M(7.0f) + bm.M(14.0f);

    public tsa(android.content.Context r40, long r41, defpackage.lsa r43, int r44, java.util.ArrayList r45, org.telegram.tgnet.TLRPC.ChatFull r46, org.telegram.tgnet.TLRPC.UserFull r47, int r48, int r49, org.telegram.ui.ActionBar.e r50, defpackage.hra r51, int r52, defpackage.cyb r53, defpackage.tm0 r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.<init>(android.content.Context, long, lsa, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, hra, int, cyb, tm0):void");
    }

    public static wi H(int i, long j, cyb cybVar, Context context) {
        wi wiVar = new wi(context, cybVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747842, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747844, null));
            return wiVar;
        } else if (i == 1) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747803, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747804, null));
            return wiVar;
        } else if (i == 2) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747798, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747799, null));
            return wiVar;
        } else if (i == 3) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747800, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747801, null));
            return wiVar;
        } else if (i == 4) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747805, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747806, null));
            return wiVar;
        } else if (i == 5) {
            if (si3.B(j)) {
                textView.setText(ki6.M0(2131747802, null));
                return wiVar;
            }
            textView.setText(ki6.M0(2131747854, null));
            return wiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ki6.M0(2131747852, null));
            return wiVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return wiVar;
        }
    }

    public static int S(View view) {
        if (view instanceof wsa) {
            return ((wsa) view).getMessageId();
        }
        if (view instanceof loa) {
            return ((loa) view).getMessage().f1();
        }
        if (view instanceof hoa) {
            return ((hoa) view).getMessage().f1();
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

    public static egb b(tsa tsaVar) {
        return tsaVar.getStoriesController();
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
        if (bf2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private qsa getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public egb getStoriesController() {
        return oj7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(nra nraVar, isa[] isaVarArr, boolean z) {
        wy9 wy9Var;
        if (z) {
            if (joa.r1 > 0 && nraVar.G == null && !nraVar.I && nraVar.h.getFastScroll() != null && nraVar.h.getFastScroll().b0 && nraVar.h.getFastScroll().getVisibility() == 0 && isaVarArr[0].e() >= 50) {
                int i = joa.r1;
                int i2 = i - 1;
                if (i != i2) {
                    joa.r1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", joa.r1).apply();
                }
                nraVar.I = true;
                Context context = nraVar.getContext();
                m09 m09Var = new m09(context, (byte) 7);
                TextView textView = new TextView(context);
                jo4.u(14.0f, 2131745042, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = gyb.ag;
                izb.X(textView, i3, null);
                int M = bm.M(6.0f);
                int i4 = gyb.bg;
                ShapeDrawable Y = gyb.Y(M, gyb.v0(null, i4, false));
                ezb M2 = izb.M(i4);
                m09Var.setBackground(Y);
                izb.j(m09Var, Y, M2, null, null);
                m09Var.addView(textView, l3f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(hp2.o(gyb.v0(null, i3, false), 76));
                paint2.setColor(gyb.v0(null, i3, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, bm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                m09Var.addView((View) view, l3f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                nraVar.G = m09Var;
                nraVar.addView(m09Var, l3f.c(-2.0f, -2));
                nraVar.G.setAlpha(0.0f);
                nraVar.G.setScaleX(0.8f);
                nraVar.G.setScaleY(0.8f);
                nraVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                nraVar.invalidate();
                wy9 wy9Var2 = new wy9(nraVar, m09Var, (byte) 27);
                nraVar.H = wy9Var2;
                bm.g3(wy9Var2, 4000L);
            }
        } else if (nraVar.G != null && (wy9Var = nraVar.H) != null) {
            bm.r(wy9Var);
            nraVar.H.run();
            nraVar.H = null;
            nraVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        eva evaVar = this.I;
        if (evaVar != null) {
            evaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(mra mraVar) {
        if (this.h2 && mraVar != null) {
            mraVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mraVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    mraVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        hva hvaVar = this.P1;
        if (hvaVar != null) {
            hvaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new cpa(this, z, (byte) 1)).start();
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

    public final void A(defpackage.nra r35, defpackage.gg9 r36, defpackage.qb6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.A(nra, gg9, qb6):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new kpa(this, (byte) 0));
    }

    public final qsa A1(int i) {
        ssa z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, yfb yfbVar) {
        getStoriesController().b(yfbVar.a, this.m1, storyItem);
        bm.g3(new wy9(this, yfbVar, (byte) 29), 100L);
    }

    public final qsa B1(int i) {
        ssa z1;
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
                if (z4 && s() && (t0(closestTab) || (closestTab == 11 && k0()))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ((lva) t7Var).Y(z5, z);
            }
            lva lvaVar = this.J;
            if (lvaVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                lvaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new wo9(this, storyItem, (byte) 9));
    }

    public final int C1(lg9 lg9Var) {
        if (lg9Var == this.f0) {
            return 8;
        }
        if (lg9Var == this.h0) {
            return 9;
        }
        for (ssa ssaVar : this.r2.values()) {
            if (ssaVar.c == lg9Var) {
                return ssaVar.a;
            }
        }
        return -1;
    }

    public final void D() {
        char c;
        char c2;
        float abs;
        View childAt;
        int T;
        float f;
        float measuredWidth;
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[0];
        if (nraVar != null && nraVarArr[1] != null) {
            float f2 = 0.0f;
            spa spaVar = this.c0;
            if (spaVar != null) {
                if (m0(nraVar.F) && nraVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (nraVarArr[1].getVisibility() == 0) {
                    if (m0(nraVarArr[1].F) && nraVarArr[1].F != 9) {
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
                        measuredWidth = nraVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    spaVar.setTranslationX(measuredWidth);
                } else {
                    spaVar.setTranslationX(nraVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(spaVar.getTranslationX()) / spaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < nraVarArr.length; i++) {
                    if (nraVarArr[i].getVisibility() == 0) {
                        wpa wpaVar = nraVarArr[i].h;
                        if (wpaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = wpaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            T = -1;
                        } else {
                            T = RecyclerView.T(childAt);
                        }
                        if (T == 0) {
                            f = childAt.getY() - wpaVar.getPaddingTop();
                        } else if (wpaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -bm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (nraVarArr[i].getTranslationX() / nraVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / bm.O(48.0f)));
                float U1 = bm.U1(0.9f, 1.0f, l);
                spaVar.setAlpha(l);
                spaVar.setScaleX(U1);
                spaVar.setScaleY(U1);
                spaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            rm3 rm3Var = this.S0;
            if (rm3Var != null) {
                rm3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, v06 v06Var, yfb yfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(yfbVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(yfbVar.a, j, storyItem);
            a0 = ki6.a0(null, null, 2131744291, yfbVar.b);
        } else {
            egb storiesController = getStoriesController();
            int i = yfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ki6.a0(null, null, 2131744051, yfbVar.b);
        }
        m41.b0(this.y1).Q(2131623990, 36, bm.V2(a0)).j();
        v06Var.v();
    }

    public final int D1(lg9 lg9Var) {
        if (lg9Var == this.g0) {
            return 8;
        }
        if (lg9Var == this.i0) {
            return 9;
        }
        for (ssa ssaVar : this.r2.values()) {
            if (ssaVar.d == lg9Var) {
                return ssaVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        nra[] nraVarArr;
        nra[] nraVarArr2;
        t7 t7Var;
        zg9 zg9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        zg9 zg9Var2;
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
        zg9 zg9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        zg9 zg9Var4;
        opa opaVar = this.b0;
        if (opaVar != null) {
            opaVar.j();
        }
        int i13 = 0;
        while (true) {
            nraVarArr = this.n0;
            if (i13 >= nraVarArr.length) {
                break;
            }
            nraVarArr[i13].h.H0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        lg9 adapter = nraVarArr[z ? 1 : 0].h.getAdapter();
        lg9 lg9Var = this.f0;
        b16 b16Var = this.e0;
        if (adapter == lg9Var) {
            b16Var.h(null);
        }
        boolean z13 = this.Y0;
        eva evaVar = this.I;
        hra hraVar = this.G1;
        a aVar = this.H;
        String str = "";
        csa csaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            nra nraVar = nraVarArr[z ? 1 : 0];
            if (nraVar.f == null) {
                nraVar.f = new zg9();
            }
            nra nraVar2 = nraVarArr[z ? 1 : 0];
            zg9 zg9Var5 = nraVar2.f;
            fsa fsaVar = this.V;
            lra lraVar = this.m0;
            ora oraVar = this.k0;
            ora oraVar2 = this.l0;
            ora oraVar3 = this.j0;
            if (z) {
                int i15 = nraVar2.F;
                if (i15 != 0) {
                    zg9Var4 = zg9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || hraVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = nraVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (oraVar3 != null) {
                                oraVar3.G(str2, false);
                                if (adapter != oraVar3) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(oraVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (oraVar2 != null) {
                                oraVar2.G(str2, false);
                                if (adapter != oraVar2) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(oraVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (oraVar != null) {
                                oraVar.G(str2, false);
                                if (adapter != oraVar) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(oraVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (lraVar != null) {
                                lraVar.F(str2, false);
                                if (adapter != lraVar) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (fsaVar != null) {
                                fsaVar.E(this.Z0, str2);
                                if (adapter != fsaVar) {
                                    h1(adapter);
                                    nraVarArr[z ? 1 : 0].h.setAdapter(fsaVar);
                                }
                            }
                        } else if (i16 == 15 && csaVar != null && adapter != csaVar) {
                            h1(adapter);
                            wpa wpaVar = nraVarArr[z ? 1 : 0].h;
                            csaVar.r = wpaVar;
                            wpaVar.setAdapter(csaVar);
                        }
                    }
                }
                this.Y0 = false;
                lqa lqaVar = this.M0;
                if (lqaVar != null) {
                    lqaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            zg9Var4 = zg9Var5;
            if (nraVar2.h != null) {
                int i17 = nraVar2.F;
                if (i17 == 1) {
                    if (adapter != oraVar3) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(oraVar3);
                    }
                    oraVar3.f();
                } else if (i17 == 3) {
                    if (adapter != oraVar2) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(oraVar2);
                    }
                    oraVar2.f();
                } else if (i17 == 4) {
                    if (adapter != oraVar) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(oraVar);
                    }
                    oraVar.f();
                } else if (i17 == 7) {
                    if (adapter != lraVar) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(lraVar);
                    }
                    lraVar.f();
                } else if (i17 == 11) {
                    if (adapter != fsaVar) {
                        h1(adapter);
                        nraVarArr[z ? 1 : 0].h.setAdapter(fsaVar);
                    }
                    fsaVar.f();
                }
            }
            nraVarArr2 = nraVarArr;
            t7Var = t7Var2;
            zg9Var3 = zg9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            nra nraVar3 = nraVarArr[z ? 1 : 0];
            if (nraVar3.e == null) {
                nraVar3.e = new zg9();
            }
            nra nraVar4 = nraVarArr[z ? 1 : 0];
            zg9 zg9Var6 = nraVar4.e;
            nraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = nraVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = bm.M(M0());
            }
            wpa wpaVar2 = nraVarArr[z ? 1 : 0].h;
            int paddingLeft = wpaVar2.getPaddingLeft();
            nra nraVar5 = nraVarArr[z ? 1 : 0];
            nraVarArr2 = nraVarArr;
            wpa wpaVar3 = nraVar5.h;
            int V = V(nraVar5.F);
            wpaVar3.i3 = V;
            int paddingRight = nraVarArr2[z ? 1 : 0].h.getPaddingRight();
            wpa wpaVar4 = nraVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            wpaVar4.j3 = U;
            wpaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = nraVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            lg9 lg9Var2 = this.N;
            gra graVar = this.S;
            esa esaVar = this.U;
            View view = this.a0;
            zqa zqaVar = this.W;
            t7Var = t7Var2;
            isa[] isaVarArr = this.w1;
            if (i19 == 0) {
                lg9 lg9Var3 = this.K;
                if (adapter != lg9Var3) {
                    h1(adapter);
                    nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var3);
                }
                int i20 = -bm.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                isa isaVar = isaVarArr[0];
                if (isaVar.h && !isaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                nraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                zg9Var = isaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    isa isaVar2 = isaVarArr[1];
                    if (isaVar2.h && !isaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != lg9Var2) {
                        h1(adapter);
                        nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var2);
                    }
                } else if (i19 == 2) {
                    isa isaVar3 = isaVarArr[2];
                    if (isaVar3.h && !isaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lg9 lg9Var4 = this.O;
                    if (adapter != lg9Var4) {
                        h1(adapter);
                        nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        lg9 lg9Var5 = this.M;
                        if (adapter != lg9Var5) {
                            h1(adapter);
                            nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var5);
                        }
                    } else if (i19 == 4) {
                        isa isaVar4 = isaVarArr[4];
                        if (isaVar4.h && !isaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        lg9 lg9Var6 = this.P;
                        if (adapter != lg9Var6) {
                            h1(adapter);
                            nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            lg9 lg9Var7 = this.R;
                            if (adapter != lg9Var7) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != csaVar) {
                                h1(adapter);
                                wpa wpaVar5 = nraVarArr2[z ? 1 : 0].h;
                                csaVar.r = wpaVar5;
                                wpaVar5.setAdapter(csaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != graVar) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(graVar);
                            }
                        } else if (i19 == 7) {
                            lg9 lg9Var8 = this.d0;
                            if (adapter != lg9Var8) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var8);
                            }
                        } else if (m0(i19)) {
                            lg9 A1 = A1(nraVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                nraVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                nraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            nra nraVar6 = nraVarArr2[z ? 1 : 0];
                            if (nraVar6.F != 9) {
                                b16Var.h(nraVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = nraVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                lg9 lg9Var9 = this.T;
                                if (adapter != lg9Var9) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(lg9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != esaVar) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(esaVar);
                                    b16 b16Var2 = esaVar.w;
                                    wpa wpaVar6 = nraVarArr2[z ? 1 : 0].h;
                                    esaVar.s = wpaVar6;
                                    b16Var2.h(wpaVar6);
                                }
                                zg9Var = esaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (zqaVar.getParent() != nraVarArr2[z ? 1 : 0]) {
                                    bm.E2(zqaVar);
                                    nraVarArr2[z ? 1 : 0].addView(zqaVar, l3f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, zqaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != nraVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    nraVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    nraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (opaVar != null && opaVar.getParent() != nraVarArr2[z ? 1 : 0]) {
                                    bm.E2(opaVar);
                                    nraVarArr2[z ? 1 : 0].addView(opaVar);
                                    nraVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        zg9Var = zg9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    zg9Var = zg9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                zg9Var = zg9Var6;
                z3 = true;
            }
            N1(nraVarArr2[z ? 1 : 0]);
            if (z3) {
                nraVarArr2[z ? 1 : 0].h.setSections(false);
                zg9Var2 = zg9Var;
            } else {
                wpa wpaVar7 = nraVarArr2[z ? 1 : 0].h;
                wpaVar7.getClass();
                zg9Var2 = zg9Var;
                izb.l(wpaVar7, 20, gyb.c6, wpaVar7.o2);
                wpaVar7.U2 = false;
                wpaVar7.I2 = null;
                wpaVar7.J2 = null;
                wpaVar7.M2 = 0.0f;
                wpaVar7.N2 = null;
                wpaVar7.O2 = null;
                wpaVar7.K2 = null;
                sf9 sf9Var = wpaVar7.H2;
                if (sf9Var != null) {
                    wpaVar7.u0(sf9Var);
                    wpaVar7.H2 = null;
                }
                jl0 jl0Var = wpaVar7.S2;
                if (jl0Var != null) {
                    wpaVar7.u0(jl0Var);
                    wpaVar7.S2 = null;
                }
            }
            M1(nraVarArr2[z ? 1 : 0]);
            nra nraVar7 = nraVarArr2[z ? 1 : 0];
            int i22 = nraVar7.F;
            wpa wpaVar8 = nraVar7.h;
            if (i22 == 11) {
                wpaVar8.setItemAnimator(nraVar7.d);
            } else {
                wpaVar8.setItemAnimator(null);
                if (esaVar != null && nraVarArr2[z ? 1 : 0].h == esaVar.s) {
                    b16 b16Var3 = esaVar.w;
                    esaVar.s = null;
                    b16Var3.h(null);
                }
            }
            if (zqaVar != null && nraVarArr2[z ? 1 : 0].F != 12 && zqaVar.getParent() == nraVarArr2[z ? 1 : 0]) {
                zqaVar.a.onRemoveFromParent();
                nraVarArr2[z ? 1 : 0].removeView(zqaVar);
            }
            if (view != null && nraVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                nra nraVar8 = nraVarArr2[z ? 1 : 0];
                if (parent == nraVar8) {
                    nraVar8.removeView(view);
                }
            }
            if (opaVar != null && nraVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = opaVar.getParent();
                nra nraVar9 = nraVarArr2[z ? 1 : 0];
                if (parent2 == nraVar9) {
                    nraVar9.removeView(opaVar);
                }
            }
            int i23 = nraVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = nraVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || hraVar.Y()) && (i9 = nraVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (evaVar != null) {
                            z10 = evaVar.N;
                        } else {
                            z10 = aVar.o0;
                        }
                        if (!z10) {
                            if (s()) {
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
                        if (s()) {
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
            int i24 = nraVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!graVar.e && !graVar.h && graVar.d.isEmpty()) {
                    graVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    qsa A12 = A1(nraVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        xfb xfbVar = A12.s;
                        A12.Q();
                        iqa iqaVar = nraVarArr2[z ? 1 : 0].w;
                        if (xfbVar != null && (xfbVar.k() || (f0() && xfbVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        iqaVar.e(z6, z);
                        if (xfbVar != null && xfbVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = nraVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        isa isaVar5 = isaVarArr[i25];
                        if (!isaVar5.g && !isaVar5.i[0] && isaVar5.a.isEmpty()) {
                            isaVarArr[i25].g = true;
                            lg9Var2.f();
                            if (i25 == 0) {
                                byte b = isaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), isaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), isaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = nraVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                nra nraVar10 = nraVarArr2[z ? 1 : 0];
                if (nraVar10.F == 9) {
                    if (v0()) {
                        nraVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        nraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        nraVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        nraVarArr2[z ? 1 : 0].w.setStickerType(11);
                        nraVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        nraVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    nraVarArr2[z ? 1 : 0].w.d.setText(ki6.M0(2131747892, null));
                    id6 id6Var = nraVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = ki6.M0(2131747893, null);
                    }
                    id6Var.setText(str);
                    i3 = 4;
                    nraVarArr2[z ? 1 : 0].w.f.setOnClickListener(new soa(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    nraVar10.w.b.setVisibility(0);
                    nraVarArr2[z ? 1 : 0].w.setStickerType(1);
                    nraVarArr2[z ? 1 : 0].w.d.setText(ki6.M0(2131747813, null));
                    nraVarArr2[z ? 1 : 0].w.e.setText(ki6.M0(2131745447, null));
                    i5 = 8;
                    nraVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                nra nraVar11 = nraVarArr2[z ? 1 : 0];
                iqa iqaVar2 = nraVar11.w;
                boolean x0 = x0(nraVar11.F);
                int x1 = x1(nraVarArr2[z ? 1 : 0].F);
                mf0 mf0Var = iqaVar2.b;
                o61 o61Var = iqaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                mf0Var.setVisibility(i4);
                if (x0) {
                    o61Var.setVisibility(0);
                    o61Var.h(ki6.M0(2131744365, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    o61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    iqaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    o61Var.setVisibility(i6);
                    o61Var.h(g(), false);
                }
                nza nzaVar = iqaVar2.d;
                if (x0) {
                    nzaVar.setText(ki6.M0(2131744343, null));
                    iqaVar2.e.setText(ki6.M0(2131744344, null));
                } else {
                    if (!u0()) {
                        if (w0()) {
                            i7 = 2131747822;
                        } else {
                            i7 = 2131747793;
                        }
                    } else {
                        i7 = 2131747850;
                    }
                    nzaVar.setText(ki6.M0(i7, null));
                    id6 id6Var2 = iqaVar2.e;
                    if (w0()) {
                        str = ki6.M0(2131747794, null);
                    }
                    id6Var2.setText(str);
                }
                o61Var.setOnClickListener(new t29(this, x0, x1, (byte) 1));
            }
            z8 = false;
            nraVarArr2[z ? 1 : 0].h.setVisibility(0);
            zg9Var3 = zg9Var2;
        }
        int i27 = i14;
        nra nraVar12 = nraVarArr2[z ? 1 : 0];
        nraVar12.b = z5;
        I1(nraVar12, z8);
        nraVarArr2[z ? 1 : 0].x.x1(i27);
        nraVarArr2[z ? 1 : 0].h.d0();
        if (zg9Var3 != null) {
            nraVarArr2[z ? 1 : 0].h.setRecycledViewPool(zg9Var3);
            nraVarArr2[z ? 1 : 0].n.setRecycledViewPool(zg9Var3);
        }
        if (this.A0 == 2) {
            if (evaVar != null) {
                z12 = evaVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (evaVar != null) {
                    evaVar.x(true);
                } else {
                    aVar.r(true);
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
        npa npaVar = this.a0;
        if (npaVar != null) {
            npaVar.h();
            npaVar.j();
        }
        p1(false);
        O1(z);
        esa esaVar = this.U;
        if (esaVar != null) {
            esaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        ly8 ly8Var = new ly8(this, i, storyItem, (byte) 11);
        egb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(2131623980, bm.V2(ki6.G(1, "StoryRemovedFromAlbumTitle", str)), ki6.M0(2131743443, null), ly8Var).j();
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.L1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.v1;
            this.v1 = f;
            bm.D3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 G(Context context, int i, int i2, String str) {
        t7 t7Var;
        eva evaVar = this.I;
        if (evaVar != null) {
            t7Var = evaVar.A().a(i, i2);
        } else {
            int i3 = gyb.t8;
            int e0 = e0(i3);
            int i4 = gyb.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            jb9 iconView = t7Var2.getIconView();
            cyb cybVar = this.I1;
            if (iconView != null) {
                izb.s(t7Var2.getIconView(), i4, cybVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                ezb M = izb.M(i3);
                t7Var2.setBackground(background);
                izb.j(t7Var2, background, null, M, cybVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(2131623980, 5000, ki6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(gyb.s8);
                int e02 = e0(gyb.t8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                gyb.F1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new roa(this, (byte) 14));
            return;
        }
        yqa yqaVar = this.K;
        if (yqaVar != null) {
            yqaVar.f();
        }
        gsa gsaVar = this.N;
        if (gsaVar != null) {
            gsaVar.f();
        }
        gsa gsaVar2 = this.O;
        if (gsaVar2 != null) {
            gsaVar2.f();
        }
        hsa hsaVar = this.M;
        if (hsaVar != null) {
            hsaVar.X(false);
        }
        gsa gsaVar3 = this.P;
        if (gsaVar3 != null) {
            gsaVar3.f();
        }
        csa csaVar = this.Q;
        if (csaVar != null) {
            csaVar.f();
        }
        ira iraVar = this.R;
        if (iraVar != null) {
            iraVar.f();
        }
        bra braVar = this.f0;
        if (braVar != null) {
            braVar.f();
        }
        for (ssa ssaVar : this.r2.values()) {
            ssaVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof dl5;
    }

    public final void I0(int i, long j) {
        tfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = oj7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((yfb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(nra nraVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (nraVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        nf9 fastScroll = nraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = nraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            nraVar.c.cancel();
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
                nraVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new gj4(fastScroll));
            nraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        opa opaVar = this.b0;
        if (opaVar != null && opaVar.h()) {
            i39 currentPage = opaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            opaVar.m(false, false);
        }
        spa spaVar = this.c0;
        if (spaVar != null && spaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        tfb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((yfb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = oj7.s1(i2).j1(A.b);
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
                int i = gyb.t8;
                zv9 c0 = gyb.c0(e0(i), 5, -1);
                ezb M = izb.M(i);
                t7Var.setBackground(c0);
                izb.j(t7Var, c0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        nra[] nraVarArr = this.n0;
        motionEvent.offsetLocation(x - nraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - nraVarArr[0].getY()) - nraVarArr[0].h.getFastScroll().getY());
        return nraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                isa[] isaVarArr = this.w1;
                if (!isaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!si3.B(j2)) {
                        isaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = isaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new cu6(this, isaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        opa opaVar = this.b0;
        if (opaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            rm3 rm3Var = this.S0;
            if (rm3Var != null) {
                i = (int) rm3Var.c(bm.M(7.0f));
            } else {
                i = 0;
            }
            opaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        isa[] isaVarArr = this.x1.n;
        if (isaVarArr == null) {
            return false;
        }
        isa[] isaVarArr2 = this.w1;
        if (i == 0) {
            isa isaVar = isaVarArr2[i];
            if (!isaVar.h) {
                int[] iArr = isaVar.f;
                int[] iArr2 = isaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = isaVarArr2[i].f;
            int[] iArr4 = isaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        isaVarArr2[i].a.addAll(isaVarArr[i].a);
        isaVarArr2[i].c.addAll(isaVarArr[i].c);
        for (Map.Entry entry : isaVarArr[i].d.entrySet()) {
            isaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            isaVarArr2[i].b[i2] = isaVarArr[i].b[i2].clone();
            isa isaVar2 = isaVarArr2[i];
            int[] iArr5 = isaVar2.j;
            isa isaVar3 = isaVarArr[i];
            iArr5[i2] = isaVar3.j[i2];
            isaVar2.i[i2] = isaVar3.i[i2];
        }
        isaVarArr2[i].e.addAll(isaVarArr[i].e);
        return !isaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        isa[] isaVarArr = this.w1;
        if (i == 0) {
            byte b = isaVarArr[0].q;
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
        isaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, isaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), isaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        opa opaVar;
        spa spaVar;
        boolean z3 = true;
        C(true, true);
        jb9 jb9Var = this.v0;
        if (jb9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((opaVar = this.b0) == null || !opaVar.h()) && ((spaVar = this.c0) == null || !spaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        jb9Var.setAlpha(f);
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

    public final boolean M(int i, rra rraVar) {
        final ?? r14;
        rra rraVar2;
        rra rraVar3;
        boolean z;
        boolean z3;
        xfb xfbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        npa npaVar;
        ?? r13;
        int i2;
        x6b x6bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        rra rraVar4;
        c8 c8Var2;
        c8 c8Var3;
        ssa z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        oj7 s1 = oj7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            rraVar.e2(2131231771, new woa(this, i3, (byte) 0), ki6.M0(2131744358, null), false, true);
            h(rraVar, eVar, this.m1, i3);
            rraVar.e2(2131232808, new woa(this, i3, (byte) 2), ki6.M0(2131744350, null), false, true);
            rraVar.e2(2131232118, new woa(this, i3, (byte) 3), ki6.M0(2131744356, null), true, true);
            rraVar.w0();
            i(rraVar);
            return true;
        }
        if (i == 14) {
            opa opaVar = this.b0;
            if (opaVar != null) {
                i39 currentPage = opaVar.getCurrentPage();
                if (currentPage == null) {
                    x6bVar = null;
                } else {
                    x6bVar = currentPage.e;
                }
                if (x6bVar != null) {
                    long j2 = opaVar.c;
                    int i4 = opaVar.b;
                    if (j2 == ilc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = bf2.w(5, oj7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!x6bVar.c) {
                        str = 0;
                        c8Var = rraVar.e2(2131231898, new wy9(x6bVar, runnableArr, (byte) 28), ki6.M0(2131750146, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (opaVar.b()) {
                        rraVar.e2(2131231833, new roa(this, (byte) 12), ki6.M0(2131750047, str), false, true);
                        z4 = true;
                    }
                    if (opaVar.e.h()) {
                        if (x6bVar.i().isEmpty() && !currentPage.d) {
                            rraVar4 = rraVar;
                        } else {
                            rraVar.e2(2131232808, new roa(this, (byte) 13), ki6.M0(2131749981, str), false, true);
                            rraVar4 = rraVar;
                        }
                        z4 = true;
                    } else {
                        rraVar4 = rraVar;
                    }
                    if (z4) {
                        rraVar4.w0();
                    }
                    c8 B0 = rraVar4.B0(ki6.M0(2131750144, str));
                    c8 B02 = rraVar4.B0(ki6.M0(2131750148, str));
                    c8 B03 = rraVar4.B0(ki6.M0(2131750143, str));
                    c8 B04 = rraVar4.B0(ki6.M0(2131750145, str));
                    if (w) {
                        rraVar4.w0();
                        c8 B05 = rraVar4.B0(ki6.M0(2131750150, str));
                        c8Var3 = rraVar4.B0(ki6.M0(2131750149, str));
                        c8Var2 = B05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    x6b x6bVar2 = x6bVar;
                    gba gbaVar = new gba(c8Var, x6bVar2, B0, B02, B03, B04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = gbaVar;
                    gbaVar.run();
                    m39.l(B0, x6bVar2, runnableArr[0], 1);
                    m39.l(B02, x6bVar2, runnableArr[0], 2);
                    m39.l(B03, x6bVar2, runnableArr[0], 4);
                    m39.l(B04, x6bVar2, runnableArr[0], 8);
                    if (w) {
                        m39.l(c8Var4, x6bVar2, runnableArr[0], 256);
                        m39.l(c8Var5, x6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (npaVar = this.a0) != null) {
            int itemsCount = npaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.B2.f()) {
                r13 = 0;
                rraVar.e2(2131232054, new roa(this, (byte) 5), ki6.M0(2131746359, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !npaVar.d()) {
                rraVar.e2(2131232808, new roa(this, (byte) 6), ki6.M0(2131746332, r13), false, true);
            }
            if (itemsCount > 0) {
                if (npaVar.d()) {
                    i2 = 2131746330;
                } else {
                    i2 = 2131746331;
                }
                rraVar.e2(2131232367, new roa(this, (byte) 7), ki6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(npaVar.getCurrentLang())) {
                rraVar.e2(2131232118, new roa(this, (byte) 8), ki6.a0(r13, r13, 2131746333, bec.F0(npaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            rraVar.e2(2131232123, new roa(this, (byte) 9), ki6.M0(2131745504, null), false, true);
            rraVar.w0();
            rraVar.e2(2131232193, new roa(this, (byte) 10), ki6.M0(2131754383, null), false, true);
            rraVar.e2(2131232118, new roa(this, (byte) 11), ki6.M0(2131751549, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                rraVar2 = rraVar;
                rraVar2.e2(2131231773, new roa(this, (byte) 3), ki6.M0(2131744367, null), false, true);
                rraVar2.w0();
            } else {
                rraVar2 = rraVar;
                r14 = 1;
            }
            i(rraVar2);
            if (!si3.B(j)) {
                if (X1 == null || !X1.bot) {
                    rraVar2.e2(2131232087, new woa(this, i, r14), ki6.M0(2131752617, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = oj7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        rraVar3 = rraVar;
                        rraVar3.e2(2131232061, new roa(this, (byte) 4), ki6.M0(2131747452, null), false, true);
                    } else {
                        rraVar3 = rraVar;
                    }
                    isa[] isaVarArr = this.w1;
                    if (!m0) {
                        isa isaVar = isaVarArr[0];
                        if (!isaVar.w || !isaVar.v) {
                            boolean[] zArr = isaVar.i;
                            if (zArr[0] && zArr[r14] && isaVar.l) {
                                return r14;
                            }
                        }
                    }
                    rraVar3.w0();
                    final c8 B06 = rraVar3.B0(ki6.M0(2131748371, null));
                    final c8 B07 = rraVar3.B0(ki6.M0(2131748370, null));
                    if (m0) {
                        final qsa A1 = A1(i);
                        if (A1 != null && (xfbVar = A1.s) != null) {
                            B06.setChecked(xfbVar.n);
                            B07.setChecked(A1.s.o);
                        }
                        B06.setOnClickListener(new View.OnClickListener(this) {
                            public final tsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final qsa qsaVar = A1;
                                final c8 c8Var6 = B07;
                                final c8 c8Var7 = B06;
                                tsa tsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                xfb xfbVar2;
                                                xfb xfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                qsa qsaVar2 = qsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            xfbVar2.n = z5;
                                                            xfbVar2.o = z6;
                                                            xfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            xfbVar3.n = z7;
                                                            xfbVar3.o = z8;
                                                            xfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                xfb xfbVar2;
                                                xfb xfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                qsa qsaVar2 = qsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            xfbVar2.n = z5;
                                                            xfbVar2.o = z6;
                                                            xfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            xfbVar3.n = z7;
                                                            xfbVar3.o = z8;
                                                            xfbVar3.d(true);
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
                        B07.setOnClickListener(new View.OnClickListener(this) {
                            public final tsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final qsa qsaVar = A1;
                                final c8 c8Var6 = B06;
                                final c8 c8Var7 = B07;
                                tsa tsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                xfb xfbVar2;
                                                xfb xfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                qsa qsaVar2 = qsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            xfbVar2.n = z5;
                                                            xfbVar2.o = z6;
                                                            xfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            xfbVar3.n = z7;
                                                            xfbVar3.o = z8;
                                                            xfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                xfb xfbVar2;
                                                xfb xfbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                qsa qsaVar2 = qsaVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (qsaVar2 != null && (xfbVar2 = qsaVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            xfbVar2.n = z5;
                                                            xfbVar2.o = z6;
                                                            xfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (qsaVar2 != null && (xfbVar3 = qsaVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            xfbVar3.n = z7;
                                                            xfbVar3.o = z8;
                                                            xfbVar3.d(true);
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
                    byte b = isaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    B06.setChecked(z);
                    byte b2 = isaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    B07.setChecked(z3);
                    B06.setOnClickListener(new View.OnClickListener(this) {
                        public final tsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = B07;
                            final c8 c8Var7 = B06;
                            final tsa tsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            tsa tsaVar2 = tsaVar;
                                            switch (b4) {
                                                case 0:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tsaVar2.y();
                                                    return;
                                                default:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            tsa tsaVar2 = tsaVar;
                                            switch (b4) {
                                                case 0:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tsaVar2.y();
                                                    return;
                                                default:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    B07.setOnClickListener(new View.OnClickListener(this) {
                        public final tsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = B06;
                            final c8 c8Var7 = B07;
                            final tsa tsaVar = this.b;
                            switch (b3) {
                                case 0:
                                    tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            tsa tsaVar2 = tsaVar;
                                            switch (b4) {
                                                case 0:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tsaVar2.y();
                                                    return;
                                                default:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    tsaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            tsa tsaVar2 = tsaVar;
                                            switch (b4) {
                                                case 0:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tsaVar2.y();
                                                    return;
                                                default:
                                                    tsaVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tsaVar2.y();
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

    public final void M1(nra nraVar) {
        boolean z;
        boolean g1 = nraVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                nraVar.h.setSectionsDrawBackground(false);
                wpa wpaVar = nraVar.h;
                wpaVar.setSectionsBackgroundDrawer(new a1a(this, wpaVar, (byte) 6));
            }
            nraVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                nraVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && nraVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            nraVar.setDrawPageBackground(z);
        }
        if (nraVar.F == 15) {
            Drawable drawable = nraVar.P;
            if (drawable == null) {
                drawable = nraVar.getBackground();
            }
            Drawable d = mv8.d(drawable, this.y1.getCurrentAccount(), this.m1, gyb.I.o());
            if (!this.h2) {
                nraVar.setWallpaper(null);
                nraVar.setBackground(d);
                nraVar.setOutlineProvider(new sj((byte) 17));
                nraVar.setClipToOutline(true);
                return;
            }
            nraVar.setBackground(null);
            nraVar.setClipToOutline(false);
            nraVar.setWallpaper(d);
            return;
        }
        nraVar.setClipToOutline(false);
        nraVar.setBackground(null);
        nraVar.setWallpaper(null);
    }

    public final void N(int i, gg9 gg9Var, boolean z) {
        tra traVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((qb6) gg9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((tra) arrayList.get(i2)).b) {
                        traVar = (tra) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    traVar = null;
                    break;
                }
            }
            if (traVar == null) {
                traVar = (tra) o40.h(1, arrayList);
            }
            if (traVar != null) {
                z0(i, traVar.d, traVar.b + 1, z);
            }
        }
    }

    public final void N1(nra nraVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = nraVar.F;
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
        FrameLayout.LayoutParams d = l3f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(nraVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = nraVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        nraVar.s.setLayoutParams(d);
    }

    public final void O() {
        nra[] nraVarArr;
        nra nraVar;
        boolean z;
        int i;
        lg9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                nraVarArr = this.n0;
                if (i2 < nraVarArr.length) {
                    nraVar = nraVarArr[i2];
                    if (nraVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    nraVar = null;
                    break;
                }
            }
            if (nraVar != null) {
                boolean m0 = m0(nraVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                isa[] isaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        joa.A(i4);
                    } else if (Y(nraVar.F) >= 5) {
                        joa.E(this.t1);
                    }
                    for (int i5 = 0; i5 < nraVarArr.length; i5++) {
                        nra nraVar2 = nraVarArr[i5];
                        if (nraVar2 != null && nraVar2.h != null && (((i = nraVar2.F) == 0 || m0(i)) && (adapter = nraVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                isaVarArr[0].g(false);
                            }
                            nraVarArr[i5].n.setVisibility(8);
                            nraVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            nraVarArr[i5].h.d0();
                            nraVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                bm.Y3(nraVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < nraVarArr.length; i6++) {
                            nra nraVar3 = nraVarArr[i6];
                            if (nraVar3.F == this.s1) {
                                View m = nraVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                nra nraVar4 = nraVarArr[i6];
                                nraVar4.x.g1(this.s, (-nraVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        isaVarArr[0].g(false);
                    }
                    nraVar.n.setVisibility(8);
                    nraVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new nqa(this, nraVar, (byte) 0));
                    ofFloat.addListener(new nr1(this, z, m0 ? 1 : 0, nraVar));
                    ofFloat.setInterpolator(f73.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i < nraVarArr.length) {
                int childCount = nraVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = nraVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof loa) {
                        ((loa) childAt).b(false, z);
                    } else if (childAt instanceof wsa) {
                        ((wsa) childAt).i(false, z);
                    } else if (childAt instanceof ooa) {
                        ((ooa) childAt).f(false, z);
                    } else if (childAt instanceof hoa) {
                        ((hoa) childAt).e(false, z);
                    } else if (childAt instanceof mz2) {
                        ((mz2) childAt).c(false, z);
                    } else if (childAt instanceof ki3) {
                        ((ki3) childAt).c0(false, z);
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
            if (!bm.R1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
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
        xfb xfbVar;
        xfb xfbVar2;
        this.K1.a();
        bra braVar = this.f0;
        if (braVar != null && (xfbVar2 = braVar.s) != null && xfbVar2 != null) {
            xfbVar2.z(braVar.w);
        }
        mpa mpaVar = this.h0;
        if (mpaVar != null && (xfbVar = mpaVar.s) != null && xfbVar != null) {
            xfbVar.z(mpaVar.w);
        }
        for (ssa ssaVar : this.r2.values()) {
            rsa rsaVar = ssaVar.c;
            xfb xfbVar3 = rsaVar.s;
            if (xfbVar3 != null && xfbVar3 != null) {
                xfbVar3.z(rsaVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        float f2 = 0.0f;
        if (nraVar != null && nraVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        nra nraVar2 = nraVarArr[0];
        if (nraVar2 != null && nraVar2.F == 11) {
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
        npa npaVar;
        if (!o0()) {
            return ki6.M0(2131752992, null);
        }
        if (z && (npaVar = this.a0) != null) {
            return npaVar.getBotPreviewsSubtitle();
        }
        bra braVar = this.f0;
        if (braVar != null && braVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < braVar.s.i.size(); i3++) {
                db7 db7Var = (db7) braVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = db7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (db7.M4(messageMedia.document)) {
                        i2++;
                    } else if (db7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return ki6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ki6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ki6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, db7 db7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (db7Var != null && !this.r1) {
            spa spaVar = this.c0;
            if (spaVar == null || !spaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                xfb xfbVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (db7.B0(db7Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(db7Var.f1());
                            if (!db7Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(db7Var.f1(), db7Var);
                                if (!db7Var.s(null, false)) {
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
                        if (view instanceof loa) {
                            loa loaVar = (loa) view;
                            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            loaVar.b(z3, true);
                        } else if (view instanceof xsa) {
                            xsa xsaVar = (xsa) view;
                            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            xsaVar.b(0, z, true);
                        } else if (view instanceof ooa) {
                            ooa ooaVar = (ooa) view;
                            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            ooaVar.f(z4, true);
                        } else if (view instanceof hoa) {
                            hoa hoaVar = (hoa) view;
                            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            hoaVar.e(z5, true);
                        } else if (view instanceof mz2) {
                            mz2 mz2Var = (mz2) view;
                            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            mz2Var.c(z6, true);
                        } else if (view instanceof wsa) {
                            wsa wsaVar = (wsa) view;
                            if (sparseArrayArr[c].indexOfKey(db7Var.f1()) >= 0) {
                                z7 = true;
                            }
                            wsaVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    ypa ypaVar = this.u1;
                    isa[] isaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        isa isaVar = isaVarArr[i2];
                        int i7 = i - isaVar.m;
                        if (i7 >= 0 && i7 < isaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(isaVarArr[i2].a, i7, this.m1, this.f1, this.G, ypaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = isaVarArr[i2].a.indexOf(db7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(jo4.t(db7Var), 0, 0L, 0L, 0L, ypaVar);
                            } else {
                                PhotoViewer.r0().n1(isaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, ypaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof loa) {
                                loa loaVar2 = (loa) view;
                                TLRPC.Document F0 = db7Var.F0();
                                if (loaVar2.H) {
                                    if (db7Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = isaVarArr[i2].a.indexOf(db7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(jo4.t(db7Var), 0, 0L, 0L, 0L, ypaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(isaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, ypaVar);
                                        return;
                                    }
                                    bm.t2(db7Var, eVar.getParentActivity(), eVar);
                                } else if (!loaVar2.G) {
                                    db7 message = loaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    loaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    loaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (db7.o1(db7Var.k) != null) {
                                    webPage = db7.o1(db7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.I1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(db7Var) == null) {
                                            eVar.createArticleViewer(false).L(db7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        ky3.D0(eVar, db7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((ooa) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            qsa A1 = A1(i2);
                            if (A1 != null) {
                                xfbVar = A1.s;
                            }
                            if (xfbVar != null) {
                                smb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = db7Var.f1();
                                mgb a = mgb.a(this.n0[0].h);
                                a.e = new wn9(xfbVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = bm.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, xfbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof hoa) {
                        ((hoa) view).a();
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
        nra nraVar = this.n0[1];
        if (nraVar == null || nraVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new cpa(this, z, (byte) 0)).setDuration(420L).setInterpolator(f73.h).start();
    }

    public final nra R(int i) {
        int i2 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i2 < nraVarArr.length) {
                nra nraVar = nraVarArr[i2];
                if (nraVar != null && nraVar.F == i) {
                    return nraVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(db7 db7Var, View view, int i, boolean z) {
        spa spaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        bra braVar;
        xfb xfbVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && db7Var != null && ((spaVar = this.c0) == null || !spaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof wsa) {
                        wsa wsaVar = (wsa) view;
                        wsaVar.k(wsaVar.r, wsaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = db7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        v06 L = v06.L(eVar, view);
                        v06 M = L.M();
                        M.b(2131231246, ki6.M0(2131753742, null), new uo1(L, (byte) 0), false);
                        M.k();
                        v06.e(M, getStoriesController().A(j, true), hashSet, true, new hq9((Object) this, (Object) storyItem2, L, (byte) 24), new tv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231773, ki6.M0(2131744365, null), new j20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232367, ki6.M0(2131744349, null), new sla(this, db7Var, view, i, (byte) 4), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232808, ki6.M0(2131744350, null), new woa(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232339, ki6.M0(2131744351, null), new sla(this, x1, storyItem, v, (byte) 5), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (braVar = this.f0) != null && (xfbVar = braVar.s) != null) {
                                if (xfbVar.m(storyItem.id)) {
                                    L.b(2131231007, ki6.M0(2131744347, null), new Runnable(this) {
                                        public final tsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            tsa tsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                                    String M0 = ki6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                                    alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    tsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, ki6.M0(2131744352, null), new Runnable(this) {
                                        public final tsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            tsa tsaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                                    String M0 = ki6.M0(2131751446, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                                    alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    tsaVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232061, ki6.M0(2131744357, null), new Runnable(this) {
                                public final tsa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    tsa tsaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                            String M0 = ki6.M0(2131751446, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                            alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                            deVar.show();
                                            deVar.i();
                                            return;
                                        case 1:
                                            tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            tsaVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232118, ki6.M0(2131751557, null), new Runnable(this) {
                            public final tsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                tsa tsaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tsaVar.I1, tsaVar.getContext());
                                        String M0 = ki6.M0(2131751446, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ki6.M0(2131751557, null), new ipa(tsaVar, storyItem3));
                                        alertDialog$Builder.g(ki6.M0(2131752564, null), new mja((byte) 6));
                                        deVar.show();
                                        deVar.i();
                                        return;
                                    case 1:
                                        tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        tsaVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        tsaVar.G0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = bm.q;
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
                    if (db7.B0(db7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(db7Var.f1(), db7Var);
                    if (!db7Var.s(null, false)) {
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
                        bm.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i5++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.e1 = false;
                    if (view instanceof loa) {
                        ((loa) view).b(true, true);
                    } else if (view instanceof xsa) {
                        ((xsa) view).b(i, true, true);
                    } else if (view instanceof ooa) {
                        ((ooa) view).f(true, true);
                    } else if (view instanceof hoa) {
                        ((hoa) view).e(true, true);
                    } else if (view instanceof mz2) {
                        ((mz2) view).c(true, true);
                    } else if (view instanceof wsa) {
                        ((wsa) view).i(true, true);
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
        xfb xfbVar;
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
                    db7 db7Var = (db7) sparseArrayArr[0].valueAt(i3);
                    bra braVar = this.f0;
                    if (braVar != null && (xfbVar = braVar.s) != null && !xfbVar.m(db7Var.f1())) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.S1(boolean):void");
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
        nra nraVar;
        int i;
        int i2;
        nra nraVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        nra[] nraVarArr = this.n0;
        if (i3 != 0 || nraVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                nraVarArr[0].setTranslationX((-f) * nraVar2.getMeasuredWidth());
                nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() - (nraVarArr[0].getMeasuredWidth() * f));
            } else {
                nraVarArr[0].setTranslationX(nraVar.getMeasuredWidth() * f);
                nraVarArr[1].setTranslationX((nraVarArr[0].getMeasuredWidth() * f) - nraVarArr[0].getMeasuredWidth());
            }
            X0(getTabProgress());
            float W = W(f);
            this.s0 = W;
            int i4 = 4;
            if (W != 0.0f && s() && !n0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.u0.setVisibility(i);
            t7 t7Var = this.q0;
            if (t7Var != null && !s()) {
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
                nra nraVar3 = nraVarArr[0];
                nraVarArr[0] = nraVarArr[1];
                nraVarArr[1] = nraVar3;
                nraVar3.setVisibility(8);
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
            nra[] nraVarArr = this.n0;
            boolean z = false;
            nra nraVar = nraVarArr[0];
            if (nraVar != null) {
                int i = nraVar.F;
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
                        joa.A(T);
                    } else if (Y(nraVarArr[0].F) >= 5 || x0(nraVarArr[0].F)) {
                        joa.E(T);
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
            i = bm.M(52.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final Boolean U1(View view, View view2) {
        if (!this.r1) {
            nra[] nraVarArr = this.n0;
            boolean z = false;
            nra nraVar = nraVarArr[0];
            if (nraVar != null) {
                if (!this.n1 || !m0(nraVar.F)) {
                    int i = nraVarArr[0].F;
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
                            joa.A(T);
                        } else if (Y(nraVarArr[0].F) >= 5 || x0(nraVarArr[0].F)) {
                            joa.E(T);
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
        int Z = Z(i) + bm.M(54.0f) + i3 + this.u2;
        if (i == 9) {
            i2 = bm.M(64.0f);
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
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        if (nraVar != null && h0(nraVar.F)) {
            f2 = 0.0f + f;
        }
        nra nraVar2 = nraVarArr[0];
        if (nraVar2 != null && h0(nraVar2.F)) {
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
        osa osaVar = this.h0.x;
        if (osaVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            osaVar.b(z5);
        }
        osa osaVar2 = this.f0.x;
        if (osaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            osaVar2.b(z4);
        }
        for (ssa ssaVar : this.r2.values()) {
            rsa rsaVar = ssaVar.c;
            if (rsaVar.s != null) {
                osa osaVar3 = rsaVar.x;
                if (z && getClosestTab() == ssaVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                osaVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            lqa lqaVar = this.M0;
            if (lqaVar != null && lqaVar.a() && getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var.setSearchFieldHint(ki6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        if (nraVar != null && t0(nraVar.F) && nraVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        nra nraVar2 = nraVarArr[0];
        if (nraVar2 != null && t0(nraVar2.F) && nraVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        qsa A1;
        xfb xfbVar;
        if (m0(i) && (A1 = A1(i)) != null && (xfbVar = A1.s) != null) {
            return xfbVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new lba(eVar, j, this.p1[1], new tt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        spa spaVar = this.c0;
        if (spaVar != null && (x0(i) || i == 8)) {
            f = spaVar.getVisibilityFactor() * bm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, ki6.M0(2131751557, null), bm.V2(ki6.a0(null, null, 2131744355, getStoriesController().v(i, j))), ki6.M0(2131751557, null), true, new ld2(this, j, i, (byte) 5));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        cyb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg(this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, ki6.M0(2131744342, null), ki6.M0(2131744341, null), ki6.M0(2131744340, null), v, 12, ki6.M0(2131745920, null), resourceProvider, fgVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.ui));
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.si));
        hashSet.add(Integer.valueOf(gyb.ti));
        hashSet.add(Integer.valueOf(gyb.E6));
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.kj));
        hashSet.add(Integer.valueOf(gyb.ri));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.T8));
        hashSet.add(Integer.valueOf(gyb.R8));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.di));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.r7));
        hashSet.add(Integer.valueOf(gyb.n7));
        hashSet.add(Integer.valueOf(gyb.q7));
        hashSet.add(Integer.valueOf(gyb.Vd));
        hashSet.add(Integer.valueOf(gyb.hd));
    }

    public final void b1(int i, boolean z) {
        nra[] nraVarArr = this.n0;
        if (nraVarArr[0].F == i) {
            return;
        }
        nra nraVar = nraVarArr[1];
        nraVar.F = i;
        nraVar.setVisibility(0);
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
            nra[] nraVarArr = this.n0;
            if (i2 >= nraVarArr.length) {
                break;
            }
            nra nraVar = nraVarArr[i2];
            if (nraVar != null) {
                int i4 = nraVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = nraVarArr[i2].getTranslationX();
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
        boolean G3 = bm.G3(str);
        e eVar = this.y1;
        if (G3) {
            dk.n0(eVar, str, true, true);
        } else {
            v11.u(eVar.getParentActivity(), str);
        }
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i2 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i2 < nraVarArr.length) {
                nra nraVar = nraVarArr[i2];
                if (nraVar != null) {
                    int i3 = nraVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(nraVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        oqa oqaVar = this.L0;
        if (oqaVar != null) {
            canvas.save();
            canvas.translate(oqaVar.getX(), oqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        kqa kqaVar = this.U0;
        if (kqaVar != null) {
            int i = kqaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(kqaVar.getX(), kqaVar.getY());
                kqaVar.setDrawOverlay(true);
                kqaVar.draw(canvas);
                kqaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof nra) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            nra[] nraVarArr = this.n0;
            float top = nraVarArr[0].getTop();
            spa spaVar = this.c0;
            if (spaVar != null && ((i = nraVarArr[0].F) == 8 || x0(i))) {
                top -= spaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + bm.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final int e0(int i) {
        cyb cybVar = this.I1;
        if (cybVar != null) {
            return cybVar.i(i);
        }
        return gyb.v0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        bra braVar = this.f0;
        if (braVar != null && braVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.y2.f()) {
                o40.w(ki6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
                return;
            }
            xfb xfbVar = braVar.s;
            int i = xfbVar.c;
            ArrayList arrayList2 = xfbVar.g;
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
            if (arrayList3.size() > oj7.s1(i).n4.y2.f()) {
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
                    xfbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = oj7.s1(i).j1(xfbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new eh2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                o40.w(ki6.G(eVar.getMessagesController().n4.y2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
            } else if (z) {
                m41.b0(eVar).I(2131624056, bm.V2(ki6.G(arrayList.size(), "StoriesPinned", new Object[0])), ki6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                o40.w(ki6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        nra[] nraVarArr = this.n0;
        addView(view, Math.max(indexOfChild(nraVarArr[0]), indexOfChild(nraVarArr[1])) + 1, l3f.e(-1, 0, 48));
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
        nra nraVar;
        npa npaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        oqa oqaVar = this.L0;
        SparseIntArray sparseIntArray = oqaVar.P;
        int i4 = oqaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        spa spaVar = this.c0;
        if (spaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = spaVar.getCurrentAlbumId();
                }
            } else {
                gtc gtcVar = spaVar.b;
                SparseIntArray sparseIntArray2 = gtcVar.c0;
                int i7 = gtcVar.G;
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
            if (this.q0 != null && !s()) {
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
                nra[] nraVarArr = this.n0;
                nra nraVar2 = nraVarArr[0];
                if (nraVar2 != null && nraVar2.F == 13 && (npaVar = this.a0) != null) {
                    ds0 ds0Var = npaVar.n;
                    if (!z) {
                    }
                }
                nra nraVar3 = nraVarArr[0];
                opa opaVar = this.b0;
                if (nraVar3 != null && nraVar3.F == 14 && opaVar != null) {
                    ds0 ds0Var2 = opaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (nraVar = nraVarArr[0]) == null || nraVar.F != 13) && ((opaVar == null || !opaVar.h()) && (spaVar == null || !spaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    oqaVar.setEnabled(false);
                    nra nraVar4 = nraVarArr[1];
                    nraVar4.F = i6;
                    nraVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth());
                    } else {
                        nraVarArr[1].setTranslationX(-nraVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) ki6.M0(2131746344, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new ip2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131744369, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        db7 db7Var;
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
                if (num.intValue() > 0 && (db7Var = (db7) sparseArrayArr[i].get(num.intValue())) != null && (message = db7Var.k) != null && message.noforwards) {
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

    public SparseArray<db7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        nra nraVar;
        nra nraVar2;
        boolean z;
        boolean z3;
        xfb xfbVar;
        xfb xfbVar2;
        float f = 1.0f;
        nra[] nraVarArr = this.n0;
        if (nraVarArr != null && (nraVar = nraVarArr[0]) != null && (nraVar2 = nraVarArr[1]) != null && nraVar.w != null && nraVar2.w != null) {
            int i = nraVar.F;
            int i2 = nraVar2.F;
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
                float visibilityFactor = 1.0f - nraVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - nraVarArr[1].w.getVisibilityFactor();
                qsa A1 = A1(nraVarArr[0].F);
                if (i == 8 || (A1 != null && (xfbVar2 = A1.s) != null && xfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                qsa A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (xfbVar = A12.s) == null || xfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(nraVarArr[0].getTranslationX() / nraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        nra[] nraVarArr = this.n0;
        nra nraVar = nraVarArr[1];
        if (nraVar != null && nraVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return nraVarArr[1].F;
            }
            if (Math.abs(nraVarArr[1].getTranslationX()) < nraVarArr[1].getMeasuredWidth() / 2.0f) {
                return nraVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public gg9 getCurrentListView() {
        zqa zqaVar;
        nra nraVar = this.n0[0];
        int i = nraVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (zqaVar = this.W) != null) {
            return zqaVar.a.A0;
        }
        return nraVar.h;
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

    public jb9 getSearchOptionsItem() {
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
        spa spaVar = this.c0;
        if (spaVar != null && currentTabId == 8) {
            int currentAlbumId = spaVar.getCurrentAlbumId();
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
            nra[] nraVarArr = this.n0;
            if (i < nraVarArr.length) {
                nra nraVar = nraVarArr[i];
                if (nraVar != null) {
                    f = ((1.0f - Math.abs(nraVar.getTranslationX() / getWidth())) * nraVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<kzb> getThemeDescriptions() {
        ArrayList<kzb> arrayList = new ArrayList<>();
        arrayList.add(new kzb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.t6));
        int i = gyb.t8;
        arrayList.add(new kzb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new kzb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new kzb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = gyb.s8;
        ImageView imageView = this.F0;
        arrayList.add(new kzb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (jzb) null, i2));
        arrayList.add(new kzb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (jzb) null, gyb.pi));
        oqa oqaVar = this.L0;
        arrayList.add(new kzb(oqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.oi));
        arrayList.add(new kzb(oqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.ni));
        arrayList.add(new kzb(oqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.qi));
        kqa kqaVar = this.U0;
        if (kqaVar != null) {
            arrayList.add(new kzb(kqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (jzb) null, gyb.p7));
            arrayList.add(new kzb(kqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (jzb) null, gyb.o7));
            arrayList.add(new kzb(kqaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (jzb) null, gyb.s7));
            arrayList.add(new kzb(kqaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (jzb) null, gyb.u7));
        }
        final int i3 = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i3 < nraVarArr.length) {
                jzb jzbVar = new jzb() {
                    @Override
                    public final void b() {
                        nra[] nraVarArr2 = tsa.this.n0;
                        int i4 = i3;
                        wpa wpaVar = nraVarArr2[i4].h;
                        if (wpaVar != null) {
                            int childCount = wpaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = nraVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof xsa) {
                                    xsa xsaVar = (xsa) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        xsaVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof k49) {
                                    ((k49) childAt).A(0);
                                } else if (childAt instanceof elc) {
                                    ((elc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new kzb(nraVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
                arrayList.add(new kzb(nraVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.c6));
                arrayList.add(new kzb(nraVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
                int i4 = gyb.b6;
                arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (jzb) null, i4));
                arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{elc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, jzbVar, gyb.h6));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.I7));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.J7));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.K7));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.L7));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.M7));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.N7));
                arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, jzbVar, gyb.O7));
                int i5 = gyb.c7;
                arrayList.add(new kzb(nraVarArr[i3].h, 8192, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i5));
                int i6 = gyb.e7;
                arrayList.add(new kzb(nraVarArr[i3].h, 16384, new Class[]{loa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i6));
                arrayList.add(new kzb(nraVarArr[i3].h, 8, new Class[]{loa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (jzb) null, gyb.ij));
                arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (jzb) null, i4));
                arrayList.add(new kzb(nraVarArr[i3].h, 8192, new Class[]{hoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i5));
                arrayList.add(new kzb(nraVarArr[i3].h, 16384, new Class[]{hoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i6));
                arrayList.add(new kzb(nraVarArr[i3].h, 8192, new Class[]{ooa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i5));
                arrayList.add(new kzb(nraVarArr[i3].h, 16384, new Class[]{ooa.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i6));
                arrayList.add(new kzb(nraVarArr[i3].h, 8192, new Class[]{xsa.class}, (Paint) null, (Drawable[]) null, jzbVar, i5));
                arrayList.add(new kzb(nraVarArr[i3].h, 16384, new Class[]{xsa.class}, (Paint) null, (Drawable[]) null, jzbVar, i6));
                arrayList.add(new kzb(nraVarArr[i3].h, 0, new Class[]{mz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (jzb) null, gyb.ui));
                arrayList.add(new kzb(nraVarArr[i3].h, 8192, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, jzbVar, i5));
                arrayList.add(new kzb(nraVarArr[i3].h, 16384, new Class[]{mz2.class}, (Paint) null, (Drawable[]) null, jzbVar, i6));
                arrayList.add(new kzb(nraVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (jzb) null, gyb.V6));
                arrayList.add(new kzb(nraVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A6));
                arrayList.add(new kzb(nraVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.s6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(rra rraVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = wlc.p(oj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = bf2.K(oj7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        g37.u(sb, oj7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        rraVar.e2(2131231765, new hq9(this, sb2, eVar, (byte) 23), ki6.M0(2131744348, null), false, true);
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

    public final void h1(lg9 lg9Var) {
        if (lg9Var instanceof nsa) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (lg9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            csa csaVar = this.Q;
            if (lg9Var == csaVar) {
                csaVar.r = null;
            }
        }
    }

    public final void i(rra rraVar) {
        float f;
        final View[] viewArr = {rraVar.e2(2131232448, new Runnable(this) {
            public final tsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                tsa tsaVar = this.b;
                switch (b) {
                    case 0:
                        tsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        tsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ki6.M0(2131748368, null), false, false), rraVar.e2(2131232449, new Runnable(this) {
            public final tsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                tsa tsaVar = this.b;
                switch (b) {
                    case 0:
                        tsaVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        tsaVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ki6.M0(2131748367, null), false, false)};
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
        opa opaVar = this.b0;
        if (opaVar != null && opaVar.h()) {
            return opaVar.g();
        }
        spa spaVar = this.c0;
        if (spaVar != null && spaVar.f) {
            if (!spaVar.a()) {
                qsa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
            nra[] nraVarArr = this.n0;
            if (i2 < nraVarArr.length) {
                wpa wpaVar = nraVarArr[i2].h;
                if (wpaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < wpaVar.getChildCount(); i5++) {
                        View childAt = wpaVar.getChildAt(i5);
                        if (childAt instanceof wsa) {
                            wsa wsaVar = (wsa) childAt;
                            int messageId = wsaVar.getMessageId();
                            i4 = wsaVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof loa) {
                            loa loaVar = (loa) childAt;
                            int f1 = loaVar.getMessage().f1();
                            i4 = loaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof hoa) {
                            hoa hoaVar = (hoa) childAt;
                            i3 = hoaVar.getMessage().f1();
                            i4 = hoaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = nraVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            qsa A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((db7) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            isa[] isaVarArr = this.w1;
                            if (i6 < isaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= isaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((db7) isaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = isaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((qb6) wpaVar.getLayoutManager()).g1(i, (-nraVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                nra nraVar = nraVarArr[i2];
                                nraVar.r.g1(i, (-nraVar.h.getPaddingTop()) + i4);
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

    public final void j(wpa wpaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = wpaVar.getChildCount();
        ro4 ro4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = wpaVar.getChildAt(i2);
            if (childAt instanceof ro4) {
                ro4Var = childAt;
            }
        }
        if (ro4Var != null) {
            wpaVar.removeView(ro4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new tqa(this, wpaVar, sparseBooleanArray, ro4Var, i));
    }

    public final void j0() {
        bm.r(this.P0);
        lm1 lm1Var = this.N0;
        if (lm1Var.getTag() == null) {
            return;
        }
        lm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(lm1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(lm1Var, View.TRANSLATION_Y, (-bm.M(48.0f)) + this.R0));
        this.O0.setInterpolator(f73.g);
        this.O0.addListener(new rqa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        oqa oqaVar;
        if (!this.R1 && (oqaVar = this.L0) != null) {
            oqaVar.h(null, i, oqaVar.Q.get(i));
        }
    }

    @Override
    public final void k(ki3 ki3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            smb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = ki3Var.getDialogId();
            mgb a = mgb.a((gg9) ki3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                i = bm.M(68.0f);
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
        oqa oqaVar = this.L0;
        if (oqaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            oqaVar.j(f, i2);
        }
        spa spaVar = this.c0;
        if (spaVar != null) {
            gtc gtcVar = spaVar.b;
            if (x0(i)) {
                gtcVar.h(f, x1(i));
            } else if (i == 8) {
                gtcVar.h(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof dl5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i < nraVarArr.length) {
                nra nraVar = nraVarArr[i];
                if (nraVar.F != 7 || nraVar.h.getAdapter() == null || nraVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    fra fraVar = this.d0;
                    fraVar.d = chatFull;
                    fraVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < nraVarArr.length; i2++) {
                    nra nraVar2 = nraVarArr[i2];
                    if (nraVar2.F == 7 && nraVar2.h.getAdapter() != null) {
                        bm.s2(nraVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        jb9 jb9Var = this.v0;
        if (jb9Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && jb9Var.getAnimatedDrawable().b0 < 20) {
                jb9Var.getAnimatedDrawable().L(0);
            } else {
                gb9 animatedDrawable = jb9Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            jb9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        nra[] nraVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        opa opaVar = this.b0;
        if (opaVar != null) {
            if (opaVar.N != i2 || opaVar.O != i3) {
                opaVar.N = i2;
                opaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                opaVar.setClipChildren(z);
                ds0 ds0Var = opaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ds0Var.setClipChildren(z3);
                opaVar.q();
            }
            K1();
        }
        for (nra nraVar : this.n0) {
            if (nraVar != null) {
                nraVar.setClipChildren(false);
                M1(nraVar);
                setPageOverscan(nraVar.h);
                setPageOverscan(nraVar.n);
                int paddingTop = nraVar.h.getPaddingTop();
                wpa wpaVar = nraVar.h;
                int paddingLeft = wpaVar.getPaddingLeft();
                wpa wpaVar2 = nraVar.h;
                int V = V(nraVar.F);
                wpaVar2.i3 = V;
                int paddingRight = nraVar.h.getPaddingRight();
                wpa wpaVar3 = nraVar.h;
                int U = U(w0());
                wpaVar3.j3 = U;
                wpaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - nraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(nraVar.h, new voa(nraVar, paddingTop2, (byte) 1));
                }
                nraVar.w.setPadding(0, i, 0, i4);
                zqa zqaVar = this.W;
                if (zqaVar != null && zqaVar.getParent() == nraVar) {
                    o1(bm.M(56.0f) + i, zqaVar);
                }
                npa npaVar = this.a0;
                if (npaVar != null && npaVar.getParent() == nraVar) {
                    o1(i, npaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        nra R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.H0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            mra mraVar = R.n;
            if (m0) {
                mraVar.setAdapter(B1(this.s1));
            } else {
                mraVar.setAdapter(this.L);
            }
            mra mraVar2 = R.n;
            int paddingLeft = mraVar2.getPaddingLeft();
            mra mraVar3 = R.n;
            int V = V(R.F);
            mraVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            mra mraVar4 = R.n;
            int U = U(w0());
            mraVar4.j3 = U;
            mraVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.d0();
            int i3 = 0;
            while (true) {
                nra[] nraVarArr = this.n0;
                if (i3 >= nraVarArr.length) {
                    break;
                }
                nra nraVar = nraVarArr[i3];
                if (nraVar != null && ((i2 = nraVar.F) == 0 || m0(i2))) {
                    bm.Y3(nraVarArr[i3].h);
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
            ofFloat.addUpdateListener(new nqa(this, R, (byte) 1));
            ofFloat.addListener(new ux0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(f73.f);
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
        eva evaVar = this.I;
        if (evaVar != null) {
            evaVar.Y(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = oj7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            nra[] nraVarArr = this.n0;
            if (i < nraVarArr.length) {
                wpa wpaVar = nraVarArr[i].h;
                if (wpaVar != null) {
                    wpaVar.getViewTreeObserver().addOnPreDrawListener(new uqa(this, i, (byte) 0));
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
        tsa tsaVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        hra hraVar = this.G1;
        if (hraVar.d() != null) {
            i3 = hraVar.d().getHeight();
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
                if (childAt instanceof nra) {
                    tsaVar = this;
                    i4 = i;
                    tsaVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    wpa wpaVar = ((nra) childAt).h;
                    wpaVar.setPadding(0, wpaVar.g3, 0, wpaVar.h3);
                } else {
                    tsaVar = this;
                    i4 = i;
                    i5 = i2;
                    tsaVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = tsaVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                tsaVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = tsaVar;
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
                    xm5 xm5Var = this.H1;
                    if (xm5Var != null) {
                        xm5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.A1 && !this.B1) {
                    if (motionEvent.getY() >= bm.M(90.0f) + this.i2) {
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
                    nra[] nraVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            nraVarArr[0].setTranslationX(0.0f);
                            nra nraVar = nraVarArr[1];
                            if (this.k1) {
                                i2 = nraVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -nraVarArr[0].getMeasuredWidth();
                            }
                            nraVar.setTranslationX(i2);
                            k1(0.0f, nraVarArr[1].F);
                            X0(getTabProgress());
                        }
                    }
                    if (this.B1 && !this.A1) {
                        if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z3 = true;
                            }
                            f1(motionEvent, z3);
                        }
                    } else if (this.A1) {
                        nraVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            nraVarArr[1].setTranslationX(x - nraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / nraVarArr[0].getMeasuredWidth();
                        if (!s()) {
                            this.r0 = 0.0f;
                        } else {
                            this.r0 = X(abs2);
                            P1(abs2);
                            float W = W(abs2);
                            this.s0 = W;
                            if (W != 0.0f && s() && !n0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.u0.setVisibility(i);
                        }
                        L1(false);
                        k1(abs2, nraVarArr[1].F);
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
        o1((bm.M(6.666f) + i) - B2, this.S0);
        int i3 = i + i2;
        o1(i3, this.L0);
        o1(i3, this.E0);
        o1(bm.M(52.0f) + i + i2, this.N0);
        o1(bm.M(4.0f) + i + i2, this.M0);
        o1(bm.M(48.0f) + i + i2, this.c0);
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
            return bf2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public void p1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            eva evaVar = this.I;
            if (evaVar != null) {
                if (z) {
                    R1();
                    evaVar.f0();
                } else {
                    evaVar.L();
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
            this.T1.addListener(new kaa((byte) 2, this, z));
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
            TLRPC.User X1 = oj7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            nra[] nraVarArr = this.n0;
            if (i >= nraVarArr.length) {
                return false;
            }
            nra nraVar = nraVarArr[i];
            if (nraVar != null) {
                wpa wpaVar = nraVar.h;
                if (wpaVar == null || !wpaVar.f0()) {
                    mra mraVar = nraVarArr[i].n;
                    if (mraVar != null && mraVar.f0()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            i++;
        }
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof dl5);
    }

    public final boolean s0() {
        opa opaVar = this.b0;
        if (opaVar == null || !opaVar.h()) {
            spa spaVar = this.c0;
            if (spaVar != null && spaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        spa spaVar = this.c0;
        if (x1 != i) {
            if (spaVar != null) {
                spaVar.b.f(i, spaVar.d.i(i));
                return;
            }
            return;
        }
        spaVar.setReorderingAlbums(true);
        ssa y1 = y1(i);
        rsa rsaVar = y1.c;
        nra R = R(y1.a);
        if (R == null) {
            return;
        }
        wpa wpaVar = R.h;
        for (int i2 = 0; i2 < wpaVar.getChildCount(); i2++) {
            View childAt = wpaVar.getChildAt(i2);
            if (childAt instanceof wsa) {
                ((wsa) childAt).l(true, true);
            }
        }
        if (rsaVar != null) {
            if (!rsaVar.y) {
                rsaVar.y = true;
            }
            this.N1 = rsaVar.P();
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
                    isa[] isaVarArr = this.w1;
                    if (i2 >= isaVarArr.length) {
                        break;
                    }
                    if (isaVarArr[i2].b[1].size() == 0) {
                        isa isaVar = isaVarArr[i2];
                        isaVar.j[1] = this.g1.migrated_from_max_id;
                        isaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            oqa oqaVar = this.L0;
            if (oqaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                oqaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(xm5 xm5Var) {
        this.H1 = xm5Var;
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
            nra[] nraVarArr = this.n0;
            if (i6 >= nraVarArr.length) {
                break;
            }
            nraVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        rm3 rm3Var = this.S0;
        if (rm3Var != null) {
            if (rm3Var != null) {
                rm3Var.setTranslationY(this.Q1);
            }
        } else {
            kqa kqaVar = this.U0;
            if (kqaVar != null) {
                kqaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        lm1 lm1Var = this.N0;
        if (lm1Var.getTag() == null) {
            i5 = -bm.M(48.0f);
        }
        lm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(sra sraVar) {
        nra[] nraVarArr;
        this.e2 = sraVar;
        for (nra nraVar : this.n0) {
            if (nraVar != null) {
                M1(nraVar);
                nraVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(o45 o45Var) {
        nra[] nraVarArr;
        this.m2 = o45Var;
        opa opaVar = this.b0;
        if (opaVar != null) {
            opaVar.setGlassEngine(o45Var);
        }
        for (nra nraVar : this.n0) {
            if (nraVar != null) {
                nraVar.h.setCaptureSectionsDecoratorAllowed(true);
                o45Var.b(nraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            nra[] nraVarArr = this.n0;
            if (nraVarArr != null) {
                for (nra nraVar : nraVarArr) {
                    if (nraVar != null) {
                        wpa wpaVar = nraVar.h;
                        int paddingLeft = wpaVar.getPaddingLeft();
                        wpa wpaVar2 = nraVar.h;
                        int i2 = wpaVar2.g3;
                        int paddingRight = wpaVar2.getPaddingRight();
                        wpa wpaVar3 = nraVar.h;
                        int U = U(w0());
                        wpaVar3.j3 = U;
                        wpaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                nra[] nraVarArr = this.n0;
                if (i < nraVarArr.length) {
                    I1(nraVarArr[i], true);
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
            nra[] nraVarArr = this.n0;
            if (i3 >= nraVarArr.length) {
                break;
            }
            iqa iqaVar = nraVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            nra nraVar = nraVarArr[i3];
            iqa iqaVar2 = nraVar.w;
            int i4 = nraVar.F;
            if (i4 != 8 && !x0(i4)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = bm.M(48.0f) + this.i2;
            if (z) {
                i2 = bm.M(42.0f);
            } else {
                i2 = 0;
            }
            int M3 = bm.M(12.0f) + M2 + i2;
            if (iqaVar2.a.getMeasuredHeight() > 0) {
                M = iqaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = bm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M3 << 1) + M) - (iqaVar2.getPaddingTop() - iqaVar2.getPaddingBottom()))))) / 2.0f;
            iqaVar.setTranslationY(f2);
            nraVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        npa npaVar = this.a0;
        if (npaVar != null) {
            npaVar.setVisibleHeight(i);
        }
        opa opaVar = this.b0;
        if (opaVar != null) {
            opaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        nra nraVar;
        nra[] nraVarArr = this.n0;
        if (nraVarArr != null && (nraVar = nraVarArr[0]) != null) {
            boolean m0 = m0(nraVar.F);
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
        nra[] nraVarArr;
        nra nraVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                nraVarArr = this.n0;
                if (i < nraVarArr.length) {
                    int i2 = nraVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    nraVar = null;
                    break;
                }
            }
            nraVar = nraVarArr[i];
            if (nraVar != null) {
                int i3 = nraVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        nraVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        mra mraVar = nraVar.n;
                        if (m02) {
                            mraVar.setAdapter(B1(this.s1));
                        } else {
                            mraVar.setAdapter(this.L);
                        }
                        mra mraVar2 = nraVar.n;
                        mraVar2.setPadding(mraVar2.getPaddingLeft(), V(this.s1), nraVar.n.getPaddingRight(), U(w0()));
                        nraVar.r.x1(T);
                        nraVar.n.d0();
                        nraVar.r.O = new mqa(this, nraVar, (byte) 0);
                        bm.Y3(nraVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (nra nraVar2 : nraVarArr) {
                                if (nraVar2.F == this.s1) {
                                    nraVar2.r.g1(this.s, this.w - nraVar2.n.getPaddingTop());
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
        nra nraVar;
        nra[] nraVarArr = this.n0;
        if (nraVarArr != null && (nraVar = nraVarArr[0]) != null && (!this.n1 || !m0(nraVar.F))) {
            boolean m0 = m0(nraVarArr[0].F);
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
            nra[] nraVarArr = this.n0;
            if (i < nraVarArr.length) {
                int childCount = nraVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = nraVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof mz2) {
                        ImageReceiver photoImage = ((mz2) childAt).getPhotoImage();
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
        nra[] nraVarArr;
        try {
            this.J1.a(e0(gyb.X5));
            pe0 pe0Var = this.G0;
            if (pe0Var != null) {
                pe0Var.a(e0(gyb.s8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(gyb.s8));
            }
            G1();
            invalidate();
            for (nra nraVar : this.n0) {
                if (nraVar != null && nraVar.M) {
                    nraVar.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z3;
        ssa y1 = y1(x1(getClosestTab()));
        rsa rsaVar = y1.c;
        if (rsaVar != null && rsaVar.s != null) {
            ArrayList P = rsaVar.P();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(P)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    rsaVar.s.C(P, true);
                }
            } else if (z3) {
                rsaVar.s.C(this.N1, false);
                rsaVar.f();
            }
        }
        this.N1 = null;
        spa spaVar = this.c0;
        if (z) {
            spaVar.setReorderingAlbums(false);
        } else {
            spaVar.d(false, false);
        }
        nra R = R(y1.a);
        if (R != null) {
            wpa wpaVar = R.h;
            for (int i = 0; i < wpaVar.getChildCount(); i++) {
                View childAt = wpaVar.getChildAt(i);
                if (childAt instanceof wsa) {
                    ((wsa) childAt).l(false, true);
                }
            }
        }
        if (rsaVar != null && rsaVar.y) {
            rsaVar.y = false;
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
        nra nraVar;
        nra nraVar2;
        int measuredWidth2;
        nra nraVar3;
        nra nraVar4;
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
                nra[] nraVarArr = this.n0;
                float x = nraVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < nraVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new gaa(this, (byte) 8));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nraVarArr[1], property, nraVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nraVarArr[1], property, -nraVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = nraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], property, -nraVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(nraVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nraVarArr[0], property, nraVar.getMeasuredWidth()), ObjectAnimator.ofFloat(nraVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.i1.setInterpolator(z2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.i1.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.i1.addListener(new rqa(this, (byte) 1));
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
        nra[] nraVarArr;
        gg9 gg9Var;
        npa npaVar;
        zqa zqaVar;
        opa opaVar;
        View[] viewPages;
        for (nra nraVar : this.n0) {
            if (nraVar != null && nraVar.getVisibility() == 0) {
                if (nraVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (ktc.c(nraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        nraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (nraVar.F == 14 && (opaVar = this.b0) != null && opaVar.getParent() == nraVar) {
                    for (View view : opaVar.h.getViewPages()) {
                        if ((view instanceof i39) && view.getVisibility() == 0) {
                            za zaVar = ((i39) view).f;
                            em0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (nraVar.F == 12 && (zqaVar = this.W) != null && zqaVar.getParent() == nraVar) {
                        gg9Var = zqaVar.a.A0;
                    } else if (nraVar.F == 13 && (npaVar = this.a0) != null && npaVar.getParent() == nraVar) {
                        gg9Var = npaVar.getCurrentListView();
                    } else {
                        gg9Var = nraVar.h;
                    }
                    if (gg9Var != null && gg9Var.getVisibility() == 0) {
                        em0.a(gg9Var, canvas, rectF, gg9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        ssa z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tsa.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            opa opaVar = this.b0;
            if (opaVar == null || !opaVar.h()) {
                spa spaVar = this.c0;
                if ((spaVar == null || !spaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final ssa y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        ssa ssaVar = (ssa) hashMap.get(valueOf);
        if (ssaVar == null) {
            ssa ssaVar2 = new ssa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), ssaVar2);
            this.s2.put(Integer.valueOf(ssaVar2.a), Integer.valueOf(i));
            return ssaVar2;
        }
        return ssaVar;
    }

    public final void z() {
        oqa oqaVar = this.L0;
        if (!oqaVar.e(oqaVar.getCurrentTabId())) {
            int firstTabId = oqaVar.getFirstTabId();
            oqaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        isa[] isaVarArr = this.w1;
        isaVarArr[i].a.clear();
        isaVarArr[i].b[0].clear();
        isaVarArr[i].b[1].clear();
        isa isaVar = isaVarArr[i];
        isaVar.j[0] = i2;
        isaVar.i[0] = false;
        isaVar.l = false;
        isaVar.m = i3;
        isaVar.n = (isaVar.e() - i3) - 1;
        isa isaVar2 = isaVarArr[i];
        if (isaVar2.n < 0) {
            isaVar2.n = 0;
        }
        isaVar2.k = i2;
        isaVar2.o = true;
        isaVar2.g = false;
        isaVar2.p++;
        nra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                nra[] nraVarArr = this.n0;
                if (i4 < nraVarArr.length) {
                    nra nraVar = nraVarArr[i4];
                    if (nraVar.F == i) {
                        nraVar.x.g1(Math.min(isaVarArr[i].e() - 1, isaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final ssa z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (ssa) this.r2.get(num);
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
    public final void o(ki3 ki3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v(ki3 ki3Var) {
    }

    @Override
    public final void w(ki3 ki3Var) {
    }
}
