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
public abstract class kra extends FrameLayout implements fwb, zu7, uh3, bf9 {
    public byte A0;
    public boolean A1;
    public final Drawable B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public final NumberTextView D0;
    public int D1;
    public final bo4 E;
    public final LinearLayout E0;
    public VelocityTracker E1;
    public final boolean F;
    public final ImageView F0;
    public boolean F1;
    public final long G;
    public final oe0 G0;
    public final ypa G1;
    public final a H;
    public final ArrayList H0;
    public yl5 H1;
    public final xta I;
    public final ArrayList I0;
    public final iwb I1;
    public final eua J;
    public final ArrayList J0;
    public final s45 J1;
    public final qpa K;
    public final ArrayList K0;
    public final t7d K1;
    public final era L;
    public final gpa L0;
    public boolean L1;
    public final yqa M;
    public final dpa M0;
    public final po M1;
    public final xqa N;
    public final pm1 N0;
    public ArrayList N1;
    public final xqa O;
    public AnimatorSet O0;
    public qz8 O1;
    public final xqa P;
    public final jna P0;
    public final aua P1;
    public final tqa Q;
    public final ArrayList Q0;
    public int Q1;
    public final zpa R;
    public float R0;
    public boolean R1;
    public final xpa S;
    public final em3 S0;
    public int S1;
    public final vpa T;
    public final FrameLayout T0;
    public AnimatorSet T1;
    public final vqa U;
    public final cpa U0;
    public final SparseArray U1;
    public final wqa V;
    public final int V0;
    public long V1;
    public final rpa W;
    public final Paint W0;
    public boolean W1;
    public boolean X0;
    public int X1;
    public boolean Y0;
    public final npa Y1;
    public bd9 Z0;
    public keb Z1;
    public boolean a;
    public final foa a0;
    public final int[] a1;
    public float a2;
    public boolean b;
    public final goa b0;
    public int b1;
    public boolean b2;
    public boolean c;
    public final koa c0;
    public final SparseArray[] c1;
    public SpannableStringBuilder c2;
    public boolean d;
    public final wpa d0;
    public int d1;
    public int d2;
    public int e;
    public final c06 e0;
    public boolean e1;
    public jqa e2;
    public int f;
    public final tpa f0;
    public long f1;
    public sm0 f2;
    public final hra g0;
    public TLRPC.ChatFull g1;
    public vy8 g2;
    public float h;
    public final eoa h0;
    public TLRPC.UserFull h1;
    public boolean h2;
    public final hra i0;
    public AnimatorSet i1;
    public int i2;
    public final gqa j0;
    public boolean j1;
    public int j2;
    public final gqa k0;
    public boolean k1;
    public int k2;
    public final gqa l0;
    public boolean l1;
    public int l2;
    public final cqa m0;
    public final long m1;
    public y35 m2;
    public float n;
    public final eqa[] n0;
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
    public final qoa u1;
    public int u2;
    public final la9 v0;
    public float v1;
    public boolean v2;
    public int w;
    public final t7 w0;
    public final zqa[] w1;
    public int w2;
    public int x;
    public final t7 x0;
    public final cra x1;
    public int x2;
    public final Rect y;
    public final t7 y0;
    public final e y1;
    public final t7 z0;
    public int z1;
    public static final int[] y2 = {0, 1, 2, 4};
    public static final ii3 z2 = new ii3((byte) 3);
    public static final int A2 = bm.M(7.0f);
    public static final int B2 = bm.M(7.0f) + bm.M(14.0f);

    public kra(android.content.Context r40, long r41, defpackage.cra r43, int r44, java.util.ArrayList r45, org.telegram.tgnet.TLRPC.ChatFull r46, org.telegram.tgnet.TLRPC.UserFull r47, int r48, int r49, org.telegram.ui.ActionBar.e r50, defpackage.ypa r51, int r52, defpackage.iwb r53, defpackage.sm0 r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.<init>(android.content.Context, long, cra, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, ypa, int, iwb, sm0):void");
    }

    public static wi H(int i, long j, iwb iwbVar, Context context) {
        wi wiVar = new wi(context, iwbVar);
        ImageView imageView = (ImageView) wiVar.d;
        TextView textView = (TextView) wiVar.c;
        if (i == 0) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747866, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747868, null));
            return wiVar;
        } else if (i == 1) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747827, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747828, null));
            return wiVar;
        } else if (i == 2) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747822, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747823, null));
            return wiVar;
        } else if (i == 3) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747824, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747825, null));
            return wiVar;
        } else if (i == 4) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747829, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747830, null));
            return wiVar;
        } else if (i == 5) {
            if (gi3.B(j)) {
                textView.setText(kh6.M0(2131747826, null));
                return wiVar;
            }
            textView.setText(kh6.M0(2131747878, null));
            return wiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(kh6.M0(2131747876, null));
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
        if (view instanceof ora) {
            return ((ora) view).getMessageId();
        }
        if (view instanceof dna) {
            return ((dna) view).getMessage().f1();
        }
        if (view instanceof yma) {
            return ((yma) view).getMessage().f1();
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

    public static reb b(kra kraVar) {
        return kraVar.getStoriesController();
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
        if (we2.b0(this.y1.getCurrentAccount(), this.m1)) {
            return this.G;
        }
        return 0L;
    }

    private hra getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public reb getStoriesController() {
        return xi7.s1(this.y1.getCurrentAccount()).O1();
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

    public static void q1(eqa eqaVar, zqa[] zqaVarArr, boolean z) {
        wx9 wx9Var;
        if (z) {
            if (bna.q1 > 0 && eqaVar.G == null && !eqaVar.I && eqaVar.h.getFastScroll() != null && eqaVar.h.getFastScroll().b0 && eqaVar.h.getFastScroll().getVisibility() == 0 && zqaVarArr[0].e() >= 50) {
                int i = bna.q1;
                int i2 = i - 1;
                if (i != i2) {
                    bna.q1 = i2;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", bna.q1).apply();
                }
                eqaVar.I = true;
                Context context = eqaVar.getContext();
                mz8 mz8Var = new mz8(context, (byte) 7);
                TextView textView = new TextView(context);
                bh4.u(14.0f, 2131745072, 1, textView, null);
                textView.setMaxLines(3);
                int i3 = nwb.gg;
                lxb.X(textView, i3, null);
                int M = bm.M(6.0f);
                int i4 = nwb.hg;
                ShapeDrawable b0 = nwb.b0(M, nwb.x0(null, i4, false));
                hxb M2 = lxb.M(i4);
                mz8Var.setBackground(b0);
                lxb.j(mz8Var, b0, M2, null, null);
                mz8Var.addView(textView, k1f.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(vo2.o(nwb.x0(null, i3, false), 76));
                paint2.setColor(nwb.x0(null, i3, false));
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
                mz8Var.addView((View) view, k1f.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                eqaVar.G = mz8Var;
                eqaVar.addView(mz8Var, k1f.c(-2.0f, -2));
                eqaVar.G.setAlpha(0.0f);
                eqaVar.G.setScaleX(0.8f);
                eqaVar.G.setScaleY(0.8f);
                eqaVar.G.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                eqaVar.invalidate();
                wx9 wx9Var2 = new wx9(eqaVar, mz8Var, (byte) 26);
                eqaVar.H = wx9Var2;
                bm.g3(wx9Var2, 4000L);
            }
        } else if (eqaVar.G != null && (wx9Var = eqaVar.H) != null) {
            bm.r(wx9Var);
            eqaVar.H.run();
            eqaVar.H = null;
            eqaVar.G = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        xta xtaVar = this.I;
        if (xtaVar != null) {
            xtaVar.setEnabled(z);
        } else {
            this.H.setEnabled(z);
        }
    }

    private void setPageOverscan(dqa dqaVar) {
        if (this.h2 && dqaVar != null) {
            dqaVar.k3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dqaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i2 = -this.j2;
                if (i != i2 || marginLayoutParams.bottomMargin != (-this.k2)) {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.bottomMargin = -this.k2;
                    dqaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        aua auaVar = this.P1;
        if (auaVar != null) {
            auaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new una(this, z, (byte) 1)).start();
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

    public final void A(defpackage.eqa r34, defpackage.hf9 r35, defpackage.ra6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.A(eqa, hf9, ra6):void");
    }

    public final void A0(String str) {
        getStoriesController().q(this.m1, str, new coa(this, (byte) 0));
    }

    public final hra A1(int i) {
        jra z1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.B(android.view.MotionEvent):boolean");
    }

    public final void B0(TL_stories.StoryItem storyItem, leb lebVar) {
        getStoriesController().b(lebVar.a, this.m1, storyItem);
        bm.g3(new wx9(this, lebVar, (byte) 28), 100L);
    }

    public final hra B1(int i) {
        jra z1;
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
                ((eua) t7Var).Y(z5, z);
            }
            eua euaVar = this.J;
            if (euaVar != null) {
                if (z4 && s() && !n0() && h0(closestTab)) {
                    z6 = true;
                }
                euaVar.Y(z6, z3);
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.m1, str, new jp9(this, storyItem, (byte) 7));
    }

    public final int C1(mf9 mf9Var) {
        if (mf9Var == this.f0) {
            return 8;
        }
        if (mf9Var == this.h0) {
            return 9;
        }
        for (jra jraVar : this.r2.values()) {
            if (jraVar.c == mf9Var) {
                return jraVar.a;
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
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[0];
        if (eqaVar != null && eqaVarArr[1] != null) {
            float f2 = 0.0f;
            koa koaVar = this.c0;
            if (koaVar != null) {
                if (m0(eqaVar.F) && eqaVarArr[0].F != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (eqaVarArr[1].getVisibility() == 0) {
                    if (m0(eqaVarArr[1].F) && eqaVarArr[1].F != 9) {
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
                        measuredWidth = eqaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    koaVar.setTranslationX(measuredWidth);
                } else {
                    koaVar.setTranslationX(eqaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(koaVar.getTranslationX()) / koaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < eqaVarArr.length; i++) {
                    if (eqaVarArr[i].getVisibility() == 0) {
                        ooa ooaVar = eqaVarArr[i].h;
                        if (ooaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = ooaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            S = -1;
                        } else {
                            S = RecyclerView.S(childAt);
                        }
                        if (S == 0) {
                            f = childAt.getY() - ooaVar.getPaddingTop();
                        } else if (ooaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -bm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (eqaVarArr[i].getTranslationX() / eqaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / bm.O(48.0f)));
                float U1 = bm.U1(0.9f, 1.0f, l);
                koaVar.setAlpha(l);
                koaVar.setScaleX(U1);
                koaVar.setScaleY(U1);
                koaVar.setTranslationY(this.Q1 + f3);
                f2 = abs;
            }
            em3 em3Var = this.S0;
            if (em3Var != null) {
                em3Var.setTranslationY(this.Q1);
            }
            if (this.a2 != f2) {
                this.a2 = f2;
                invalidate();
            }
        }
    }

    public final void D0(HashSet hashSet, TL_stories.StoryItem storyItem, wz5 wz5Var, leb lebVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(lebVar.a));
        long j = this.m1;
        if (contains) {
            getStoriesController().b(lebVar.a, j, storyItem);
            a0 = kh6.a0(null, null, 2131744321, lebVar.b);
        } else {
            reb storiesController = getStoriesController();
            int i = lebVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = kh6.a0(null, null, 2131744081, lebVar.b);
        }
        m41.b0(this.y1).Q(2131623990, 36, bm.V2(a0)).j();
        wz5Var.v();
    }

    public final int D1(mf9 mf9Var) {
        if (mf9Var == this.g0) {
            return 8;
        }
        if (mf9Var == this.i0) {
            return 9;
        }
        for (jra jraVar : this.r2.values()) {
            if (jraVar.d == mf9Var) {
                return jraVar.a;
            }
        }
        return -1;
    }

    public final boolean E() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.E():boolean");
    }

    public final void E0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.m1, storyItem);
    }

    public final void E1(boolean z) {
        eqa[] eqaVarArr;
        eqa[] eqaVarArr2;
        t7 t7Var;
        ag9 ag9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        ag9 ag9Var2;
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
        ag9 ag9Var3;
        int i8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        ag9 ag9Var4;
        goa goaVar = this.b0;
        if (goaVar != null) {
            goaVar.j();
        }
        int i13 = 0;
        while (true) {
            eqaVarArr = this.n0;
            if (i13 >= eqaVarArr.length) {
                break;
            }
            eqaVarArr[i13].h.G0();
            i13++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eqaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = bm.M(M0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        mf9 adapter = eqaVarArr[z ? 1 : 0].h.getAdapter();
        mf9 mf9Var = this.f0;
        c06 c06Var = this.e0;
        if (adapter == mf9Var) {
            c06Var.h(null);
        }
        boolean z13 = this.Y0;
        xta xtaVar = this.I;
        ypa ypaVar = this.G1;
        a aVar = this.H;
        String str = "";
        tqa tqaVar = this.Q;
        t7 t7Var2 = this.q0;
        int i14 = 100;
        if (z13 && this.X0) {
            eqa eqaVar = eqaVarArr[z ? 1 : 0];
            if (eqaVar.f == null) {
                eqaVar.f = new ag9();
            }
            eqa eqaVar2 = eqaVarArr[z ? 1 : 0];
            ag9 ag9Var5 = eqaVar2.f;
            wqa wqaVar = this.V;
            cqa cqaVar = this.m0;
            gqa gqaVar = this.k0;
            gqa gqaVar2 = this.l0;
            gqa gqaVar3 = this.j0;
            if (z) {
                int i15 = eqaVar2.F;
                if (i15 != 0) {
                    ag9Var4 = ag9Var5;
                    if (i15 != 2 && i15 != 5 && i15 != 6 && (i15 != 7 || ypaVar.Y())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i16 = eqaVarArr[z ? 1 : 0].F;
                        if (i16 == 1) {
                            if (gqaVar3 != null) {
                                gqaVar3.G(str2, false);
                                if (adapter != gqaVar3) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar3);
                                }
                            }
                        } else if (i16 == 3) {
                            if (gqaVar2 != null) {
                                gqaVar2.G(str2, false);
                                if (adapter != gqaVar2) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar2);
                                }
                            }
                        } else if (i16 == 4) {
                            if (gqaVar != null) {
                                gqaVar.G(str2, false);
                                if (adapter != gqaVar) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar);
                                }
                            }
                        } else if (i16 == 7) {
                            if (cqaVar != null) {
                                cqaVar.F(str2, false);
                                if (adapter != cqaVar) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(cqaVar);
                                }
                            }
                        } else if (i16 == 11) {
                            if (wqaVar != null) {
                                wqaVar.E(this.Z0, str2);
                                if (adapter != wqaVar) {
                                    h1(adapter);
                                    eqaVarArr[z ? 1 : 0].h.setAdapter(wqaVar);
                                }
                            }
                        } else if (i16 == 15 && tqaVar != null && adapter != tqaVar) {
                            h1(adapter);
                            ooa ooaVar = eqaVarArr[z ? 1 : 0].h;
                            tqaVar.r = ooaVar;
                            ooaVar.setAdapter(tqaVar);
                        }
                    }
                }
                this.Y0 = false;
                dpa dpaVar = this.M0;
                if (dpaVar != null) {
                    dpaVar.g(false);
                }
                this.X0 = false;
                E1(true);
                return;
            }
            ag9Var4 = ag9Var5;
            if (eqaVar2.h != null) {
                int i17 = eqaVar2.F;
                if (i17 == 1) {
                    if (adapter != gqaVar3) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar3);
                    }
                    gqaVar3.f();
                } else if (i17 == 3) {
                    if (adapter != gqaVar2) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar2);
                    }
                    gqaVar2.f();
                } else if (i17 == 4) {
                    if (adapter != gqaVar) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(gqaVar);
                    }
                    gqaVar.f();
                } else if (i17 == 7) {
                    if (adapter != cqaVar) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(cqaVar);
                    }
                    cqaVar.f();
                } else if (i17 == 11) {
                    if (adapter != wqaVar) {
                        h1(adapter);
                        eqaVarArr[z ? 1 : 0].h.setAdapter(wqaVar);
                    }
                    wqaVar.f();
                }
            }
            eqaVarArr2 = eqaVarArr;
            t7Var = t7Var2;
            ag9Var3 = ag9Var4;
            i3 = 4;
            z5 = false;
            z8 = false;
            i5 = 8;
        } else {
            eqa eqaVar3 = eqaVarArr[z ? 1 : 0];
            if (eqaVar3.e == null) {
                eqaVar3.e = new ag9();
            }
            eqa eqaVar4 = eqaVarArr[z ? 1 : 0];
            ag9 ag9Var6 = eqaVar4.e;
            eqaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i18 = eqaVarArr[z ? 1 : 0].F;
            if (i18 == 8 || x0(i18)) {
                layoutParams.topMargin = bm.M(M0());
            }
            ooa ooaVar2 = eqaVarArr[z ? 1 : 0].h;
            int paddingLeft = ooaVar2.getPaddingLeft();
            eqa eqaVar5 = eqaVarArr[z ? 1 : 0];
            eqaVarArr2 = eqaVarArr;
            ooa ooaVar3 = eqaVar5.h;
            int V = V(eqaVar5.F);
            ooaVar3.i3 = V;
            int paddingRight = eqaVarArr2[z ? 1 : 0].h.getPaddingRight();
            ooa ooaVar4 = eqaVarArr2[z ? 1 : 0].h;
            int U = U(w0());
            ooaVar4.j3 = U;
            ooaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i19 = eqaVarArr2[z ? 1 : 0].F;
            int[] iArr = this.p1;
            mf9 mf9Var2 = this.N;
            xpa xpaVar = this.S;
            vqa vqaVar = this.U;
            View view = this.a0;
            rpa rpaVar = this.W;
            t7Var = t7Var2;
            zqa[] zqaVarArr = this.w1;
            if (i19 == 0) {
                mf9 mf9Var3 = this.K;
                if (adapter != mf9Var3) {
                    h1(adapter);
                    eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var3);
                }
                int i20 = -bm.M(1.0f);
                layoutParams.rightMargin = i20;
                layoutParams.leftMargin = i20;
                zqa zqaVar = zqaVarArr[0];
                if (zqaVar.h && !zqaVar.e.isEmpty()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i14 = iArr[0];
                eqaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.B0);
                ag9Var = zqaVarArr[0].x;
                z5 = z11;
                z3 = false;
            } else {
                if (i19 == 1) {
                    zqa zqaVar2 = zqaVarArr[1];
                    if (zqaVar2.h && !zqaVar2.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (adapter != mf9Var2) {
                        h1(adapter);
                        eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var2);
                    }
                } else if (i19 == 2) {
                    zqa zqaVar3 = zqaVarArr[2];
                    if (zqaVar3.h && !zqaVar3.e.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    mf9 mf9Var4 = this.O;
                    if (adapter != mf9Var4) {
                        h1(adapter);
                        eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var4);
                    }
                } else {
                    if (i19 == 3) {
                        mf9 mf9Var5 = this.M;
                        if (adapter != mf9Var5) {
                            h1(adapter);
                            eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var5);
                        }
                    } else if (i19 == 4) {
                        zqa zqaVar4 = zqaVarArr[4];
                        if (zqaVar4.h && !zqaVar4.e.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        mf9 mf9Var6 = this.P;
                        if (adapter != mf9Var6) {
                            h1(adapter);
                            eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var6);
                        }
                    } else {
                        if (i19 == 5) {
                            mf9 mf9Var7 = this.R;
                            if (adapter != mf9Var7) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var7);
                            }
                        } else if (i19 == 15) {
                            if (adapter != tqaVar) {
                                h1(adapter);
                                ooa ooaVar5 = eqaVarArr2[z ? 1 : 0].h;
                                tqaVar.r = ooaVar5;
                                ooaVar5.setAdapter(tqaVar);
                            }
                        } else if (i19 == 6) {
                            if (adapter != xpaVar) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(xpaVar);
                            }
                        } else if (i19 == 7) {
                            mf9 mf9Var8 = this.d0;
                            if (adapter != mf9Var8) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var8);
                            }
                        } else if (m0(i19)) {
                            mf9 A1 = A1(eqaVarArr2[z ? 1 : 0].F);
                            if (adapter != A1) {
                                h1(adapter);
                                eqaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                eqaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            eqa eqaVar6 = eqaVarArr2[z ? 1 : 0];
                            if (eqaVar6.F != 9) {
                                c06Var.h(eqaVar6.h);
                            }
                            i14 = iArr[1];
                        } else {
                            int i21 = eqaVarArr2[z ? 1 : 0].F;
                            if (i21 == 10) {
                                mf9 mf9Var9 = this.T;
                                if (adapter != mf9Var9) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(mf9Var9);
                                }
                            } else if (i21 == 11) {
                                if (adapter != vqaVar) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(vqaVar);
                                    c06 c06Var2 = vqaVar.w;
                                    ooa ooaVar6 = eqaVarArr2[z ? 1 : 0].h;
                                    vqaVar.s = ooaVar6;
                                    c06Var2.h(ooaVar6);
                                }
                                ag9Var = vqaVar.r;
                                z3 = true;
                                z5 = false;
                            } else if (i21 == 12) {
                                if (adapter != null) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (rpaVar.getParent() != eqaVarArr2[z ? 1 : 0]) {
                                    bm.E2(rpaVar);
                                    eqaVarArr2[z ? 1 : 0].addView(rpaVar, k1f.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    o1(bm.M(56.0f) + this.i2, rpaVar);
                                }
                            } else if (i21 == 13) {
                                if (adapter != null) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != eqaVarArr2[z ? 1 : 0]) {
                                    bm.E2(view);
                                    eqaVarArr2[z ? 1 : 0].addView(view);
                                    o1(this.i2, view);
                                }
                            } else if (i21 == 14) {
                                if (adapter != null) {
                                    h1(adapter);
                                    eqaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (goaVar != null && goaVar.getParent() != eqaVarArr2[z ? 1 : 0]) {
                                    bm.E2(goaVar);
                                    eqaVarArr2[z ? 1 : 0].addView(goaVar);
                                    eqaVarArr2[z ? 1 : 0].w.setVisibility(4);
                                }
                            }
                        }
                        ag9Var = ag9Var6;
                        z3 = false;
                        z5 = false;
                    }
                    ag9Var = ag9Var6;
                    z3 = true;
                    z5 = false;
                }
                z5 = z4;
                ag9Var = ag9Var6;
                z3 = true;
            }
            N1(eqaVarArr2[z ? 1 : 0]);
            if (z3) {
                eqaVarArr2[z ? 1 : 0].h.setSections(false);
                ag9Var2 = ag9Var;
            } else {
                ooa ooaVar7 = eqaVarArr2[z ? 1 : 0].h;
                ooaVar7.getClass();
                ag9Var2 = ag9Var;
                lxb.l(ooaVar7, 20, nwb.i6, ooaVar7.o2);
                ooaVar7.U2 = false;
                ooaVar7.I2 = null;
                ooaVar7.J2 = null;
                ooaVar7.M2 = 0.0f;
                ooaVar7.N2 = null;
                ooaVar7.O2 = null;
                ooaVar7.K2 = null;
                te9 te9Var = ooaVar7.H2;
                if (te9Var != null) {
                    ooaVar7.t0(te9Var);
                    ooaVar7.H2 = null;
                }
                il0 il0Var = ooaVar7.S2;
                if (il0Var != null) {
                    ooaVar7.t0(il0Var);
                    ooaVar7.S2 = null;
                }
            }
            M1(eqaVarArr2[z ? 1 : 0]);
            eqa eqaVar7 = eqaVarArr2[z ? 1 : 0];
            int i22 = eqaVar7.F;
            ooa ooaVar8 = eqaVar7.h;
            if (i22 == 11) {
                ooaVar8.setItemAnimator(eqaVar7.d);
            } else {
                ooaVar8.setItemAnimator(null);
                if (vqaVar != null && eqaVarArr2[z ? 1 : 0].h == vqaVar.s) {
                    c06 c06Var3 = vqaVar.w;
                    vqaVar.s = null;
                    c06Var3.h(null);
                }
            }
            if (rpaVar != null && eqaVarArr2[z ? 1 : 0].F != 12 && rpaVar.getParent() == eqaVarArr2[z ? 1 : 0]) {
                rpaVar.a.onRemoveFromParent();
                eqaVarArr2[z ? 1 : 0].removeView(rpaVar);
            }
            if (view != null && eqaVarArr2[z ? 1 : 0].F != 13) {
                ViewParent parent = view.getParent();
                eqa eqaVar8 = eqaVarArr2[z ? 1 : 0];
                if (parent == eqaVar8) {
                    eqaVar8.removeView(view);
                }
            }
            if (goaVar != null && eqaVarArr2[z ? 1 : 0].F != 14) {
                ViewParent parent2 = goaVar.getParent();
                eqa eqaVar9 = eqaVarArr2[z ? 1 : 0];
                if (parent2 == eqaVar9) {
                    eqaVar9.removeView(goaVar);
                }
            }
            int i23 = eqaVarArr2[z ? 1 : 0].F;
            if (i23 != 0 && i23 != 11 && !m0(i23) && (i8 = eqaVarArr2[z ? 1 : 0].F) != 2 && i8 != 5 && i8 != 6 && ((i8 != 7 || ypaVar.Y()) && (i9 = eqaVarArr2[z ? 1 : 0].F) != 10 && i9 != 13 && i9 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (xtaVar != null) {
                            z10 = xtaVar.N;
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
            int i24 = eqaVarArr2[z ? 1 : 0].F;
            if (i24 == 6) {
                if (!xpaVar.e && !xpaVar.h && xpaVar.d.isEmpty()) {
                    xpaVar.E(0L);
                }
            } else if (i24 != 7) {
                if (m0(i24)) {
                    hra A12 = A1(eqaVarArr2[z ? 1 : 0].F);
                    if (A12 != null) {
                        keb kebVar = A12.s;
                        A12.P();
                        apa apaVar = eqaVarArr2[z ? 1 : 0].w;
                        if (kebVar != null && (kebVar.k() || (f0() && kebVar.g() > 0))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        apaVar.e(z6, z);
                        if (kebVar != null && kebVar.g() > 0 && !u0()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z5 = z7;
                    }
                } else {
                    int i25 = eqaVarArr2[z ? 1 : 0].F;
                    if (i25 != 10 && i25 != 11 && i25 != 12 && i25 != 13 && i25 != 14) {
                        if (i25 == 15) {
                            i25 = 8;
                        }
                        zqa zqaVar5 = zqaVarArr[i25];
                        if (!zqaVar5.g && !zqaVar5.i[0] && zqaVar5.a.isEmpty()) {
                            zqaVarArr[i25].g = true;
                            mf9Var2.f();
                            if (i25 == 0) {
                                byte b = zqaVarArr[0].q;
                                if (b == 1) {
                                    i2 = 6;
                                } else if (b == 2) {
                                    i2 = 7;
                                }
                                e eVar = this.y1;
                                eVar.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar.getClassGuid(), zqaVarArr[i2].p, null, null);
                            }
                            i2 = i25;
                            e eVar2 = this.y1;
                            eVar2.getMediaDataController().Q0(this.m1, 50, 0, 0, i2, this.G, 1, eVar2.getClassGuid(), zqaVarArr[i2].p, null, null);
                        }
                    }
                }
            }
            int i26 = eqaVarArr2[z ? 1 : 0].F;
            if (i26 != 8 && !x0(i26)) {
                eqa eqaVar10 = eqaVarArr2[z ? 1 : 0];
                if (eqaVar10.F == 9) {
                    if (v0()) {
                        eqaVarArr2[z ? 1 : 0].w.b.setVisibility(8);
                        eqaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                    } else {
                        eqaVarArr2[z ? 1 : 0].w.b.setVisibility(0);
                        eqaVarArr2[z ? 1 : 0].w.setStickerType(11);
                        eqaVarArr2[z ? 1 : 0].w.f.setVisibility(0);
                        eqaVarArr2[z ? 1 : 0].w.f.h(g(), false);
                    }
                    eqaVarArr2[z ? 1 : 0].w.d.setText(kh6.M0(2131747916, null));
                    ic6 ic6Var = eqaVarArr2[z ? 1 : 0].w.e;
                    if (w0()) {
                        str = kh6.M0(2131747917, null);
                    }
                    ic6Var.setText(str);
                    i3 = 4;
                    eqaVarArr2[z ? 1 : 0].w.f.setOnClickListener(new kna(this, (byte) 4));
                    i5 = 8;
                } else {
                    i3 = 4;
                    eqaVar10.w.b.setVisibility(0);
                    eqaVarArr2[z ? 1 : 0].w.setStickerType(1);
                    eqaVarArr2[z ? 1 : 0].w.d.setText(kh6.M0(2131747837, null));
                    eqaVarArr2[z ? 1 : 0].w.e.setText(kh6.M0(2131745471, null));
                    i5 = 8;
                    eqaVarArr2[z ? 1 : 0].w.f.setVisibility(8);
                }
            } else {
                i3 = 4;
                eqa eqaVar11 = eqaVarArr2[z ? 1 : 0];
                apa apaVar2 = eqaVar11.w;
                boolean x0 = x0(eqaVar11.F);
                int x1 = x1(eqaVarArr2[z ? 1 : 0].F);
                lf0 lf0Var = apaVar2.b;
                l61 l61Var = apaVar2.f;
                if (!x0 && !v0() && !o0()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                lf0Var.setVisibility(i4);
                if (x0) {
                    l61Var.setVisibility(0);
                    l61Var.h(kh6.M0(2131744395, null), false);
                    i5 = 8;
                } else if (v0()) {
                    i5 = 8;
                    l61Var.setVisibility(8);
                } else {
                    i5 = 8;
                    apaVar2.setStickerType(11);
                    if (!u0()) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    l61Var.setVisibility(i6);
                    l61Var.h(g(), false);
                }
                dya dyaVar = apaVar2.d;
                if (x0) {
                    dyaVar.setText(kh6.M0(2131744373, null));
                    apaVar2.e.setText(kh6.M0(2131744374, null));
                } else {
                    if (!u0()) {
                        if (w0()) {
                            i7 = 2131747846;
                        } else {
                            i7 = 2131747817;
                        }
                    } else {
                        i7 = 2131747874;
                    }
                    dyaVar.setText(kh6.M0(i7, null));
                    ic6 ic6Var2 = apaVar2.e;
                    if (w0()) {
                        str = kh6.M0(2131747818, null);
                    }
                    ic6Var2.setText(str);
                }
                l61Var.setOnClickListener(new v19(this, x0, x1, (byte) 1));
            }
            z8 = false;
            eqaVarArr2[z ? 1 : 0].h.setVisibility(0);
            ag9Var3 = ag9Var2;
        }
        int i27 = i14;
        eqa eqaVar12 = eqaVarArr2[z ? 1 : 0];
        eqaVar12.b = z5;
        I1(eqaVar12, z8);
        eqaVarArr2[z ? 1 : 0].x.x1(i27);
        eqaVarArr2[z ? 1 : 0].h.c0();
        if (ag9Var3 != null) {
            eqaVarArr2[z ? 1 : 0].h.setRecycledViewPool(ag9Var3);
            eqaVarArr2[z ? 1 : 0].n.setRecycledViewPool(ag9Var3);
        }
        if (this.A0 == 2) {
            if (xtaVar != null) {
                z12 = xtaVar.N;
            } else {
                z12 = aVar.o0;
            }
            if (z12) {
                this.C0 = true;
                if (xtaVar != null) {
                    xtaVar.x(true);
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
        foa foaVar = this.a0;
        if (foaVar != null) {
            foaVar.h();
            foaVar.j();
        }
        p1(false);
        O1(z);
        vqa vqaVar = this.U;
        if (vqaVar != null) {
            vqaVar.x.clear();
        }
        return true;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem, String str) {
        qz8 qz8Var = new qz8(this, i, storyItem, (byte) 10);
        reb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.m1, arrayList);
        m41.b0(this.y1).K(2131623980, bm.V2(kh6.G(1, "StoryRemovedFromAlbumTitle", str)), kh6.M0(2131743473, null), qz8Var).j();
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
        xta xtaVar = this.I;
        if (xtaVar != null) {
            t7Var = xtaVar.A().a(i, i2);
        } else {
            int i3 = nwb.z8;
            int e0 = e0(i3);
            int i4 = nwb.y8;
            t7 t7Var2 = new t7(context, null, e0, e0(i4), false, null);
            t7Var2.setIcon(i2);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.E0.addView(t7Var2, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
            this.Q0.add(t7Var2);
            la9 iconView = t7Var2.getIconView();
            iwb iwbVar = this.I1;
            if (iconView != null) {
                lxb.s(t7Var2.getIconView(), i4, iwbVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                hxb M = lxb.M(i3);
                t7Var2.setBackground(background);
                lxb.j(t7Var2, background, null, M, iwbVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void G0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.m1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        m41.b0(this.y1).G(2131623980, 5000, kh6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void G1() {
        if (this.I == null) {
            try {
                int e0 = e0(nwb.y8);
                int e02 = e0(nwb.z8);
                if (e0 != this.w2 || e02 != this.x2) {
                    this.w2 = e0;
                    this.x2 = e02;
                    t7[] t7VarArr = {this.x0, this.w0, this.y0, this.z0, this.o0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                nwb.H1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void H0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void H1() {
        if (q0()) {
            post(new jna(this, (byte) 14));
            return;
        }
        qpa qpaVar = this.K;
        if (qpaVar != null) {
            qpaVar.f();
        }
        xqa xqaVar = this.N;
        if (xqaVar != null) {
            xqaVar.f();
        }
        xqa xqaVar2 = this.O;
        if (xqaVar2 != null) {
            xqaVar2.f();
        }
        yqa yqaVar = this.M;
        if (yqaVar != null) {
            yqaVar.X(false);
        }
        xqa xqaVar3 = this.P;
        if (xqaVar3 != null) {
            xqaVar3.f();
        }
        tqa tqaVar = this.Q;
        if (tqaVar != null) {
            tqaVar.f();
        }
        zpa zpaVar = this.R;
        if (zpaVar != null) {
            zpaVar.f();
        }
        tpa tpaVar = this.f0;
        if (tpaVar != null) {
            tpaVar.f();
        }
        for (jra jraVar : this.r2.values()) {
            jraVar.c.f();
        }
    }

    public boolean I() {
        return this instanceof ek5;
    }

    public final void I0(int i, long j) {
        geb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = xi7.s1(i2).j1(A.b);
        tL_deleteAlbum.album_id = ((leb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final void I1(eqa eqaVar, boolean z) {
        boolean z3;
        Integer num = 1;
        int i = 0;
        if (eqaVar.b && this.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        oe9 fastScroll = eqaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = eqaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            eqaVar.c.cancel();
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
                eqaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new si4(fastScroll));
            eqaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        goa goaVar = this.b0;
        if (goaVar != null && goaVar.h()) {
            k29 currentPage = goaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            goaVar.m(false, false);
        }
        koa koaVar = this.c0;
        if (koaVar != null && koaVar.f) {
            v1(false);
        }
    }

    public final void J0(int i, String str, long j) {
        geb A = getStoriesController().A(j, true);
        int i2 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((leb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = xi7.s1(i2).j1(A.b);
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
                int i = nwb.z8;
                pg0 f0 = nwb.f0(e0(i), 5, -1);
                hxb M = lxb.M(i);
                t7Var.setBackground(f0);
                lxb.j(t7Var, f0, null, M, this.I1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        eqa[] eqaVarArr = this.n0;
        motionEvent.offsetLocation(x - eqaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - eqaVarArr[0].getY()) - eqaVarArr[0].h.getFastScroll().getY());
        return eqaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(boolean z) {
        long j = this.G;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !u0()) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = y2[i2];
                zqa[] zqaVarArr = this.w1;
                if (!zqaVarArr[i3].h || z) {
                    long j2 = this.m1;
                    if (!gi3.B(j2)) {
                        zqaVarArr[i3].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i3 == 0) {
                            byte b = zqaVarArr[i3].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new ht6(this, zqaVarArr[i3].p, i3, (byte) 2)), eVar.getClassGuid());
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
        goa goaVar = this.b0;
        if (goaVar != null) {
            int M = bm.M(48.0f) + this.i2;
            em3 em3Var = this.S0;
            if (em3Var != null) {
                i = (int) em3Var.c(bm.M(7.0f));
            } else {
                i = 0;
            }
            goaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        zqa[] zqaVarArr = this.x1.n;
        if (zqaVarArr == null) {
            return false;
        }
        zqa[] zqaVarArr2 = this.w1;
        if (i == 0) {
            zqa zqaVar = zqaVarArr2[i];
            if (!zqaVar.h) {
                int[] iArr = zqaVar.f;
                int[] iArr2 = zqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = zqaVarArr2[i].f;
            int[] iArr4 = zqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        zqaVarArr2[i].a.addAll(zqaVarArr[i].a);
        zqaVarArr2[i].c.addAll(zqaVarArr[i].c);
        for (Map.Entry entry : zqaVarArr[i].d.entrySet()) {
            zqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i2 = 0; i2 < 2; i2++) {
            zqaVarArr2[i].b[i2] = zqaVarArr[i].b[i2].clone();
            zqa zqaVar2 = zqaVarArr2[i];
            int[] iArr5 = zqaVar2.j;
            zqa zqaVar3 = zqaVarArr[i];
            iArr5[i2] = zqaVar3.j[i2];
            zqaVar2.i[i2] = zqaVar3.i[i2];
        }
        zqaVarArr2[i].e.addAll(zqaVarArr[i].e);
        return !zqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i) {
        int i2;
        int i3 = 2;
        zqa[] zqaVarArr = this.w1;
        if (i == 0) {
            byte b = zqaVarArr[0].q;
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
        zqaVarArr[i].g = true;
        e eVar = this.y1;
        eVar.getMediaDataController().Q0(this.m1, 50, 0, zqaVarArr[i].k, i2, this.G, 1, eVar.getClassGuid(), zqaVarArr[i].p, null, null);
    }

    public final void L1(boolean z) {
        goa goaVar;
        koa koaVar;
        boolean z3 = true;
        C(true, true);
        la9 la9Var = this.v0;
        if (la9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.Y0 && (((goaVar = this.b0) == null || !goaVar.h()) && ((koaVar = this.c0) == null || !koaVar.f))) {
            f = Utilities.i(this.r0 + this.s0, 1.0f, 0.0f);
        }
        la9Var.setAlpha(f);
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

    public final boolean M(int i, iqa iqaVar) {
        final ?? r14;
        iqa iqaVar2;
        iqa iqaVar3;
        boolean z;
        boolean z3;
        keb kebVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        foa foaVar;
        ?? r13;
        int i2;
        j5b j5bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z4;
        iqa iqaVar4;
        c8 c8Var2;
        c8 c8Var3;
        jra z1;
        boolean m0 = m0(i);
        e eVar = this.y1;
        int currentAccount = eVar.getCurrentAccount();
        xi7 s1 = xi7.s1(currentAccount);
        long j = this.m1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (x0(i) && h && (z1 = z1(i)) != null) {
            int i3 = z1.b;
            iqaVar.Y(2131231771, new ona(this, i3, (byte) 0), kh6.M0(2131744388, null), false, true);
            h(iqaVar, eVar, this.m1, i3);
            iqaVar.Y(2131232808, new ona(this, i3, (byte) 2), kh6.M0(2131744380, null), false, true);
            iqaVar.Y(2131232118, new ona(this, i3, (byte) 3), kh6.M0(2131744386, null), true, true);
            iqaVar.H();
            i(iqaVar);
            return true;
        }
        if (i == 14) {
            goa goaVar = this.b0;
            if (goaVar != null) {
                k29 currentPage = goaVar.getCurrentPage();
                if (currentPage == null) {
                    j5bVar = null;
                } else {
                    j5bVar = currentPage.e;
                }
                if (j5bVar != null) {
                    long j2 = goaVar.c;
                    int i4 = goaVar.b;
                    if (j2 == njc.h(i4).e()) {
                        w = true;
                    } else if (j2 >= 0) {
                        w = false;
                    } else {
                        w = we2.w(5, xi7.s1(i4).M0(Long.valueOf(-j2)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!j5bVar.c) {
                        str = 0;
                        c8Var = iqaVar.Y(2131231898, new wx9(j5bVar, runnableArr, (byte) 27), kh6.M0(2131750149, null), false, false);
                        z4 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z4 = false;
                    }
                    if (goaVar.b()) {
                        iqaVar.Y(2131231833, new jna(this, (byte) 12), kh6.M0(2131750050, str), false, true);
                        z4 = true;
                    }
                    if (goaVar.e.h()) {
                        if (j5bVar.i().isEmpty() && !currentPage.d) {
                            iqaVar4 = iqaVar;
                        } else {
                            iqaVar.Y(2131232808, new jna(this, (byte) 13), kh6.M0(2131749984, str), false, true);
                            iqaVar4 = iqaVar;
                        }
                        z4 = true;
                    } else {
                        iqaVar4 = iqaVar;
                    }
                    if (z4) {
                        iqaVar4.H();
                    }
                    c8 J = iqaVar4.J(kh6.M0(2131750147, str));
                    c8 J2 = iqaVar4.J(kh6.M0(2131750151, str));
                    c8 J3 = iqaVar4.J(kh6.M0(2131750146, str));
                    c8 J4 = iqaVar4.J(kh6.M0(2131750148, str));
                    if (w) {
                        iqaVar4.H();
                        c8 J5 = iqaVar4.J(kh6.M0(2131750153, str));
                        c8Var3 = iqaVar4.J(kh6.M0(2131750152, str));
                        c8Var2 = J5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    j5b j5bVar2 = j5bVar;
                    daa daaVar = new daa(c8Var, j5bVar2, J, J2, J3, J4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = daaVar;
                    daaVar.run();
                    o29.l(J, j5bVar2, runnableArr[0], 1);
                    o29.l(J2, j5bVar2, runnableArr[0], 2);
                    o29.l(J3, j5bVar2, runnableArr[0], 4);
                    o29.l(J4, j5bVar2, runnableArr[0], 8);
                    if (w) {
                        o29.l(c8Var4, j5bVar2, runnableArr[0], 256);
                        o29.l(c8Var5, j5bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (foaVar = this.a0) != null) {
            int itemsCount = foaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().n4.D2.f()) {
                r13 = 0;
                iqaVar.Y(2131232054, new jna(this, (byte) 5), kh6.M0(2131746383, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !foaVar.d()) {
                iqaVar.Y(2131232808, new jna(this, (byte) 6), kh6.M0(2131746356, r13), false, true);
            }
            if (itemsCount > 0) {
                if (foaVar.d()) {
                    i2 = 2131746354;
                } else {
                    i2 = 2131746355;
                }
                iqaVar.Y(2131232367, new jna(this, (byte) 7), kh6.M0(i2, r13), false, true);
            }
            if (!TextUtils.isEmpty(foaVar.getCurrentLang())) {
                iqaVar.Y(2131232118, new jna(this, (byte) 8), kh6.a0(r13, r13, 2131746357, dcc.F0(foaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            iqaVar.Y(2131232123, new jna(this, (byte) 9), kh6.M0(2131745528, null), false, true);
            iqaVar.H();
            iqaVar.Y(2131232193, new jna(this, (byte) 10), kh6.M0(2131754383, null), false, true);
            iqaVar.Y(2131232118, new jna(this, (byte) 11), kh6.M0(2131751548, null), false, true);
            return true;
        } else {
            if ((i == 8 || x0(i)) && h) {
                r14 = 1;
                iqaVar2 = iqaVar;
                iqaVar2.Y(2131231773, new jna(this, (byte) 3), kh6.M0(2131744397, null), false, true);
                iqaVar2.H();
            } else {
                iqaVar2 = iqaVar;
                r14 = 1;
            }
            i(iqaVar2);
            if (!gi3.B(j)) {
                if (X1 == null || !X1.bot) {
                    iqaVar2.Y(2131232087, new ona(this, i, r14), kh6.M0(2131752616, null), false, true);
                    if (this.g1 != null && !w0() && (M0 = xi7.s1(currentAccount).M0(Long.valueOf(this.g1.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        iqaVar3 = iqaVar;
                        iqaVar3.Y(2131232061, new jna(this, (byte) 4), kh6.M0(2131747476, null), false, true);
                    } else {
                        iqaVar3 = iqaVar;
                    }
                    zqa[] zqaVarArr = this.w1;
                    if (!m0) {
                        zqa zqaVar = zqaVarArr[0];
                        if (!zqaVar.w || !zqaVar.v) {
                            boolean[] zArr = zqaVar.i;
                            if (zArr[0] && zArr[r14] && zqaVar.l) {
                                return r14;
                            }
                        }
                    }
                    iqaVar3.H();
                    final c8 J6 = iqaVar3.J(kh6.M0(2131748388, null));
                    final c8 J7 = iqaVar3.J(kh6.M0(2131748387, null));
                    if (m0) {
                        final hra A1 = A1(i);
                        if (A1 != null && (kebVar = A1.s) != null) {
                            J6.setChecked(kebVar.n);
                            J7.setChecked(A1.s.o);
                        }
                        J6.setOnClickListener(new View.OnClickListener(this) {
                            public final kra b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final hra hraVar = A1;
                                final c8 c8Var6 = J7;
                                final c8 c8Var7 = J6;
                                kra kraVar = this.b;
                                switch (b) {
                                    case 0:
                                        kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                keb kebVar2;
                                                keb kebVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                hra hraVar2 = hraVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            kebVar2.n = z5;
                                                            kebVar2.o = z6;
                                                            kebVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            kebVar3.n = z7;
                                                            kebVar3.o = z8;
                                                            kebVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                keb kebVar2;
                                                keb kebVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                hra hraVar2 = hraVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            kebVar2.n = z5;
                                                            kebVar2.o = z6;
                                                            kebVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            kebVar3.n = z7;
                                                            kebVar3.o = z8;
                                                            kebVar3.d(true);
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
                        J7.setOnClickListener(new View.OnClickListener(this) {
                            public final kra b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final hra hraVar = A1;
                                final c8 c8Var6 = J6;
                                final c8 c8Var7 = J7;
                                kra kraVar = this.b;
                                switch (b) {
                                    case 0:
                                        kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                keb kebVar2;
                                                keb kebVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                hra hraVar2 = hraVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            kebVar2.n = z5;
                                                            kebVar2.o = z6;
                                                            kebVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            kebVar3.n = z7;
                                                            kebVar3.o = z8;
                                                            kebVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                keb kebVar2;
                                                keb kebVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                hra hraVar2 = hraVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (hraVar2 != null && (kebVar2 = hraVar2.s) != null) {
                                                            boolean z5 = c8Var9.getCheckView().a.q;
                                                            boolean z6 = c8Var8.getCheckView().a.q;
                                                            kebVar2.n = z5;
                                                            kebVar2.o = z6;
                                                            kebVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (hraVar2 != null && (kebVar3 = hraVar2.s) != null) {
                                                            boolean z7 = c8Var9.getCheckView().a.q;
                                                            boolean z8 = c8Var8.getCheckView().a.q;
                                                            kebVar3.n = z7;
                                                            kebVar3.o = z8;
                                                            kebVar3.d(true);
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
                    byte b = zqaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    J6.setChecked(z);
                    byte b2 = zqaVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z3 = false;
                    } else {
                        z3 = r14;
                    }
                    J7.setChecked(z3);
                    J6.setOnClickListener(new View.OnClickListener(this) {
                        public final kra b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = J7;
                            final c8 c8Var7 = J6;
                            final kra kraVar = this.b;
                            switch (b3) {
                                case 0:
                                    kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            kra kraVar2 = kraVar;
                                            switch (b4) {
                                                case 0:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kraVar2.y();
                                                    return;
                                                default:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            kra kraVar2 = kraVar;
                                            switch (b4) {
                                                case 0:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kraVar2.y();
                                                    return;
                                                default:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    J7.setOnClickListener(new View.OnClickListener(this) {
                        public final kra b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = J6;
                            final c8 c8Var7 = J7;
                            final kra kraVar = this.b;
                            switch (b3) {
                                case 0:
                                    kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            kra kraVar2 = kraVar;
                                            switch (b4) {
                                                case 0:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kraVar2.y();
                                                    return;
                                                default:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kraVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    kraVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            kra kraVar2 = kraVar;
                                            switch (b4) {
                                                case 0:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    kraVar2.y();
                                                    return;
                                                default:
                                                    kraVar2.w1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    kraVar2.y();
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

    public final void M1(eqa eqaVar) {
        boolean z;
        boolean g1 = eqaVar.h.g1();
        if (this.e2 != null) {
            if (g1) {
                eqaVar.h.setSectionsDrawBackground(false);
                ooa ooaVar = eqaVar.h;
                ooaVar.setSectionsBackgroundDrawer(new v7a(this, ooaVar, (byte) 4));
            }
            eqaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                eqaVar.h.setSectionsDrawBackground(this.h2);
            }
            if (this.h2 && !g1 && eqaVar.F != 15) {
                z = true;
            } else {
                z = false;
            }
            eqaVar.setDrawPageBackground(z);
        }
        if (eqaVar.F == 15) {
            Drawable drawable = eqaVar.P;
            if (drawable == null) {
                drawable = eqaVar.getBackground();
            }
            Drawable d = pu8.d(drawable, this.y1.getCurrentAccount(), this.m1, nwb.I.o());
            if (!this.h2) {
                eqaVar.setWallpaper(null);
                eqaVar.setBackground(d);
                eqaVar.setOutlineProvider(new sj((byte) 17));
                eqaVar.setClipToOutline(true);
                return;
            }
            eqaVar.setBackground(null);
            eqaVar.setClipToOutline(false);
            eqaVar.setWallpaper(d);
            return;
        }
        eqaVar.setClipToOutline(false);
        eqaVar.setBackground(null);
        eqaVar.setWallpaper(null);
    }

    public final void N(int i, hf9 hf9Var, boolean z) {
        kqa kqaVar;
        ArrayList arrayList = this.w1[i].e;
        int K0 = ((ra6) hf9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (K0 <= ((kqa) arrayList.get(i2)).b) {
                        kqaVar = (kqa) arrayList.get(i2);
                        break;
                    }
                    i2++;
                } else {
                    kqaVar = null;
                    break;
                }
            }
            if (kqaVar == null) {
                kqaVar = (kqa) k10.g(1, arrayList);
            }
            if (kqaVar != null) {
                z0(i, kqaVar.d, kqaVar.b + 1, z);
            }
        }
    }

    public final void N1(eqa eqaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i2 = eqaVar.F;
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
        FrameLayout.LayoutParams d = k1f.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(eqaVar.F) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = eqaVar.s.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        eqaVar.s.setLayoutParams(d);
    }

    public final void O() {
        eqa[] eqaVarArr;
        eqa eqaVar;
        boolean z;
        int i;
        mf9 adapter;
        if (this.r1) {
            int i2 = 0;
            while (true) {
                eqaVarArr = this.n0;
                if (i2 < eqaVarArr.length) {
                    eqaVar = eqaVarArr[i2];
                    if (eqaVar.F == this.s1) {
                        break;
                    }
                    i2++;
                } else {
                    eqaVar = null;
                    break;
                }
            }
            if (eqaVar != null) {
                boolean m0 = m0(eqaVar.F);
                float f = this.q1;
                float f2 = 1.0f;
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                zqa[] zqaVarArr = this.w1;
                if (i3 == 0) {
                    this.r1 = false;
                    int i4 = this.t1;
                    int[] iArr = this.p1;
                    iArr[m0 ? 1 : 0] = i4;
                    if (!m0) {
                        bna.A(i4);
                    } else if (Y(eqaVar.F) >= 5) {
                        bna.E(this.t1);
                    }
                    for (int i5 = 0; i5 < eqaVarArr.length; i5++) {
                        eqa eqaVar2 = eqaVarArr[i5];
                        if (eqaVar2 != null && eqaVar2.h != null && (((i = eqaVar2.F) == 0 || m0(i)) && (adapter = eqaVarArr[i5].h.getAdapter()) != null)) {
                            int b = adapter.b();
                            if (i5 == 0) {
                                zqaVarArr[0].g(false);
                            }
                            eqaVarArr[i5].n.setVisibility(8);
                            eqaVarArr[i5].x.x1(iArr[m0 ? 1 : 0]);
                            eqaVarArr[i5].h.c0();
                            eqaVarArr[i5].h.invalidate();
                            if (adapter.b() == b) {
                                bm.Y3(eqaVarArr[i5].h);
                            } else {
                                adapter.f();
                            }
                        }
                    }
                    if (this.s >= 0) {
                        for (int i6 = 0; i6 < eqaVarArr.length; i6++) {
                            eqa eqaVar3 = eqaVarArr[i6];
                            if (eqaVar3.F == this.s1) {
                                View m = eqaVar3.r.m(this.s);
                                if (m != null) {
                                    this.w = m.getTop();
                                }
                                eqa eqaVar4 = eqaVarArr[i6];
                                eqaVar4.x.g1(this.s, (-eqaVar4.h.getPaddingTop()) + this.w);
                            }
                        }
                        return;
                    }
                    i1();
                } else if (f == 0.0f) {
                    this.r1 = false;
                    if (this.s1 == 0) {
                        zqaVarArr[0].g(false);
                    }
                    eqaVar.n.setVisibility(8);
                    eqaVar.h.invalidate();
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
                    ofFloat.addUpdateListener(new fpa(this, eqaVar, (byte) 0));
                    ofFloat.addListener(new rr1(this, z, m0 ? 1 : 0, eqaVar));
                    ofFloat.setInterpolator(t63.f);
                    ofFloat.setDuration(200L);
                    ofFloat.start();
                }
            }
        }
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i < eqaVarArr.length) {
                int childCount = eqaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = eqaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof dna) {
                        ((dna) childAt).b(false, z);
                    } else if (childAt instanceof ora) {
                        ((ora) childAt).i(false, z);
                    } else if (childAt instanceof gna) {
                        ((gna) childAt).f(false, z);
                    } else if (childAt instanceof yma) {
                        ((yma) childAt).e(false, z);
                    } else if (childAt instanceof cz2) {
                        ((cz2) childAt).c(false, z);
                    } else if (childAt instanceof yh3) {
                        ((yh3) childAt).c0(false, z);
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
        keb kebVar;
        keb kebVar2;
        this.K1.a();
        tpa tpaVar = this.f0;
        if (tpaVar != null && (kebVar2 = tpaVar.s) != null && kebVar2 != null) {
            kebVar2.z(tpaVar.w);
        }
        eoa eoaVar = this.h0;
        if (eoaVar != null && (kebVar = eoaVar.s) != null && kebVar != null) {
            kebVar.z(eoaVar.w);
        }
        for (jra jraVar : this.r2.values()) {
            ira iraVar = jraVar.c;
            keb kebVar3 = iraVar.s;
            if (kebVar3 != null && kebVar3 != null) {
                kebVar3.z(iraVar.w);
            }
        }
    }

    public final void P1(float f) {
        t7 t7Var = this.p0;
        if (t7Var == null) {
            return;
        }
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        float f2 = 0.0f;
        if (eqaVar != null && eqaVar.F == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        eqa eqaVar2 = eqaVarArr[0];
        if (eqaVar2 != null && eqaVar2.F == 11) {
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
        foa foaVar;
        if (!o0()) {
            return kh6.M0(2131752991, null);
        }
        if (z && (foaVar = this.a0) != null) {
            return foaVar.getBotPreviewsSubtitle();
        }
        tpa tpaVar = this.f0;
        if (tpaVar != null && tpaVar.s != null) {
            i = 0;
            i2 = 0;
            for (int i3 = 0; i3 < tpaVar.s.i.size(); i3++) {
                pa7 pa7Var = (pa7) tpaVar.s.i.get(i3);
                TL_stories.StoryItem storyItem = pa7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (pa7.K4(messageMedia.document)) {
                        i2++;
                    } else if (pa7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return kh6.M0(2131752991, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(kh6.G(i, "Images", new Object[0]));
        }
        if (i2 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(kh6.G(i2, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void Q0(int i, View view, pa7 pa7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i3;
        int i4;
        boolean z;
        if (pa7Var != null && !this.r1) {
            koa koaVar = this.c0;
            if (koaVar == null || !koaVar.f) {
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                i5 = 0;
                String str2 = null;
                keb kebVar = null;
                if (this.F1) {
                    int i6 = 8;
                    if (i2 != 8 || q()) {
                        if (pa7.B0(pa7Var.k) == this.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.c1;
                        if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(pa7Var.f1());
                            if (!pa7Var.s(null, false)) {
                                this.d1--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(pa7Var.f1(), pa7Var);
                                if (!pa7Var.s(null, false)) {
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
                        if (view instanceof dna) {
                            dna dnaVar = (dna) view;
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            dnaVar.b(z3, true);
                        } else if (view instanceof pra) {
                            pra praVar = (pra) view;
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            praVar.b(0, z, true);
                        } else if (view instanceof gna) {
                            gna gnaVar = (gna) view;
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            gnaVar.f(z4, true);
                        } else if (view instanceof yma) {
                            yma ymaVar = (yma) view;
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            ymaVar.e(z5, true);
                        } else if (view instanceof cz2) {
                            cz2 cz2Var = (cz2) view;
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            cz2Var.c(z6, true);
                        } else if (view instanceof ora) {
                            ora oraVar = (ora) view;
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z7 = true;
                            }
                            oraVar.i(z7, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    qoa qoaVar = this.u1;
                    zqa[] zqaVarArr = this.w1;
                    e eVar = this.y1;
                    if (i2 == 0) {
                        zqa zqaVar = zqaVarArr[i2];
                        int i7 = i - zqaVar.m;
                        if (i7 >= 0 && i7 < zqaVar.a.size()) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            PhotoViewer.r0().n1(zqaVarArr[i2].a, i7, this.m1, this.f1, this.G, qoaVar);
                        }
                    } else if (i2 != 2 && i2 != 4) {
                        if (i2 == 5) {
                            PhotoViewer.r0().T1(null, eVar, null);
                            int indexOf = zqaVarArr[i2].a.indexOf(pa7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().n1(bh4.t(pa7Var), 0, 0L, 0L, 0L, qoaVar);
                            } else {
                                PhotoViewer.r0().n1(zqaVarArr[i2].a, indexOf, this.m1, this.f1, this.G, qoaVar);
                            }
                        } else if (i2 == 1) {
                            if (view instanceof dna) {
                                dna dnaVar2 = (dna) view;
                                TLRPC.Document F0 = pa7Var.F0();
                                if (dnaVar2.H) {
                                    if (pa7Var.x()) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        int indexOf2 = zqaVarArr[i2].a.indexOf(pa7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().n1(bh4.t(pa7Var), 0, 0L, 0L, 0L, qoaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().n1(zqaVarArr[i2].a, indexOf2, this.m1, this.f1, this.G, qoaVar);
                                        return;
                                    }
                                    bm.t2(pa7Var, eVar.getParentActivity(), eVar);
                                } else if (!dnaVar2.G) {
                                    pa7 message = dnaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    dnaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    dnaVar2.f(true);
                                }
                            }
                        } else if (i2 == 3) {
                            try {
                                if (pa7.o1(pa7Var.k) != null) {
                                    webPage = pa7.o1(pa7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(pa7Var) == null) {
                                            eVar.createArticleViewer(false).L(pa7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        wx3.D0(eVar, pa7Var, this.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((gna) view).F;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    c1(str);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                        } else if (m0(i2)) {
                            hra A1 = A1(i2);
                            if (A1 != null) {
                                kebVar = A1.s;
                            }
                            if (kebVar != null) {
                                zkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = pa7Var.f1();
                                zeb a = zeb.a(this.n0[0].h);
                                a.e = new qj9(kebVar, (byte) 29);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                                    i5 = bm.M(68.0f);
                                }
                                a.s += i5;
                                orCreateStoryViewer.G(context, f1, kebVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof yma) {
                        ((yma) view).a();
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
        eqa eqaVar = this.n0[1];
        if (eqaVar == null || eqaVar.F != 11) {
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
        scaleX.scaleY(f3).withEndAction(new una(this, z, (byte) 0)).setDuration(420L).setInterpolator(t63.h).start();
    }

    public final eqa R(int i) {
        int i2 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i2 < eqaVarArr.length) {
                eqa eqaVar = eqaVarArr[i2];
                if (eqaVar != null && eqaVar.F == i) {
                    return eqaVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final boolean R0(pa7 pa7Var, View view, int i, boolean z) {
        koa koaVar;
        char c;
        int i2;
        int i3;
        final TL_stories.StoryItem storyItem;
        tpa tpaVar;
        keb kebVar;
        if (!this.F1) {
            e eVar = this.y1;
            if (eVar.getParentActivity() != null && pa7Var != null && ((koaVar = this.c0) == null || !koaVar.f)) {
                bm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.m1;
                int i4 = 8;
                if (z && ((x0(getClosestTab()) || getClosestTab() == 8) && !this.F1)) {
                    if (view instanceof ora) {
                        ora oraVar = (ora) view;
                        oraVar.k(oraVar.r, oraVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = pa7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean x0 = x0(getClosestTab());
                        wz5 L = wz5.L(eVar, view);
                        wz5 M = L.M();
                        M.b(2131231246, kh6.M0(2131753741, null), new zo1(L, (byte) 0), false);
                        M.k();
                        wz5.e(M, getStoriesController().A(j, true), hashSet, true, new zt9(this, storyItem2, L, (byte) 21), new tv0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231773, kh6.M0(2131744395, null), new k20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232367, kh6.M0(2131744379, null), new wka(this, pa7Var, view, i, (byte) 3), false);
                        if (x0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232808, kh6.M0(2131744380, null), new ona(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232339, kh6.M0(2131744381, null), new wka(this, x1, storyItem, v, (byte) 4), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (tpaVar = this.f0) != null && (kebVar = tpaVar.s) != null) {
                                if (kebVar.m(storyItem.id)) {
                                    L.b(2131231007, kh6.M0(2131744377, null), new Runnable(this) {
                                        public final kra b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            kra kraVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                                    String M0 = kh6.M0(2131751445, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                                    alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    kraVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, kh6.M0(2131744382, null), new Runnable(this) {
                                        public final kra b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            kra kraVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                                    String M0 = kh6.M0(2131751445, null);
                                                    de deVar = alertDialog$Builder.a;
                                                    deVar.S = M0;
                                                    deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                                    alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                                    deVar.show();
                                                    deVar.i();
                                                    return;
                                                case 1:
                                                    kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    kraVar.G0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232061, kh6.M0(2131744387, null), new Runnable(this) {
                                public final kra b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    kra kraVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                            String M0 = kh6.M0(2131751445, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                            alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                            deVar.show();
                                            deVar.i();
                                            return;
                                        case 1:
                                            kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            kraVar.G0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232118, kh6.M0(2131751556, null), new Runnable(this) {
                            public final kra b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                kra kraVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kraVar.I1, kraVar.getContext());
                                        String M0 = kh6.M0(2131751445, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.S = M0;
                                        deVar.U = kh6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(kh6.M0(2131751556, null), new aoa(kraVar, storyItem3));
                                        alertDialog$Builder.g(kh6.M0(2131752563, null), new zma((byte) 3));
                                        deVar.show();
                                        deVar.i();
                                        return;
                                    case 1:
                                        kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        kraVar.e1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        kraVar.G0(storyItem3);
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
                    if (pa7.B0(pa7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.c1;
                    sparseArrayArr[c].put(pa7Var.f1(), pa7Var);
                    if (!pa7Var.s(null, false)) {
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
                    if (view instanceof dna) {
                        ((dna) view).b(true, true);
                    } else if (view instanceof pra) {
                        ((pra) view).b(i, true, true);
                    } else if (view instanceof gna) {
                        ((gna) view).f(true, true);
                    } else if (view instanceof yma) {
                        ((yma) view).e(true, true);
                    } else if (view instanceof cz2) {
                        ((cz2) view).c(true, true);
                    } else if (view instanceof ora) {
                        ((ora) view).i(true, true);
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
        keb kebVar;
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
                    pa7 pa7Var = (pa7) sparseArrayArr[0].valueAt(i3);
                    tpa tpaVar = this.f0;
                    if (tpaVar != null && (kebVar = tpaVar.s) != null && !kebVar.m(pa7Var.f1())) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.S1(boolean):void");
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
        eqa eqaVar;
        int i;
        int i2;
        eqa eqaVar2;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        eqa[] eqaVarArr = this.n0;
        if (i3 != 0 || eqaVarArr[1].getVisibility() == 0) {
            if (this.k1) {
                eqaVarArr[0].setTranslationX((-f) * eqaVar2.getMeasuredWidth());
                eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth() - (eqaVarArr[0].getMeasuredWidth() * f));
            } else {
                eqaVarArr[0].setTranslationX(eqaVar.getMeasuredWidth() * f);
                eqaVarArr[1].setTranslationX((eqaVarArr[0].getMeasuredWidth() * f) - eqaVarArr[0].getMeasuredWidth());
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
                eqa eqaVar3 = eqaVarArr[0];
                eqaVarArr[0] = eqaVarArr[1];
                eqaVarArr[1] = eqaVar3;
                eqaVar3.setVisibility(8);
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
            eqa[] eqaVarArr = this.n0;
            boolean z = false;
            eqa eqaVar = eqaVarArr[0];
            if (eqaVar != null) {
                int i = eqaVar.F;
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
                        bna.A(T);
                    } else if (Y(eqaVarArr[0].F) >= 5 || x0(eqaVarArr[0].F)) {
                        bna.E(T);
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
            eqa[] eqaVarArr = this.n0;
            boolean z = false;
            eqa eqaVar = eqaVarArr[0];
            if (eqaVar != null) {
                if (!this.n1 || !m0(eqaVar.F)) {
                    int i = eqaVarArr[0].F;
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
                            bna.A(T);
                        } else if (Y(eqaVarArr[0].F) >= 5 || x0(eqaVarArr[0].F)) {
                            bna.E(T);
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
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        if (eqaVar != null && h0(eqaVar.F)) {
            f2 = 0.0f + f;
        }
        eqa eqaVar2 = eqaVarArr[0];
        if (eqaVar2 != null && h0(eqaVar2.F)) {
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
        fra fraVar = this.h0.x;
        if (fraVar != null) {
            if (z && getClosestTab() == 9) {
                z5 = true;
            } else {
                z5 = false;
            }
            fraVar.b(z5);
        }
        fra fraVar2 = this.f0.x;
        if (fraVar2 != null) {
            if (z && getClosestTab() == 8) {
                z4 = true;
            } else {
                z4 = false;
            }
            fraVar2.b(z4);
        }
        for (jra jraVar : this.r2.values()) {
            ira iraVar = jraVar.c;
            if (iraVar.s != null) {
                fra fraVar3 = iraVar.x;
                if (z && getClosestTab() == jraVar.a) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fraVar3.b(z3);
            }
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            dpa dpaVar = this.M0;
            if (dpaVar != null && dpaVar.a() && getSelectedTab() == 11) {
                i = 2131745532;
            } else {
                i = 2131745500;
            }
            t7Var.setSearchFieldHint(kh6.M0(i, null));
        }
        D();
        C(true, true);
    }

    public final float X(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        if (eqaVar != null && t0(eqaVar.F) && eqaVarArr[1].F != 11) {
            f2 = 0.0f + f;
        }
        eqa eqaVar2 = eqaVarArr[0];
        if (eqaVar2 != null && t0(eqaVar2.F) && eqaVarArr[0].F != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public void X0(float f) {
        O0();
    }

    public final int Y(int i) {
        hra A1;
        keb kebVar;
        if (m0(i) && (A1 = A1(i)) != null && (kebVar = A1.s) != null) {
            return kebVar.g();
        }
        return 0;
    }

    public final void Y0(int i, long j, e eVar) {
        new iaa(eVar, j, this.p1[1], new dt7(this, j, i, (byte) 2)).show();
    }

    public final int Z(int i) {
        float f;
        koa koaVar = this.c0;
        if (koaVar != null && (x0(i) || i == 8)) {
            f = koaVar.getVisibilityFactor() * bm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public final void Z0(int i, long j, e eVar) {
        dk.s0(eVar, kh6.M0(2131751556, null), bm.V2(kh6.a0(null, null, 2131744385, getStoriesController().v(i, j))), kh6.M0(2131751556, null), true, new id2(this, j, i, (byte) 6));
    }

    public final void a1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        iwb resourceProvider = eVar.getResourceProvider();
        fg fgVar = new fg(this, j, i, (byte) 6);
        Pattern pattern = dk.a;
        dk.O(context, eVar, kh6.M0(2131744372, null), kh6.M0(2131744371, null), kh6.M0(2131744370, null), v, 12, kh6.M0(2131745944, null), resourceProvider, fgVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Ai));
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.yi));
        hashSet.add(Integer.valueOf(nwb.zi));
        hashSet.add(Integer.valueOf(nwb.K6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.qj));
        hashSet.add(Integer.valueOf(nwb.xi));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.ji));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.x7));
        hashSet.add(Integer.valueOf(nwb.t7));
        hashSet.add(Integer.valueOf(nwb.w7));
        hashSet.add(Integer.valueOf(nwb.be));
        hashSet.add(Integer.valueOf(nwb.nd));
    }

    public final void b1(int i, boolean z) {
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr[0].F == i) {
            return;
        }
        eqa eqaVar = eqaVarArr[1];
        eqaVar.F = i;
        eqaVar.setVisibility(0);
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
            eqa[] eqaVarArr = this.n0;
            if (i2 >= eqaVarArr.length) {
                break;
            }
            eqa eqaVar = eqaVarArr[i2];
            if (eqaVar != null) {
                int i4 = eqaVar.F;
                if ((z && i == 8 && x0(i4)) || i4 == i) {
                    i3++;
                    width = eqaVarArr[i2].getTranslationX();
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
            eqa[] eqaVarArr = this.n0;
            if (i2 < eqaVarArr.length) {
                eqa eqaVar = eqaVarArr[i2];
                if (eqaVar != null) {
                    int i3 = eqaVar.F;
                    if ((z && i == 8 && x0(i3)) || i3 == i) {
                        f = (1.0f - Math.abs(eqaVarArr[i2].getTranslationX() / getWidth())) + f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gpa gpaVar = this.L0;
        if (gpaVar != null) {
            canvas.save();
            canvas.translate(gpaVar.getX(), gpaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        cpa cpaVar = this.U0;
        if (cpaVar != null) {
            int i = cpaVar.U;
            if ((i == 3 || i == 1) && this.S0 == null) {
                canvas.save();
                canvas.translate(cpaVar.getX(), cpaVar.getY());
                cpaVar.setDrawOverlay(true);
                cpaVar.draw(canvas);
                cpaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.h2 && (view instanceof eqa) && this.l2 < this.j2) {
            canvas.save();
            canvas.clipRect(0, -this.l2, getWidth(), getHeight() + this.k2);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.U0 && this.S0 == null) {
            canvas.save();
            eqa[] eqaVarArr = this.n0;
            float top = eqaVarArr[0].getTop();
            koa koaVar = this.c0;
            if (koaVar != null && ((i = eqaVarArr[0].F) == 8 || x0(i))) {
                top -= koaVar.getVisualHeight();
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
        iwb iwbVar = this.I1;
        if (iwbVar != null) {
            return iwbVar.j(i);
        }
        return nwb.x0(null, i, false);
    }

    public final void e1(ArrayList arrayList, boolean z) {
        boolean z3;
        boolean z4;
        tpa tpaVar = this.f0;
        if (tpaVar != null && tpaVar.s != null) {
            e eVar = this.y1;
            if (z && arrayList.size() > eVar.getMessagesController().n4.A2.f()) {
                k10.v(kh6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
                return;
            }
            keb kebVar = tpaVar.s;
            int i = kebVar.c;
            ArrayList arrayList2 = kebVar.g;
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
            if (arrayList3.size() > xi7.s1(i).n4.A2.f()) {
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
                    kebVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = xi7.s1(i).j1(kebVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new wg2((byte) 11));
                }
                z5 = z3;
            }
            if (z5) {
                k10.v(kh6.G(eVar.getMessagesController().n4.A2.f(), "StoriesPinLimit", new Object[0]), m41.b0(eVar), 2131623982, 36);
            } else if (z) {
                m41.b0(eVar).I(2131624056, bm.V2(kh6.G(arrayList.size(), "StoriesPinned", new Object[0])), kh6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                k10.v(kh6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), m41.b0(eVar), 2131624062, 36);
            }
        }
    }

    public final void f(View view) {
        eqa[] eqaVarArr = this.n0;
        addView(view, Math.max(indexOfChild(eqaVarArr[0]), indexOfChild(eqaVarArr[1])) + 1, k1f.e(-1, 0, 48));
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
        eqa eqaVar;
        foa foaVar;
        int i2;
        int i3;
        int closestTab = getClosestTab();
        gpa gpaVar = this.L0;
        SparseIntArray sparseIntArray = gpaVar.P;
        int i4 = gpaVar.n;
        int i5 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i6 = sparseIntArray.get(i4 + i, -1);
        koa koaVar = this.c0;
        if (koaVar != null) {
            if (!x0(closestTab) && closestTab != 8) {
                if (x0(i6) || i6 == 8) {
                    i5 = koaVar.getCurrentAlbumId();
                }
            } else {
                lrc lrcVar = koaVar.b;
                SparseIntArray sparseIntArray2 = lrcVar.c0;
                int i7 = lrcVar.G;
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
                eqa[] eqaVarArr = this.n0;
                eqa eqaVar2 = eqaVarArr[0];
                if (eqaVar2 != null && eqaVar2.F == 13 && (foaVar = this.a0) != null) {
                    cs0 cs0Var = foaVar.n;
                    if (!z) {
                    }
                }
                eqa eqaVar3 = eqaVarArr[0];
                goa goaVar = this.b0;
                if (eqaVar3 != null && eqaVar3.F == 14 && goaVar != null) {
                    cs0 cs0Var2 = goaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.F1 || (eqaVar = eqaVarArr[0]) == null || eqaVar.F != 13) && ((goaVar == null || !goaVar.h()) && (koaVar == null || !koaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.B1 = false;
                    this.A1 = true;
                    this.C1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    gpaVar.setEnabled(false);
                    eqa eqaVar4 = eqaVarArr[1];
                    eqaVar4.F = i6;
                    eqaVar4.setVisibility(0);
                    this.k1 = z;
                    E1(true);
                    if (z) {
                        eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth());
                    } else {
                        eqaVarArr[1].setTranslationX(-eqaVarArr[0].getMeasuredWidth());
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
                spannableStringBuilder.append((CharSequence) kh6.M0(2131746368, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.c2.setSpan(new wo2(2131231151, 0), 0, 1, 33);
                this.c2.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131744399, null));
            }
        }
        return this.c2;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        pa7 pa7Var;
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
                if (num.intValue() > 0 && (pa7Var = (pa7) sparseArrayArr[i].get(num.intValue())) != null && (message = pa7Var.k) != null && message.noforwards) {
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

    public SparseArray<pa7> getActionModeSelected() {
        return this.c1[0];
    }

    public float getBottomButtonStoriesVisibility() {
        eqa eqaVar;
        eqa eqaVar2;
        boolean z;
        boolean z3;
        keb kebVar;
        keb kebVar2;
        float f = 1.0f;
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null && (eqaVar2 = eqaVarArr[1]) != null && eqaVar.w != null && eqaVar2.w != null) {
            int i = eqaVar.F;
            int i2 = eqaVar2.F;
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
                float visibilityFactor = 1.0f - eqaVarArr[0].w.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - eqaVarArr[1].w.getVisibilityFactor();
                hra A1 = A1(eqaVarArr[0].F);
                if (i == 8 || (A1 != null && (kebVar2 = A1.s) != null && kebVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                hra A12 = A1(i2);
                if (i2 != 8 && (A12 == null || (kebVar = A12.s) == null || kebVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z3) {
                    f = visibilityFactor;
                }
                return bm.U1(visibilityFactor, f, Math.abs(eqaVarArr[0].getTranslationX() / eqaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        eqa[] eqaVarArr = this.n0;
        eqa eqaVar = eqaVarArr[1];
        if (eqaVar != null && eqaVar.getVisibility() == 0) {
            if (this.j1 && !this.l1) {
                return eqaVarArr[1].F;
            }
            if (Math.abs(eqaVarArr[1].getTranslationX()) < eqaVarArr[1].getMeasuredWidth() / 2.0f) {
                return eqaVarArr[1].F;
            }
        }
        return getSelectedTab();
    }

    public hf9 getCurrentListView() {
        rpa rpaVar;
        eqa eqaVar = this.n0[0];
        int i = eqaVar.F;
        if (i == 13) {
            return this.a0.getCurrentListView();
        }
        if (i == 14) {
            return this.b0.getCurrentListView();
        }
        if (i == 12 && (rpaVar = this.W) != null) {
            return rpaVar.a.A0;
        }
        return eqaVar.h;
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

    public la9 getSearchOptionsItem() {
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
        koa koaVar = this.c0;
        if (koaVar != null && currentTabId == 8) {
            int currentAlbumId = koaVar.getCurrentAlbumId();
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
            eqa[] eqaVarArr = this.n0;
            if (i < eqaVarArr.length) {
                eqa eqaVar = eqaVarArr[i];
                if (eqaVar != null) {
                    f = ((1.0f - Math.abs(eqaVar.getTranslationX() / getWidth())) * eqaVar.F) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this.D0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.z6));
        int i = nwb.z8;
        arrayList.add(new nxb(this.o0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        t7 t7Var = this.x0;
        if (t7Var != null) {
            arrayList.add(new nxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        t7 t7Var2 = this.w0;
        if (t7Var2 != null) {
            arrayList.add(new nxb(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        Drawable[] drawableArr = {this.G0};
        int i2 = nwb.y8;
        ImageView imageView = this.F0;
        arrayList.add(new nxb(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (mxb) null, i2));
        arrayList.add(new nxb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.E0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.L0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (mxb) null, nwb.vi));
        gpa gpaVar = this.L0;
        arrayList.add(new nxb(gpaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ui));
        arrayList.add(new nxb(gpaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ti));
        arrayList.add(new nxb(gpaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.wi));
        cpa cpaVar = this.U0;
        if (cpaVar != null) {
            arrayList.add(new nxb(cpaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.v7));
            arrayList.add(new nxb(cpaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (mxb) null, nwb.u7));
            arrayList.add(new nxb(cpaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.y7));
            arrayList.add(new nxb(cpaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (mxb) null, nwb.A7));
        }
        final int i3 = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i3 < eqaVarArr.length) {
                mxb mxbVar = new mxb() {
                    @Override
                    public final void b() {
                        eqa[] eqaVarArr2 = kra.this.n0;
                        int i4 = i3;
                        ooa ooaVar = eqaVarArr2[i4].h;
                        if (ooaVar != null) {
                            int childCount = ooaVar.getChildCount();
                            for (int i5 = 0; i5 < childCount; i5++) {
                                View childAt = eqaVarArr2[i4].h.getChildAt(i5);
                                if (childAt instanceof pra) {
                                    pra praVar = (pra) childAt;
                                    for (int i6 = 0; i6 < 6; i6++) {
                                        praVar.a[i6].e.invalidate();
                                    }
                                } else if (childAt instanceof m39) {
                                    ((m39) childAt).y(0);
                                } else if (childAt instanceof kjc) {
                                    ((kjc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new nxb(eqaVarArr[i3].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
                arrayList.add(new nxb(eqaVarArr[i3].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i6));
                arrayList.add(new nxb(eqaVarArr[i3].w, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
                int i4 = nwb.h6;
                arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, i4));
                arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, mxbVar, nwb.n6));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.O7));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.P7));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.Q7));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.R7));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.S7));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.T7));
                arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, mxbVar, nwb.U7));
                int i5 = nwb.i7;
                arrayList.add(new nxb(eqaVarArr[i3].h, 8192, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
                int i6 = nwb.k7;
                arrayList.add(new nxb(eqaVarArr[i3].h, 16384, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i6));
                arrayList.add(new nxb(eqaVarArr[i3].h, 8, new Class[]{dna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (mxb) null, nwb.oj));
                arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, i4));
                arrayList.add(new nxb(eqaVarArr[i3].h, 8192, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
                arrayList.add(new nxb(eqaVarArr[i3].h, 16384, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i6));
                arrayList.add(new nxb(eqaVarArr[i3].h, 8192, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
                arrayList.add(new nxb(eqaVarArr[i3].h, 16384, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i6));
                arrayList.add(new nxb(eqaVarArr[i3].h, 8192, new Class[]{pra.class}, (Paint) null, (Drawable[]) null, mxbVar, i5));
                arrayList.add(new nxb(eqaVarArr[i3].h, 16384, new Class[]{pra.class}, (Paint) null, (Drawable[]) null, mxbVar, i6));
                arrayList.add(new nxb(eqaVarArr[i3].h, 0, new Class[]{cz2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (mxb) null, nwb.Ai));
                arrayList.add(new nxb(eqaVarArr[i3].h, 8192, new Class[]{cz2.class}, (Paint) null, (Drawable[]) null, mxbVar, i5));
                arrayList.add(new nxb(eqaVarArr[i3].h, 16384, new Class[]{cz2.class}, (Paint) null, (Drawable[]) null, mxbVar, i6));
                arrayList.add(new nxb(eqaVarArr[i3].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.B0}, (mxb) null, nwb.b7));
                arrayList.add(new nxb(eqaVarArr[i3].w.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
                arrayList.add(new nxb(eqaVarArr[i3].w.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y6));
                i3++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.u2;
    }

    public final void h(iqa iqaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = bkc.p(xi7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = we2.K(xi7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        j07.u(sb, xi7.s1(eVar.getCurrentAccount()).P2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        iqaVar.Y(2131231765, new zt9(this, sb2, eVar, (byte) 20), kh6.M0(2131744378, null), false, true);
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

    public final void h1(mf9 mf9Var) {
        if (mf9Var instanceof era) {
            ArrayList arrayList = this.H0;
            ArrayList arrayList2 = this.I0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (mf9Var == this.P) {
            ArrayList arrayList3 = this.J0;
            ArrayList arrayList4 = this.K0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            tqa tqaVar = this.Q;
            if (mf9Var == tqaVar) {
                tqaVar.r = null;
            }
        }
    }

    public final void i(iqa iqaVar) {
        float f;
        final View[] viewArr = {iqaVar.Y(2131232448, new Runnable(this) {
            public final kra b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                kra kraVar = this.b;
                switch (b) {
                    case 0:
                        kraVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        kraVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, kh6.M0(2131748385, null), false, false), iqaVar.Y(2131232449, new Runnable(this) {
            public final kra b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                kra kraVar = this.b;
                switch (b) {
                    case 0:
                        kraVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        kraVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, kh6.M0(2131748384, null), false, false)};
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
        goa goaVar = this.b0;
        if (goaVar != null && goaVar.h()) {
            return goaVar.g();
        }
        koa koaVar = this.c0;
        if (koaVar != null && koaVar.f) {
            if (!koaVar.a()) {
                hra reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.N1) != null && !arrayList.equals(reorderingAlbumAdapter.O())) {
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
            eqa[] eqaVarArr = this.n0;
            if (i2 < eqaVarArr.length) {
                ooa ooaVar = eqaVarArr[i2].h;
                if (ooaVar != null) {
                    int i3 = 0;
                    int i4 = 0;
                    for (int i5 = 0; i5 < ooaVar.getChildCount(); i5++) {
                        View childAt = ooaVar.getChildAt(i5);
                        if (childAt instanceof ora) {
                            ora oraVar = (ora) childAt;
                            int messageId = oraVar.getMessageId();
                            i4 = oraVar.getTop();
                            i3 = messageId;
                        }
                        if (childAt instanceof dna) {
                            dna dnaVar = (dna) childAt;
                            int f1 = dnaVar.getMessage().f1();
                            i4 = dnaVar.getTop();
                            i3 = f1;
                        }
                        if (childAt instanceof yma) {
                            yma ymaVar = (yma) childAt;
                            i3 = ymaVar.getMessage().f1();
                            i4 = ymaVar.getTop();
                        }
                        if (i3 != 0) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        int i6 = eqaVarArr[i2].F;
                        int i7 = -1;
                        if (m0(i6)) {
                            hra A1 = A1(i6);
                            if (A1 != null && A1.s != null) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= A1.s.i.size()) {
                                        break;
                                    } else if (i3 == ((pa7) A1.s.i.get(i8)).f1()) {
                                        i7 = i8;
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i = i7;
                        } else if (i6 >= 0) {
                            zqa[] zqaVarArr = this.w1;
                            if (i6 < zqaVarArr.length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= zqaVarArr[i6].a.size()) {
                                        break;
                                    } else if (i3 == ((pa7) zqaVarArr[i6].a.get(i9)).f1()) {
                                        i7 = i9;
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                i = zqaVarArr[i6].m + i7;
                            }
                        }
                        if (i7 >= 0) {
                            ((ra6) ooaVar.getLayoutManager()).g1(i, (-eqaVarArr[i2].h.getPaddingTop()) + i4);
                            if (this.r1) {
                                eqa eqaVar = eqaVarArr[i2];
                                eqaVar.r.g1(i, (-eqaVar.h.getPaddingTop()) + i4);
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

    public final void j(ooa ooaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = ooaVar.getChildCount();
        bo4 bo4Var = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ooaVar.getChildAt(i2);
            if (childAt instanceof bo4) {
                bo4Var = childAt;
            }
        }
        if (bo4Var != null) {
            ooaVar.removeView(bo4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new lpa(this, ooaVar, sparseBooleanArray, bo4Var, i));
    }

    public final void j0() {
        bm.r(this.P0);
        pm1 pm1Var = this.N0;
        if (pm1Var.getTag() == null) {
            return;
        }
        pm1Var.setTag(null);
        AnimatorSet animatorSet = this.O0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.O0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.O0.playTogether(ObjectAnimator.ofFloat(pm1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pm1Var, View.TRANSLATION_Y, (-bm.M(48.0f)) + this.R0));
        this.O0.setInterpolator(t63.g);
        this.O0.addListener(new jpa(this, (byte) 0));
        this.O0.start();
    }

    public final void j1(int i) {
        gpa gpaVar;
        if (!this.R1 && (gpaVar = this.L0) != null) {
            gpaVar.g(null, i, gpaVar.Q.get(i));
        }
    }

    @Override
    public final void k(yh3 yh3Var) {
        int i;
        e eVar = this.y1;
        if (eVar != null && eVar.getMessagesController().O1().J(yh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            zkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = yh3Var.getDialogId();
            zeb a = zeb.a((hf9) yh3Var.getParent());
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
        gpa gpaVar = this.L0;
        if (gpaVar != null) {
            if (x0(i)) {
                i2 = 8;
            } else {
                i2 = i;
            }
            gpaVar.i(f, i2);
        }
        koa koaVar = this.c0;
        if (koaVar != null) {
            lrc lrcVar = koaVar.b;
            if (x0(i)) {
                lrcVar.g(f, x1(i));
            } else if (i == 8) {
                lrcVar.g(f, 0);
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof ek5);
    }

    public final void l1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i < eqaVarArr.length) {
                eqa eqaVar = eqaVarArr[i];
                if (eqaVar.F != 7 || eqaVar.h.getAdapter() == null || eqaVarArr[i].h.getAdapter().b() == 0 || this.y1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.G == 0) {
                    wpa wpaVar = this.d0;
                    wpaVar.d = chatFull;
                    wpaVar.e = arrayList;
                }
                S1(true);
                for (int i2 = 0; i2 < eqaVarArr.length; i2++) {
                    eqa eqaVar2 = eqaVarArr[i2];
                    if (eqaVar2.F == 7 && eqaVar2.h.getAdapter() != null) {
                        bm.s2(eqaVarArr[i2].h);
                    }
                }
                return;
            }
        }
    }

    public final void m(boolean z) {
        int i;
        la9 la9Var = this.v0;
        if (la9Var != null && this.b2 != z) {
            this.b2 = z;
            if (!z && la9Var.getAnimatedDrawable().b0 < 20) {
                la9Var.getAnimatedDrawable().L(0);
            } else {
                ia9 animatedDrawable = la9Var.getAnimatedDrawable();
                if (this.b2) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            la9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(int i, int i2, int i3, int i4) {
        eqa[] eqaVarArr;
        boolean z;
        boolean z3;
        this.h2 = true;
        this.i2 = i;
        this.j2 = i2;
        this.k2 = i3;
        this.d2 = i4;
        p();
        goa goaVar = this.b0;
        if (goaVar != null) {
            if (goaVar.N != i2 || goaVar.O != i3) {
                goaVar.N = i2;
                goaVar.O = i3;
                if (i2 == 0 && i3 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                goaVar.setClipChildren(z);
                cs0 cs0Var = goaVar.h;
                if (i2 == 0 && i3 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                cs0Var.setClipChildren(z3);
                goaVar.q();
            }
            K1();
        }
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null) {
                eqaVar.setClipChildren(false);
                M1(eqaVar);
                setPageOverscan(eqaVar.h);
                setPageOverscan(eqaVar.n);
                int paddingTop = eqaVar.h.getPaddingTop();
                ooa ooaVar = eqaVar.h;
                int paddingLeft = ooaVar.getPaddingLeft();
                ooa ooaVar2 = eqaVar.h;
                int V = V(eqaVar.F);
                ooaVar2.i3 = V;
                int paddingRight = eqaVar.h.getPaddingRight();
                ooa ooaVar3 = eqaVar.h;
                int U = U(w0());
                ooaVar3.j3 = U;
                ooaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - eqaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    bm.K(eqaVar.h, new nna(eqaVar, paddingTop2, (byte) 1));
                }
                eqaVar.w.setPadding(0, i, 0, i4);
                rpa rpaVar = this.W;
                if (rpaVar != null && rpaVar.getParent() == eqaVar) {
                    o1(bm.M(56.0f) + i, rpaVar);
                }
                foa foaVar = this.a0;
                if (foaVar != null && foaVar.getParent() == eqaVar) {
                    o1(i, foaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final void n(int i) {
        int i2;
        eqa R = R(this.s1);
        this.s = -1;
        if (R != null) {
            R.h.G0();
            this.t1 = i;
            R.n.setVisibility(0);
            boolean m0 = m0(this.s1);
            dqa dqaVar = R.n;
            if (m0) {
                dqaVar.setAdapter(B1(this.s1));
            } else {
                dqaVar.setAdapter(this.L);
            }
            dqa dqaVar2 = R.n;
            int paddingLeft = dqaVar2.getPaddingLeft();
            dqa dqaVar3 = R.n;
            int V = V(R.F);
            dqaVar3.i3 = V;
            int paddingRight = R.n.getPaddingRight();
            dqa dqaVar4 = R.n;
            int U = U(w0());
            dqaVar4.j3 = U;
            dqaVar2.setPadding(paddingLeft, V, paddingRight, U);
            R.r.x1(i);
            R.n.c0();
            int i3 = 0;
            while (true) {
                eqa[] eqaVarArr = this.n0;
                if (i3 >= eqaVarArr.length) {
                    break;
                }
                eqa eqaVar = eqaVarArr[i3];
                if (eqaVar != null && ((i2 = eqaVar.F) == 0 || m0(i2))) {
                    bm.Y3(eqaVarArr[i3].h);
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
            ofFloat.addUpdateListener(new fpa(this, R, (byte) 1));
            ofFloat.addListener(new ux0(this, m0(R.F) ? 1 : 0, i, (byte) 3));
            ofFloat.setInterpolator(t63.f);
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
        xta xtaVar = this.I;
        if (xtaVar != null) {
            xtaVar.Z(i, z);
        }
    }

    public final boolean o0() {
        TLRPC.User X1;
        long j = this.m1;
        if (j > 0 && (X1 = xi7.s1(this.y1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            eqa[] eqaVarArr = this.n0;
            if (i < eqaVarArr.length) {
                ooa ooaVar = eqaVarArr[i].h;
                if (ooaVar != null) {
                    ooaVar.getViewTreeObserver().addOnPreDrawListener(new mpa(this, i, (byte) 0));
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
        kra kraVar;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        ypa ypaVar = this.G1;
        if (ypaVar.d() != null) {
            i3 = ypaVar.d().getHeight();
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
                if (childAt instanceof eqa) {
                    kraVar = this;
                    i4 = i;
                    kraVar.measureChildWithMargins(childAt, i4, 0, View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    ooa ooaVar = ((eqa) childAt).h;
                    ooaVar.setPadding(0, ooaVar.g3, 0, ooaVar.h3);
                } else {
                    kraVar = this;
                    i4 = i;
                    i5 = i2;
                    kraVar.measureChildWithMargins(childAt, i4, 0, i5, 0);
                    i6++;
                    this = kraVar;
                    i = i4;
                    i2 = i5;
                }
            } else {
                kraVar = this;
                i4 = i;
            }
            i5 = i2;
            i6++;
            this = kraVar;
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
                    yl5 yl5Var = this.H1;
                    if (yl5Var != null) {
                        yl5Var.f(true);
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
                    eqa[] eqaVarArr = this.n0;
                    if (z4 && (!this.k1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!f1(motionEvent, z)) {
                            this.B1 = true;
                            this.A1 = false;
                            eqaVarArr[0].setTranslationX(0.0f);
                            eqa eqaVar = eqaVarArr[1];
                            if (this.k1) {
                                i2 = eqaVarArr[0].getMeasuredWidth();
                            } else {
                                i2 = -eqaVarArr[0].getMeasuredWidth();
                            }
                            eqaVar.setTranslationX(i2);
                            k1(0.0f, eqaVarArr[1].F);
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
                        eqaVarArr[0].setTranslationX(x);
                        if (this.k1) {
                            eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            eqaVarArr[1].setTranslationX(x - eqaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / eqaVarArr[0].getMeasuredWidth();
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
                        k1(abs2, eqaVarArr[1].F);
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
            return we2.V(eVar.getMessagesController().M0(Long.valueOf(this.g1.id)));
        }
        return false;
    }

    public void p1(boolean z) {
        float f;
        if (this.F1 != z) {
            this.F1 = z;
            U0();
            xta xtaVar = this.I;
            if (xtaVar != null) {
                if (z) {
                    R1();
                    xtaVar.g0();
                } else {
                    xtaVar.L();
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
            this.T1.addListener(new h9a((byte) 2, this, z));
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
            TLRPC.User X1 = xi7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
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
            eqa[] eqaVarArr = this.n0;
            if (i >= eqaVarArr.length) {
                return false;
            }
            eqa eqaVar = eqaVarArr[i];
            if (eqaVar != null) {
                ooa ooaVar = eqaVar.h;
                if (ooaVar == null || !ooaVar.e0()) {
                    dqa dqaVar = eqaVarArr[i].n;
                    if (dqaVar != null && dqaVar.e0()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.r1(int, boolean):void");
    }

    public boolean s() {
        return !(this instanceof ek5);
    }

    public final boolean s0() {
        goa goaVar = this.b0;
        if (goaVar == null || !goaVar.h()) {
            koa koaVar = this.c0;
            if (koaVar != null && koaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void s1(int i) {
        int x1 = x1(getClosestTab());
        koa koaVar = this.c0;
        if (x1 != i) {
            if (koaVar != null) {
                koaVar.b.e(i, koaVar.d.i(i));
                return;
            }
            return;
        }
        koaVar.setReorderingAlbums(true);
        jra y1 = y1(i);
        ira iraVar = y1.c;
        eqa R = R(y1.a);
        if (R == null) {
            return;
        }
        ooa ooaVar = R.h;
        for (int i2 = 0; i2 < ooaVar.getChildCount(); i2++) {
            View childAt = ooaVar.getChildAt(i2);
            if (childAt instanceof ora) {
                ((ora) childAt).l(true, true);
            }
        }
        if (iraVar != null) {
            if (!iraVar.y) {
                iraVar.y = true;
            }
            this.N1 = iraVar.O();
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
                    zqa[] zqaVarArr = this.w1;
                    if (i2 >= zqaVarArr.length) {
                        break;
                    }
                    if (zqaVarArr[i2].b[1].size() == 0) {
                        zqa zqaVar = zqaVarArr[i2];
                        zqaVar.j[1] = this.g1.migrated_from_max_id;
                        zqaVar.i[1] = false;
                    }
                    i2++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.g1;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            gpa gpaVar = this.L0;
            if (gpaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                gpaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(yl5 yl5Var) {
        this.H1 = yl5Var;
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
            eqa[] eqaVarArr = this.n0;
            if (i6 >= eqaVarArr.length) {
                break;
            }
            eqaVarArr[i6].setTranslationY(this.Q1);
            i6++;
        }
        em3 em3Var = this.S0;
        if (em3Var != null) {
            if (em3Var != null) {
                em3Var.setTranslationY(this.Q1);
            }
        } else {
            cpa cpaVar = this.U0;
            if (cpaVar != null) {
                cpaVar.setTranslationY(bm.M(48.0f) + i2);
            }
        }
        this.R0 = i2;
        pm1 pm1Var = this.N0;
        if (pm1Var.getTag() == null) {
            i5 = -bm.M(48.0f);
        }
        pm1Var.setTranslationY(i5 + this.R0);
    }

    public void setPagesBackground(jqa jqaVar) {
        eqa[] eqaVarArr;
        this.e2 = jqaVar;
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null) {
                M1(eqaVar);
                eqaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(y35 y35Var) {
        eqa[] eqaVarArr;
        this.m2 = y35Var;
        goa goaVar = this.b0;
        if (goaVar != null) {
            goaVar.setGlassEngine(y35Var);
        }
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null) {
                eqaVar.h.setCaptureSectionsDecoratorAllowed(true);
                y35Var.b(eqaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.d2 != i) {
            this.d2 = i;
            eqa[] eqaVarArr = this.n0;
            if (eqaVarArr != null) {
                for (eqa eqaVar : eqaVarArr) {
                    if (eqaVar != null) {
                        ooa ooaVar = eqaVar.h;
                        int paddingLeft = ooaVar.getPaddingLeft();
                        ooa ooaVar2 = eqaVar.h;
                        int i2 = ooaVar2.g3;
                        int paddingRight = ooaVar2.getPaddingRight();
                        ooa ooaVar3 = eqaVar.h;
                        int U = U(w0());
                        ooaVar3.j3 = U;
                        ooaVar.setPadding(paddingLeft, i2, paddingRight, U);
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
                eqa[] eqaVarArr = this.n0;
                if (i < eqaVarArr.length) {
                    I1(eqaVarArr[i], true);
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
            eqa[] eqaVarArr = this.n0;
            if (i3 >= eqaVarArr.length) {
                break;
            }
            apa apaVar = eqaVarArr[i3].w;
            int measuredHeight = getMeasuredHeight();
            eqa eqaVar = eqaVarArr[i3];
            apa apaVar2 = eqaVar.w;
            int i4 = eqaVar.F;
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
            if (apaVar2.a.getMeasuredHeight() > 0) {
                M = apaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = bm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, bm.M(30.0f) + (((M3 << 1) + M) - (apaVar2.getPaddingTop() - apaVar2.getPaddingBottom()))))) / 2.0f;
            apaVar.setTranslationY(f2);
            eqaVarArr[i3].s.setTranslationY(-f2);
            i3++;
        }
        foa foaVar = this.a0;
        if (foaVar != null) {
            foaVar.setVisibleHeight(i);
        }
        goa goaVar = this.b0;
        if (goaVar != null) {
            goaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        eqa eqaVar;
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null) {
            boolean m0 = m0(eqaVar.F);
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
        eqa[] eqaVarArr;
        eqa eqaVar;
        if (!this.r1) {
            int i = 0;
            while (true) {
                eqaVarArr = this.n0;
                if (i < eqaVarArr.length) {
                    int i2 = eqaVarArr[i].F;
                    if (i2 == 0 || m0(i2)) {
                        break;
                    }
                    i++;
                } else {
                    eqaVar = null;
                    break;
                }
            }
            eqaVar = eqaVarArr[i];
            if (eqaVar != null) {
                int i3 = eqaVar.F;
                this.s1 = i3;
                boolean m0 = m0(i3);
                int[] iArr = this.p1;
                int T = T(m0 ? 1 : 0, iArr[m0 ? 1 : 0], z);
                this.t1 = T;
                if (T != iArr[m0 ? 1 : 0]) {
                    if (!this.n1 || !m0(this.s1)) {
                        eqaVar.n.setVisibility(0);
                        boolean m02 = m0(this.s1);
                        dqa dqaVar = eqaVar.n;
                        if (m02) {
                            dqaVar.setAdapter(B1(this.s1));
                        } else {
                            dqaVar.setAdapter(this.L);
                        }
                        dqa dqaVar2 = eqaVar.n;
                        dqaVar2.setPadding(dqaVar2.getPaddingLeft(), V(this.s1), eqaVar.n.getPaddingRight(), U(w0()));
                        eqaVar.r.x1(T);
                        eqaVar.n.c0();
                        eqaVar.r.O = new epa(this, eqaVar, (byte) 0);
                        bm.Y3(eqaVar.h);
                        this.r1 = true;
                        if (this.s1 == 0) {
                            this.w1[0].g(true);
                        }
                        this.q1 = 0.0f;
                        if (this.s >= 0) {
                            for (eqa eqaVar2 : eqaVarArr) {
                                if (eqaVar2.F == this.s1) {
                                    eqaVar2.r.g1(this.s, this.w - eqaVar2.n.getPaddingTop());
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
        eqa eqaVar;
        eqa[] eqaVarArr = this.n0;
        if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null && (!this.n1 || !m0(eqaVar.F))) {
            boolean m0 = m0(eqaVarArr[0].F);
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
            eqa[] eqaVarArr = this.n0;
            if (i < eqaVarArr.length) {
                int childCount = eqaVarArr[i].h.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = eqaVarArr[i].h.getChildAt(i2);
                    if (childAt instanceof cz2) {
                        ImageReceiver photoImage = ((cz2) childAt).getPhotoImage();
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
        eqa[] eqaVarArr;
        try {
            this.J1.a(e0(nwb.d6));
            oe0 oe0Var = this.G0;
            if (oe0Var != null) {
                oe0Var.a(e0(nwb.y8));
            }
            NumberTextView numberTextView = this.D0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(nwb.y8));
            }
            G1();
            invalidate();
            for (eqa eqaVar : this.n0) {
                if (eqaVar != null && eqaVar.M) {
                    eqaVar.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public boolean v0() {
        return false;
    }

    public final void v1(boolean z) {
        boolean z3;
        jra y1 = y1(x1(getClosestTab()));
        ira iraVar = y1.c;
        if (iraVar != null && iraVar.s != null) {
            ArrayList O = iraVar.O();
            ArrayList arrayList = this.N1;
            if (arrayList != null && !arrayList.equals(O)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                if (this.N1 == null || z3) {
                    iraVar.s.C(O, true);
                }
            } else if (z3) {
                iraVar.s.C(this.N1, false);
                iraVar.f();
            }
        }
        this.N1 = null;
        koa koaVar = this.c0;
        if (z) {
            koaVar.setReorderingAlbums(false);
        } else {
            koaVar.d(false, false);
        }
        eqa R = R(y1.a);
        if (R != null) {
            ooa ooaVar = R.h;
            for (int i = 0; i < ooaVar.getChildCount(); i++) {
                View childAt = ooaVar.getChildAt(i);
                if (childAt instanceof ora) {
                    ((ora) childAt).l(false, true);
                }
            }
        }
        if (iraVar != null && iraVar.y) {
            iraVar.y = false;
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
        eqa eqaVar;
        eqa eqaVar2;
        int measuredWidth2;
        eqa eqaVar3;
        eqa eqaVar4;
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
                eqa[] eqaVarArr = this.n0;
                float x = eqaVarArr[0].getX();
                this.i1 = new AnimatorSet();
                if (Math.abs(x) < eqaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.l1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new y8a(this, (byte) 9));
                boolean z4 = this.l1;
                Property property = View.TRANSLATION_X;
                if (z4) {
                    measuredWidth = Math.abs(x);
                    boolean z5 = this.k1;
                    AnimatorSet animatorSet = this.i1;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(eqaVarArr[1], property, eqaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(eqaVarArr[1], property, -eqaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = eqaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z6 = this.k1;
                    AnimatorSet animatorSet2 = this.i1;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], property, -eqaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(eqaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(eqaVarArr[0], property, eqaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(eqaVarArr[1], property, 0.0f), ofFloat);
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
                this.i1.addListener(new jpa(this, (byte) 1));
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
        eqa[] eqaVarArr;
        hf9 hf9Var;
        foa foaVar;
        rpa rpaVar;
        goa goaVar;
        View[] viewPages;
        for (eqa eqaVar : this.n0) {
            if (eqaVar != null && eqaVar.getVisibility() == 0) {
                if (eqaVar.P != null) {
                    RectF rectF2 = this.o2;
                    if (prc.c(eqaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        eqaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (eqaVar.F == 14 && (goaVar = this.b0) != null && goaVar.getParent() == eqaVar) {
                    for (View view : goaVar.h.getViewPages()) {
                        if ((view instanceof k29) && view.getVisibility() == 0) {
                            za zaVar = ((k29) view).f;
                            dm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (eqaVar.F == 12 && (rpaVar = this.W) != null && rpaVar.getParent() == eqaVar) {
                        hf9Var = rpaVar.a.A0;
                    } else if (eqaVar.F == 13 && (foaVar = this.a0) != null && foaVar.getParent() == eqaVar) {
                        hf9Var = foaVar.getCurrentListView();
                    } else {
                        hf9Var = eqaVar.h;
                    }
                    if (hf9Var != null && hf9Var.getVisibility() == 0) {
                        dm0.a(hf9Var, canvas, rectF, hf9Var, viewGroup);
                    }
                }
            }
        }
    }

    public final int x1(int i) {
        jra z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kra.y():void");
    }

    public final boolean y0() {
        if (!q() || ((getClosestTab() != 8 && getClosestTab() != 13 && !x0(getClosestTab())) || !this.F1)) {
            goa goaVar = this.b0;
            if (goaVar == null || !goaVar.h()) {
                koa koaVar = this.c0;
                if ((koaVar == null || !koaVar.f) && !this.r1 && !this.j1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final jra y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.r2;
        jra jraVar = (jra) hashMap.get(valueOf);
        if (jraVar == null) {
            jra jraVar2 = new jra(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), jraVar2);
            this.s2.put(Integer.valueOf(jraVar2.a), Integer.valueOf(i));
            return jraVar2;
        }
        return jraVar;
    }

    public final void z() {
        gpa gpaVar = this.L0;
        if (!gpaVar.d(gpaVar.getCurrentTabId())) {
            int firstTabId = gpaVar.getFirstTabId();
            gpaVar.setInitialTabId(firstTabId);
            this.n0[0].F = firstTabId;
            E1(false);
        }
    }

    public final void z0(int i, int i2, int i3, boolean z) {
        zqa[] zqaVarArr = this.w1;
        zqaVarArr[i].a.clear();
        zqaVarArr[i].b[0].clear();
        zqaVarArr[i].b[1].clear();
        zqa zqaVar = zqaVarArr[i];
        zqaVar.j[0] = i2;
        zqaVar.i[0] = false;
        zqaVar.l = false;
        zqaVar.m = i3;
        zqaVar.n = (zqaVar.e() - i3) - 1;
        zqa zqaVar2 = zqaVarArr[i];
        if (zqaVar2.n < 0) {
            zqaVar2.n = 0;
        }
        zqaVar2.k = i2;
        zqaVar2.o = true;
        zqaVar2.g = false;
        zqaVar2.p++;
        eqa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            int i4 = 0;
            while (true) {
                eqa[] eqaVarArr = this.n0;
                if (i4 < eqaVarArr.length) {
                    eqa eqaVar = eqaVarArr[i4];
                    if (eqaVar.F == i) {
                        eqaVar.x.g1(Math.min(zqaVarArr[i].e() - 1, zqaVarArr[i].m), 0);
                    }
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public final jra z1(int i) {
        Integer num = (Integer) this.s2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (jra) this.r2.get(num);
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
    public final void o(yh3 yh3Var) {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v(yh3 yh3Var) {
    }

    @Override
    public final void w(yh3 yh3Var) {
    }
}
